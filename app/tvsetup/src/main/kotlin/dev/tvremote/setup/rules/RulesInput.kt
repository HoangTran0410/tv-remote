package dev.tvremote.setup.rules

import org.json.JSONArray
import org.json.JSONObject

/** What a remote may send: the patterns, limits and the cleaning of times, windows and schedules; a bad one throws, so nothing odd is kept. */
internal object RulesInput {
    val PKG = dev.tvremote.core.adb.Pkg.RE
    const val SELF = "dev.tvremote.setup"
    val HHMM = Regex("([01]?\\d|2[0-3]):([0-5]\\d)")
    val PIN = Regex("\\d{4,8}")
    private val TV_LANG = Regex("[a-z]{2,3}(-[A-Z]{2})?")             // a BCP-47 tag the TV's recognizer takes (ar-SA, fr)

    const val SCHED_MAX = 50
    const val ALLOW_MAX = 100
    const val FAMILY_MAX = 8000                                       // its record holds two app lists of at most ALLOW_MAX names
    const val WINDOWS_MAX = 8
    const val RAM_MIN = 75
    const val RAM_MAX = 97

    /** The language the TV's own recognizer listens in: "" = the TV's (TV Setup's) language, else a tag; anything else is refused. */
    fun tvLang(s: String): String = s.takeIf { it.isEmpty() || TV_LANG.matches(it) } ?: throw IllegalArgumentException("bad lang")

    /** An app a rule is put on: never TV Setup, never a home screen ([homes]). */
    fun ruled(pkg: String, homes: Set<String>) {
        if (!PKG.matches(pkg) || pkg == SELF) throw IllegalArgumentException("bad package name")
        if (pkg in homes) throw IllegalArgumentException("home_app")
    }

    /** A rule taken off: one kept from before can always go. */
    fun named(pkg: String) { if (!PKG.matches(pkg)) throw IllegalArgumentException("bad package name") }

    fun pad(hhmm: String): String = hhmm.split(":").let { it[0].padStart(2, '0') + ":" + it[1] }

    /** The windows of a schedule as saved or asked for: "windows", or the older single days / from / to as one window (none for a block). */
    fun windows(s: JSONObject): JSONArray = s.optJSONArray("windows")
        ?: if (s.has("days")) JSONArray().put(JSONObject().put("days", s.optJSONArray("days")).put("from", s.optString("from")).put("to", s.optString("to"))) else JSONArray()

    /**
     * One schedule as stored: {windows: [{days, from, to}], max}, or {block}. Days sorted and unique, padded times, the cap in range; a bad one
     * throws, so nothing odd is kept. A client older than windows sends days / from / to: they read as the one window. The first window is
     * also kept as days / from / to, which a TV Setup older than windows (and a page that reads only those) understands.
     */
    fun clean(d: JSONObject): JSONObject {
        if (d.optBoolean("block")) return JSONObject().put("block", true)
        val list = windows(d)
        if (list.length() == 0) throw IllegalArgumentException("no days")
        if (list.length() > WINDOWS_MAX) throw IllegalArgumentException("too many windows")
        val out = JSONArray()
        for (i in 0 until list.length()) {
            val w = list.optJSONObject(i) ?: throw IllegalArgumentException("bad window")
            val given = w.optJSONArray("days") ?: JSONArray()
            val days = java.util.TreeSet<Int>()
            for (j in 0 until given.length()) days.add(given.optInt(j).also { if (it !in 1..7) throw IllegalArgumentException("bad day") })
            if (days.isEmpty()) throw IllegalArgumentException("no days")
            val from = w.optString("from"); val to = w.optString("to")
            if (!HHMM.matches(from) || !HHMM.matches(to) || pad(from) == pad(to)) throw IllegalArgumentException("bad time")   // the same time twice is never a window
            out.put(JSONObject().put("days", JSONArray(days.toList())).put("from", pad(from)).put("to", pad(to)))
        }
        val first = out.getJSONObject(0)
        return JSONObject().put("windows", out).put("days", first.get("days")).put("from", first.get("from")).put("to", first.get("to"))
            .put("max", d.optInt("max").coerceIn(0, 24 * 60))
    }

    /** At most 8 {from, to, max} windows of the total, max in minutes (1 to 24 h); a bad time throws. */
    fun totalWindows(given: JSONArray): JSONArray {
        val list = JSONArray()
        for (i in 0 until minOf(given.length(), 8)) {
            val r = given.getJSONObject(i)
            val from = r.optString("from"); val to = r.optString("to")
            if (!HHMM.matches(from) || !HHMM.matches(to) || pad(from) == pad(to)) throw IllegalArgumentException("bad time")
            list.put(JSONObject().put("from", pad(from)).put("to", pad(to)).put("max", r.optInt("max", 60).coerceIn(1, 24 * 60)))
        }
        return list
    }

    /** At most 8 {from, to} ranges ("H:MM" padded to "HH:MM"), each with a "max" percent when [withMax]; a bad time throws. */
    fun ranges(given: JSONArray, withMax: Boolean): JSONArray {
        val list = JSONArray()
        for (i in 0 until minOf(given.length(), 8)) {
            val r = given.getJSONObject(i)
            val from = r.optString("from"); val to = r.optString("to")
            if (!HHMM.matches(from) || !HHMM.matches(to)) throw IllegalArgumentException("bad time")
            val one = JSONObject().put("from", pad(from)).put("to", pad(to))
            if (withMax) one.put("max", r.optInt("max", 30).coerceIn(0, 100))
            list.put(one)
        }
        return list
    }
}
