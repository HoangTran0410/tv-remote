package dev.tvremote.setup.rules

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import org.json.JSONArray
import org.json.JSONObject

/** Times of day and the rules that follow them: schedules and their windows, bedtime, the volume cap, an app's minutes left. */
internal object RulesTime {
    private val HHMM get() = RulesInput.HHMM

    fun day(t: Long): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(t))

    /** The first moment of tomorrow, local time: "until tomorrow". */
    fun endOfDay(now: Long): Long = Calendar.getInstance().apply { timeInMillis = now; add(Calendar.DAY_OF_YEAR, 1); set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0) }.timeInMillis

    /** Monday = 1 … Sunday = 7 at [now] (Calendar counts from Sunday). */
    fun isoDay(now: Long): Int = (Calendar.getInstance().apply { timeInMillis = now }.get(Calendar.DAY_OF_WEEK) + 5) % 7 + 1

    /** Whether [now] is between two times of day, a window that may run past midnight; the same from and to is never. */
    fun within(fromHm: String, toHm: String, now: Long): Boolean {
        if (!HHMM.matches(fromHm) || !HHMM.matches(toHm)) return false
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val m = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val mins = { s: String -> s.split(":").let { it[0].toInt() * 60 + it[1].toInt() } }
        val from = mins(fromHm)
        val to = mins(toHm)
        return if (from == to) false else if (from < to) m in from until to else m >= from || m < to
    }

    /** "Mon – Fri", "Mon, Wed, Sun", "Every day": the days of a schedule in a sentence (the page's dayText does the same). */
    fun dayText(days: JSONArray?): String {
        val list = (0 until (days?.length() ?: 0)).map { days!!.optInt(it) }
        if (list.size == 7) return dev.tvremote.core.T("auto.every_day")
        val runs = ArrayList<IntArray>()
        for (d in list) { val last = runs.lastOrNull(); if (last != null && last[1] == d - 1) last[1] = d else runs.add(intArrayOf(d, d)) }
        fun n(d: Int) = dev.tvremote.core.T("auto.day_$d")
        return runs.joinToString(", ") { (a, b) -> if (a == b) n(a) else n(a) + (if (b == a + 1) ", " else " – ") + n(b) }
    }

    /** "Mon – Fri 16:00–18:00 · Sat, Sun 08:00–22:00": a schedule's windows in a sentence (the page's schedText does the same). */
    fun windowsText(s: JSONObject): String {
        val list = RulesInput.windows(s)
        return (0 until list.length()).joinToString(" · ") { val w = list.getJSONObject(it); dayText(w.optJSONArray("days")) + " " + w.optString("from") + "–" + w.optString("to") }
    }

    /** The packages with a schedule. */
    fun schedApps(o: JSONObject): List<String> = o.optJSONObject("sched")?.keys()?.asSequence()?.toList() ?: emptyList()

    /**
     * Whether [pkg] may be on screen at [now]: true with no schedule. A window that runs past midnight (22:00–02:00) belongs to the day
     * it begins on, so Friday's still runs at 01:00 on Saturday.
     */
    fun allowedNow(o: JSONObject, pkg: String, now: Long): Boolean {
        val s = o.optJSONObject("sched")?.optJSONObject(pkg) ?: return true
        if (s.optBoolean("block")) return false
        val list = RulesInput.windows(s)
        return (0 until list.length()).any { inWindow(list.optJSONObject(it) ?: return@any false, now) }   // any one window is enough
    }

    /** [now] inside one window {days, from, to}: the time by [within] (midnight crossing as bedtime's ranges), the day it began on. */
    private fun inWindow(w: JSONObject, now: Long): Boolean {
        val days = w.optJSONArray("days") ?: return false
        val from = w.optString("from"); val to = w.optString("to")
        if (!within(from, to, now)) return false
        val today = isoDay(now)
        val has = { day: Int -> (0 until days.length()).any { days.optInt(it) == day } }
        val past = Calendar.getInstance().apply { timeInMillis = now }.let { it.get(Calendar.HOUR_OF_DAY) * 60 + it.get(Calendar.MINUTE) } < from.split(":")[0].toInt() * 60 + from.split(":")[1].toInt()
        return has(if (past) (today + 5) % 7 + 1 else today)       // before "from" inside a window = the night of the day before
    }

    /**
     * When the window [pkg] is in at [now] began (the earliest of two that overlap), null outside them all, with no schedule or a block.
     * A window across midnight began the evening before: its minutes are counted from then, not from midnight.
     */
    fun windowStart(o: JSONObject, pkg: String, now: Long): Long? {
        val s = o.optJSONObject("sched")?.optJSONObject(pkg)?.takeIf { !it.optBoolean("block") } ?: return null
        val list = RulesInput.windows(s)
        return (0 until list.length()).mapNotNull { i ->
            val w = list.optJSONObject(i)?.takeIf { inWindow(it, now) } ?: return@mapNotNull null
            val (h, m) = w.optString("from").split(":").map { it.toInt() }
            Calendar.getInstance().apply { timeInMillis = now; set(Calendar.HOUR_OF_DAY, h); set(Calendar.MINUTE, m); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
                if (timeInMillis > now) add(Calendar.DAY_OF_YEAR, -1) }.timeInMillis
        }.minOrNull()
    }

    /** Minutes of today granted on top of [pkg]'s limit. */
    fun extra(o: JSONObject, pkg: String, now: Long): Int = o.optJSONObject("extra")?.optJSONObject(day(now))?.optInt(pkg) ?: 0

    /**
     * Seconds [pkg] has left before it is closed, today's extra counted; null with neither a daily limit nor a cap in its window. The
     * lower of the two: the limit against [usedToday] (seconds since midnight), the schedule's cap against [usedSince] the window began
     * ([windowStart]), so a window from 22:00 to 02:00 is not granted its minutes again at midnight.
     */
    fun leftSec(o: JSONObject, pkg: String, now: Long, usedToday: Long, usedSince: (Long) -> Long): Long? {
        if (pkg == RulesInput.SELF) return null                       // one kept from before the setter refused it: never closes TV Setup
        val extra = extra(o, pkg, now) * 60L
        val limit = o.optJSONObject("limits")?.optInt(pkg)?.takeIf { it > 0 }?.let { it * 60L + extra - usedToday }
        val max = o.optJSONObject("sched")?.optJSONObject(pkg)?.optInt("max") ?: 0
        val cap = if (max > 0) windowStart(o, pkg, now)?.let { max * 60L + extra - usedSince(it) } else null
        return listOfNotNull(limit, cap).minOrNull()
    }

    /** Bedtime paused until then (0 when not). Never further than a day ahead: one set while the clock ran a year ahead is spent. */
    fun snoozeUntil(o: JSONObject, now: Long): Long = RulesLock.grantEnd(o.optLong("snooze_until"), now)

    /** {on, ranges, from, to}: from and to are the first range, what remotes older than several ranges read. */
    fun bedtime(on: Boolean, ranges: JSONArray): JSONObject {
        val first = ranges.optJSONObject(0)
        return JSONObject().put("on", on).put("ranges", ranges).put("from", first?.optString("from") ?: "22:00").put("to", first?.optString("to") ?: "06:30")
    }

    /** The bedtime as stored, a TV Setup older than several ranges having kept only from and to. */
    fun bedtime(o: JSONObject): JSONObject {
        val b = o.optJSONObject("bedtime") ?: return bedtime(false, JSONArray().put(JSONObject().put("from", "22:00").put("to", "06:30")))
        return bedtime(b.optBoolean("on"), b.optJSONArray("ranges")
            ?: JSONArray().put(JSONObject().put("from", b.optString("from", "22:00")).put("to", b.optString("to", "06:30"))))
    }

    /** The bedtime range [now] falls in ({from, to}, which may run past midnight), null outside them or with bedtime off. */
    fun bedNow(o: JSONObject, now: Long): JSONObject? {
        val b = bedtime(o)
        if (!b.optBoolean("on")) return null
        val list = b.getJSONArray("ranges")
        return (0 until list.length()).map { list.getJSONObject(it) }.firstOrNull { within(it.optString("from"), it.optString("to"), now) }
    }

    fun inBedtime(o: JSONObject, now: Long): Boolean = bedNow(o, now) != null

    /** Minutes from [now] to the end of the bedtime range it is in (1 when the range is unreadable, so a grant is never zero). */
    fun bedLeftMin(o: JSONObject, now: Long): Int {
        val to = bedNow(o, now)?.optString("to") ?: return 1
        if (!HHMM.matches(to)) return 1
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val m = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val end = to.split(":").let { it[0].toInt() * 60 + it[1].toInt() }
        return maxOf(1, (end - m + 1440) % 1440)
    }

    /** The volume range [now] is in ({from, to, max}), the lowest when two overlap; null outside them all. */
    fun volumeCap(o: JSONObject, now: Long): JSONObject? {
        val list = o.optJSONArray("volume") ?: return null
        var cap: JSONObject? = null
        for (i in 0 until list.length()) {
            val r = list.optJSONObject(i) ?: continue
            if (within(r.optString("from"), r.optString("to"), now) && (cap == null || r.optInt("max") < cap.optInt("max"))) cap = r
        }
        return cap
    }
}
