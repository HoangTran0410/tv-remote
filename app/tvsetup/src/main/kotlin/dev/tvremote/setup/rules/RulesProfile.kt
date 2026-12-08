package dev.tvremote.setup.rules

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Per-profile rules (TV Home profiles: adults, kids...): each profile has its OWN limits, and no "Kids" switch exists; a profile is
 * limited when its rules have a limit ([limited]).
 *
 * Stored in the one rules JSON: the top level is the MAIN profile ([MAIN], "p1") exactly as before (old data is main's, a TV with one
 * profile behaves as ever). Any other profile is `profiles.<pid>` and holds only the [SCOPED] keys, plus [LOCK_SCOPED] inside `lock`.
 * Everything else stays top level and is the TV's, shared: the PIN / Authenticator / recovery codes (`lock.hash/salt/len/totp/recovery/methods`),
 * sleep_at, idle_h, ram, mic*, voice*, homekey, holdkeys, awake. Rule of thumb: scoped = about what THIS person may watch, shared = about the TV
 * or about who may change the rules.
 *
 * The EFFECTIVE rules ([effective]) = top level with the profile's scoped keys laid over it; a scoped key a non-main profile lacks is
 * OFF, never inherited from main. Guard and every reader see the effective rules of the active profile ([RulesStore.view]). Usage
 * (the seconds an app ran today) is counted per TV, not per profile: a limit counts what the TV did, whoever was in front.
 *
 * Which profile is in front is told by TV Home only (HomeInfo "profile" -> [set]); an unknown profile, or TV Home missing, is main.
 */
internal object RulesProfile {
    const val MAIN = "p1"

    /** Top-level keys a non-main profile keeps for itself. */
    val SCOPED = setOf("limits", "extra", "sched", "total", "total_extra", "bedtime", "snooze_until", "unlock_until", "unlock_apps", "volume", "family")

    /** Keys of `lock` that are the profile's own; the rest of `lock` (PIN, Authenticator, recovery, methods) is shared. */
    val LOCK_SCOPED = setOf("apps", "mode", "allow")

    private const val PREFS = "rules"

    class Named(val id: String, val name: String)

    // ---- which profile is in front (set by TV Home)
    fun names(c: Context): List<Named> = try {
        val a = JSONArray(c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("profile_names", "[]") ?: "[]")
        (0 until a.length()).mapNotNull { a.optJSONObject(it)?.let { p -> Named(p.optString("id"), p.optString("name")) } }.filter { it.id.isNotEmpty() }
    } catch (e: Exception) { emptyList() }

    /** [pid] if it is a known profile, else [MAIN] (an old client sends none; TV Home missing means no list at all). */
    fun resolve(c: Context, pid: String?): String = if (!pid.isNullOrEmpty() && names(c).any { it.id == pid }) pid else MAIN

    fun active(c: Context): String = resolve(c, c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("active_profile", MAIN))

    /**
     * TV Home's call: [active] is in front, [list] is every profile it has now. Deleted ones lose their rules. The answer, for each listed
     * profile: {"limited": {pid: bool}, "only": {pid: [pkg] | null}} ("only": the apps its kids mode allows, else null).
     */
    @Synchronized
    fun set(c: Context, active: String, list: List<Named>): JSONObject {
        val ids = list.map { it.id }.toSet()
        val p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val names = JSONArray().apply { list.forEach { put(JSONObject().put("id", it.id).put("name", it.name)) } }
        p.edit().putString("profile_names", names.toString()).putString("active_profile", if (active == MAIN || active in ids) active else MAIN).commit()
        val raw = RulesStore.load(c)
        val pruned = prune(raw, ids)
        if (pruned) RulesStore.save(c, raw)
        val limited = JSONObject(); val only = JSONObject()
        for (id in ids) {
            val e = effective(raw, id)
            limited.put(id, limited(e))
            only.put(id, if (RulesLock.kidsMode(e)) JSONArray(RulesLock.allow(e)) else JSONObject.NULL)
        }
        return JSONObject().put("limited", limited).put("only", only)
    }

