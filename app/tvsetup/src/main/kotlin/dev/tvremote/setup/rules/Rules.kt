package dev.tvremote.setup.rules

import android.content.Context
import dev.tvremote.setup.WelcomeState
import dev.tvremote.setup.home.HomeKeys
import org.json.JSONArray
import org.json.JSONObject

/**
 * The timers and limits the remotes set, kept and enforced here on the TV (see [Guard]), so nothing else has to stay on:
 *
 *   sleep timer   the TV goes to standby at a set time (a minute's warning on screen, with "+15 min")
 *   bedtime       in any of a few times of day (22:00–06:30, 13:00–14:00) the TV goes to standby a minute after it is turned on
 *   app limits    minutes per day for an app; when they are used up the app is closed (more can be granted for today)
 *   volume        times of day with a highest volume each (22:00–06:00 at most 30%): louder is turned down, with a word on screen
 *   memory        a notice over whatever is on when the TV's memory stays fuller than a set share, to free it or not
 *   app locks     a PIN asked over an app before it can be used, again each time another app was opened ([PinActivity])
 *   schedules     an app that may be opened only in some windows (days + hours: Mon–Fri 16:00–18:00, Sat 08:00–22:00; max 8), with optional minutes inside it; or never
 *   kids mode     the lock turned round: EVERY app asks for the PIN (or an Authenticator code, or a parent over Telegram) except the ones allowed and the
 *                 always-free ones ([Kids.free]: the home screen, the keyboard, TV Setup...); a total of minutes a day on the TV, apps and all
 *
 * Stored as one JSON object: { sleep_at, idle_h (0-4 hours without a key before standby, [IdleOff]), bedtime: {on, ranges: [{from, to}], from, to (the first range, for
 * remotes older than ranges)}, snooze_until, limits: {pkg: minutes}, extra: {day: {pkg: minutes}},
 * volume: [{from, to, max (percent)}], ram: {on, pct (used, percent), auto (close background apps itself, at most once per 10 min)}, lock: {apps: [pkg], salt, hash (of the PIN), len (its digits)},
 * sched: {pkg: {days: [1..7, Monday = 1], from, to, max (minutes inside the window, 0 = no cap), block (never: days and window ignored)}},
 * lock also: mode ("list" | "kids"), allow: [pkg], methods: {pin, ask}, totp (the Authenticator secret, base32: never in the state), and
 * unlock_until (ms: everything open until then), unlock_apps: {pkg: ms}, total: {min, days, warn, windows: [{from, to, max (minutes inside it)}]}, total_extra: {day: minutes} }.
 * The total's windows cap the TV inside some hours only (06:00–12:00 at most 60 min); outside every window only the day's min counts, if any.
 * The remotes reach it through [RulesReceiver] (phone, computer: over ADB) or RemoteService (the TV's own page).
 *
 * This object is the one door the rest of TV Setup calls; the work is in its modules, one file each: [RulesStore] (the one load and
 * save, [RulesStore.view]), [RulesInput] (what a remote may send), [RulesChange] (+ its groups: Time, Limits, Lock, Settings),
 * [RulesLock], [RulesTime], [RulesTotal] and [RulesState] (what the pages show).
 */
internal object Rules {
    const val SCHED_MAX = RulesInput.SCHED_MAX
    const val ALLOW_MAX = RulesInput.ALLOW_MAX
    const val FAMILY_MAX = RulesInput.FAMILY_MAX
    const val WINDOWS_MAX = RulesInput.WINDOWS_MAX
    const val RAM_MIN = RulesInput.RAM_MIN
    const val RAM_MAX = RulesInput.RAM_MAX
    const val RECOVERY_N = RulesLock.RECOVERY_N
    const val MAX_GRANT_MS = RulesLock.MAX_GRANT_MS

    // ---- storage and changes (the synchronized ones share this object's monitor with RulesStore)
    /** The rules in force now: the active profile's ([RulesProfile.effective]); a copy. Shared keys are the same for every profile. */
    fun load(c: Context): JSONObject = RulesProfile.effective(RulesStore.load(c), RulesProfile.active(c))
    fun view(c: Context): JSONObject = RulesStore.view(c)
    @Synchronized fun change(c: Context, d: JSONObject): JSONObject = RulesChange.run(c, d)
    internal fun apply(o: JSONObject, d: JSONObject, now: Long, driftMs: Long = 0L, homes: Set<String> = emptySet()): Boolean = RulesChange.apply(o, d, now, driftMs, homes)
    fun state(c: Context, profile: String? = null): JSONObject = RulesState.state(c, profile)

