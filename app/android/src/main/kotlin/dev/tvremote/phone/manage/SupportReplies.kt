package dev.tvremote.phone.manage

import dev.tvremote.core.SupportAndroid
import dev.tvremote.core.SupportInbox
import dev.tvremote.core.SupportRelay
import dev.tvremote.core.T
import dev.tvremote.phone.MainActivity
import dev.tvremote.phone.R
import dev.tvremote.phone.ui.*

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.job.JobInfo
import android.app.job.JobParameters
import android.app.job.JobScheduler
import android.app.job.JobService
import android.content.ComponentName
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.Toast

/**
 * Support's replies on the phone (SupportInbox, as TV Setup's). The app open: a box with the talk and a line to write back, asked
 * for every 2 minutes. Closed: a job asks every hour and a reply is one notification, whose tap opens the app, which shows the
 * box; with notifications not allowed the box waits for the next opening. Only while a code is stored: no code, no job, no timer.
 */
internal object SupportReplies {
    private const val JOB = 31
    private const val NOTE = 31
    private const val EVERY = 3600_000L
    private const val OPEN_EVERY = 2 * 60_000L
    private val ui by lazy { Handler(Looper.getMainLooper()) }
    private var front: MainActivity? = null                           // the app's screen, while someone looks at it
    private var box: Popup? = null
    private var typed: () -> String = { "" }                          // what is in the open box, not sent yet
    private var tick: Runnable? = null

    const val ROW = "support-replies"

    /** About's row to read the talk again: only for who has one. */
    fun row(c: Context) = if (inbox(c).msgs().length() > 0) android.view.View.VISIBLE else android.view.View.GONE

    fun inbox(c: Context) = SupportInbox(PhoneSupport.relay(c), SupportAndroid.store(c))

