package dev.tvremote.setup.rules

import android.content.Context
import org.json.JSONObject

/**
 * Where the rules are kept: ONE load and ONE save for every read and write of the stored JSON (so a per-profile overlay later has a
 * single point to hook), plus [view], the parsed copy Guard reads. Locks on [Rules]: its @Synchronized calls and these are one monitor.
 */
internal object RulesStore {
    private const val PREFS = "rules"

    fun load(c: Context): JSONObject = synchronized(Rules) {
        try {
            JSONObject(c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("json", "{}") ?: "{}")
        } catch (e: Exception) { JSONObject() }
    }

    fun save(c: Context, o: JSONObject) {
        synchronized(Rules) { c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString("json", o.toString()).commit() }
    }

    @Volatile private var viewed: Pair<String, JSONObject>? = null

    /**
     * The rules to read only, parsed once per change: Guard looks every few seconds and at every volume key, and parsing the JSON
     * each time was most of its work. Never changed by the caller (it is shared); [load] gives a copy to change.
     */
    fun view(c: Context): JSONObject {
        val s = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("json", "{}") ?: "{}"
        viewed?.let { if (it.first == s) return it.second }
        return (try { JSONObject(s) } catch (e: Exception) { JSONObject() }).also { viewed = s to it }
    }

    /** The memory notice {on, pct} and the automatic free {auto}: both off, at 90%, until a remote turns them on. */
    fun ram(o: JSONObject): JSONObject = (o.optJSONObject("ram") ?: JSONObject().put("on", false).put("pct", 90)).let { if (it.has("auto")) it else JSONObject(it.toString()).put("auto", false) }
}