    /** [change] for the profile in front: TV-side screens (PIN, notices, TV Home's app menu) act for whoever is watching. */
    fun changeActive(c: Context, d: JSONObject): JSONObject = change(c, d.put("profile", RulesProfile.active(c)))

    /** The sleep timer has gone off (unless it was set again meanwhile). */
    @Synchronized
    fun clearSleep(c: Context, at: Long) {
        val o = RulesStore.load(c)
        if (o.optLong("sleep_at") == at) RulesStore.save(c, o.put("sleep_at", 0L))
    }

    @Synchronized fun useRecovery(c: Context, code: String): Boolean = RulesLock.useRecovery(c, code)

    // ---- what is enforced
    /**
     * The app on screen must be watched a few times a second ([Guard]'s lock thread): a locked app, kids mode, a schedule, or a
     * code set (TV Setup's own rule screens then ask it, [Guard.RULE_SCREENS]).
     */
    fun watchesApps(o: JSONObject): Boolean = locked(o).isNotEmpty() || kidsMode(o) || schedApps(o).isNotEmpty() || hasCode(o)

    /** [guarded]'s part kept in the rules themselves. */
    internal fun enforces(o: JSONObject): Boolean =
        o.optLong("sleep_at") > 0 || bedtime(o).optBoolean("on") || IdleOff.hours(o) > 0 || (o.optJSONObject("limits")?.length() ?: 0) > 0
            || (o.optJSONArray("volume")?.length() ?: 0) > 0 || ram(o).let { it.optBoolean("on") || it.optBoolean("auto") }
            || watchesApps(o) || (o.optJSONObject("total")?.optInt("min") ?: 0) > 0 || (o.optJSONObject("total")?.optJSONArray("windows")?.length() ?: 0) > 0

    /**
     * Something [Guard] enforces is set: with none it does not look at all (no check, no lock thread, no volume receiver). Every kind
     * Guard acts on counts, whatever the day: a schedule, a PIN alone, a total on a day outside its days (TV Setup 0.54 left those out,
     * so after a reboot with the web remote off nothing started the service: no schedule held, the rule screens asked no PIN).
     */
    fun guarded(c: Context, o: JSONObject): Boolean = enforces(o)
            || NotifyLater.any(c)                                     // a message to show later (Guard's check shows it)
            || SceneTimer.any(c)                                       // a scene that starts at a time (Guard's check starts it)

    /** Something here needs the TV Setup service to keep running, even with the web remote off. */
    fun active(c: Context): Boolean {
        val o = view(c)
        return guarded(c, o)
            || o.optBoolean("awake")                                  // KeepAwake lives in the service
            || o.optBoolean("mic")                                     // MicVoice: the key filter stays on for the remote's mic button
            || o.optBoolean("holdkeys")                                // HoldKeys: KeyFixWatch keeps the key filter on
            || o.optString("homekey").isNotEmpty()                     // HomeKey: the filter sends Home to the launcher chosen
            || WelcomeState.active(c)                                  // so does hearing the TV turned on (WelcomeWatch)
            || HomeKeys.active(c)                                      // and TV Home's keys / app on power-on (KeyFixWatch, AutoOpenWatch)
    }

    // ---- input
    fun tvLang(s: String): String = RulesInput.tvLang(s)
    internal fun clean(d: JSONObject): JSONObject = RulesInput.clean(d)
    fun windows(s: JSONObject): JSONArray = RulesInput.windows(s)
    fun ram(o: JSONObject): JSONObject = RulesStore.ram(o)

