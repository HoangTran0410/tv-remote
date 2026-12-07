package dev.tvremote.setup.rules

import android.content.Context
import dev.tvremote.setup.KeysBridge
import dev.tvremote.setup.MicVoice
import dev.tvremote.setup.RemoteService
import dev.tvremote.setup.keys.KeyFix
import dev.tvremote.setup.link.KeepAwake
import org.json.JSONObject

/** One action from a remote, as [apply] reads it: the rules [o] to change, the request [d], and what the groups share. */
internal class RuleAction(val o: JSONObject, val d: JSONObject, val now: Long, val driftMs: Long, val homes: Set<String>) {
    val act: String = d.optString("do")
    val minutes: Int = d.optInt("minutes").coerceIn(0, 24 * 60)
    fun ruled(pkg: String) = RulesInput.ruled(pkg, homes)
}

/**
 * [Rules.change]: load, apply one action, save, then what the action starts. The actions are in groups, one file each:
 * [RulesChangeTime] (sleep, bedtime, volume, memory), [RulesChangeLimits] (app limits, schedules, the total), [RulesChangeLock]
 * (PIN, Authenticator, recovery, kids mode, unlock) and [RulesChangeSettings] (keys, voice, the rest). The one load and one save are [RulesStore]'s.
 *
 * Actions ("do"): sleep {minutes} (0 cancels), sleep_add {minutes},
 * bedtime {on, ranges: [{from, to}] ("22:00"), or from, to for one}, snooze {minutes} (bedtime paused, 0 resumes), limit {pkg, minutes} (0 removes),
 * extra {pkg, minutes} (more for today only), volume {ranges: [{from, to, max}]} (the whole list),
 * sched {pkg, windows: [{days: [1..7], from, to}] (or the older days, from, to for one), max, or block: true; on: false removes} (an app opened only on those days inside the window, at most max minutes in it),
 * ram {on, pct, auto} (the memory notice, and closing background apps by itself, at pct% used), pin {pin} (4 to 8 digits), lock {pkg, on} (a PIN must be set first).
 * Kids mode: kids {mode: "list"|"kids", allow: [pkg], methods: {pin, totp (false only: it is turned on by totp), ask}} (each part optional; kids needs a PIN or a code set),
 * unlock {minutes, pkg?, today?} (everything, or one app, open for that long; today: until midnight; minutes 0 locks again, every app's unlock too),
 * total {min, days: [1..7], warn} (minutes a day on the TV; min 0 removes), total_extra {minutes, set?} (more for today only),
 * totp {secret (base32), code, client_now (ms)} (turns the Authenticator on once the code is right; throws [CodeWrong] with the clock's facts) or {off: true}.
 * Any request may carry "profile": pid (TV Home's profile, [RulesProfile]); the action then changes that profile's own rules, shared ones stay top level.
 * An empty "do" only reads.
 */
internal object RulesChange {
    fun run(c: Context, d: JSONObject): JSONObject {
        val pid = RulesProfile.resolve(c, d.optString("profile"))   // none / unknown: the main profile, as every old client edits
        val raw = RulesStore.load(c)
        val o = RulesProfile.effective(raw, pid)
        val now = System.currentTimeMillis()
        try {
            if (!apply(o, d, now, Clock.driftMs(c), Kids.homes(c))) return RulesState.state(c, pid)
        } catch (e: CodeWrong) {
            e.clock = Clock.info(c).also { i -> e.clientDriftS?.let { i.put("client_drift_s", it) } }   // the page tells which clock is out
            throw e
        }
        RulesStore.save(c, RulesProfile.merge(raw, pid, o))
        afterChange(c, d)
        return RulesState.state(c, pid).also { st -> d.optJSONArray("recovery_out")?.let { st.put("recovery", it) } }   // the codes: this once
    }

    /**
     * [run] without the phone's storage: [o] becomes the new rules. False for a read ("" / "get"), which changes nothing. [homes]:
     * the TV's home screens ([Kids.homes]), never limited, scheduled or locked: closing one pressed Home, which opened it again, every 15 s.
     */
    fun apply(o: JSONObject, d: JSONObject, now: Long, driftMs: Long = 0L, homes: Set<String> = emptySet()): Boolean {
        val a = RuleAction(o, d, now, driftMs, homes)
        if (a.act == "" || a.act == "get") return false
        if (!(RulesChangeTime.apply(a) || RulesChangeLimits.apply(a) || RulesChangeLock.apply(a) || RulesChangeSettings.apply(a)))
            throw IllegalArgumentException("unknown action")
        return true
    }

    /** What an action starts once it is saved: the Guard, the clock check, the voice and key filter work. */
    private fun afterChange(c: Context, d: JSONObject) {
        val act = d.optString("do")
        if (act == "totp" && !d.optBoolean("off")) {
            if (d.optLong("client_now") > 0) Clock.note(c, d.optLong("client_now"), Clock.CLIENT, force = true)   // the phone is the Authenticator: its time is the one the codes follow
            Thread({ Clock.check(c) }, "clock-check").apply { isDaemon = true }.start()                          // then the network's, which is the real one
        }
        Guard.poke()
        KeepAwake.live?.check()
        if (act == "mic_offline" || act == "mic_lang") MicVoice.syncOffline(c)   // TV Setup Voice put on the TV or taken off, in the background
        if (act == "mic_lang_remove") MicVoice.removeLang(c, d.optString("lang"))   // one language off the TV, the others stay
        if (act == "mic" && d.optBoolean("on")) MicVoice.forgetKey(c)   // "seen" counts from the moment the rule goes on
        if (act == "mic_free") Thread({ MicVoice.free(c, RemoteService.adb()) }, "mic-free").apply { isDaemon = true }.start()   // the Google app off (ADB) or its settings page
        if (act in setOf("holdkeys", "mic", "homekey")) Thread({
            if (act == "mic" && d.optBoolean("on")) RemoteService.adb()?.let { MicVoice.grant(c, it) }   // the microphone, allowed through ADB
            if (act == "mic") MicVoice.takeAssist(c)                      // the mic button reaches us through the assistant (Google TV)
            if (act == "mic" && d.optBoolean("on")) MicVoice.apps(c)      // the app names kept on disk now, not on the first press
            KeyFix.sync(c); KeysBridge.poke()
        }, "holdkeys").apply { isDaemon = true }.start()   // the key filter on or off
    }
}
