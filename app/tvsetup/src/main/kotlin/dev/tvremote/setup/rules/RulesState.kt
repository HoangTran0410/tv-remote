package dev.tvremote.setup.rules

import android.content.Context
import android.content.pm.PackageManager
import dev.tvremote.setup.KeysBridge
import dev.tvremote.setup.MicVoice
import dev.tvremote.setup.RemoteService
import dev.tvremote.setup.health.Stats
import org.json.JSONArray
import org.json.JSONObject

/** What the pages show. */
internal object RulesState {
    /** `now` is the TV's clock, so a remote with a wrong clock still counts down right. */
    fun state(c: Context, profile: String? = null): JSONObject {
        val raw = RulesStore.load(c)
        val pid = RulesProfile.resolve(c, profile)   // the profile asked for; none (an old client) = main
        val o = RulesProfile.effective(raw, pid)
        val now = System.currentTimeMillis()
        val used = try { Stats(c).today(now, true).first } catch (e: Exception) { JSONObject() }
        val winUsed = { start: Long -> try { Kids.usedToday(c, Stats(c).since(start, now, true).first) } catch (e: Exception) { 0L } }
        val limits = JSONArray()
        o.optJSONObject("limits")?.let { l ->
            for (pkg in l.keys()) limits.put(JSONObject().put("pkg", pkg).put("label", label(c, pkg)).put("minutes", l.optInt(pkg))
                .put("extra", RulesTime.extra(o, pkg, now)).put("used", used.optLong(pkg) / 60).put("open_until", RulesLock.appGrant(o, pkg, now)))
        }
        val sched = JSONArray()
        o.optJSONObject("sched")?.let { l ->
            for (pkg in l.keys()) {
                val capped = l.optJSONObject(pkg)?.optInt("max") ?: 0 > 0
                val inWin = if (capped) RulesTime.windowStart(o, pkg, now)?.let { from -> try { Stats(c).since(from, now, true).first.optLong(pkg) } catch (e: Exception) { null } } else null   // the cap counts from the window's start
                sched.put(JSONObject(l.getJSONObject(pkg).toString()).also { if (!it.optBoolean("block")) it.put("windows", RulesInput.windows(it)) }   // data saved before windows reads as one
                    .put("pkg", pkg).put("label", label(c, pkg))
                    .put("now", RulesTime.allowedNow(o, pkg, now)).put("used", (inWin ?: used.optLong(pkg)) / 60).put("extra", RulesTime.extra(o, pkg, now)).put("open_until", RulesLock.appGrant(o, pkg, now)))
            }
        }
        val sleepAt = o.optLong("sleep_at").let { if (it > now) it else 0L }
        return JSONObject().put("ok", true).put("now", now).put("sleep_at", sleepAt)
            .put("bedtime", RulesTime.bedtime(o))
            .put("in_bedtime", RulesTime.inBedtime(o, now)).put("snooze_until", RulesTime.snoozeUntil(o, now))
            .put("homes", JSONArray(Kids.homes(c).sorted()))           // the page leaves them out of its app pickers ([Rules.apply] refuses them)
            .put("limits", limits).put("volume", o.optJSONArray("volume") ?: JSONArray()).put("volume_now", RulesTime.volumeCap(o, now) ?: JSONObject.NULL)
            .put("idle_h", IdleOff.hours(o)).put("ram", RulesStore.ram(o)).put("volume_fixed", Guard.volumeFixed(c)).put("running", RemoteService.isRunning()).put("wanted", Rules.active(c))
            .put("adb", RemoteService.adbState()).put("awake", o.optBoolean("awake")).put("holdkeys", o.optBoolean("holdkeys")).put("mic", o.optBoolean("mic")).put("mic_offline", o.optBoolean("mic_offline")).put("mic_secure", dev.tvremote.setup.keys.KeyFix.can(c)).put("mic_engine", o.optString("mic_engine").ifEmpty { "auto" }).put("mic_freespeech", o.optBoolean("mic_freespeech")).put("voice", MicVoice.offlineState(c)).put("mic_lang", MicVoice.lang(c)).put("mic_tv_lang", o.optString("mic_tv_lang")).put("mic_active", MicVoice.active(c) ?: "").put("mic_langs", JSONArray(MicVoice.installed(c))).put("voice_search", o.optString("voice_search")).put("voice_youtube", o.optString("voice_youtube")).put("voice_tubes", MicVoice.tubes(c)).put("homekey", o.optString("homekey"))
            .put("family", o.optJSONObject("family") ?: JSONObject.NULL)
            .put("keys", KeysBridge.bound())                           // the key filter is up: LauncherSwap.byKey keeps Home only then (issue #9)
            .put("sched", sched)
            .put("lock", JSONObject().put("pin", o.optJSONObject("lock")?.has("hash") == true)
                .put("apps", JSONArray(RulesLock.locked(o).map { JSONObject().put("pkg", it).put("label", label(c, it)) }))
                .put("mode", if (RulesLock.kidsMode(o)) "kids" else "list").put("allow", JSONArray(RulesLock.allow(o))).put("methods", RulesLock.methods(o))
                .put("wait_until", Lockout.until(c, now)).put("recovery_left", RulesLock.recoveryLeft(o)))
            .put("unlock_until", RulesLock.unlockUntil(o, now))
            .put("total", JSONObject().put("min", o.optJSONObject("total")?.optInt("min") ?: 0).put("used", Kids.usedToday(c, used) / 60).put("extra", RulesTotal.totalExtra(o, now))
                .put("warn", o.optJSONObject("total")?.optInt("warn", 5) ?: 5).put("days", o.optJSONObject("total")?.optJSONArray("days") ?: JSONArray())
                .put("windows", o.optJSONObject("total")?.optJSONArray("windows") ?: JSONArray())       // its presence tells clients this TV Setup knows windows
                .also { t -> RulesTotal.totalWindow(o, now)?.let { (w, start) -> t.put("window", JSONObject(w.toString()).put("used", winUsed(start) / 60)) } })
            .put("profiles", RulesProfile.list(c, raw)).put("profile", pid).put("active", RulesProfile.active(c))   // [] without TV Home: the page shows no chips
            .put("clock", Clock.info(c))
            .also { st -> if (o.optBoolean("mic")) MicVoice.block(c).let { b -> st.put("mic_block", b.reason).put("mic_block_app", b.label) } }   // why the mic key cannot reach us; nothing is read while the rule is off
    }

    private fun label(c: Context, pkg: String): String = try {
        c.packageManager.getApplicationLabel(c.packageManager.getApplicationInfo(pkg, 0)).toString()
    } catch (e: PackageManager.NameNotFoundException) { pkg.substringAfterLast('.') }
}