    // ---- lock
    fun locked(o: JSONObject): List<String> = RulesLock.locked(o)
    fun pinOk(o: JSONObject, pin: String): Boolean = RulesLock.pinOk(o, pin)
    fun totpOn(o: JSONObject): Boolean = RulesLock.totpOn(o)
    fun totpOk(o: JSONObject, code: String, now: Long, driftMs: Long): Boolean = RulesLock.totpOk(o, code, now, driftMs)
    fun methods(o: JSONObject): JSONObject = RulesLock.methods(o)
    fun hasCode(o: JSONObject): Boolean = RulesLock.hasCode(o)
    fun hasLock(o: JSONObject): Boolean = RulesLock.hasLock(o)
    fun kidsMode(o: JSONObject): Boolean = RulesLock.kidsMode(o)
    fun allow(o: JSONObject): List<String> = RulesLock.allow(o)
    fun unlockUntil(o: JSONObject, now: Long): Long = RulesLock.unlockUntil(o, now)
    fun appGrant(o: JSONObject, pkg: String, now: Long): Long = RulesLock.appGrant(o, pkg, now)
    fun appOpen(o: JSONObject, pkg: String, now: Long): Boolean = RulesLock.appOpen(o, pkg, now)
    internal fun grantEnd(until: Long, now: Long): Long = RulesLock.grantEnd(until, now)
    fun needsPin(o: JSONObject, pkg: String, now: Long, free: Set<String>): Boolean = RulesLock.needsPin(o, pkg, now, free)
    internal fun newRecovery(lock: JSONObject, random: java.util.Random = java.security.SecureRandom()): JSONArray = RulesLock.newRecovery(lock, random)
    fun recoveryLeft(o: JSONObject): Int = RulesLock.recoveryLeft(o)
    internal fun spendRecovery(o: JSONObject, code: String): Boolean = RulesLock.spendRecovery(o, code)

    // ---- times
    fun day(t: Long): String = RulesTime.day(t)
    fun endOfDay(now: Long): Long = RulesTime.endOfDay(now)
    fun dayText(days: JSONArray?): String = RulesTime.dayText(days)
    fun windowsText(s: JSONObject): String = RulesTime.windowsText(s)
    fun schedApps(o: JSONObject): List<String> = RulesTime.schedApps(o)
    fun allowedNow(o: JSONObject, pkg: String, now: Long): Boolean = RulesTime.allowedNow(o, pkg, now)
    fun windowStart(o: JSONObject, pkg: String, now: Long): Long? = RulesTime.windowStart(o, pkg, now)
    fun leftSec(o: JSONObject, pkg: String, now: Long, usedToday: Long, usedSince: (Long) -> Long): Long? = RulesTime.leftSec(o, pkg, now, usedToday, usedSince)
    fun snoozeUntil(o: JSONObject, now: Long): Long = RulesTime.snoozeUntil(o, now)
    fun extra(o: JSONObject, pkg: String, now: Long): Int = RulesTime.extra(o, pkg, now)
    fun bedtime(o: JSONObject): JSONObject = RulesTime.bedtime(o)
    fun bedNow(o: JSONObject, now: Long): JSONObject? = RulesTime.bedNow(o, now)
    fun inBedtime(o: JSONObject, now: Long): Boolean = RulesTime.inBedtime(o, now)
    fun bedLeftMin(o: JSONObject, now: Long): Int = RulesTime.bedLeftMin(o, now)
    fun volumeCap(o: JSONObject, now: Long): JSONObject? = RulesTime.volumeCap(o, now)

    // ---- the total minutes a day on the TV
    fun totalMin(o: JSONObject, now: Long): Int? = RulesTotal.totalMin(o, now)
    fun totalWindow(o: JSONObject, now: Long): Pair<JSONObject, Long>? = RulesTotal.totalWindow(o, now)
    fun totalOn(o: JSONObject, now: Long): Boolean = RulesTotal.totalOn(o, now)
    fun totalExtra(o: JSONObject, now: Long): Int = RulesTotal.totalExtra(o, now)
    fun totalUsedSec(used: JSONObject, skip: Set<String>): Long = RulesTotal.totalUsedSec(used, skip)
    fun totalLeftSec(o: JSONObject, used: JSONObject, skip: Set<String>, now: Long, since: (Long) -> JSONObject): Long? = RulesTotal.totalLeftSec(o, used, skip, now, since)
    fun totalLeft(o: JSONObject, used: JSONObject, skip: Set<String>, now: Long, since: (Long) -> JSONObject): Pair<Long?, Pair<JSONObject, Long>?> = RulesTotal.totalLeft(o, used, skip, now, since)
}

/** A wrong Authenticator code while turning it on: [clientDriftS] is the TV's clock minus the sending client's, [clock] what [Clock.info] says (set by [Rules.change]). */
internal class CodeWrong(val clientDriftS: Long?) : IllegalArgumentException("code_wrong") {
    var clock: JSONObject = JSONObject()
}
