package dev.tvremote.home

import android.content.Context
import android.net.Uri
import android.os.Handler
import android.os.Looper
import org.json.JSONObject

/**
 * What TV Setup says about each profile (issue #46): a profile has no kids switch, its limits are TV Setup's (set in the Auto tab). TV Home tells
 * TV Setup which profile is on ([announce]: `call(USAGE, "profile", {active, list:[{id,name}]})`) and reads back {"limited": {pid: bool},
 * "only": {pid: [pkgs] | null}}. A limited profile asks the PIN to be left or to open Customize; "only" is the list of apps its grid shows.
 * No answer (an older TV Setup, none installed, one that does not trust us) keeps the last one: a profile once limited stays limited (the
 * answer is saved), and with none ever heard nothing is limited. With fewer than two profiles nothing is sent (off = nothing runs).
 */
object ProfileLimits {
    class Answer(val limited: Set<String>, val only: Map<String, Set<String>>)

    private const val KEY = "pf_limits"                              // the last answer's text, in Store's prefs
    private const val SENT = "pf_sent"                                // a real list went out: a later "no profiles" is told once
    @Volatile private var ans: Answer? = null
    @Volatile private var loaded = false
    private val lock = Any()

    fun parse(json: String?): Answer? {
        val o = try { JSONObject(json ?: return null) } catch (e: Exception) { return null }
        val lim = o.optJSONObject("limited"); val only = o.optJSONObject("only")
        val l = HashSet<String>(); lim?.keys()?.forEach { k -> if (lim.optBoolean(k)) l += k }
        val m = HashMap<String, Set<String>>()
        only?.keys()?.forEach { k -> only.optJSONArray(k)?.let { a -> m[k] = (0 until a.length()).mapNotNull { a.optString(it).ifEmpty { null } }.toSet() } }
        return Answer(l, m)
    }

    private fun now(c: Context): Answer? {
        if (!loaded) synchronized(lock) { if (!loaded) { ans = parse(Store.prefs(c).getString(KEY, null)); loaded = true } }
        return ans
    }

    fun limited(c: Context, pid: String): Boolean = pid.isNotEmpty() && now(c)?.limited?.contains(pid) == true
    /** The apps profile [pid] may open, or null (no list: its grid is its own). */
    fun only(c: Context, pid: String): Set<String>? = if (pid.isEmpty()) null else now(c)?.only?.get(pid)

    /** The body of the call: the profile on and the list ([conf] is the saved config). */
    fun body(conf: JSONObject): String =
        JSONObject().put("active", Profiles.on(conf)?.id ?: "")
            .put("list", org.json.JSONArray(Profiles.list(conf).map { JSONObject().put("id", it.id).put("name", it.name) })).toString()

    /** Tells TV Setup, off the main thread, and keeps its answer; the screens are drawn again when the answer changed what they show. */
    fun announce(c: Context, conf: JSONObject = Store.get(c)) {
        val app = c.applicationContext
        val has = Profiles.list(conf).isNotEmpty(); val p = Store.prefs(app)
        if (!has && !p.getBoolean(SENT, false)) return
        val text = body(conf)
        p.edit().putBoolean(SENT, has).apply()
        Thread({
            synchronized(lock) {
                val before = now(app)
                val got = try { app.contentResolver.call(Uri.parse(HomeConfig.USAGE), "profile", text, null)?.getString("json") } catch (e: Exception) { null }
                val a = if (has) parse(got) else Answer(emptySet(), emptyMap())   // no profiles left: nothing to limit
                if (a != null) {
                    ans = a; loaded = true; p.edit().putString(KEY, got ?: "{}").apply()
                    if (!same(before, a)) Handler(Looper.getMainLooper()).post { Store.onChange?.invoke() }
                }
            }
        }, "home-profile").apply { isDaemon = true }.start()
    }

    private fun same(a: Answer?, b: Answer) = (a?.limited ?: emptySet<String>()) == b.limited && (a?.only ?: emptyMap<String, Set<String>>()) == b.only
}
