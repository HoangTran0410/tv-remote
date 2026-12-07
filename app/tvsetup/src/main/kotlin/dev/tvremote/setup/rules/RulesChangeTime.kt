package dev.tvremote.setup.rules

import org.json.JSONArray
import org.json.JSONObject

/** The actions on times and thresholds: sleep timer, bedtime and its snooze, volume cap, idle hours, the memory notice. False: not one of them. */
internal object RulesChangeTime {
    fun apply(a: RuleAction): Boolean {
        val o = a.o; val d = a.d; val now = a.now; val minutes = a.minutes
        when (a.act) {
            "sleep" -> o.put("sleep_at", if (minutes > 0) now + minutes * 60_000L else 0L)
            "sleep_add" -> o.put("sleep_at", maxOf(o.optLong("sleep_at"), now) + minutes * 60_000L)
            "bedtime" -> {
                val given = d.optJSONArray("ranges") ?: JSONArray().put(JSONObject().put("from", d.optString("from", "22:00")).put("to", d.optString("to", "06:30")))
                val list = RulesInput.ranges(given, false)
                o.put("bedtime", RulesTime.bedtime(d.optBoolean("on") && list.length() > 0, list))
            }
            "snooze" -> o.put("snooze_until", if (minutes > 0) now + minutes * 60_000L else 0L)
            "volume" -> o.put("volume", RulesInput.ranges(d.optJSONArray("ranges") ?: JSONArray(), true))
            "idle" -> o.put("idle_h", d.optInt("hours").takeIf { it in IdleOff.HOURS } ?: throw IllegalArgumentException("bad hours"))   // 0 = off; Guard reads nothing then
            "ram" -> o.put("ram", JSONObject().put("on", d.optBoolean("on")).put("pct", d.optInt("pct", RulesStore.ram(o).optInt("pct")).coerceIn(RulesInput.RAM_MIN, RulesInput.RAM_MAX))
                .put("auto", if (d.has("auto")) d.optBoolean("auto") else RulesStore.ram(o).optBoolean("auto")))   // "auto" absent (an older client): kept as it is
            else -> return false
        }
        return true
    }
}
