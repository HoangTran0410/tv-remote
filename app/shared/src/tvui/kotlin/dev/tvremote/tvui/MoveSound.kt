package dev.tvremote.tvui

import android.view.KeyEvent
import android.view.SoundEffectConstants
import android.view.View

/**
 * The D-pad's click sound on every move. Android plays it only when it moves the focus itself, after no view took the key; a
 * move made while the key is handed out is silent: ours (TV Home's grid, its settings' pages) and a ScrollView's own (its
 * arrowScroll). So the top bar clicked and the grid under it did not (the user, 2026-12-25). [around] wraps a handing out:
 * the focus on another view after it = the sound. A move Android makes comes later, outside it, so none sounds twice.
 * The TV's own "system sounds" setting still decides: View.playSoundEffect asks it.
 */
object MoveSound {
    private var inside = false                                        // a TvScroll in a screen that wraps too: only the outer one plays

    inline fun around(root: View?, e: KeyEvent, hand: () -> Boolean): Boolean {
        val dir = direction(e.keyCode)
        if (dir == 0 || e.action != KeyEvent.ACTION_DOWN || root == null || !enter()) return hand()
        val was = root.rootView.findFocus()
        try { return hand() } finally {
            leave()
            val now = root.rootView.findFocus()
            if (now != null && now !== was) play(now, dir)
        }
    }

    /** A move with no focus change: the mark inside one view (the Recent apps widget). */
    fun step(v: View, code: Int) { val d = direction(code); if (d != 0) play(v, d) }

    /** A move that lands after the key (the next card was not laid out yet); while [around] is watching, it plays. */
    fun late(v: View, code: Int) { if (!inside) step(v, code) }

    @PublishedApi internal fun play(v: View, dir: Int) = v.playSoundEffect(SoundEffectConstants.getContantForFocusDirection(dir))
    @PublishedApi internal fun enter(): Boolean = if (inside) false else { inside = true; true }
    @PublishedApi internal fun leave() { inside = false }
    @PublishedApi internal fun direction(code: Int) = when (code) {
        KeyEvent.KEYCODE_DPAD_LEFT -> View.FOCUS_LEFT
        KeyEvent.KEYCODE_DPAD_RIGHT -> View.FOCUS_RIGHT
        KeyEvent.KEYCODE_DPAD_UP -> View.FOCUS_UP
        KeyEvent.KEYCODE_DPAD_DOWN -> View.FOCUS_DOWN
        else -> 0
    }
}
