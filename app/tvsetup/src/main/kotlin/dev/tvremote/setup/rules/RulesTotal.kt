package dev.tvremote.setup.rules

import java.util.Calendar
import org.json.JSONObject

/** The total minutes a day on the TV (kids mode): the day's minutes, its windows, today's extra, and what is left. */
internal object RulesTotal {
    /** The day's minutes of the total limit (without extra), null when it is off or today is not one of its days. */
    fun totalMin(o: JSONObject, now: Long): Int? = totalToday(o, now)?.optInt("min")?.takeIf { it > 0 }

    /** The total when today is one of its days, else null. */
    private fun totalToday(o: JSONObject, now: Long): JSONObject? {
        val t = o.optJSONObject("total") ?: return null
        val days = t.optJSONArray("days")
        if (days != null && days.length() > 0 && (0 until days.length()).none { days.optInt(it) == RulesTime.isoDay(now) }) return null
        return t
    }

    /** The total's window [now] is in, with when it began (ms; one across midnight began the evening before), or null. */
    fun totalWindow(o: JSONObject, now: Long): Pair<JSONObject, Long>? {
        val list = totalToday(o, now)?.optJSONArray("windows") ?: return null
        return (0 until list.length()).mapNotNull { i ->
            val w = list.optJSONObject(i)?.takeIf { RulesTime.within(it.optString("from"), it.optString("to"), now) } ?: return@mapNotNull null
            val (h, m) = w.optString("from").split(":").map { it.toInt() }
            w to Calendar.getInstance().apply { timeInMillis = now; set(Calendar.HOUR_OF_DAY, h); set(Calendar.MINUTE, m); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
                if (timeInMillis > now) add(Calendar.DAY_OF_YEAR, -1) }.timeInMillis
        }.minByOrNull { (w, start) -> w.optInt("max") * 60_000L + start }  // two that overlap: the one that ends the watching first
    }

    /** The total counts at [now]: a day's minutes, or a window it is in. */
    fun totalOn(o: JSONObject, now: Long): Boolean = totalMin(o, now) != null || totalWindow(o, now) != null

    /** Minutes granted today on top of the total. */
    fun totalExtra(o: JSONObject, now: Long): Int = o.optJSONObject("total_extra")?.optInt(RulesTime.day(now)) ?: 0

    /** Seconds on the TV today: every app's but the [skip]ped ones (the home screen, TV Setup, the keyboard: passing through is not watching). */
    fun totalUsedSec(used: JSONObject, skip: Set<String>): Long = used.keys().asSequence().filter { it !in skip }.sumOf { used.optLong(it) }

    /** Seconds left of today's total with its extra; null when there is none. Zero or less: used up. */
    fun totalLeftSec(o: JSONObject, used: JSONObject, skip: Set<String>, now: Long, since: (Long) -> JSONObject): Long? =
        totalLeft(o, used, skip, now, since).let { (day, win) -> listOfNotNull(day, win?.second).minOrNull() }

    /**
     * Seconds left of the day's total and of the window [now] is in (that window with them), each null when it does not apply; today's
     * extra adds to both. [since] gives the usage from a time on (the window's start), asked only inside a window.
     */
    fun totalLeft(o: JSONObject, used: JSONObject, skip: Set<String>, now: Long, since: (Long) -> JSONObject): Pair<Long?, Pair<JSONObject, Long>?> {
        val extra = totalExtra(o, now) * 60L
        val day = totalMin(o, now)?.let { it * 60L + extra - totalUsedSec(used, skip) }
        val win = totalWindow(o, now)?.let { (w, start) -> w to w.optInt("max") * 60L + extra - totalUsedSec(since(start), skip) }
        return day to win
    }
}
