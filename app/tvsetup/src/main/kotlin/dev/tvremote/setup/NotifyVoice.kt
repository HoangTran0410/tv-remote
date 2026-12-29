package dev.tvremote.setup

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import android.provider.Settings
import android.util.Log
import dev.tvremote.core.T
import dev.tvremote.core.ontv.Notify
import org.json.JSONObject
import java.io.File
import java.io.FileInputStream

/**
 * A recorded message (Notify.sendVoice) played on the TV with its card. What was playing is paused for it (transient audio focus)
 * and goes on after; then the card asks for a while whether to hear it again ([NotifyLayer.ask]). The player and the file live
 * as long as the card: nothing runs and nothing is kept once it is gone. Main thread only.
 */
internal object NotifyVoice {
    private const val TAG = "NotifyVoice"
    private const val AGAIN_MS = 20_000L                                // the card stays this long after the voice, for OK = again
    private const val KEEP_MS = 25 * 3600_000L                          // a file nobody played: longer than any delay (Notify.MAX_DELAY)
    private var player: MediaPlayer? = null
    private var audio: AudioManager? = null
    private val focus = AudioManager.OnAudioFocusChangeListener { }

    fun file(c: Context, name: String): File? = c.getExternalFilesDir("voice")?.let { File(it, name) }

    /** Deletes what was never played (its reminder was dropped, the TV was off then). Called when another one arrives. */
    fun tidy(c: Context, now: Long = System.currentTimeMillis()) {
        c.getExternalFilesDir("voice")?.listFiles()?.forEach { if (kotlin.math.abs(now - it.lastModified()) > KEEP_MS) it.delete() }
    }

    /** From Guard's thread: a reminder whose time has come. */
    fun later(c: Context, msg: JSONObject) { Handler(Looper.getMainLooper()).post { play(c, msg)?.let { Log.w(TAG, "a reminder was not played: $it") } } }

    /** Plays [msg] (through [Notify.clean], with "voice"); null when it plays, else why not: "screenoff", "overlay" or "voice". */
    fun play(c: Context, msg: JSONObject): String? {
        val ctx = c.applicationContext
        val f = file(ctx, msg.optString("voice")) ?: return "voice"
        fun no(why: String): String { f.delete(); return why }
        if (!(ctx.getSystemService(Context.POWER_SERVICE) as PowerManager).isInteractive) return no("screenoff")
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(ctx)) return no("overlay")
        val p = MediaPlayer()
        try {
            p.setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build())
            FileInputStream(f).use { p.setDataSource(it.fd) }
            p.prepare()                                                 // a small file on the TV itself
        } catch (e: Exception) { Log.w(TAG, "cannot play it: $e"); p.release(); return no("voice") }
        NotifySpeak.stop()
        val card = JSONObject(msg.toString()).apply {     // the card says what it is, beside whatever words came with it
            if (optString("title").isEmpty()) put("title", T("notify.voice_card")) else if (optString("text").isEmpty()) put("text", T("notify.voice_card"))
        }
        // the card before this one goes first, and its own end stops its player: only then is [player] this one
        if (!NotifyLayer.show(ctx, card) { stop(p); f.delete() }) { p.release(); return no("overlay") }
        player = p
        p.setOnCompletionListener { quiet(); NotifyLayer.ask(T("notify.tv_again"), AGAIN_MS) { start(ctx, p) } }
        p.setOnErrorListener { _, what, extra -> Log.w(TAG, "player error $what/$extra"); false }      // false: the completion follows, the card ends as usual
        start(ctx, p)
        return null
    }

    private fun start(c: Context, p: MediaPlayer) {
        audio = c.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
        @Suppress("DEPRECATION") audio?.requestAudioFocus(focus, AudioManager.STREAM_MUSIC, AudioManager.AUDIOFOCUS_GAIN_TRANSIENT)
        try { p.start(); Log.i(TAG, "playing${if (p.duration > 0) " ${p.duration} ms" else ""}") } catch (e: IllegalStateException) { Log.w(TAG, "start: $e"); quiet() }
    }

    private fun quiet() { @Suppress("DEPRECATION") audio?.abandonAudioFocus(focus); audio = null }

    private fun stop(p: MediaPlayer) {
        if (player === p) player = null
        quiet()
        try { p.release() } catch (e: Exception) { }
    }
}
