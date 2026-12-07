package dev.tvremote.home

import android.annotation.TargetApi
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.os.Bundle
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Android takes a pin request only from an app in front (else IllegalStateException), and a phone pins a link while another app
 * plays: TV Home, the default home (allowed to start a screen from the background), shows this see-through screen over that app,
 * asks for the pin from here and closes; the app beneath keeps playing. [ask] blocks its caller (a background thread) up to 4 s.
 */
@TargetApi(26)
class PinFrontActivity : Activity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val info: ShortcutInfo? = try { intent.getParcelableExtra(EXTRA) } catch (e: Exception) { null }
        val ok = info != null && try { getSystemService(ShortcutManager::class.java)?.requestPinShortcut(info, null) == true } catch (e: Exception) { false }
        done(ok)
        finish()
    }

    companion object {
        private const val EXTRA = "shortcut"
        private var wait: CountDownLatch? = null
        private var got = false
        @Synchronized private fun done(ok: Boolean) { got = ok; wait?.countDown() }

        /** Pins [info] from this screen; false when it could not be shown or the system refused. Never on the main thread. */
        fun ask(c: Context, info: ShortcutInfo): Boolean {
            val l = CountDownLatch(1)
            synchronized(this) { wait = l; got = false }
            try {
                c.startActivity(Intent(c, PinFrontActivity::class.java).putExtra(EXTRA, info)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_ANIMATION))
            } catch (e: Exception) { return false }
            return l.await(4, TimeUnit.SECONDS) && synchronized(this) { got }
        }
    }
}
