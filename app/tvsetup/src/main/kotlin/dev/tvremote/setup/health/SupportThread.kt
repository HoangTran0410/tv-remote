package dev.tvremote.setup.health

import android.content.Context
import android.os.Handler
import android.os.Looper
import dev.tvremote.core.T
import dev.tvremote.core.SupportAndroid
import dev.tvremote.core.SupportInbox
import dev.tvremote.core.ontv.Notify
import dev.tvremote.setup.NotifyLayer
import org.json.JSONObject

/**
 * Support's replies to a "Send to support" (the census worker's thread, `SupportRelay.thread`). Runs only while a code is stored:
 * no code, no timer. What is kept and which reply is new: [SupportInbox], shared with the Phone and Computer apps. Asks 2 minutes
 * after start and then every 6 hours, by the looper's own clock (a TV's wall clock jumps). The worker's 403 (the code is gone, 14
 * days after the last word) ends it for good. A new reply shows a card ([NotifyLayer]) once and stays unread for the support screen
 * (Connection → Support replies) until it is opened. The thread is kept in the `support` prefs, so a restart neither forgets it nor
 * shows a card again.
 */
object SupportThread {
    private const val FIRST = 2 * 60_000L
    private const val EVERY = 6 * 3600_000L
    private val ui by lazy { Handler(Looper.getMainLooper()) }       // lazy: the pure parts run in unit tests
    @Volatile private var app: Context? = null
    @Volatile private var scheduled = false

    private val tick = Runnable { go() }

    private fun inbox(c: Context) = SupportInbox(Support.relay(c), SupportAndroid.store(c))

    /** The code stored: asking is on. */
    fun on(c: Context) = !SupportAndroid.store(c).get("code").isNullOrEmpty()

    /** At start and after a send: schedules the first ask when there is a code, else nothing runs. */
    fun start(c: Context) {
        app = c.applicationContext
        if (!on(c) || scheduled) return
        scheduled = true
        ui.postDelayed(tick, FIRST)
    }

    fun stop() { scheduled = false; ui.removeCallbacks(tick) }

    private fun go() {
        val c = app ?: return
        Thread({
            val again = try { once(c) } catch (e: Exception) { true }
            ui.post { if (again && scheduled) ui.postDelayed(tick, EVERY) else scheduled = false }
        }, "support-thread").apply { isDaemon = true }.start()
    }

    /** One ask; false when asking is over (no code, or the worker forgot it). Offline: true, the next tick tries again. */
    internal fun once(c: Context): Boolean {
        val box = inbox(c)
        if (!box.check()) return false
        val fresh = box.news()
        if (fresh != null) {
            NotifyLayer.show(c, Notify.clean(JSONObject().put("title", T("support.replied")).put("seconds", 25)
                .put("text", cut(fresh.optString("text").replace(Regex("\\s+"), " ")) + "\n" + T("support.replied_where"))))
        }
        return true
    }

    fun msgs(c: Context) = inbox(c).msgs()

    /** A reply the support screen has not shown yet. */
    fun unread(c: Context): Boolean = inbox(c).unread() != null

    /** The support screen was opened: everything shown is read. */
    fun markRead(c: Context) = inbox(c).markRead()

    fun pageUrl(c: Context): String? = Support.relay(c).pageUrl()

    /** About 110 characters of a reply for the card (NotifyLayer shows 6 lines: the words after it say where to read the rest), cut at a space where there is one. */
    internal fun cut(s: String): String {
        val t = s.trim()
        if (t.length <= 110) return t
        val at = t.lastIndexOf(' ', 110).takeIf { it > 70 } ?: 110
        return t.take(at).trimEnd() + "…"
    }
}
