package dev.tvremote.setup.rules

import org.json.JSONArray
import org.json.JSONObject

/** The actions on app limits, schedules and the total minutes a day. False: not one of them. */
internal object RulesChangeLimits {
    fun apply(a: RuleAction): Boolean {
        val o = a.o; val d = a.d; val now = a.now; val minutes = a.minutes
        when (a.act) {
            "sched" -> {                                               // on: false takes the schedule back
                val pkg = d.optString("pkg")
                if (d.optBoolean("on", true)) a.ruled(pkg) else RulesInput.named(pkg)
                val all = o.optJSONObject("sched") ?: JSONObject()
                if (d.optBoolean("on", true)) {
                    if (!all.has(pkg) && all.length() >= RulesInput.SCHED_MAX) throw IllegalArgumentException("too many schedules")
                    all.put(pkg, RulesInput.clean(d))
                } else all.remove(pkg)
                o.put("sched", all)
            }
            "total" -> {
                val min = d.optInt("min").coerceIn(0, 24 * 60)
                val wins = if (d.has("windows")) RulesInput.totalWindows(d.optJSONArray("windows") ?: JSONArray())   // a client older than windows sends none: they are kept
                    else o.optJSONObject("total")?.optJSONArray("windows") ?: JSONArray()
                if (min == 0 && wins.length() == 0) o.remove("total") else {
                    val t = JSONObject().put("min", min).put("warn", d.optInt("warn", 5).coerceIn(0, 60))
                    if (wins.length() > 0) t.put("windows", wins)
                    d.optJSONArray("days")?.takeIf { it.length() in 1..6 }?.let { days ->
                        val set = java.util.TreeSet<Int>()
                        for (j in 0 until days.length()) set.add(days.optInt(j).also { if (it !in 1..7) throw IllegalArgumentException("bad day") })
                        t.put("days", JSONArray(set.toList()))
                    }
                    o.put("total", t)
                }
            }
            "total_extra" -> {
                val today = o.optJSONObject("total_extra")?.optInt(RulesTime.day(now)) ?: 0
                o.put("total_extra", JSONObject().put(RulesTime.day(now), maxOf(0, if (d.optBoolean("set")) minutes else today + minutes)))   // only today's grant is worth keeping
            }
            "limit", "extra" -> {
                val pkg = d.optString("pkg")
                if (a.act == "limit" && minutes == 0) RulesInput.named(pkg) else a.ruled(pkg)   // as lock and sched: a limit on TV Setup closed it over and over
                if (a.act == "limit") {
                    val limits = o.optJSONObject("limits") ?: JSONObject()
                    if (minutes > 0) limits.put(pkg, minutes) else limits.remove(pkg)
                    o.put("limits", limits)
                } else {
                    val extra = o.optJSONObject("extra") ?: JSONObject()
                    val today = extra.optJSONObject(RulesTime.day(now)) ?: JSONObject()
                    today.put(pkg, if (d.optBoolean("set")) minutes else today.optInt(pkg) + minutes)   // set: 0 takes today's grant back
                    o.put("extra", JSONObject().put(RulesTime.day(now), today))      // only today's grants are worth keeping
                }
            }
            else -> return false
        }
        return true
    }
}