    /** Takes the rules of profiles not in [ids] out of [raw]. True when something went. */
    fun prune(raw: JSONObject, ids: Set<String>): Boolean {
        val all = raw.optJSONObject("profiles") ?: return false
        var gone = false
        for (k in all.keys().asSequence().toList()) if (k !in ids) { all.remove(k); gone = true }
        if (all.length() == 0) { raw.remove("profiles"); gone = true }
        return gone
    }

    // ---- the effective rules
    /** [raw] as one profile sees it: a copy, without the `profiles` key. Main = the top level as it is. */
    fun effective(raw: JSONObject, pid: String): JSONObject {
        val o = JSONObject(raw.toString())
        val profiles = o.remove("profiles") as? JSONObject
        if (pid == MAIN) return o
        for (k in SCOPED) o.remove(k)
        val mine = profiles?.optJSONObject(pid)
        if (mine != null) for (k in SCOPED) mine.opt(k)?.let { o.put(k, it) }
        val shared = o.optJSONObject("lock")
        val lock = JSONObject()
        if (shared != null) for (k in shared.keys()) if (k !in LOCK_SCOPED) lock.put(k, shared.get(k))
        val own = mine?.optJSONObject("lock")
        for (k in LOCK_SCOPED) own?.opt(k)?.let { lock.put(k, it) }
        if (!lock.has("apps")) lock.put("apps", JSONArray())
        o.put("lock", lock)
        return o
    }

    /**
     * The stored rules after [o] (the effective rules of [pid], changed by an action) is written back: scoped keys to the profile,
     * shared ones to the top level. Main keeps its own scoped keys at the top level, as always.
     */
    fun merge(raw: JSONObject, pid: String, o: JSONObject): JSONObject {
        val profiles = raw.optJSONObject("profiles")
        if (pid == MAIN) return JSONObject(o.toString()).also { r -> profiles?.let { r.put("profiles", it) } }
        val out = JSONObject()
        val mine = JSONObject()
        for (k in o.keys()) if (k in SCOPED) mine.put(k, o.get(k)) else if (k != "lock" && k != "profiles") out.put(k, o.get(k))
        for (k in SCOPED) if (!o.has(k)) mine.remove(k)
        for (k in SCOPED) raw.opt(k)?.let { out.put(k, it) }      // main's own scoped rules sit at the top level: a change in another profile leaves them be
        val topLock = raw.optJSONObject("lock")                   // main's apps / mode / allow stay; the shared fields come from [o]
        val lockOut = JSONObject()
        val lockMine = JSONObject()
        topLock?.let { for (k in it.keys()) if (k in LOCK_SCOPED) lockOut.put(k, it.get(k)) }
        o.optJSONObject("lock")?.let { l -> for (k in l.keys()) if (k in LOCK_SCOPED) { if ((l.optJSONArray(k)?.length() ?: 1) > 0) lockMine.put(k, l.get(k)) } else lockOut.put(k, l.get(k)) }
        if (lockMine.length() > 0) mine.put("lock", lockMine)
        if (topLock != null || lockOut.length() > 0) out.put("lock", lockOut)
        val all = profiles ?: JSONObject()
        if (mine.length() > 0) all.put(pid, mine) else all.remove(pid)
        if (all.length() > 0) out.put("profiles", all)
        return out
    }

    /** What makes a profile limited: a locked app, kids mode, an app limit or schedule, a total of minutes, a bedtime, a volume cap. */
    fun limited(e: JSONObject): Boolean =
        RulesLock.locked(e).isNotEmpty() || RulesLock.kidsMode(e) || (e.optJSONObject("limits")?.length() ?: 0) > 0 || Rules.schedApps(e).isNotEmpty()
            || (e.optJSONObject("total")?.optInt("min") ?: 0) > 0 || (e.optJSONObject("total")?.optJSONArray("windows")?.length() ?: 0) > 0
            || RulesTime.bedtime(e).optBoolean("on") || (e.optJSONArray("volume")?.length() ?: 0) > 0

    /** {id, name, limited} for every profile TV Home listed, in its order (empty with no TV Home: the page shows nothing new). */
    fun list(c: Context, raw: JSONObject): JSONArray = JSONArray().apply {
        for (n in names(c)) put(JSONObject().put("id", n.id).put("name", n.name).put("limited", limited(effective(raw, n.id))))
    }
}
