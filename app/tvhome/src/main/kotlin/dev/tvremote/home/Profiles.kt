package dev.tvremote.home

import android.app.Activity
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable
import android.widget.FrameLayout
import dev.tvremote.tvui.TvGlass
import org.json.JSONObject

/**
 * Profiles on the TV (HomeConfig "profiles" / "profile", issue #46): the top bar's chip, its chooser and the actions Customize's Profiles page
 * and the chooser share. The rules (what a profile holds, a switch as one write) are HomeConfig's; every change here is one
 * `Store.change(... "profile": {...})`. With no profiles saved nothing here runs.
 */
object Profiles {
    class P(val id: String, val name: String, val kids: Boolean)

    fun list(c: JSONObject): List<P> = c.optJSONArray("profiles")?.let { a -> (0 until a.length()).map { a.getJSONObject(it).let { p -> P(p.getString("id"), p.getString("name"), p.optBoolean("kids")) } } } ?: emptyList()
    fun on(c: JSONObject): P? = list(c).firstOrNull { it.id == c.optString("profile") } ?: list(c).firstOrNull()
    fun change(a: Activity, op: JSONObject) = Store.change(a, JSONObject().put("profile", op))

    /** The chip's picture: the name's first letter in a ring, tinted by the bar like its other buttons. */
    class Initial(private val letter: String, private val d: Float) : Drawable() {
        private val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Color.WHITE; strokeWidth = 1.8f * d }
        private val text = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE; textAlign = Paint.Align.CENTER; isFakeBoldText = true }
        override fun draw(c: Canvas) {
            val r = minOf(bounds.width(), bounds.height()) / 2f - ring.strokeWidth / 2
            c.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), r, ring)
            text.textSize = r * 1.15f
            c.drawText(letter, bounds.exactCenterX(), bounds.exactCenterY() - (text.ascent() + text.descent()) / 2, text)
        }
        override fun getIntrinsicWidth() = (22 * d).toInt()
        override fun getIntrinsicHeight() = (22 * d).toInt()
        override fun setAlpha(a: Int) { ring.alpha = a; text.alpha = a }
        override fun setColorFilter(f: android.graphics.ColorFilter?) { ring.colorFilter = f; text.colorFilter = f }
        @Deprecated("Deprecated in Java") override fun getOpacity() = PixelFormat.TRANSLUCENT
    }
    fun initial(a: Activity, name: String) = Initial(name.trim().take(1).uppercase().ifEmpty { "?" }, a.resources.displayMetrics.density)

    /** The name's box, with the TV's keyboard (as Themes' "save this look"): [then] gets the trimmed name. */
    fun name(a: Activity, title: Int, start: String, then: (String) -> Unit) {
        val d = a.resources.displayMetrics.density
        val box = dev.tvremote.tvui.TvField(a).apply {
            Font.on(this); textSize = 16f; isSingleLine = true; maxLines = 1
            filters = arrayOf(android.text.InputFilter.LengthFilter(HomeConfig.PROFILE_NAME_MAX))
            imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE or android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
            setText(start); setSelection(text.length)
        }
        var done = false
        fun ok() { if (done) return; val n = box.text.toString().trim(); if (n.isEmpty()) return; done = true; then(n) }
        val dlg = android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(title)
            .setView(FrameLayout(a).apply { setPadding((24 * d).toInt(), (4 * d).toInt(), (24 * d).toInt(), 0); addView(box) })
            .setPositiveButton(R.string.pf_save) { _, _ -> ok() }.setNegativeButton(android.R.string.cancel, null).create()
        box.setOnEditorActionListener { _, _, _ -> ok(); dlg.dismiss(); true }
        dlg.show()
    }

    /** Add a profile: its name first. [empty]: no apps on its grid (Store tucks them); the first one added also saves today's home as "Main". */
    fun add(a: Activity, empty: Boolean, kids: Boolean = false, then: () -> Unit = {}) {
        val c = Store.get(a)
        if (list(c).size >= HomeConfig.PROFILES_MAX) { android.widget.Toast.makeText(a, R.string.pf_full, android.widget.Toast.LENGTH_LONG).show(); return }
        name(a, R.string.pf_name_q, a.getString(R.string.pf_name_n, maxOf(list(c).size, 1) + 1)) { n ->
            change(a, JSONObject().put("add", JSONObject().put("name", n).put("kids", kids).put("empty", empty).put("main", a.getString(R.string.pf_main))))
            then()
        }
    }

    /** What OK held on a profile offers: rename, the kids switch, delete. [after] redraws the caller. */
    fun more(a: Activity, p: P, after: () -> Unit) {
        var kids = p.kids
        val rename = TvGlass.Item(R.drawable.ic_pen, a.getString(R.string.pf_rename)) { name(a, R.string.pf_name_q, p.name) { n -> change(a, JSONObject().put("rename", JSONObject().put("id", p.id).put("name", n))); after() } }
        val kidsItem = TvGlass.Item(R.drawable.ic_lock, a.getString(R.string.pf_kids_sw), hint = a.getString(R.string.pf_kids_sub)) { kids = !kids; change(a, JSONObject().put("kids", JSONObject().put("id", p.id).put("on", kids))); after() }
        kidsItem.on = { kids }                                           // a switch: the panel stays, its ring shows the state
        val del = TvGlass.Item(R.drawable.ic_trash, a.getString(R.string.pf_del)) {
            android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(R.string.pf_del_q).setMessage(R.string.pf_del_note)
                .setPositiveButton(R.string.pf_del) { _, _ -> change(a, JSONObject().put("del", p.id)); after() }.setNegativeButton(android.R.string.cancel, null).show()
        }
        TvGlass.menu(a, R.style.Menu, p.name, listOf(rename, kidsItem, del), checkIcon = R.drawable.ic_check)
    }
}