    /** The job runs while there is a code, and only then. */
    fun watch(c: Context) {
        val jobs = c.getSystemService(Context.JOB_SCHEDULER_SERVICE) as? JobScheduler ?: return
        val waiting = jobs.allPendingJobs.any { it.id == JOB }
        try {
            if (!inbox(c).on()) { if (waiting) jobs.cancel(JOB) }
            else if (!waiting) jobs.schedule(JobInfo.Builder(JOB, ComponentName(c, SupportJob::class.java)).setPeriodic(EVERY).setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY).build())
        } catch (e: Exception) { }                                    // a ROM that refuses jobs: the next opening still shows the reply
    }

    /** The app came to the front: what waits is shown, and asked for while it stays there. */
    fun resume(a: MainActivity) {
        front = a
        again(a, 1500)                                                // the remote draws first
    }

    fun pause() { front = null; tick?.let { ui.removeCallbacks(it) }; tick = null }

    private fun again(a: MainActivity, wait: Long) {
        tick?.let { ui.removeCallbacks(it) }; tick = null
        if (front !== a || !inbox(a).on()) return
        tick = Runnable {
            Thread({
                val on = inbox(a).check()
                ui.post { if (front === a) { val shown = show(a); if (on) again(a, if (shown) OPEN_EVERY else 5000) else watch(a) } }
            }, "support-replies").apply { isDaemon = true }.start()
        }.also { ui.postDelayed(it, wait) }
    }

    /** A code was just made: asked for from now on. */
    fun started(a: MainActivity) { watch(a); ui.post { again(a, OPEN_EVERY) } }

    /** The box, when a reply was not read; false while another dialog is in front of the app (tried again soon). */
    private fun show(a: MainActivity): Boolean {
        if (inbox(a).unread() == null) return true
        val old = box?.takeIf { it.isShowing }
        if (old == null && !a.hasWindowFocus()) return false
        open(a, if (old != null) typed() else "")                     // the talk open and a new reply in it: drawn again, the words typed kept
        old?.dismiss()
        return true
    }

    /** The talk: support's words and the person's as bubbles, a line to write back. Opened by itself, or from About. */
    fun open(a: MainActivity, draft: String = "") {
        val inbox = inbox(a)
        val msgs = inbox.msgs()
        val stamp = java.text.DateFormat.getDateTimeInstance(java.text.DateFormat.SHORT, java.text.DateFormat.SHORT)
        val col = a.col()
        for (i in 0 until msgs.length()) {
            val o = msgs.getJSONObject(i); val us = o.optString("who") == "us"
            val bubble = a.col()
            bubble.background = a.box(if (us) BTN else ACCENT, 14)
            bubble.setPadding(a.dp(14), a.dp(10), a.dp(14), a.dp(10))
            val words = if (us) TEXT else android.graphics.Color.WHITE
            bubble.addView(a.label("", 15, words).apply { text = o.optString("text"); setTextIsSelectable(true); setLineSpacing(a.dp(3).toFloat(), 1f) })   // plain text; long steps are copied from here
            val at = o.optLong("at")
            bubble.addView(a.label((if (us) T("support.who_us") else T("support.who_you")) + (if (at > 0) " · " + stamp.format(java.util.Date(at)) else ""), 12, if (us) MUTED else words), a.gap(4))
            val row = FrameLayout(a)
            row.addView(bubble, FrameLayout.LayoutParams(-2, -2, if (us) Gravity.START else Gravity.END).apply { if (us) marginEnd = a.dp(28) else marginStart = a.dp(28) })
            col.addView(row, a.gap(if (i > 0) 10 else 0))
        }
        val say = a.input(T("support.say_hint"))
        say.setSingleLine(false); say.maxLines = 5
        say.filters = arrayOf(android.text.InputFilter.LengthFilter(SupportRelay.MAX_SAY))
        say.setText(draft)
        col.addView(say, a.gap(14))
        val d = Popup.Builder(a).setTitle(T("support.replies")).setView(a.inDialog(col))
            .setPositiveButton(T("said.send"), null).setNegativeButton(T("common.close"), null)
            .setOnDismissListener { if (box === it) box = null }.show()
        box = d
        typed = { say.text.toString() }
        inbox.markRead()
        (a.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).cancel(NOTE)
        val send = d.getButton(DialogInterface.BUTTON_POSITIVE)
        send.setOnClickListener {                                     // its own listener: a message that did not go keeps its words on the screen
            val t = say.text.toString().trim()
            if (t.isEmpty()) { say.requestFocus(); return@setOnClickListener }
            send.isEnabled = false
            Thread {
                val err = inbox.say(t)
                ui.post {
                    send.isEnabled = true
                    if (err.isEmpty()) { d.dismiss(); Toast.makeText(a, T("support.said"), Toast.LENGTH_LONG).show(); again(a, OPEN_EVERY) }
                    else Toast.makeText(a, T(if (err == "refused") "support.say_refused" else "support.no_net_here"), Toast.LENGTH_LONG).show()
                }
            }.start()
        }
    }

    /** From the job: one notification per reply, none while the app is in front (the box shows it). */
    fun tell(c: Context) {
        if (front != null) return
        val m = inbox(c).news() ?: return
        loadLang(c)
        val nm = c.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val b = if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(NotificationChannel("support", T("support.replies"), NotificationManager.IMPORTANCE_DEFAULT))
            Notification.Builder(c, "support")
        } else @Suppress("DEPRECATION") Notification.Builder(c)
        val tap = PendingIntent.getActivity(c, NOTE, Intent(c, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val text = m.optString("text")
        nm.notify(NOTE, b.setSmallIcon(R.drawable.ic_tv).setContentTitle(T("support.replied")).setContentText(text.replace(Regex("\\s+"), " "))
            .setStyle(Notification.BigTextStyle().bigText(text)).setContentIntent(tap).setAutoCancel(true).build())
    }
}

/** Asks for support's replies while the app is closed (SupportReplies.watch). */
class SupportJob : JobService() {
    override fun onStartJob(p: JobParameters): Boolean {
        dev.tvremote.core.Census.useTestFile(getExternalFilesDir(null))
        Thread({
            try { if (SupportReplies.inbox(this).check()) SupportReplies.tell(this) else SupportReplies.watch(this) } catch (e: Exception) { }
            jobFinished(p, false)
        }, "support-job").start()
        return true
    }

    override fun onStopJob(p: JobParameters) = false                  // the next hour asks again
}
