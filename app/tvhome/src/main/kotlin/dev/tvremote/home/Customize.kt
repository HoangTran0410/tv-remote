package dev.tvremote.home

import dev.tvremote.home.wall.NetPicture
import dev.tvremote.tvui.Motion
import dev.tvremote.tvui.TvGlass
import android.app.Activity
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.FrameLayout
import android.widget.ImageView
import android.graphics.Bitmap
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import org.json.JSONObject
import dev.tvremote.home.manage.HomeApi
import dev.tvremote.home.keys.Keys
import dev.tvremote.home.wall.Online
import dev.tvremote.home.manage.PhotoScreen
import dev.tvremote.home.wall.Videos
import dev.tvremote.home.manage.TelegramScreen
import dev.tvremote.home.ui.Drop
import dev.tvremote.home.keys.Picker
import dev.tvremote.home.keys.QuickKeys
import dev.tvremote.home.wall.WallArt
import dev.tvremote.home.wall.Walls
import dev.tvremote.tvui.TvScroll
import dev.tvremote.tvui.pill
import dev.tvremote.tvui.pillText

/**
 * TV Home's own settings, on the TV with the D-pad: a glass panel from the right, the home screen still showing beside it so
 * each change is seen at once. The background, the clock, the greeting, motion, the widgets. Every change goes through
 * [Store.change] ([HomeConfig.clean]), the path the phone's broadcast takes, so the page's dialog reads the same config. The
 * rest (favourites, hidden apps, pictures from the gallery) stays on the phone or computer: the gallery's signature check lives there.
 */
object Customize {
    // a row's focus is its lighter background alone, no 1.06 growth: the growth's animation re-drew the panel every frame,
    // 24 moves cost ~5.3 s of CPU on the FPT box
    private fun lit(v: View, f: Boolean) { v.animate().cancel(); v.scaleX = 1f; v.scaleY = 1f }
    private const val ACCENT = 0xFF8AB4F8.toInt()
    private const val STEP_FILL = 0xF0161A24.toInt()                   // the rows stepper: nearly opaque, its number read over any background
    private const val TIME_FILL = 0xFF161A24.toInt()                   // the time stepper: opaque, it sits over the panel's rows whose words showed through
    private const val DIM = 0xA6FFFFFF.toInt()
    private const val DOOR_FOCUS = 0x2EFFFFFF                          // a settings row that opens a screen: fill under focus, at rest, its edge
    private const val DOOR_REST = 0x12FFFFFF
    private const val OPAQUE = 0xFF000000L                             // "rrggbb" of the own wall made a colour
    private const val SWATCH_EDGE = 0x40FFFFFF                         // the own wall's colour chips: seen on a black one too
    private const val DOOR_EDGE = 0x1FFFFFFF
    private const val NO_PIC = 0xFF2A2F3A.toInt()                      // a theme tile whose picture is not made yet
    private const val CHECK_INK = 0xFF0B1020.toInt()
    const val NAME_SCRIM = 0x99000000.toInt()
    private const val RING_REST = 0x33FFFFFF
    private const val ADD = "+add"                                 // the add cell among the wall tiles (not a wall)

    /** One group of settings: a row on the first level and a page of controls behind it. [last] is where the focus was when it was left. */
    private val PREVIEW = setOf("themes", "bg", "look", "widgets")              // pages seen on Home as they change: no dim over it (cols / rows open their own stepper, the panel hidden)

    private class Group(c: Context, val key: String, val name: Int, val icon: Int) {
        val col = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false }
        val scroll = TvScroll(c).apply { isVerticalScrollBarEnabled = false; clipChildren = false; addView(col) }
        val page = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL; visibility = View.GONE }
        var row: View? = null; var head: View? = null; var sum: TextView? = null; var last: View? = null
        var start: (() -> View?)? = null                                 // where a first visit lands, else the first control (Background: its first control, not the photo in use further down)
        var fill: (() -> Unit)? = null                                 // puts the controls in [col]; dropped once it ran
        var made: (() -> Unit)? = null                                 // the fill that ran, for a page made again
        var seen: String? = ""                                         // the settings as this page last showed them ([Store.stamp])
        var parent: Group? = null                                      // a page with no row of its own (the language list): Back goes up to this page, not to the first level
    }

    private val EVERY_WORDS = mapOf("off" to R.string.rot_off, "30m" to R.string.rot_30m, "1h" to R.string.rot_1h, "6h" to R.string.rot_6h, "day" to R.string.rot_day, "show" to R.string.rot_show)

    /** The line under a group's name on the first level, from the config as it is now. */
    private fun summary(a: Context, key: String, c: JSONObject): String {
        fun on(k: String) = a.getString(if (c.optBoolean(k, true)) R.string.w_on else R.string.w_off)
        return when (key) {
            "themes" -> c.optString("theme").let { id -> if (id.isEmpty()) a.getString(R.string.th_custom) else themeName(a, c, id) }
            "bg" -> {
                val set = c.optString("wevery") != "off"
                val what = if (set) a.getString(R.string.g_bg_set, c.getJSONArray("walls").length(), a.getString(EVERY_WORDS.getValue(c.optString("wevery"))).lowercase()) else wallName(a, c.optString("wall"))
                what + " · " + a.getString(R.string.g_shade_n, c.optInt("shade", HomeConfig.SHADE_DEFAULT))
            }
            "look" -> a.getString(if (c.optString("focus", "glass") == "ring") R.string.c_focus_ring else R.string.c_focus_glass) + " · " +
                a.getString(R.string.g_cols_n, c.optInt("cols", HomeConfig.COLS_DEFAULT)) + " · " +
                (c.optDouble("rows", 0.0).let { if (it < 1) a.getString(R.string.g_rows_auto) else a.getString(R.string.g_rows_n, rowsWord(a, it)) })
            "profiles" -> Profiles.on(c)?.name ?: a.getString(R.string.pf_none)
            "widgets" -> a.getString(R.string.g_widgets_n, c.optJSONArray("widgets")?.length() ?: 0)
            "dream" -> on("dream").replaceFirstChar { it.uppercase() }
            "keys" -> a.getString(R.string.g_keys_sum, HomeConfig.keyApps(c.optJSONObject("keyapps")).size.takeIf { c.optBoolean("keyon") } ?: 0,
                a.getString(if (c.optBoolean("autoon")) R.string.w_on else R.string.w_off))
            else -> a.getString(R.string.c_home_screen) + " · " + langName(a, c)       // "system": the launcher row and the language in use
        }
    }

    /** The first view that can take the focus in [v], top to bottom (a hidden one is passed over). */
    private fun firstFocusable(v: View): View? {
        if (v.visibility != View.VISIBLE) return null
        if (v.isFocusable) return v
        if (v is ViewGroup) for (i in 0 until v.childCount) firstFocusable(v.getChildAt(i))?.let { return it }
        return null
    }

    private fun langName(a: Context, c: JSONObject) = dev.tvremote.i18n.Langs.NAMES[c.optString("lang")] ?: a.getString(R.string.c_lang_tv)

    private fun rowsWord(a: Context, v: Double) = if (v < 1) a.getString(R.string.c_rows_auto) else String.format(java.util.Locale.ROOT, "%.1f", v)

    /**
     * A time of day ("HH:MM", half hours) with the remote, in the stepper's look: Up / Down / Left / Right 30 minutes (a held key
     * repeats), OK saves through [save], Back cancels. Centered over the panel (dimmed), which stays.
     */
    private fun timeStepper(a: Activity, title: String, start: String, save: (String) -> Unit) {
        val d = a.resources.displayMetrics.density
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        var m = (start.substring(0, 2).toInt() * 60 + start.substring(3, 5).toInt()) / 30 * 30
        var saved = false
        val dialog = Dialog(a, R.style.Menu)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val num = Font.on(TextView(a)).apply { textSize = 44f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; typeface = Font.light }
        fun say() { num.text = "%02d:%02d".format(m / 60, m % 60) }
        val box = LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; isFocusable = true; isFocusableInTouchMode = true
            setPadding(dp(28), dp(18), dp(28), dp(18))
            background = GradientDrawable().apply { cornerRadius = dp(22).toFloat(); setColor(TIME_FILL); setStroke(dp(1), ACCENT) }
            addView(Font.on(TextView(a)).apply { text = title; textSize = 15f; setTextColor(DIM); gravity = Gravity.CENTER })
            addView(num, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(4) })
            addView(Font.on(TextView(a)).apply { text = a.getString(R.string.c_time_keys); textSize = 13f; setTextColor(DIM); gravity = Gravity.CENTER }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(4) })
        }
        box.setOnKeyListener { _, code, e ->
            if (e.action != android.view.KeyEvent.ACTION_DOWN) return@setOnKeyListener false
            when (code) {
                android.view.KeyEvent.KEYCODE_DPAD_UP, android.view.KeyEvent.KEYCODE_DPAD_RIGHT -> m = (m + 30) % 1440
                android.view.KeyEvent.KEYCODE_DPAD_DOWN, android.view.KeyEvent.KEYCODE_DPAD_LEFT -> m = (m + 1440 - 30) % 1440
                android.view.KeyEvent.KEYCODE_DPAD_CENTER, android.view.KeyEvent.KEYCODE_ENTER -> { saved = true; dialog.dismiss(); return@setOnKeyListener true }
                else -> return@setOnKeyListener false
            }
            say(); true
        }
        say()
        dialog.setContentView(box)
        dialog.window?.apply {
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT)); setDimAmount(0.5f)
            setLayout(dp(300), ViewGroup.LayoutParams.WRAP_CONTENT)
            attributes = attributes.apply { gravity = Gravity.CENTER }   // over the panel, which stays: a time changes nothing on the home screen to watch (unlike [stepper])
        }
        dialog.setOnDismissListener { if (saved) save("%02d:%02d".format(m / 60, m % 60)) }   // the panel never hid: focus goes back to the From / To tile
        dialog.setOnShowListener { box.requestFocus(); box.post { box.requestFocus() } }
        dialog.show()
    }

    /**
     * "rows" or "cols" with the remote: rows ◀ ▶ a tenth, ▲ ▼ a whole row; columns ◀ ▶ ▲ ▼ one. OK or Back done. The panel steps
     * aside ([panel] hidden) and the number sits in the clock's corner with no dim, so each step shows on the home screen at once
     * (saved a moment after the last press: holding a key does not rebuild it every repeat). Then the panel is back as it was.
     * Rows below 1 are "by itself"; the most is what fits under the clock or the widgets ([rowsFit]). "shade" in percent (◀ ▶ 5,
     * ▲ ▼ 10) with a bar under it, as a slider: the veil changes behind it as it moves.
     */
    private fun stepper(a: Activity, panel: Dialog, key: String, done: () -> Unit) {
        val d = a.resources.displayMetrics.density
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        val rows = key == "rows"
        val shade = key == "shade"
        var v = if (rows) Store.get(a).optDouble("rows", 0.0) else if (shade) Store.get(a).optInt("shade", HomeConfig.SHADE_DEFAULT).toDouble() else Store.get(a).optInt("cols", HomeConfig.COLS_DEFAULT).toDouble()
        val most = if (shade) 100.0 else if (!rows) HomeConfig.COLS_MAX.toDouble() else if (rowsFit >= 1) rowsFit else HomeConfig.ROWS_MAX
        val bar = android.widget.ProgressBar(a, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100; progressTintList = ColorStateList.valueOf(ACCENT); progressBackgroundTintList = ColorStateList.valueOf(TvGlass.ROW_FOCUS)
            visibility = if (shade) View.VISIBLE else View.GONE
        }
        val dialog = Dialog(a, R.style.Menu)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val num = Font.on(TextView(a)).apply { textSize = 44f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; typeface = Font.light }
        val note = Font.on(TextView(a)).apply { textSize = 13f; setTextColor(DIM); gravity = Gravity.CENTER }
        fun say() {
            num.text = if (rows) rowsWord(a, v) else if (shade) "${v.toInt()}%" else v.toInt().toString()
            bar.progress = v.toInt()
            note.text = a.getString(if (shade) R.string.c_shade_keys else if (rows && v >= 1 && v >= most - 0.05) R.string.c_rows_most else if (rows) R.string.c_rows_keys else R.string.c_cols_keys)
        }
        val save = Runnable { Store.change(a, JSONObject().put(key, if (rows) v else v.toInt())) }
        val box = LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; isFocusable = true; isFocusableInTouchMode = true   // opened by a touch (a mouse, adb), it still takes the keys
            setPadding(dp(28), dp(18), dp(28), dp(18))
            background = GradientDrawable().apply { cornerRadius = dp(22).toFloat(); setColor(STEP_FILL); setStroke(dp(1), ACCENT) }
            addView(Font.on(TextView(a)).apply { text = a.getString(if (shade) R.string.c_shade else if (rows) R.string.c_rows else R.string.c_cols); textSize = 15f; setTextColor(DIM); gravity = Gravity.CENTER })
            addView(num, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(4) })
            addView(bar, LinearLayout.LayoutParams(-1, dp(6)).apply { topMargin = dp(6) })
            addView(note, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(4) })
        }
        box.setOnKeyListener { _, code, e ->
            if (e.action != android.view.KeyEvent.ACTION_DOWN) return@setOnKeyListener false
            val step = when (code) {
                android.view.KeyEvent.KEYCODE_DPAD_LEFT -> if (rows) -0.1 else if (shade) -5.0 else -1.0; android.view.KeyEvent.KEYCODE_DPAD_RIGHT -> if (rows) 0.1 else if (shade) 5.0 else 1.0
                android.view.KeyEvent.KEYCODE_DPAD_UP -> if (shade) 10.0 else 1.0; android.view.KeyEvent.KEYCODE_DPAD_DOWN -> if (shade) -10.0 else -1.0
                android.view.KeyEvent.KEYCODE_DPAD_CENTER, android.view.KeyEvent.KEYCODE_ENTER -> { dialog.dismiss(); return@setOnKeyListener true }
                else -> return@setOnKeyListener false
            }
            v = if (shade) (v + step).coerceIn(0.0, most) else if (!rows) (v + step).coerceIn(HomeConfig.COLS_MIN.toDouble(), most)
                else if (v < 1) (if (step > 0) 1.0 else 0.0) else (v + step).let { if (it < 0.95) 0.0 else HomeConfig.rows(minOf(it, most)) }
            say(); box.removeCallbacks(save); box.postDelayed(save, 200); true
        }
        say()
        dialog.setContentView(box)
        dialog.window?.apply {
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT)); setDimAmount(0f)
            setLayout(dp(300), ViewGroup.LayoutParams.WRAP_CONTENT)
            attributes = attributes.apply { gravity = Gravity.TOP or Gravity.START; x = dp(48); y = dp(40) }
        }
        if (shade) dev.tvremote.home.wall.Backdrop.hold = true
        dialog.setOnDismissListener { box.removeCallbacks(save); save.run(); dev.tvremote.home.wall.Backdrop.hold = false; panel.show(); done() }
        // the panel out of sight only once the number has the window focus: hidden first, the focus fell to the home screen behind
        dialog.setOnShowListener { box.requestFocus(); panel.hide(); box.post { box.requestFocus() } }
        dialog.show()
    }

    /**
     * The person's own wall (HomeConfig "own", "wcol", "wdir") with the remote, as [stepper]: the panel steps aside and the wall itself
     * changes behind the box. Rows: how many colours (one is a solid fill), each colour (◀ ▶ through [PALETTE]), the direction. OK or Back done.
     */
    private fun ownColours(a: Activity, panel: Dialog, done: () -> Unit) {
        val d = a.resources.displayMetrics.density
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        val c0 = Store.get(a)
        val cols = HomeConfig.wcol(c0.optString("wcol")).toMutableList()
        var dir = c0.optString("wdir").takeIf { it in HomeConfig.WDIRS } ?: HomeConfig.WDIRS[0]
        val save = Runnable {
            val ch = JSONObject().put("wcol", cols.joinToString(",")).put("wdir", dir)
            if (Store.get(a).optString("wevery") == "off") ch.put("wall", HomeConfig.OWN)    // seen at once; in a set it is one of the set already, or picked there
            Store.change(a, ch)
        }
        val dialog = Dialog(a, R.style.Menu)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val box = LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL; setPadding(dp(18), dp(16), dp(18), dp(14))
            background = GradientDrawable().apply { cornerRadius = dp(22).toFloat(); setColor(STEP_FILL); setStroke(dp(1), ACCENT) }
        }
        box.addView(Font.on(TextView(a)).apply { text = a.getString(R.string.wall_own); textSize = 15f; setTextColor(DIM); gravity = Gravity.CENTER },
            LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) })
        val rows = ArrayList<Pair<View, () -> Unit>>()
        lateinit var paintAll: () -> Unit
        // one line: its name, what it is now; ◀ ▶ steps it, ▲ ▼ to the next line (the system's own focus search)
        fun line(name: () -> String, value: (TextView, View) -> Unit, step: (Int) -> Unit): View {
            val word = Font.on(TextView(a)).apply { textSize = 15f; setTextColor(Color.WHITE) }
            val now = Font.on(TextView(a)).apply { textSize = 14f; setTextColor(ACCENT); gravity = Gravity.END }
            val chip = View(a)
            val v = LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isFocusableInTouchMode = true
                setPadding(dp(14), dp(10), dp(14), dp(10))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), GradientDrawable().apply { cornerRadius = dp(14).toFloat(); setColor(DOOR_FOCUS); setStroke(dp(1), Color.WHITE) })
                    addState(intArrayOf(), GradientDrawable().apply { cornerRadius = dp(14).toFloat(); setColor(DOOR_REST) })
                }
                addView(word, LinearLayout.LayoutParams(0, -2, 1f))
                addView(now, LinearLayout.LayoutParams(-2, -2))
                addView(chip, LinearLayout.LayoutParams(dp(44), dp(24)).apply { leftMargin = dp(10) })
            }
            v.setOnKeyListener { _, code, e ->
                if (e.action != android.view.KeyEvent.ACTION_DOWN) return@setOnKeyListener false
                when (code) {
                    android.view.KeyEvent.KEYCODE_DPAD_LEFT -> step(-1); android.view.KeyEvent.KEYCODE_DPAD_RIGHT -> step(1)
                    android.view.KeyEvent.KEYCODE_DPAD_CENTER, android.view.KeyEvent.KEYCODE_ENTER -> { dialog.dismiss(); return@setOnKeyListener true }
                    else -> return@setOnKeyListener false
                }
                paintAll(); box.removeCallbacks(save); box.postDelayed(save, 200); true
            }
            rows.add(v to { word.text = name(); value(now, chip) })
            box.addView(v, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) })
            return v
        }
        fun hex(s: String) = (s.toLong(16) or OPAQUE).toInt()
        fun swatch(chip: View, fill: Drawable?) { chip.background = fill; chip.visibility = if (fill == null) View.GONE else View.VISIBLE }
        line({ a.getString(R.string.own_n) }, { t, chip -> t.text = if (cols.size == 1) a.getString(R.string.own_solid) else "${cols.size}"; swatch(chip, null) }) { s ->
            val n = (cols.size + s).coerceIn(1, HomeConfig.OWN_MAX)
            while (cols.size < n) cols.add(PALETTE[(PALETTE.indexOf(cols.last()).coerceAtLeast(0) + 7) % PALETTE.size])   // a new colour a little along the palette from the last
            while (cols.size > n) cols.removeAt(cols.size - 1)
        }
        val stops = (0 until HomeConfig.OWN_MAX).map { i ->
            line({ a.getString(R.string.own_stop, i + 1) }, { t, chip ->
                t.text = ""; swatch(chip, cols.getOrNull(i)?.let { GradientDrawable().apply { cornerRadius = dp(6).toFloat(); setColor(hex(it)); setStroke(dp(1), SWATCH_EDGE) } })
            }) { s ->
                val at = PALETTE.indexOf(cols[i]).let { if (it >= 0) it else nearest(hex(cols[i])) }   // a colour typed on a phone: the palette from the nearest of its own
                cols[i] = PALETTE[(at + s + PALETTE.size) % PALETTE.size]
            }
        }
        val dirLine = line({ a.getString(R.string.own_dir) }, { t, chip ->
            t.text = a.getString(a.resources.getIdentifier("wdir_$dir", "string", a.packageName))
            swatch(chip, wallGradient(cols.map { hex(it) }.toIntArray(), dir).apply { cornerRadius = dp(6).toFloat() })
        }) { s -> dir = HomeConfig.WDIRS[(HomeConfig.WDIRS.indexOf(dir) + s + HomeConfig.WDIRS.size) % HomeConfig.WDIRS.size] }
        box.addView(Font.on(TextView(a)).apply { text = a.getString(R.string.own_keys); textSize = 12f; setTextColor(DIM); gravity = Gravity.CENTER },
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) })
        paintAll = {
            stops.forEachIndexed { i, v -> v.visibility = if (i < cols.size) View.VISIBLE else View.GONE }
            dirLine.visibility = if (cols.size > 1) View.VISIBLE else View.GONE
            rows.forEach { it.second() }
        }
        paintAll()
        dialog.setContentView(box)
        dialog.window?.apply {
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT)); setDimAmount(0f)
            setLayout(dp(340), ViewGroup.LayoutParams.WRAP_CONTENT)
            attributes = attributes.apply { gravity = Gravity.TOP or Gravity.START; x = dp(48); y = dp(40) }
        }
        dialog.setOnDismissListener { box.removeCallbacks(save); save.run(); panel.show(); done() }
        dialog.setOnShowListener { rows[0].first.requestFocus(); panel.hide(); box.post { rows[0].first.requestFocus() } }
        dialog.show()
    }

    /** The own wall's colours, walked with ◀ ▶: twelve hues each deep, mid and soft (deep first: a wall dark enough for white words), then greys. */
    private val PALETTE: List<String> = (0 until 12).flatMap { h ->
        listOf(floatArrayOf(0.85f, 0.32f), floatArrayOf(0.75f, 0.58f), floatArrayOf(0.45f, 0.85f)).map { (s, v) ->
            "%06x".format(Color.HSVToColor(floatArrayOf(h * 30f, s, v)) and 0xFFFFFF)
        }
    } + listOf("000000", "1c1c1e", "3a3a3c", "636366", "aeaeb2", "ffffff")

    private fun nearest(c: Int): Int = PALETTE.indices.minByOrNull { i ->
        val p = (PALETTE[i].toLong(16) or OPAQUE).toInt()
        listOf(16, 8, 0).sumOf { sh -> val x = (p shr sh and 0xFF) - (c shr sh and 0xFF); x * x }
    } ?: 0

    private var ready: Pair<Dialog, () -> Unit>? = null
    private var readyFor: Activity? = null

    /**
     * The panel built while Home is idle, so MENU only shows it: built on the press it took ~300 ms on the FPT box before it began
     * to slide in (seven rows of views, the settings read three times). Its pages still fill on first use, from the settings then.
     */
    fun prepare(a: Activity) {
        android.os.Looper.myQueue().addIdleHandler {                 // between frames and keys: a key pressed meanwhile is not held
            if (readyFor !== a && !a.isDestroyed && !a.isFinishing) { ready = make(a, null); readyFor = a }
            false
        }
    }
    fun forget(a: Activity) { if (readyFor === a) { ready = null; readyFor = null }; if (panelOwner === a) { panelDialog?.dismiss(); panelDialog = null; panelOwner = null } }   // a Dialog's context is a wrapper round the activity, never the activity: the owner is kept

    /** [at] a page's key: the panel opens on it, without a slide (it reopens on Language after a new language built Home again). */
    fun show(a: Activity, at: String? = null): Dialog {
        val (dialog, before) = ready?.takeIf { at == null && readyFor === a } ?: make(a, at)
        panelDialog = dialog; panelOwner = a                                       // the one on screen (a spare is made ahead), for [hidePanel]
        ready = null; readyFor = null
        before()
        dialog.show()
        return dialog
    }

    private fun make(a: Activity, at: String?): Pair<Dialog, () -> Unit> {
        val d = a.resources.displayMetrics.density
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        val dm = a.resources.displayMetrics
        val edge = dp(24)
        val panelW = panelW(a)
        var stepBack: () -> Boolean = { false }                        // Back on a page goes up a level (set below); on the first level it closes the panel
        val dialog = object : Dialog(a, R.style.Menu) {
            @Suppress("OVERRIDE_DEPRECATION") override fun onBackPressed() { if (!stepBack()) super.onBackPressed() }
        }
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val groups = listOf(
            Group(a, "themes", R.string.g_themes, R.drawable.ic_star),
            Group(a, "bg", R.string.bg, R.drawable.ic_image), Group(a, "look", R.string.g_look, R.drawable.ic_sparkle),
            Group(a, "widgets", R.string.w_widgets, R.drawable.ic_gauge),
            Group(a, "dream", R.string.g_dream, R.drawable.ic_moon), Group(a, "keys", R.string.g_keys, R.drawable.ic_keyboard),
            Group(a, "system", R.string.g_system, R.drawable.ic_power),
            Group(a, "lang", R.string.c_lang, R.drawable.ic_globe),     // the language list: opened from System's Language row, no row of its own
            Group(a, "profiles", R.string.g_profiles, R.drawable.ic_users))   // last, so its row follows System; its page is built below (groups[8])
        groups[7].parent = groups[6]
        for (g in groups) g.col.setPadding(dp(28), dp(8), dp(28), dp(28))
        val top = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false; setPadding(dp(28), dp(26), dp(28), dp(28)) }
        var col = groups[0].col                                        // the page being filled; each page's controls go into its own column
        fun label(t: String, size: Float, color: Int) = Font.on(TextView(a)).apply { text = t; textSize = size; setTextColor(color) }
        fun icon(res: Int, color: Int, size: Int) = ImageView(a).apply { setImageResource(res); imageTintList = ColorStateList.valueOf(color) }.let { it to size }
        fun section(t: String) = col.addView(label(t.uppercase(), 12f, DIM).apply { letterSpacing = 0.12f }, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(22); bottomMargin = dp(10) })
        fun glass(radius: Int, fill: Int, stroke: Int) = GradientDrawable().apply { cornerRadius = dp(radius).toFloat(); setColor(fill); setStroke(dp(1), stroke) }

        // backgrounds, five to a row, a ✓ on the one in use (rotation off) or on each of the set it turns through (rotation on)
        var conf = Store.get(a)
        // read when the backgrounds' page fills, not when the panel is built ahead: a photo sent meanwhile is in it
        val keys by lazy {
            val have = Walls.photos(a); val all = HomeConfig.WALLS.filter { !HomeConfig.isPhoto(it) || it in have }
            val mine = all.takeWhile { it == HomeConfig.BING || it == HomeConfig.WEB || HomeConfig.isPhoto(it) }       // the person's own first, the videos of the library among them
            mine + Videos.list(a).map { it.wall } + all.drop(mine.size)
        }
        val tiles = ArrayList<Pair<String, View>>()
        var langRow: View? = null                                     // System's Language row: where Back from the list lands
        var openLang: () -> Unit = {}                                 // set below, where [enter] is known
        var ownFace: () -> Unit = {}                                  // the own wall's tile, painted again after its colours changed
        val cols = WALL_COLS; val gap = dp(10); val w = tileW(a)
        val shots = java.util.concurrent.ThreadPoolExecutor(1, 1, 0, java.util.concurrent.TimeUnit.MILLISECONDS, java.util.concurrent.LinkedBlockingQueue(),
            java.util.concurrent.ThreadPoolExecutor.DiscardPolicy())   // the scenes drawn and the photos read small, off the main thread; a tile shown after the panel closed is dropped, not thrown (census 4823c228)
        dialog.setOnDismissListener { if (panelDialog === dialog) { panelDialog = null; panelOwner = null }; shots.shutdownNow(); Keys.onState = null; a.window.decorView.postDelayed({ prepare(a) }, 1500) }   // the next one ready
        // the pictures are put in together once the panel has slid in: one by one during the slide each drew the whole panel again
        val waiting = ArrayList<Pair<ImageView, Bitmap>>()
        var slid = !Motion.on
        fun put(v: ImageView, b: Bitmap) { if (slid) v.setImageBitmap(b) else waiting.add(v to b) }
        val rotNote = label("", 12f, DIM)
        val nowNote = label("", 14f, ACCENT)                           // at the top of the page while it rotates: how many, how often, which is on screen
        fun wallOn(c: JSONObject, k: String) =
            if (k.startsWith(Suggest.PREFIX) && c.optString("wall") == HomeConfig.WEB) Suggest.byKey(k)?.url == c.optString("wurl")   // set as the page itself (before "sug:" walls, or by an older client)
            else if (c.optString("wevery") == "off") c.optString("wall") == k
            else c.getJSONArray("walls").let { s -> (0 until s.length()).any { s.getString(it) == k } }
        // a tile's ✓ (in the set) and "showing now" (filled, only while it rotates): made the first time one is shown, not on all
        // ~90 tiles of the backgrounds page (3 of a tile's 8 views)
        fun badge(v: View, tag: String, show: Boolean) {
            val b = v.findViewWithTag<View>(tag)
            if (b != null) { b.visibility = if (show) View.VISIBLE else View.GONE; return }
            if (!show) return
            (v as FrameLayout).addView(if (tag == "check") FrameLayout(a).apply {
                this.tag = tag
                background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(ACCENT) }
                val (iv, s) = icon(R.drawable.ic_check, CHECK_INK, dp(14)); addView(iv, FrameLayout.LayoutParams(s, s, Gravity.CENTER))
            } else Font.on(TextView(a)).apply {
                this.tag = tag; text = a.getString(R.string.wall_now); textSize = 10f; setTextColor(CHECK_INK); maxLines = 1
                setPadding(dp(7), dp(2), dp(7), dp(2)); background = GradientDrawable().apply { setColor(ACCENT); cornerRadius = dp(8).toFloat() }
            }, if (tag == "check") FrameLayout.LayoutParams(dp(22), dp(22), Gravity.TOP or Gravity.END).apply { setMargins(0, dp(6), dp(6), 0) }
               else FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.START).apply { setMargins(dp(6), 0, 0, dp(6)) })
        }
        // "Select all" under a group's title while it rotates: the whole group in the set (or out again), the user 2026-11-19
        val alls = ArrayList<Pair<() -> List<String>, TextView>>()
        fun markAll() {
            val c = Store.get(a)                                         // once: reading it per tile cost 18 ms on the FPT box
            val rotating = c.optString("wevery") != "off"
            val shown = c.optString("wall")
            val set = c.getJSONArray("walls").let { s -> List(s.length()) { s.getString(it) } }
            for ((group, p) in alls) {
                val g = group(); p.visibility = if (rotating && g.size > 1) View.VISIBLE else View.GONE
                p.pillText(a.getString(if (g.isNotEmpty() && g.all { it in set }) R.string.wall_none else R.string.wall_all))
            }
            // two marks when it rotates: a ✓ on each wall in the set, and "showing now" on the one on screen; one wall only: just the ✓
            for ((k, v) in tiles) {
                val on = wallOn(c, k); v.isSelected = on
                badge(v, "check", on); badge(v, "now", rotating && k == shown)
            }
            rotNote.visibility = if (rotating) View.VISIBLE else View.GONE
            rotNote.text = a.getString(if (c.getJSONArray("walls").length() < 2) R.string.rot_pick else R.string.rot_set)
            nowNote.visibility = if (rotating) View.VISIBLE else View.GONE
            nowNote.text = a.getString(R.string.wall_rot_state, c.getJSONArray("walls").length(), a.getString(EVERY_WORDS.getValue(c.optString("wevery"))).lowercase(),
                if (shown.isEmpty()) "" else wallName(a, shown))
        }
        // how often it moves on: two rows of three chips, the one in use tinted like the switches below
        val everyWords = EVERY_WORDS
        val chips = ArrayList<Pair<String, TextView>>()
        fun markEvery() { val e = Store.get(a).optString("wevery"); for ((k, v) in chips) v.isSelected = k == e }
        // switches as tiles, one to a row (two side by side were ~200 dp each: a name on two lines left its neighbour short): an icon, a name, a line under it; on = a blue tint with a blue edge, as everywhere in the app
        // with [choices] (value to its words) the tile steps through them on each press instead of switching on / off; on = not the first
        fun tile(res: Int, text: String, sub: String?, key: String, choices: List<Pair<String, String>>? = null, then: () -> Unit = {}, read: () -> String = { conf.optString(key) }, write: ((String) -> Unit)? = null): View {
            var pick = choices?.indexOfFirst { it.first == read() }?.coerceAtLeast(0) ?: 0
            var on = if (choices != null || key == "rows" || key == "shade") pick > 0 || key == "cols" || key == "ddark_from" || key == "ddark_to" || key == "watchAt" || key == "rows" || key == "shade" else conf.optBoolean(key, true)
            val ic = ImageView(a).apply { setImageResource(res) }
            val state = label("", 12f, DIM)
            val t = LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                setPadding(dp(14), dp(12), dp(14), dp(12))
                addView(ic, LinearLayout.LayoutParams(dp(26), dp(26)))
                addView(LinearLayout(a).apply {
                    orientation = LinearLayout.VERTICAL
                    addView(label(text, 15f, Color.WHITE).apply { maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END })
                    addView(state.apply { maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END })
                }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
            }
            fun paint() {
                t.background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, if (on) 0x408AB4F8 else 0x2EFFFFFF, Color.WHITE))
                    addState(intArrayOf(), glass(16, if (on) 0x268AB4F8 else 0x12FFFFFF, if (on) ACCENT else 0x1FFFFFFF))
                }
                ic.imageTintList = ColorStateList.valueOf(if (on) ACCENT else DIM)
                val word = a.getString(if (on) R.string.w_on else R.string.w_off).replaceFirstChar { it.uppercase() }
                state.text = if (key == "rows") rowsWord(a, Store.get(a).optDouble("rows", 0.0)) else if (key == "shade") "${Store.get(a).optInt("shade", HomeConfig.SHADE_DEFAULT)}%" else choices?.get(pick)?.second ?: if (sub != null) "$word · $sub" else word
                state.setTextColor(if (on) ACCENT else DIM)
            }
            paint()
            t.onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
            t.setOnClickListener {
                if (key == "wcol") { ownColours(a, dialog) { ownFace(); markAll() }; return@setOnClickListener }
                if (key == "ddark_from" || key == "ddark_to") {         // a time of day: its own small stepper, 30 minutes a press
                    timeStepper(a, text, read()) { v -> write?.invoke(v); pick = choices?.indexOfFirst { it.first == v }?.coerceAtLeast(0) ?: 0; paint() }
                    return@setOnClickListener
                }
                if (key == "rows" || key == "cols" || key == "shade") {
                    stepper(a, dialog, key) { pick = choices?.indexOfFirst { it.first == Store.get(a).optString(key) }?.coerceAtLeast(0) ?: 0; paint() }
                    return@setOnClickListener
                }
                if (choices != null) {                                 // the next one in turn (motion, focus)
                    if (write != null) pick = choices.indexOfFirst { it.first == read() }.coerceAtLeast(0)   // Left / Right may have moved it
                    pick = (pick + 1) % choices.size; on = pick > 0 || key == "cols" || key == "ddark_from" || key == "ddark_to"; paint()
                    if (write != null) write(choices[pick].first) else Store.change(a, JSONObject().put(key, choices[pick].first))
                    then(); return@setOnClickListener
                }
                if (key == "lockLayout" && !on) { lockOn(a) { on = true; paint() }; return@setOnClickListener }   // only with a PIN to ask for
                on = !on
                try { Store.change(a, JSONObject().put(key, on)) } catch (e: SecurityException) { on = !on; systemDream(a) }
                paint()
            }
            col.addView(t, LinearLayout.LayoutParams(-1, -2).apply { if (col.childCount > 0) topMargin = gap })   // below anything: the veil after the photo row too
            return t
        }

        // each page is filled when it is first opened, or once the panel has slid in: all seven built before it showed took
        // ~650 ms on the FPT box, which held its first frame for a second
        groups[0].fill = {
            val page = col
            val shotsW = (panelW - dp(56) - gap) / 2                   // two to a row: the wall's picture and the theme's name over it
            val themeTiles = ArrayList<Pair<String, View>>()
            fun mark() { val now = Store.get(a).optString("theme"); for ((k, v) in themeTiles) { v.isSelected = k == now; v.findViewWithTag<View>("check")?.visibility = if (k == now) View.VISIBLE else View.GONE } }
            fun apply(op: JSONObject) { Store.change(a, JSONObject().put("theme", op)) }
            lateinit var draw: () -> Unit
            // a preview is drawn only when its tile is within one tile of the screen (a long list of community themes costs nothing until scrolled to)
            val pending = ArrayList<Pair<View, () -> Unit>>()
            val loc = IntArray(2)
            fun pump() {
                val sh = a.resources.displayMetrics.heightPixels
                val it = pending.iterator()
                while (it.hasNext()) {
                    val (v, go) = it.next()
                    if (!v.isAttachedToWindow) continue
                    v.getLocationOnScreen(loc)
                    if (loc[1] + v.height > -v.height && loc[1] < sh + v.height) { it.remove(); try { go() } catch (e: java.util.concurrent.RejectedExecutionException) { } }
                }
            }
            page.viewTreeObserver.addOnScrollChangedListener { pump() }
            page.viewTreeObserver.addOnGlobalLayoutListener { if (pending.isNotEmpty()) pump() }
            // the preview is the theme's home screen in miniature (ThemePreview): drawn once off the main thread, kept by theme + list rev + size + picture
            fun themeTile(id: String, name: String, conf: JSONObject, live: List<String>, look: String, shot: java.io.File?, mine: Boolean, by: String = ""): View {
                val t = FrameLayout(a).apply {
                    isFocusable = true; isClickable = true
                    background = GradientDrawable().apply { setColor(NO_PIC); cornerRadius = dp(12).toFloat() }
                    val pv = ImageView(a).apply { scaleType = ImageView.ScaleType.FIT_XY }
                    addView(pv, FrameLayout.LayoutParams(-1, -1))
                    val key = ThemePreview.key(id, conf, live, shotsW, shot)
                    val drawn = ThemePreview.cached(key)
                    if (drawn != null) pv.setImageBitmap(drawn)
                    else pending.add(this to { shots.execute { val b = ThemePreview.get(a, key, conf, live, shot, look, shotsW, shotsW * 9 / 16, dp(12).toFloat()); a.runOnUiThread { if (!a.isDestroyed) put(pv, b) } } })
                    fg(StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), ring(d, 3, Color.WHITE))
                        addState(intArrayOf(android.R.attr.state_selected), ring(d, 2, ACCENT))
                        addState(intArrayOf(), ring(d, 1, RING_REST))
                    })
                    addView(LinearLayout(a).apply {                      // the name, and under it "by <sender>" on a community theme
                        orientation = LinearLayout.VERTICAL; setPadding(dp(10), dp(4), dp(10), dp(5))
                        background = GradientDrawable().apply { setColor(NAME_SCRIM); cornerRadii = floatArrayOf(0f, 0f, 0f, 0f, dp(12).toFloat(), dp(12).toFloat(), dp(12).toFloat(), dp(12).toFloat()) }
                        addView(label(name, 13f, Color.WHITE).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
                        if (by.isNotEmpty()) addView(label(a.getString(R.string.th_by, by), 11f, DIM).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
                    }, FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM))
                    // a line icon and a word each: an emoji draws differently on every TV's font, and some have none
                    val tags = ThemePreview.badges(conf).map { b -> when { b == "video" -> R.drawable.ic_play to a.getString(R.string.th_badge_video)
                        b == "slides" -> R.drawable.ic_image to a.getString(R.string.th_badge_slides)
                        else -> R.drawable.ic_image to a.getString(R.string.th_badge_photos, b.substringAfter(':').toInt()) } }
                    if (tags.isNotEmpty()) addView(LinearLayout(a).apply {     // top left: the check is top right
                        gravity = Gravity.CENTER_VERTICAL; setPadding(dp(8), dp(2), dp(8), dp(2))
                        background = GradientDrawable().apply { setColor(NAME_SCRIM); cornerRadius = dp(10).toFloat() }
                        tags.forEachIndexed { i, (res, words) ->
                            val (iv, sz) = icon(res, Color.WHITE, dp(11))
                            addView(iv, LinearLayout.LayoutParams(sz, sz).apply { if (i > 0) marginStart = dp(8); marginEnd = dp(4) })
                            addView(label(words, 11f, Color.WHITE).apply { maxLines = 1 })
                        }
                    }, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.START).apply { setMargins(dp(6), dp(6), 0, 0) })
                    addView(FrameLayout(a).apply {
                        tag = "check"
                        background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(ACCENT) }
                        val (iv, sz) = icon(R.drawable.ic_check, CHECK_INK, dp(14)); addView(iv, FrameLayout.LayoutParams(sz, sz, Gravity.CENTER))
                    }, FrameLayout.LayoutParams(dp(22), dp(22), Gravity.TOP or Gravity.END).apply { setMargins(0, dp(6), dp(6), 0) })
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener { apply(JSONObject().put("apply", id)); mark() }
                    setOnLongClickListener {                            // OK held: what the theme sets, read only; one of mine can be deleted from there
                        val conf = HomeConfig.theme(Store.get(a), id) ?: return@setOnLongClickListener true
                        val body = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(24), dp(8), dp(24), dp(8)) }
                        for ((k, v) in themeRows(a, conf)) body.addView(LinearLayout(a).apply {
                            addView(label(k, 14f, DIM), LinearLayout.LayoutParams(dp(230), -2))
                            addView(label(v, 14f, Color.WHITE), LinearLayout.LayoutParams(0, -2, 1f))
                        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) })
                        val b = android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(name).setView(TvScroll(a).apply { addView(body) })
                            .setPositiveButton(android.R.string.ok, null)
                        if (mine) b.setNeutralButton(R.string.photo_del) { _, _ ->
                            android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(R.string.th_del_q).setMessage(R.string.th_del_note)
                                .setPositiveButton(R.string.photo_del) { _, _ -> apply(JSONObject().put("del", id)); draw() }.setNegativeButton(android.R.string.cancel, null).show()
                        }
                        b.showOnOk()
                        true
                    }
                }
                themeTiles.add(id to t)
                return t
            }
            fun grid(items: List<View>) {
                items.chunked(2).forEachIndexed { i, pair ->
                    val row = LinearLayout(a).apply { clipChildren = false; clipToPadding = false }
                    pair.forEachIndexed { j, v -> row.addView(v, LinearLayout.LayoutParams(shotsW, shotsW * 9 / 16).apply { if (j > 0) leftMargin = gap }) }
                    page.addView(row, LinearLayout.LayoutParams(-1, -2).apply { topMargin = if (i > 0) gap else 0 })
                }
            }
            draw = {
                page.removeAllViews(); themeTiles.clear(); pending.clear()
                val c = Store.get(a)
                col = page
                val mine = c.optJSONArray("themes")
                page.addView(label(a.getString(R.string.th_hold), 12f, DIM), LinearLayout.LayoutParams(-2, -2))   // the hint first, before every list
                val own = ArrayList<View>()
                c.optJSONObject(HomeConfig.BEFORE)?.let { own += themeTile(HomeConfig.BEFORE, a.getString(R.string.th_before), it, emptyList(), "", null, true) }   // the look before the last switch
                if (mine != null) for (i in 0 until mine.length()) mine.getJSONObject(i).let { own += themeTile(it.getString("id"), it.getString("name"), it.getJSONObject("conf"), emptyList(), "", ThemeShots.mine(a, it.getString("id")), true) }
                if (own.isNotEmpty()) {
                    section(a.getString(R.string.th_mine))
                    grid(own)
                }
                val full = (mine?.length() ?: 0) >= HomeConfig.THEMES_MAX
                val save = LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(14), dp(12), dp(14), dp(12)); background = TvGlass.rowBg(a, 16)
                    val (iv, sz) = icon(R.drawable.ic_save, ACCENT, dp(26)); addView(iv, LinearLayout.LayoutParams(sz, sz))
                    addView(label(a.getString(R.string.th_save_look), 15f, Color.WHITE), LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener {
                        if (full) { android.widget.Toast.makeText(a, R.string.th_full, android.widget.Toast.LENGTH_LONG).show(); return@setOnClickListener }
                        // named here, with the TV's keyboard; the field starts with a default ("My theme 3"), the same name saves over that theme
                        val box = dev.tvremote.tvui.TvField(a).apply {
                            Font.on(this); textSize = 16f; isSingleLine = true; maxLines = 1
                            filters = arrayOf(android.text.InputFilter.LengthFilter(HomeConfig.THEME_NAME_MAX))
                            imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE or android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
                            setText(a.getString(R.string.th_name_n, (mine?.length() ?: 0) + 1)); setSelection(text.length)
                        }
                        fun save() {
                            val n = box.text.toString().trim().ifEmpty { return }
                            apply(JSONObject().put("save", n)); draw()
                            Store.get(a).optJSONArray("themes")?.let { m -> m.optJSONObject(m.length() - 1)?.optString("id") }?.let { id -> themeTiles.firstOrNull { it.first == id }?.second?.requestFocus() }
                        }
                        val dlg = android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(R.string.th_name_q)
                            .setView(FrameLayout(a).apply { setPadding(dp(24), dp(4), dp(24), 0); addView(box) })   // in line with the title
                            .setPositiveButton(R.string.th_save_ok) { _, _ -> save() }.setNegativeButton(android.R.string.cancel, null).create()
                        box.setOnEditorActionListener { _, _, _ -> save(); dlg.dismiss(); true }
                        dlg.show()
                    }
                }
                page.addView(save, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(if (own.isEmpty()) 10 else 14) })
                section(a.getString(R.string.th_ready))
                grid(HomeConfig.ready.filter { !it.community }.map { r -> themeTile(r.id, themeName(a, c, r.id), r.conf, r.live, r.look, ThemeShots.ready(a, r), false) })
                val shared = HomeConfig.ready.filter { it.community }
                if (shared.isNotEmpty()) {                       // the store's approved themes (the signed list's "community"), each with its sender
                    section(a.getString(R.string.th_community))
                    grid(shared.map { r -> themeTile(r.id, themeName(a, c, r.id), r.conf, r.live, r.look, ThemeShots.ready(a, r), false, r.by) })
                }
                mark()
            }
            draw()
            Themes.onThumbs = { a.runOnUiThread { if (!a.isDestroyed && page.isAttachedToWindow) draw() } }   // the ready-made pictures came while the page is open
            Themes.fetchThumbs(a)
            Themes.refresh(a, 3600_000L)                         // a list an hour old is asked again; a new one redraws through onThumbs
            val pics = HomeConfig.ready.mapNotNull { r -> r.conf.optString("wurl").takeIf { it.isNotEmpty() }?.let { NetPicture.direct(it) } }   // their pictures are cached before one is picked
            if (pics.isNotEmpty()) Thread({ NetPicture.prefetch(a.applicationContext, pics) }, "themepics").apply { isDaemon = true }.start()
        }
        groups[1].fill = {
            // a photo from a phone on the same Wi-Fi is the first cell of "your photos" (a QR screen, no ADB and no TV Setup; when it was used the panel closes to show the new background)
            // one background, or several taking turns (the user, 2026-11-20: "Chọn nhiều", off by default, at the top where it is seen);
            // it is HomeConfig "wevery" off / on, so no second setting: on, the interval picks below and the ✓ on each tile show
            var lastEvery = conf.optString("wevery").takeIf { it != "off" } ?: "day"
            lateinit var showRot: () -> Unit
            tile(R.drawable.ic_image, a.getString(R.string.wall_multi), null, "wevery", listOf("off" to a.getString(R.string.w_off).replaceFirstChar { it.uppercase() }, "on" to a.getString(R.string.wall_multi_sub)),
                then = { showRot(); markEvery(); markAll() },
                read = { if (Store.get(a).optString("wevery") == "off") "off" else "on" },
                write = { v -> val now = Store.get(a).optString("wevery"); if (now != "off") lastEvery = now; Store.change(a, JSONObject().put("wevery", if (v == "off") "off" else lastEvery)) })
            val rotHead = label(a.getString(R.string.rot), 13f, Color.WHITE)
            col.addView(rotHead, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(14); bottomMargin = dp(8) })
            var chipRow: LinearLayout? = null
            val rotRows = ArrayList<View>()
            HomeConfig.EVERY.drop(1).forEachIndexed { i, k ->              // "off" is the switch above
                if (i % 3 == 0) { chipRow = LinearLayout(a).apply { clipChildren = false; clipToPadding = false }; col.addView(chipRow, LinearLayout.LayoutParams(-1, -2).apply { if (i > 0) topMargin = dp(8) }); rotRows.add(chipRow!!) }
                val chip = Font.on(TextView(a)).apply {
                    text = a.getString(everyWords.getValue(k)); textSize = 14f; gravity = Gravity.CENTER; maxLines = 1
                    setTextColor(Color.WHITE); isFocusable = true; isClickable = true; setPadding(dp(8), dp(11), dp(8), dp(11))
                    background = StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), glass(14, 0x2EFFFFFF, Color.WHITE))
                        addState(intArrayOf(android.R.attr.state_selected), glass(14, 0x268AB4F8, ACCENT))
                        addState(intArrayOf(), glass(14, 0x12FFFFFF, 0x1FFFFFFF))
                    }
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener { Store.change(a, JSONObject().put("wevery", k)); markEvery(); markAll() }
                }
                chips.add(k to chip)
                chipRow!!.addView(chip, LinearLayout.LayoutParams(0, -2, 1f).apply { if (i % 3 > 0) leftMargin = dp(8) })
            }
            col.addView(rotNote, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(8) })
            showRot = { val on = Store.get(a).optString("wevery") != "off"; val v = if (on) View.VISIBLE else View.GONE; rotHead.visibility = v; rotRows.forEach { it.visibility = v } }
            showRot()
            col.addView(nowNote, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
            // the veil over a photo, a scene or the page: a busy one fights the clock and the names (HomeConfig "shade")
            tile(R.drawable.ic_contrast, a.getString(R.string.c_shade), null, "shade")
            // a photo cropped to fill the screen, or whole over itself blurred (HomeConfig "wfit": a portrait photo)
            tile(R.drawable.ic_image, a.getString(R.string.c_fit), null, "wfit", listOf("cover" to a.getString(R.string.fit_cover), "contain" to a.getString(R.string.fit_contain)))
            // a video's jump back to its start as a dissolve (HomeConfig "wfade"; the site's video themes set it for a clip whose end is not its start)
            tile(R.drawable.ic_play, a.getString(R.string.c_fade), a.getString(R.string.c_fade_sub), "wfade")
            // the wall tiles by where they come from, each with the settings that belong to it (a video's sound only when there is a video)
            // the "add" cell: same size and rings as a background, a big + on it; OK opens the QR screen
            fun addTile() = FrameLayout(a).apply {
                isFocusable = true; isClickable = true
                background = GradientDrawable().apply { setColor(DOOR_REST); cornerRadius = dp(12).toFloat() }
                fg(StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), ring(d, 3, Color.WHITE))
                    addState(intArrayOf(), ring(d, 1, RING_REST))
                })
                val (iv, sz) = icon(R.drawable.ic_plus, ACCENT, dp(40)); addView(iv, FrameLayout.LayoutParams(sz, sz, Gravity.CENTER))
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                setOnClickListener { PhotoScreen.show(a) { dialog.dismiss() } }
            }
            fun wallRows(list: List<String>) {
            var row: LinearLayout? = null
            list.forEachIndexed { i, k ->
                if (i % cols == 0) { row = LinearLayout(a).apply { clipChildren = false; clipToPadding = false }; col.addView(row, LinearLayout.LayoutParams(-1, -2).apply { if (i > 0) topMargin = gap }) }
                val cell = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false }
                val t = if (k == ADD) addTile() else FrameLayout(a).apply {
                    isFocusable = true; isClickable = true
                    fun face(cf: JSONObject): Drawable {
                        val c = if (HomeConfig.isPhoto(k) || HomeConfig.isVideo(k) || k == HomeConfig.BING || k == HomeConfig.WEB) intArrayOf(0xFF2A2F3A.toInt()) else wallColors(k, cf)
                        return wallGradient(c, wallDir(k, cf)).apply { cornerRadius = dp(12).toFloat() }   // rounded, so not [wallDrawable]'s ColorDrawable
                    }
                    background = face(conf)
                    if (k == HomeConfig.OWN) ownFace = { background = face(Store.get(a)) }
                    if (WallArt.has(k) || Walls.isPicture(k) || k.startsWith(Suggest.PREFIX)) {                   // the picture itself, in the tile's rounded corners: the same painter as the screen
                        val pv = ImageView(a).apply { scaleType = ImageView.ScaleType.FIT_XY }   // the picture is made at the tile's size with its corners: nothing scaled or clipped per frame
                        addView(pv, FrameLayout.LayoutParams(-1, -1))
                        val drawn = thumbs[thumbKey(a, k, w)]                    // made beforehand ([warm]) or on an earlier opening: there as it slides in
                        if (drawn != null) pv.setImageBitmap(drawn)
                        else shots.execute { val b = thumb(a, k, w); a.runOnUiThread {
                            if (b != null) put(pv, b)
                            else if (HomeConfig.isPhoto(k) || HomeConfig.isVideo(k)) { val (iv, sz) = icon(R.drawable.ic_image, DIM, dp(22)); addView(iv, FrameLayout.LayoutParams(sz, sz, Gravity.CENTER)) }   // a photo that cannot be read: a mark, not a blank grey
                        } }
                    }
                    fg(StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), ring(d, 3, Color.WHITE))
                        addState(intArrayOf(android.R.attr.state_selected), ring(d, 2, ACCENT))
                        addState(intArrayOf(), ring(d, 1, RING_REST))
                    })
                    if (k == HomeConfig.WEB || Suggest.byKey(k)?.let { it.kind == "page" && it.thumb.isEmpty() } == true) { val (iv, s) = icon(R.drawable.ic_globe, ACCENT, dp(26)); addView(iv, FrameLayout.LayoutParams(s, s, Gravity.CENTER)) }
                    Suggest.byKey(k)?.takeIf { it.kind == "video" || it.kind == "slides" }?.let {          // it moves: said on the tile, as the page's badge
                        val (iv, s) = icon(if (it.kind == "video") R.drawable.ic_play else R.drawable.ic_image, Color.WHITE, dp(16))
                        addView(iv, FrameLayout.LayoutParams(s, s, Gravity.TOP or Gravity.START).apply { setMargins(dp(8), dp(8), 0, 0) })
                    }
                    if (k == HomeConfig.BING && !Online.file(a).isFile) { val (iv, s) = icon(R.drawable.ic_image, DIM, dp(22)); addView(iv, FrameLayout.LayoutParams(s, s, Gravity.CENTER)) }   // not fetched yet
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener {
                        val c = Store.get(a)
                        if (k == HomeConfig.WEB) {                                // the link is pasted on a phone (a QR), how it updates is picked there with the D-pad
                            PhotoScreen.show(a, web = true) { dialog.dismiss() }
                            return@setOnClickListener
                        }
                        if (k == HomeConfig.BING && c.optString("wall") == k && c.optString("wevery") == "off" && Online.count(a) > 1) {   // Bing on already: its next (older) day, round to the newest
                            Online.step(a)
                            Store.change(a, JSONObject().put("wall", k))
                            val pv = getChildAt(0) as? ImageView
                            shots.execute { val b = thumb(a, k, w); a.runOnUiThread { if (b != null) pv?.setImageBitmap(b) } }
                        }
                        else if (c.optString("wevery") == "off" || c.optString("wall") == HomeConfig.WEB) Store.change(a, JSONObject().put("wall", k))   // one choice; leaving the page, the set starts again from this one (clean() keeps the page alone)
                        else {                                                                                      // a set: a tile in or out, never the last one out
                            val s = c.getJSONArray("walls"); val now = List(s.length()) { s.getString(it) }
                            val next = if (k in now) now - k else now + k
                            if (next.isNotEmpty()) Store.change(a, JSONObject().put("walls", org.json.JSONArray(next)))
                        }
                        markAll()
                    }
                    // a photo sent from a phone: hold OK to delete it, after a question (the same as the phone's ✕: HomeReceiver.drop)
                    if (HomeConfig.isPhoto(k) || HomeConfig.isVideo(k)) setOnLongClickListener {
                        android.app.AlertDialog.Builder(a, R.style.Menu).setTitle(if (HomeConfig.isVideo(k)) R.string.video_del_q else R.string.photo_del_q).setMessage(R.string.photo_del_note)
                            .setPositiveButton(R.string.photo_del) { _, _ ->
                                if (HomeConfig.isVideo(k)) {
                                    // the library keeps what the setting (or a theme) still shows: said, not silently kept
                                    if (!Videos.delete(a, k, Store.get(a))) { android.widget.Toast.makeText(a, R.string.video_inuse, android.widget.Toast.LENGTH_LONG).show(); return@setPositiveButton }
                                    Store.change(a, JSONObject())
                                } else if (Videos.kept(k)) { android.widget.Toast.makeText(a, R.string.photo_inuse, android.widget.Toast.LENGTH_LONG).show(); return@setPositiveButton }
                                else HomeApi.drop(a, k)
                                thumbs.keys.removeAll { it.startsWith("$k:") }
                                // the focus to its neighbour: the hidden tile's focus fell to the panel's first control, far up
                                val at = tiles.indexOfFirst { it.first == k }
                                val near = tiles.getOrNull(at + 1)?.second ?: tiles.getOrNull(at - 1)?.second
                                (parent as? View)?.visibility = View.GONE
                                tiles.removeAll { it.first == k }
                                markAll()
                                near?.requestFocus()
                            }
                            .setNegativeButton(android.R.string.cancel, null).show()
                        true
                    }
                }
                if (k != ADD) tiles.add(k to t)
                cell.addView(t, LinearLayout.LayoutParams(w, w * 9 / 16))
                cell.addView(label(if (k == ADD) a.getString(R.string.wall_add) else Suggest.byKey(k)?.name(a.resources.locale0().language) ?: wallName(a, k), 12f, DIM).apply { gravity = Gravity.CENTER; maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END },
                    LinearLayout.LayoutParams(w, -2).apply { topMargin = dp(5) })
                row!!.addView(cell, LinearLayout.LayoutParams(w, -2).apply { if (i % cols > 0) leftMargin = gap })
            }
            }
            val videos = keys.filter { HomeConfig.isVideo(it) }
            val online = keys.filter { it == HomeConfig.BING || it == HomeConfig.WEB }
            val photos = keys.filter { HomeConfig.isPhoto(it) }
            val scenes = keys.filter { it in HomeConfig.ART }
            val colours = keys.filter { it !in online && it !in photos && it !in videos && it !in scenes }
            fun selectAll(list: List<String>) {
                val group = { list.filter { k -> tiles.any { it.first == k } } }                  // a photo deleted meanwhile is not in it
                val p = a.pill(a.getString(R.string.wall_all), 13f) {
                    val c = Store.get(a); if (c.optString("wevery") == "off") return@pill
                    val web = c.optString("wall") == HomeConfig.WEB           // a web page is the whole set alone: leaving it, the set starts from the group
                    val (next, full) = HomeConfig.wallsAll(if (web) emptyList() else c.getJSONArray("walls").let { s -> List(s.length()) { s.getString(it) } }, group())
                    Store.change(a, JSONObject().put("walls", org.json.JSONArray(next)).also { if (web) it.put("wall", next.first()) })
                    if (full) android.widget.Toast.makeText(a, a.getString(R.string.wall_full, HomeConfig.WALLS_MAX), android.widget.Toast.LENGTH_LONG).show()
                    markAll()
                }
                col.addView(p, LinearLayout.LayoutParams(-2, dp(40)).apply { bottomMargin = dp(12) })
                alls.add(group to p)
            }
            fun part(title: Int, list: List<String>, more: () -> Unit = {}) {
                if (list.isEmpty()) return
                section(a.getString(title)); selectAll(list); wallRows(list); more()
            }
            // the person's own photos first (the + cell is always there), then the pages (Bing, a page of their own, the site's live pages), then the site's pictures and videos
            section(a.getString(R.string.wall_h_photos)); if (photos.isNotEmpty()) selectAll(photos); wallRows(listOf(ADD) + photos)
            val onBox = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false }
            col.addView(onBox, LinearLayout.LayoutParams(-1, -2))
            // the site's suggestions (Suggest): drawn from the list kept, again when a newer one comes while the page is open
            val sugBox = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false }
            col.addView(sugBox, LinearLayout.LayoutParams(-1, -2))
            fun sugFill() {
                val pages = Suggest.items.filter { it.kind == "page" }.map { it.key }          // a page is a web page: beside Bing, not among the pictures
                val list = Suggest.items.filter { it.kind != "page" }.map { it.key }
                tiles.removeAll { it.first.startsWith(Suggest.PREFIX) || it.first in online }; onBox.removeAllViews(); sugBox.removeAllViews(); alls.removeAll { it.second.parent == null }   // the old "Select all" went with its rows
                val was = col
                col = onBox
                if (online.isNotEmpty() || pages.isNotEmpty()) { section(a.getString(R.string.wall_h_online)); wallRows(online + pages) }
                col = sugBox
                if (list.isNotEmpty()) {
                    section(a.getString(R.string.wall_h_suggest)); selectAll(list); wallRows(list)   // each is a wall of its own ("sug:<id>"): in the set with the person's photos
                    col.addView(label(a.getString(R.string.sug_note), 12f, DIM), LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(8) })
                }
                col = was; markAll()
            }
            Suggest.onChange = { a.runOnUiThread { if (a.isDestroyed) return@runOnUiThread; if (!dialog.isShowing || (sugBox.findFocus() == null && onBox.findFocus() == null)) sugFill() } }   // never under the person's focus
            Suggest.load(a, 3600_000L)                                        // the kept list first (a fresh process has none); a list an hour old is asked again, as Themes: a day's wait hid new slideshows
            sugFill()
            part(R.string.wall_h_videos, videos) {
                // a video or GIF background (HomeConfig vfps / vres; no sound: a wall is a picture, the user 2026-10-27): frame rate and size for the NEXT upload, which is made on a phone through the QR above
                col.addView(View(a), LinearLayout.LayoutParams(1, dp(10)))
                tile(R.drawable.ic_play, a.getString(R.string.v_fps), null, "vfps", HomeConfig.VFPS.map { it to if (it.isEmpty()) a.getString(R.string.v_orig) else a.getString(R.string.v_fps_n, it.toInt()) })
                tile(R.drawable.ic_image, a.getString(R.string.v_res), null, "vres", HomeConfig.VRES.map { it to if (it.isEmpty()) a.getString(R.string.v_res_screen) else "${it}p" })
            }
            part(R.string.wall_h_scenes, scenes)
            part(R.string.wall_h_colours, colours) {
                col.addView(View(a), LinearLayout.LayoutParams(1, dp(10)))
                tile(R.drawable.ic_contrast, a.getString(R.string.own_edit), null, "wcol", listOf("" to a.getString(R.string.own_edit_sub)))
            }
            markAll(); markEvery()
            conf.takeIf { it.optString("wevery") != "off" }?.optString("wall")?.let { now -> tiles.firstOrNull { it.first == now }?.let { t -> groups[1].start = { t.second } } }   // rotating: the page opens on the one on screen
            if (keys.any { HomeConfig.isPhoto(it) || HomeConfig.isVideo(it) }) col.addView(label(a.getString(R.string.photo_del_hint), 12f, DIM), LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(10) })
        }
        groups[2].fill = {
            col.addView(label(a.getString(R.string.sec_head).uppercase(), 12f, DIM).apply { letterSpacing = 0.12f }, LinearLayout.LayoutParams(-2, -2).apply { bottomMargin = dp(2) })   // the two header lines, each with its own type: blocks, or the two sets of tiles read as one
            tile(R.drawable.ic_timer, a.getString(R.string.clock24), null, "clock24")
            tile(R.drawable.ic_message, a.getString(R.string.greet), null, "greet")
            // its words (HomeConfig "gstyle"): typed here with the TV's keyboard, or on a phone (Home settings)
            fun field(key: String, max: Int, hint: Int) = dev.tvremote.tvui.TvField(a).apply {
                Font.on(this); textSize = 15f; setTextColor(Color.WHITE); setHintTextColor(DIM); this.hint = a.getString(hint)
                isSingleLine = true; filters = arrayOf(android.text.InputFilter.LengthFilter(max))
                imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE or android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
                setText(conf.optString(key)); setPadding(dp(14), dp(12), dp(14), dp(12))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                    addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                }
                done = { Store.change(a, JSONObject().put(key, text.toString().trim())) }
            }
            val gname = field("gname", HomeConfig.GNAME_MAX, R.string.gname_hint); val gtext = field("gtext", HomeConfig.GTEXT_MAX, R.string.gtext_hint)
            fun says(k: String) = a.getString(when (k) { "name" -> R.string.gstyle_name; "own" -> R.string.gstyle_own; "date" -> R.string.gstyle_date; "lunar" -> R.string.gstyle_lunar; else -> R.string.gstyle_time })
            // each header line's type (HomeConfig.HEAD_TYPE / HEAD_FLAGS): own text with {date} {lunar} … is easier typed on a phone
            fun type(w: String) {
                tile(R.drawable.ic_type, a.getString(R.string.h_size), null, w + "size", HomeConfig.HEAD_SIZES.map { it to a.getString(when (it) { "s" -> R.string.h_s; "l" -> R.string.h_l; else -> R.string.h_m }) })
                tile(R.drawable.ic_contrast, a.getString(R.string.h_color), null, w + "color", HomeConfig.HEAD_COLORS.map { it to a.getString(when (it) { "dim" -> R.string.h_dim; "red" -> R.string.h_red; else -> R.string.h_white }) })
                tile(R.drawable.ic_type, a.getString(R.string.h_bold), null, w + "bold")
                tile(R.drawable.ic_type, a.getString(R.string.h_italic), null, w + "italic")
                tile(R.drawable.ic_type, a.getString(R.string.h_caps), null, w + "caps")
            }
            val dtext = field("dtext", HomeConfig.GTEXT_MAX, R.string.dtext_hint)
            fun words() { val st = Store.get(a).optString("gstyle"); gname.visibility = if (st == "name") View.VISIBLE else View.GONE; gtext.visibility = if (st == "own") View.VISIBLE else View.GONE
                dtext.visibility = if (Store.get(a).optString("dstyle") == "own") View.VISIBLE else View.GONE }
            // each line a row that opens its own rows under it (the user, 2026-10-27: twelve rows in a column read as one long list)
            fun fold(icon: Int, title: Int, w: String, fill: () -> Unit) {
                val box = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; visibility = View.GONE; setPadding(dp(18), 0, 0, 0) }
                val line = label("", 12f, DIM).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END }
                val arrow = ImageView(a).apply { setImageResource(R.drawable.ic_down); imageTintList = ColorStateList.valueOf(DIM) }
                fun say() { val c = Store.get(a); line.text = listOf(says(c.optString(w + "style").ifEmpty { if (w == "d") "date" else HomeConfig.GSTYLES[0] }),
                    a.getString(when (c.optString(w + "size")) { "s" -> R.string.h_s; "l" -> R.string.h_l; else -> R.string.h_m })).joinToString(" · ") }
                col.addView(LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(14), dp(12), dp(14), dp(12))
                    background = StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                        addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                    }
                    addView(ImageView(a).apply { setImageResource(icon); imageTintList = ColorStateList.valueOf(ACCENT) }, LinearLayout.LayoutParams(dp(26), dp(26)))
                    addView(LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(label(a.getString(title), 15f, Color.WHITE))
                        addView(line)
                    }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                    addView(arrow, LinearLayout.LayoutParams(dp(22), dp(22)))
                    setOnClickListener { val open = box.visibility != View.VISIBLE; box.visibility = if (open) View.VISIBLE else View.GONE; arrow.rotation = if (open) 180f else 0f; say()
                        if (open) box.post { box.requestRectangleOnScreen(android.graphics.Rect(0, 0, box.width, minOf(box.height, dp(240)))) } }   // its first rows in sight
                }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
                col.addView(box, LinearLayout.LayoutParams(-1, -2))
                val was = col; col = box; fill(); col = was
                say()
            }
            fold(R.drawable.ic_pen, R.string.gstyle, "g") {
                tile(R.drawable.ic_pen, a.getString(R.string.h_what), null, "gstyle", HomeConfig.GSTYLES.map { it to says(it) }, ::words)
                for (f in listOf(gname, gtext)) col.addView(f, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
                type("g")
            }
            fold(R.drawable.ic_calendar, R.string.dstyle, "d") {
                tile(R.drawable.ic_calendar, a.getString(R.string.h_what), null, "dstyle", HomeConfig.GSTYLES.filter { it != "name" }.map { it to says(it) }, ::words)
                col.addView(dtext, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
                type("d")
            }
            words()
            section(a.getString(R.string.g_sec_shown))                // nothing on the first screen is forced: each can go (HomeConfig.SHOWS)
            tile(R.drawable.ic_timer, a.getString(R.string.show_clock), null, "showClock")
            tile(R.drawable.ic_calendar, a.getString(R.string.show_date), null, "showDate")
            tile(R.drawable.ic_updown, a.getString(R.string.fix_head), null, "fixHead")   // default off (HomeConfig "fixHead")
            tile(R.drawable.ic_wifi, a.getString(R.string.show_net), null, "showNet")
            tile(R.drawable.ic_input, a.getString(R.string.show_inputs), null, "showInputs")   // default off (HomeConfig "showInputs")
            tile(R.drawable.ic_settings, a.getString(R.string.show_gear), null, "showGear")
            tile(R.drawable.ic_plus, a.getString(R.string.show_add), null, "showAdd")
            tile(R.drawable.ic_download, a.getString(R.string.show_suggest), null, "showSuggest")
            tile(R.drawable.ic_play, a.getString(R.string.show_watch), null, "showWatch")
            tile(R.drawable.ic_input, a.getString(R.string.show_infold), null, "infold")   // default off (HomeConfig "infold")
            tile(R.drawable.ic_updown, a.getString(R.string.watch_at), null, "watchAt", HomeConfig.WATCH_AT.map { it to a.getString(when (it) { "top" -> R.string.watch_at_top; "under1" -> R.string.watch_at_under1; "tiles" -> R.string.watch_at_tiles; else -> R.string.watch_at_bottom }) })
            section(a.getString(R.string.g_sec_motion))
            tile(R.drawable.ic_sparkle, a.getString(R.string.motion), null, "anim")
            tile(R.drawable.ic_sparkle, a.getString(R.string.c_motion), null, "motion",
                listOf("" to a.getString(R.string.c_motion_auto), "calm" to a.getString(R.string.c_motion_calm), "full" to a.getString(R.string.c_motion_full)))
            tile(R.drawable.ic_eye, a.getString(R.string.c_focus), null, "focus",
                listOf("ring" to a.getString(R.string.c_focus_ring), "glass" to a.getString(R.string.c_focus_glass)))
            tile(R.drawable.ic_apps, a.getString(R.string.c_tstyle), null, "tstyle",
                HomeConfig.TSTYLES.map { it to a.getString(when (it) { "icon" -> R.string.c_tstyle_icon; "glass" -> R.string.c_tstyle_glass; else -> R.string.c_tstyle_banner }) })
            tile(R.drawable.ic_sparkle, a.getString(R.string.c_accent), null, "accent",
                listOf("" to a.getString(R.string.c_accent_none)) + HomeConfig.ACCENTS.keys.map { it to a.getString(a.resources.getIdentifier("c_accent_$it", "string", a.packageName).takeIf { id -> id != 0 } ?: R.string.c_accent_none) })
            section(a.getString(R.string.g_sec_grid))
            var fit = {}
            tile(R.drawable.ic_apps, a.getString(R.string.c_layout), null, "layout", HomeConfig.LAYOUTS.map { it to a.getString(when (it) { "left" -> R.string.c_layout_left; "right" -> R.string.c_layout_right; "shelf" -> R.string.c_layout_shelf; "clock" -> R.string.c_layout_clock; else -> R.string.c_layout_grid }) }, then = { fit() })
            tile(R.drawable.ic_apps, a.getString(R.string.c_cols), null, "cols", (HomeConfig.COLS_MIN..HomeConfig.COLS_MAX).map { "$it" to "$it" })
            val side = { Store.get(a).optString("wplace") in listOf("left", "right") }
            tile(R.drawable.ic_apps, a.getString(R.string.c_tgap), null, "tgap",
                HomeConfig.TGAPS.map { it to a.getString(when (it) { "tight" -> R.string.c_tgap_tight; "wide" -> R.string.c_tgap_wide; else -> R.string.c_tgap_normal }) })   // the gap between tiles, default normal
            val heightTile = tile(R.drawable.ic_updown, a.getString(R.string.c_wheight), null, "wheight",
                HomeConfig.WHEIGHTS.map { it to a.getString(when (it) { "compact" -> R.string.c_wheight_compact; "tall" -> R.string.c_wheight_tall; else -> R.string.c_wheight_normal }) }).apply { visibility = if (side()) View.GONE else View.VISIBLE }   // beside a column the widgets have no height to give
            val rowsTile = tile(R.drawable.ic_updown, a.getString(R.string.c_rows), null, "rows")
            val centerTile = tile(R.drawable.ic_apps, a.getString(R.string.c_center), null, "center")   // a short row in the middle, default off
            fit = {                                                   // a setting that would do nothing now is not offered
                val lay = Store.get(a).optString("layout"); val block = HomeConfig.block(lay)
                heightTile.visibility = if (side()) View.GONE else View.VISIBLE
                rowsTile.visibility = if (side() || block || lay == "shelf") View.GONE else View.VISIBLE   // every row shows there
                centerTile.visibility = if (block || lay == "shelf") View.GONE else View.VISIBLE
            }
            fit()
            tile(R.drawable.ic_updown, a.getString(R.string.c_wplace), null, "wplace", HomeConfig.WPLACES.map { it to a.getString(when (it) { "left" -> R.string.c_wplace_left; "right" -> R.string.c_wplace_right; "top2" -> R.string.c_wplace_top2; else -> R.string.c_wplace_top }) }, then = { fit() })   // where the widgets sit, default top
            section(a.getString(R.string.g_sec_edit))
            val doors = launchPage(a, col, ::glass, ::label, gap, quick = false)
            doors.getOrNull(doorAt)?.let { v -> groups[2].start = { v } }; doorAt = -1   // come back from a door: on it
            tile(R.drawable.ic_lock, a.getString(R.string.show_lock_layout), null, "lockLayout")   // the PIN before the layout changes, default off (HomeConfig "lockLayout")
        }
        groups[3].fill = {
            val preview = PackGlyph(a)
            // the result first, where it is seen as the widgets below change (at the end it took scrolling past every widget)
            col.addView(label(a.getString(R.string.w_layout).uppercase(), 12f, DIM).apply { letterSpacing = 0.12f }, LinearLayout.LayoutParams(-2, -2).apply { bottomMargin = dp(10) })
            col.addView(preview, LinearLayout.LayoutParams(-1, (64 * a.resources.displayMetrics.density).toInt()).apply { bottomMargin = dp(16) })
            widgetRows(a, col, gap, ::glass, ::label, preview)
            val note = conf.optString("note")
            if (note.isNotEmpty()) {                                       // written on the phone; here it can only be taken down
                val sub = label(a.getString(R.string.c_note_clear), 12f, DIM).apply { maxLines = 1 }
                col.addView(LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(14), dp(12), dp(14), dp(12))
                    background = StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                        addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                    }
                    addView(ImageView(a).apply { setImageResource(R.drawable.ic_message); imageTintList = ColorStateList.valueOf(0xFFFFD27A.toInt()) }, LinearLayout.LayoutParams(dp(26), dp(26)))
                    addView(LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(label(note, 15f, Color.WHITE).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
                        addView(sub)
                    }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener { Store.change(a, JSONObject().put("note", "")); sub.text = a.getString(R.string.c_note_gone); alpha = 0.6f }
                }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
            }
        }
        groups[4].fill = {
            tile(R.drawable.ic_moon, a.getString(R.string.dream), a.getString(R.string.dream_sub), "dream")
            tile(R.drawable.ic_clock, a.getString(R.string.dface), null, "dface", HomeConfig.DFACES.map { it to a.getString(when (it) { "modern" -> R.string.home_ov_modern; "digital" -> R.string.home_ov_digital; else -> R.string.dface_big }) })
            // photo slideshow (default off: the wallpaper and the clock as before); a folder needs the storage permission, asked here when no client granted it
            tile(R.drawable.ic_image, a.getString(R.string.dphoto), null, "dphoto", HomeConfig.DPHOTOS.map { it to a.getString(when (it) { "mine" -> R.string.dphoto_mine; "pictures" -> R.string.dphoto_pictures; "dcim" -> R.string.dphoto_dcim; "usb" -> R.string.dphoto_usb; else -> R.string.dphoto_off }) },
                then = { PhotoShow.ask(a, Store.get(a).optString("dphoto")) })
            tile(R.drawable.ic_clock, a.getString(R.string.dpclock), null, "dpclock")
            tile(R.drawable.ic_moon, a.getString(R.string.dlunar), a.getString(R.string.dlunar_sub), "dlunar")
            // dark hours (OLED care, default off): a switch, and when on the From and To tiles, OK opens a stepper (timeStepper)
            fun span() = HomeConfig.dark(Store.get(a).optString("ddark")).ifEmpty { null }?.split("-")
            fun setSpan(from: String, to: String) { Store.change(a, JSONObject().put("ddark", if (from == to) "" else "$from-$to")) }
            val halves = List(48) { "%02d:%02d".format(it / 2, it % 2 * 30).let { t -> t to t } }
            val darkBox = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL }
            tile(R.drawable.ic_moon, a.getString(R.string.ddark), null, "ddark_on", listOf("" to a.getString(R.string.w_off).replaceFirstChar { it.uppercase() }, "1" to a.getString(R.string.w_on).replaceFirstChar { it.uppercase() }),
                then = { darkBox.visibility = if (span() != null) View.VISIBLE else View.GONE },
                read = { if (span() != null) "1" else "" },
                write = { Store.change(a, JSONObject().put("ddark", if (it.isEmpty()) "" else HomeConfig.DARK_ON)) })
            val outer = col; col = darkBox
            for (end in listOf(false, true)) {
                val label = a.getString(if (end) R.string.ddark_to else R.string.ddark_from)
                tile(R.drawable.ic_clock, label, null, if (end) "ddark_to" else "ddark_from", halves, read = { (span() ?: HomeConfig.DARK_ON.split("-"))[if (end) 1 else 0] },
                    write = { v -> val s = span() ?: HomeConfig.DARK_ON.split("-"); if (end) setSpan(s[0], v) else setSpan(v, s[1]) })
            }
            col = outer
            darkBox.visibility = if (span() != null) View.VISIBLE else View.GONE
            col.addView(darkBox, LinearLayout.LayoutParams(-1, -2).apply { if (col.childCount > 0) topMargin = gap })
            tile(R.drawable.ic_eye, a.getString(R.string.show_shift), null, "shift")   // burn-in care, default off (HomeConfig "shift")
        }
        groups[5].fill = {
            launchPage(a, col, ::glass, ::label, gap, quick = true)
            tile(R.drawable.ic_home, a.getString(R.string.show_homebar), null, "homebar")   // with the remote keys it changes; Home over an app shows the bar, default off (HomeConfig "homebar")
        }
        groups[6].fill = {
            // another launcher as the home screen: TV Home has no ADB to turn the TV's own one off (without that Home goes on landing on it,
            // a BRAVIA on Android 9), so TV Setup's picker does it, opened on that screen; without TV Setup the row says how to get it
            val setup = a.packageManager.getLaunchIntentForPackage("dev.tvremote.setup")?.putExtra("open", "launchers")
            col.addView(LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                setPadding(dp(14), dp(12), dp(14), dp(12))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                    addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                }
                addView(ImageView(a).apply { setImageResource(R.drawable.ic_home); imageTintList = ColorStateList.valueOf(Color.WHITE) }, LinearLayout.LayoutParams(dp(26), dp(26)))
                addView(LinearLayout(a).apply {
                    orientation = LinearLayout.VERTICAL
                    addView(label(a.getString(R.string.c_home_screen), 15f, Color.WHITE))
                    addView(label(if (setup != null) a.getString(R.string.c_home_screen_sub) else a.getString(R.string.c_home_screen_need, HomeActivity.SETUP_CODE), 12f, DIM))
                }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                setOnClickListener {
                    val go = setup ?: a.packageManager.getLaunchIntentForPackage("com.esaba.downloader") ?: return@setOnClickListener
                    try { a.startActivity(go.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)); dialog.dismiss() } catch (e: Exception) { }
                }
            }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
            // Language: a row that opens the list (groups[7]), the one in use under its name
            col.addView(LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                setPadding(dp(14), dp(12), dp(14), dp(12))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                    addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                }
                addView(ImageView(a).apply { setImageResource(R.drawable.ic_globe); imageTintList = ColorStateList.valueOf(ACCENT) }, LinearLayout.LayoutParams(dp(26), dp(26)))
                addView(LinearLayout(a).apply {
                    orientation = LinearLayout.VERTICAL
                    addView(label(a.getString(R.string.c_lang), 15f, Color.WHITE))
                    addView(label(langName(a, Store.get(a)), 12f, DIM))
                }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                addView(ImageView(a).apply { setImageResource(R.drawable.ic_right); imageTintList = ColorStateList.valueOf(DIM) }, LinearLayout.LayoutParams(dp(22), dp(22)))
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                setOnClickListener { openLang() }
            }.also { langRow = it }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
        }
        groups[7].fill = {
            // every language at once, each in its own words, the one in use ticked: one tile stepping through them hid which
            // there were, and each press built Home again before the next could be seen
            val sys = Lang.tv()
            val now = Store.get(a).optString("lang")
            for ((k, name) in (listOf("" to a.getString(R.string.c_lang_tv)) + dev.tvremote.i18n.Langs.NAMES.toList())) {
                val row = LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(16), dp(13), dp(16), dp(13))
                    background = TvGlass.rowBg(a, 16)
                    addView(LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(label(name, 16f, Color.WHITE))
                        if (k.isEmpty()) addView(label(sys.getDisplayLanguage(sys).replaceFirstChar { it.uppercase() }, 12f, DIM))   // which one that is now
                    }, LinearLayout.LayoutParams(0, -2, 1f))
                    if (k == now) { val (iv, sz) = icon(R.drawable.ic_check, ACCENT, dp(20)); addView(iv, LinearLayout.LayoutParams(sz, sz)) }
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener { if (k != Store.get(a).optString("lang")) Store.change(a, JSONObject().put("lang", k)) }   // Home is built again in it
                }
                if (k == now) groups[7].start = { row }
                col.addView(row, LinearLayout.LayoutParams(-1, -2).apply { if (col.childCount > 0) topMargin = dp(8) })
            }
        }
        groups[8].fill = {
            // profiles (HomeConfig "profiles"): OK switches, hold OK / Menu on one renames, shows its limits note, deletes; two rows add one
            val c = Store.get(a)
            fun redo() {                                                // drawn again as it is now, the focus on the row it was on
                val g = groups[8]; val at = (0 until g.col.childCount).firstOrNull { g.col.getChildAt(it).hasFocus() } ?: 0
                g.col.removeAllViews(); g.last = null; g.start = null; conf = Store.get(a); col = g.col; g.made?.invoke(); g.seen = Store.stamp(a)
                (g.col.getChildAt(minOf(at, g.col.childCount - 1)).takeIf { it.isFocusable } ?: firstFocusable(g.col))?.requestFocus()
            }
            fun row(ic: Int, title: String, sub: String?, tick: Boolean, act: () -> Unit, more: (() -> Unit)? = null) {
                val r = LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(16), dp(13), dp(16), dp(13))
                    background = TvGlass.rowBg(a, 16)
                    addView(icon(ic, Color.WHITE, dp(22)).first, LinearLayout.LayoutParams(dp(22), dp(22)))
                    addView(LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(label(title, 16f, Color.WHITE).apply { maxLines = 1 })
                        if (sub != null) addView(label(sub, 12f, DIM))
                    }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                    if (tick) { val (iv, sz) = icon(R.drawable.ic_check, ACCENT, dp(20)); addView(iv, LinearLayout.LayoutParams(sz, sz)) }
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener { act() }
                    if (more != null) {
                        setOnLongClickListener { more(); true }
                        setOnKeyListener { _, code, e -> if (code == android.view.KeyEvent.KEYCODE_MENU && e.action == android.view.KeyEvent.ACTION_DOWN) { more(); true } else false }
                    }
                }
                col.addView(r, LinearLayout.LayoutParams(-1, -2).apply { if (col.childCount > 0) topMargin = dp(8) })
            }
            val list = Profiles.list(c); val now = Profiles.on(c)
            if (list.isEmpty()) col.addView(label(a.getString(R.string.pf_none), 14f, DIM))
            for (p in list) row(R.drawable.ic_user, p.name, if (ProfileLimits.limited(a, p.id)) a.getString(R.string.pf_limited) else null, p.id == now?.id,
                { if (p.id != now?.id) { Profiles.change(a, JSONObject().put("switch", p.id)); redo() } }, { Profiles.more(a, p) { redo() } })
            if (list.isNotEmpty()) col.addView(label(a.getString(R.string.pf_hint), 12f, DIM), LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(10) })
            row(R.drawable.ic_plus, a.getString(R.string.pf_add_copy), null, false, { Profiles.add(a, empty = false) { redo() } })
            row(R.drawable.ic_plus, a.getString(R.string.pf_add_empty), null, false, { Profiles.add(a, empty = true) { redo() } })
        }
        fun build(g: Group) {
            val f = g.fill ?: return
            g.fill = null; g.made = f; conf = Store.get(a); col = g.col   // as it is now: another page may have changed it
            f()
            g.seen = Store.stamp(a)
            // laid out now, hidden, not in the slide's first frame: the backgrounds page's ~1100 views made it a 117 ms frame on the FPT box
            if (g.page.visibility == View.GONE) g.page.visibility = View.INVISIBLE
        }
        // a page made earlier and changed by another page since (a theme applied: the widgets page still
        // listed the widgets before it while its preview, read live, was empty) is made again as it is now
        fun fresh(g: Group) {
            val f = g.made ?: return
            if (Store.stamp(a) == g.seen) return
            val now = Store.get(a)
            g.col.removeAllViews(); g.last = null; g.start = null
            conf = now; col = g.col
            f()
            g.seen = Store.stamp(a)
        }
        // a page is made when its row has held the focus a moment (the one about to be opened), not all seven when the panel opens:
        // those were ~1300 views and +16 MB on the FPT box, and their making took the CPU from the first keys
        var moved = false                                             // the first row's focus at opening is not a choice: Themes' pictures cost ~0.4 s of CPU
        fun soon(g: Group, row: View) { if (g.fill != null && moved) row.postDelayed({ if (row.isFocused && dialog.isShowing) build(g) }, 250) }

        // the first level: a row per group (its icon in a tinted chip, the name, what it is set to now) and the way out
        top.addView(LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL; setPadding(dp(4), 0, 0, 0)
            addView(label(a.getString(R.string.customize), 20f, Color.WHITE).apply { typeface = Font.bold })
            addView(label(a.getString(R.string.c_sub), 12f, TvGlass.HINT))
        })
        val topScroll = TvScroll(a).apply { isVerticalScrollBarEnabled = false; clipChildren = false; addView(top) }
        val stack = FrameLayout(a).apply { clipChildren = false }
        stack.addView(topScroll, FrameLayout.LayoutParams(-1, -1))
        var cur: Group? = null                                         // the page open, null on the first level
        var keepDim = false                                            // a dialog over this one dims Home itself: see the focus listener
        var gen = 0                                                    // a slide that was cut short by the next one does not finish its hiding
        val shift = panelW / 6f
        var still = at != null                                        // reopened on a page: it is simply there
        fun slides() = !still && Motion.on && !Motion.calm                       // calm and off: the page is simply there
        fun refresh() { val c = Store.get(a); for (g in groups) g.sum?.text = summary(a, g.key, c) }   // one read: ~7 ms each on the FPT box
        fun enter(g: Group) {
            build(g); fresh(g)
            val up = g.parent
            if (up != null) {                                          // a page under another (the language list under System)
                if (cur !== up) { build(up); up.last = langRow }       // opened straight at it (Home rebuilt in the new language): Back still goes up
                if (cur === up) {
                    up.last = up.page.findFocus()
                    cur = g; ++gen
                    up.page.animate().cancel(); up.page.visibility = View.INVISIBLE
                    g.page.animate().cancel(); g.page.translationX = 0f; g.page.alpha = 1f; g.page.visibility = View.VISIBLE
                    (g.last?.takeIf { it.isShown } ?: g.start?.invoke() ?: firstFocusable(g.col))?.requestFocus()
                    return
                }
            }
            cur = g; val n = ++gen
            // a page whose change shows on Home (background, veil, look, layout, widgets) lifts the dim: it is seen as it is
            if (g.key in PREVIEW) dialog.window?.setDimAmount(0f)
            topScroll.animate().cancel(); g.page.animate().cancel()
            topScroll.descendantFocusability = ViewGroup.FOCUS_BLOCK_DESCENDANTS   // while it fades the keys already belong to the page
            g.page.visibility = View.VISIBLE
            (g.last?.takeIf { it.isShown } ?: g.start?.invoke() ?: firstFocusable(g.col))?.requestFocus()
            if (slides()) {
                g.page.translationX = shift; g.page.alpha = 0f
                g.page.animate().translationX(0f).alpha(1f).setDuration(Motion.ms(120)).setInterpolator(Motion.glide).withLayer().start()
                topScroll.animate().translationX(-shift / 2).alpha(0f).setDuration(Motion.ms(120)).setInterpolator(Motion.glide).withLayer()
                    .withEndAction { if (n == gen) topScroll.visibility = View.GONE }.start()
            } else { g.page.translationX = 0f; g.page.alpha = 1f; topScroll.visibility = View.GONE }
        }
        fun leave(): Boolean {
            val g = cur ?: return false
            g.parent?.let { up ->                                      // one level up, not to the first
                g.last = g.page.findFocus(); cur = up; ++gen
                g.page.animate().cancel(); g.page.visibility = View.INVISIBLE
                up.page.animate().cancel(); up.page.translationX = 0f; up.page.alpha = 1f; up.page.visibility = View.VISIBLE
                (langRow?.takeIf { it.isShown } ?: firstFocusable(up.col))?.requestFocus()
                return true
            }
            cur = null; val n = ++gen
            dialog.window?.setDimAmount(Drop.MENU_DIM)
            g.last = g.page.findFocus()
            g.seen = Store.stamp(a)                                    // its own changes are already on it
            topScroll.animate().cancel(); g.page.animate().cancel()
            topScroll.visibility = View.VISIBLE; topScroll.descendantFocusability = ViewGroup.FOCUS_AFTER_DESCENDANTS
            refresh()
            g.row?.requestFocus()                                      // back on the group just left
            if (slides()) {
                topScroll.translationX = -shift / 2; topScroll.alpha = 0f
                topScroll.animate().translationX(0f).alpha(1f).setDuration(Motion.ms(120)).setInterpolator(Motion.glide).withLayer().start()
                g.page.animate().translationX(shift).alpha(0f).setDuration(Motion.ms(120)).setInterpolator(Motion.glide).withLayer()
                    .withEndAction { if (n == gen) g.page.visibility = View.INVISIBLE }.start()
            } else { topScroll.translationX = 0f; topScroll.alpha = 1f; g.page.visibility = View.INVISIBLE }
            return true
        }
        stepBack = ::leave
        openLang = { enter(groups[7]) }
        for (g in groups) {
            val chevron = ImageView(a).apply { setImageResource(R.drawable.ic_right); imageTintList = ColorStateList.valueOf(DIM) }
            g.sum = label("", 12f, TvGlass.HINT).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END }
            val row = LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                setPadding(dp(14), dp(12), dp(14), dp(12))
                background = TvGlass.rowBg(a, 16)
                addView(icon(g.icon, Color.WHITE, dp(26)).first, LinearLayout.LayoutParams(dp(26), dp(26)))
                addView(LinearLayout(a).apply {
                    orientation = LinearLayout.VERTICAL
                    addView(label(a.getString(g.name), 15f, Color.WHITE).apply { maxLines = 1 })
                    addView(g.sum!!)
                }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                addView(chevron, LinearLayout.LayoutParams(dp(22), dp(22)))
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f); chevron.imageTintList = ColorStateList.valueOf(if (f) Color.WHITE else DIM); if (f) soon(g, v) }
                setOnClickListener { enter(g) }
                setOnKeyListener { _, code, e -> if (code == android.view.KeyEvent.KEYCODE_DPAD_RIGHT && e.action == android.view.KeyEvent.ACTION_DOWN) { enter(g); true } else false }
            }
            g.row = row
            if (g.parent == null) top.addView(row, LinearLayout.LayoutParams(-1, -2).apply { topMargin = if (g === groups[0]) dp(16) else dp(8) })
            // the page: a way back as its head ("‹ name"), then the controls
            g.head = LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                contentDescription = a.getString(R.string.g_back)
                setPadding(dp(10), dp(8), dp(16), dp(8))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, TvGlass.ROW_FOCUS, Color.WHITE))
                    addState(intArrayOf(), GradientDrawable().apply { setColor(Color.TRANSPARENT) })
                }
                addView(ImageView(a).apply { setImageResource(R.drawable.ic_left); imageTintList = ColorStateList.valueOf(Color.WHITE) }, LinearLayout.LayoutParams(dp(24), dp(24)))
                addView(label(a.getString(g.name), 20f, Color.WHITE).apply { typeface = Font.medium }, LinearLayout.LayoutParams(-2, -2).apply { leftMargin = dp(8) })
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                setOnClickListener { leave() }
            }
            g.page.addView(g.head, LinearLayout.LayoutParams(-2, -2).apply { setMargins(dp(18), dp(20), 0, dp(4)) })
            g.page.addView(g.scroll, LinearLayout.LayoutParams(-1, 0, 1f))
            stack.addView(g.page, FrameLayout.LayoutParams(-1, -1))
        }
        refresh()
        // one QR for every setting: the same page as TV Setup's settings, served by TV Home itself (ManageServer)
        top.addView(LinearLayout(a).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = TvGlass.rowBg(a, 16)
            addView(icon(R.drawable.ic_qr, Color.WHITE, dp(26)).first, LinearLayout.LayoutParams(dp(26), dp(26)))
            addView(LinearLayout(a).apply {
                orientation = LinearLayout.VERTICAL
                addView(label(a.getString(R.string.mg_row), 15f, Color.WHITE).apply { maxLines = 1 })
                addView(label(a.getString(R.string.mg_row_sub), 12f, TvGlass.HINT).apply { maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END })
            }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
            onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
            setOnClickListener { keepDim = true; PhotoScreen.show(a) { dialog.dismiss() } }
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })
        // Telegram: a plain row (TV Setup is asked only once it is opened, so Customize stays light); without TV Setup the screen says how to get it
        top.addView(LinearLayout(a).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = TvGlass.rowBg(a, 16)
            addView(icon(R.drawable.ic_send, Color.WHITE, dp(26)).first, LinearLayout.LayoutParams(dp(26), dp(26)))
            addView(LinearLayout(a).apply {
                orientation = LinearLayout.VERTICAL
                addView(label(a.getString(R.string.tg_row), 15f, Color.WHITE).apply { maxLines = 1 })
                addView(label(a.getString(R.string.tg_row_sub), 12f, TvGlass.HINT).apply { maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END })
            }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
            onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
            setOnClickListener { keepDim = true; TelegramScreen.show(a) }
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })
        val done = Font.on(TextView(a)).apply {
            text = a.getString(R.string.done); textSize = 16f; setTextColor(0xFF111318.toInt()); gravity = Gravity.CENTER
            typeface = Font.medium
            isFocusable = true; isClickable = true; setPadding(dp(28), dp(11), dp(28), dp(11))
            background = StateListDrawable().apply {
                addState(intArrayOf(android.R.attr.state_focused), GradientDrawable().apply { cornerRadius = dp(24).toFloat(); setColor(Color.WHITE) })
                addState(intArrayOf(), GradientDrawable().apply { cornerRadius = dp(24).toFloat(); setColor(0xFFB8C7E6.toInt()) })
            }
            onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
            setOnClickListener { dialog.dismiss() }
        }
        top.addView(done, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(16) })

        val panel = object : FrameLayout(a) {
            // Left from a control with nothing to its left, on a page: back to the first level (a held key does it once)
            override fun dispatchKeyEvent(e: android.view.KeyEvent): Boolean = dev.tvremote.tvui.MoveSound.around(this, e) { handKey(e) }
            private fun handKey(e: android.view.KeyEvent): Boolean {
                if (cur != null && e.keyCode == android.view.KeyEvent.KEYCODE_DPAD_LEFT && !dev.tvremote.tvui.TvField.soft(e)) {   // the keyboard's ◀: the field's caret

                    val f = findFocus()
                    if (f == null) { if (e.action == android.view.KeyEvent.ACTION_DOWN) cur?.let { g -> (firstFocusable(g.col) ?: g.page)?.requestFocus() }; return true }
                    val west = f.focusSearch(View.FOCUS_LEFT)
                    if (west == null || west === cur?.head) {                  // the head sits up-left of the first control: the way back, not a neighbour
                        if (e.action == android.view.KeyEvent.ACTION_DOWN && e.repeatCount == 0) leave(); return true
                    }
                }
                return super.dispatchKeyEvent(e)
            }
        }.apply {
            // solid: the home screen's text must not show through
            background = TvGlass.panelBg(a)
            // no clip and no fading edge: clipped to its corners it cost the FPT box ~10 ms a frame, the ScrollView's fading edge drew
            // the whole list into a layer every frame (55 ms a frame while a tile grew); the list stops 1 dp inside the border instead
            addView(stack, FrameLayout.LayoutParams(-1, -1).apply { setMargins(dp(1), dp(1), dp(1), dp(1)) })
        }
        val height = dm.heightPixels - 2 * edge
        dialog.setContentView(panel, ViewGroup.LayoutParams(panelW, height))
        dialog.window?.apply {
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(Color.TRANSPARENT))
            setLayout(panelW, height)
            setGravity(Gravity.END or Gravity.CENTER_VERTICAL)
            attributes = attributes.apply { x = edge }
            setDimAmount(Drop.MENU_DIM)                                     // as the menu it came from: no flash of light between them
            setWindowAnimations(0)                                     // its own slide below, or none when motion is off
        }
        // a window of its own on top (the app picker, quick keys, a stepper, a QR) takes the dim off: the stepper's Home is then seen as it is
        // A dialog with a dim of its own (Telegram, Manage from phone: [keepDim]) keeps it on: taken off, closing that dialog showed
        // Home undimmed for a frame or two before this window had the focus back (the dim flashed off and on)
        panel.viewTreeObserver.addOnWindowFocusChangeListener { has ->
            dialog.window?.setDimAmount(if ((has || keepDim) && cur?.key !in PREVIEW) Drop.MENU_DIM else 0f)
            if (has) keepDim = false
        }
        dialog.setOnShowListener {
            groups.firstOrNull { it.key == at }?.let { enter(it); still = false; slid = true; return@setOnShowListener }
            groups[0].row?.let {
                it.requestFocus()
            }
            moved = true
            if (Motion.on) {                                           // on a layer: drawn once, then only moved and faded (drawn each frame it took 40-57 ms on the FPT box)
                panel.animate().translationX(0f).alpha(1f).setDuration(130).setInterpolator(Motion.glide).withLayer().withEndAction {
                    slid = true; for ((v, b) in waiting) v.setImageBitmap(b); waiting.clear()
                }.start()
            }
        }
        return dialog to {
            refresh()                                                  // what changed since it was built (a phone, another panel)
            // before show: set in the show listener, the first frame had shown it in place. Here, not when built: motion may have changed since
            if (Motion.on && at == null) { panel.translationX = panelW / 3f; panel.alpha = 0f }
        }
    }

    /**
     * Doors: on Look, "Add to home screen" (the grid's own "+ Add" menu, [HomeActivity.addPanel]: one menu for it everywhere) and "Quick keys" ([QuickKeys]: 0-9, colour keys and the power-on app, each shown by the logo of its [Target]).
     * They replaced a row list here that could not show logos nor shortcuts. Lines under say what needs TV Setup.
     */
    private fun launchPage(a: Activity, col: LinearLayout, glass: (Int, Int, Int) -> GradientDrawable, label: (String, Float, Int) -> TextView, gap: Int, quick: Boolean): List<View> {
        val d = a.resources.displayMetrics.density
        val doors = ArrayList<View>()
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        fun door(icon: Int, title: String, sub: () -> String, open: () -> Unit) {
            val line = label(sub(), 12f, DIM).apply { maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END }
            col.addView(LinearLayout(a).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                setPadding(dp(14), dp(12), dp(14), dp(12))
                background = StateListDrawable().apply {
                    addState(intArrayOf(android.R.attr.state_focused), glass(16, DOOR_FOCUS, Color.WHITE))
                    addState(intArrayOf(), glass(16, DOOR_REST, DOOR_EDGE))
                }
                addView(ImageView(a).apply { setImageResource(icon); imageTintList = ColorStateList.valueOf(ACCENT) }, LinearLayout.LayoutParams(dp(26), dp(26)))
                addView(LinearLayout(a).apply {
                    orientation = LinearLayout.VERTICAL
                    addView(label(title, 15f, Color.WHITE).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
                    addView(line)
                }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                setOnClickListener { open() }
            }.also { doors.add(it) }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = gap })
        }
        if (!quick) door(R.drawable.ic_apps, a.getString(R.string.c_add_home), { a.getString(R.string.pk_grid_hint) }) {   // the same "+ Add" menu as the grid's tile (apps, folder, link, channels, live widgets): the bare grid picker lacked the half of it
            panelDialog?.dismiss(); onHome(a, HomeConfig.ADD) { it.addPanel(back = { backTo(it, 0) }) }
        }
        if (!quick) door(R.drawable.ic_pen, a.getString(R.string.el_edit), { a.getString(R.string.el_edit_sub) }) { panelDialog?.dismiss(); onHome(a, HomeConfig.EDIT) { it.edit(back = { backTo(it, 1) }) } }
        if (quick) door(R.drawable.ic_keyboard, a.getString(R.string.c_quickkeys), { a.getString(if (!Keys.setup(a)) R.string.k_need_setup else if (Keys.refused(a)) R.string.k_refused else R.string.k_everywhere) }) { QuickKeys.show(a) }
        return doors
    }

    /**
     * Back out of a door's screen (+ Add's first page, the edit mode) comes here: this panel again, on the door it went through.
     * One level only: the panel's own Back then goes Home as always (no history kept, so no loop); a job done there does not come back.
     */
    private var doorAt = -1
    private fun backTo(a: Activity, door: Int) { if (a.isFinishing || a.isDestroyed) return; doorAt = door; (a as? HomeActivity)?.customize("look") ?: show(a, "look") }

    /** [act] on Home itself; elsewhere (the screensaver's settings) Home is started with [action] for it ([HomeActivity.startAction]), never a copy of its screen. */
    fun onHome(a: Activity, action: String, act: (HomeActivity) -> Unit) {
        if (a is HomeActivity) { act(a); return }
        try { a.startActivity(Intent(a, HomeActivity::class.java).setAction(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)) } catch (e: Exception) { }
        a.finish()
    }

    /**
     * The layout lock goes ON only when TV Setup is new enough and has a PIN ([done] then); else a question says what is missing
     * (no PIN: OK opens TV Setup's lock card). Off needs nothing: this screen is behind the same lock.
     */
    private fun lockOn(a: Activity, done: () -> Unit) {
        Thread({
            val out = dev.tvremote.home.apps.SetupHand.control(a, "")
            a.runOnUiThread {
                if (a.isDestroyed) return@runOnUiThread
                if (out != null && out.has("home_open") && out.optBoolean("pin")) { Store.change(a, JSONObject().put("lockLayout", true)); done(); return@runOnUiThread }
                val noPin = out != null && out.has("home_open")
                android.app.AlertDialog.Builder(a, R.style.Menu).setMessage(if (noPin) R.string.lock_need_pin else R.string.lock_need_setup)
                    .setPositiveButton(R.string.ok) { _, _ -> if (noPin) Thread({ dev.tvremote.home.apps.SetupHand.control(a, "kids:setup") }, "home-lock-setup").apply { isDaemon = true }.start() }.showOnOk()
            }
        }, "home-lock").apply { isDaemon = true }.start()
    }

    /** The screensaver switch cannot write the setting (no WRITE_SECURE_SETTINGS yet; a phone or computer grants it): the system's own screen for it instead. */
    private fun systemDream(a: Activity) {
        val go = {
            try { a.startActivity(android.content.Intent(android.provider.Settings.ACTION_DREAM_SETTINGS)) }
            catch (e: Exception) { dev.tvremote.home.apps.SystemSettings.open(a) }
        }
        // a Toast was hidden by the settings screen opened at once; a question the person reads, then goes on
        android.app.AlertDialog.Builder(a, R.style.Menu).setMessage(R.string.dream_system).setPositiveButton(R.string.ok) { _, _ -> go() }.showOnOk()
    }

    private const val GLYPH_SOLID = 0xE60E1016.toInt(); private const val GLYPH_NONE = 0x14FFFFFF   // a "solid" widget, darker than the strip; "none": only its place
    private const val GLYPH_TONAL = 0xCCF6E9E0.toInt(); private const val GLYPH_PALE = 0xCCF4F4F6.toInt(); private const val GLYPH_INK = 0xFF2A2320.toInt()   // the strip's widgets in the tonal look / a light clock
    private const val CHIP_FOCUS = 0x2EFFFFFF; private const val CHIP_REST = 0x12FFFFFF; private const val CHIP_EDGE = 0x1FFFFFFF   // a widget row's look button, as its size button
    private val WIDGET_ROWS = listOf(                                  // key, icon, name, line under it
        arrayOf<Any>("system", R.drawable.ic_gauge, R.string.w_system, R.string.c_system_sub),
        arrayOf<Any>("usage", R.drawable.ic_chart, R.string.w_usage, R.string.c_usage_sub),
        arrayOf<Any>("calendar", R.drawable.ic_calendar, R.string.w_calendar, R.string.c_calendar_sub),
        arrayOf<Any>("lunar", R.drawable.ic_moon, R.string.w_lunar, R.string.c_lunar_sub),
        arrayOf<Any>("timer", R.drawable.ic_timer, R.string.w_timer, R.string.c_timer_sub),
        arrayOf<Any>("weather", R.drawable.ic_weather, R.string.w_weather, R.string.c_weather_sub),
        arrayOf<Any>("air", R.drawable.ic_wind, R.string.w_air, R.string.c_air_sub),
        arrayOf<Any>("recent", R.drawable.ic_apps, R.string.w_recent, R.string.c_recent_sub),
        arrayOf<Any>("playing", R.drawable.ic_music, R.string.w_playing, R.string.c_playing_sub),
        arrayOf<Any>("adblock", R.drawable.ic_shield_ok, R.string.w_adblock, R.string.c_adblock_sub),
        arrayOf<Any>("market", R.drawable.ic_chart, R.string.w_market, R.string.c_market_sub),
        arrayOf<Any>("news", R.drawable.ic_message, R.string.w_news, R.string.c_news_sub),
        arrayOf<Any>("prayer", R.drawable.ic_compass, R.string.w_prayer, R.string.c_prayer_sub),
        arrayOf<Any>("frame", R.drawable.ic_image, R.string.w_frame, R.string.c_frame_sub),
        arrayOf<Any>("clock", R.drawable.ic_clock, R.string.w_clock, R.string.c_clock_sub),
    )

    private val QR_ROW = arrayOf<Any>("qr", R.drawable.ic_qr, R.string.w_qr, R.string.c_qr_sub)

    /** A widget this TV can have: Private DNS is Android 9+; a QR widget is written on the phone or the web page: only those that exist. */
    private fun canShow(k: String, qrs: JSONObject) = (k !in HomeQr.KEYS || qrs.has(k)) && (k != "adblock" || android.os.Build.VERSION.SDK_INT >= HomeConfig.ADBLOCK_MIN_SDK)

    class Widget(val key: String, val icon: Int, val name: String, val on: Boolean)
    /** Every widget this TV can have, as + Add lists them, the ones on the row too: the same rows as this panel's Widgets page, one list for both. */
    fun widgetList(a: Context): List<Widget> {
        val on = Store.list(a, "widgets"); val qrs = Store.get(a).optJSONObject("qrs") ?: JSONObject()
        return HomeConfig.WIDGETS.filter { canShow(it, qrs) }.map { k ->
            val r = WIDGET_ROWS.firstOrNull { it[0] == k } ?: QR_ROW; val qr = qrs.optJSONObject(k)
            Widget(k, r[1] as Int, if (qr != null) a.getString(R.string.w_qr_named, qr.optString("cap").ifEmpty { qrKind(a, qr) }) else a.getString(r[2] as Int), k in on)
        }
    }

    /** What a QR widget holds, in a word: "Wi-Fi", "Link" … (its fields are written on the phone or the web page). */
    private fun qrKind(a: Context, widget: JSONObject) = a.getString(when (widget.optString("tpl")) {
        "wifi" -> R.string.qr_t_wifi; "link" -> R.string.qr_t_link; "tel" -> R.string.qr_t_tel; "sms" -> R.string.qr_t_sms
        "mail" -> R.string.qr_t_mail; "contact" -> R.string.qr_t_contact; else -> R.string.qr_t_text })

    /**
     * The widgets in the order they have on the screen, the chosen ones first. OK on a widget switches it; the button at its right
     * is the move mode: OK turns it on, Up / Down move the widget, OK or Back (or leaving it) turn it off. One column, so Up / Down
     * mean the same as on the screen's list, and a widget switched on goes to the end.
     */
    private fun widgetRows(a: Activity, col: LinearLayout, gap: Int, glass: (Int, Int, Int) -> GradientDrawable, label: (String, Float, Int) -> TextView, preview: View) {
        val d = a.resources.displayMetrics.density
        fun dp(v: Number) = (v.toFloat() * d).toInt()
        val box = LinearLayout(a).apply { orientation = LinearLayout.VERTICAL; clipChildren = false; clipToPadding = false }
        col.addView(box, LinearLayout.LayoutParams(-1, -2))
        var moving: String? = null; var building = false
        fun fill(focus: String? = null, focusMove: Boolean = false, focusGear: Boolean = false) {
            building = true                                            // taking the rows down loses their focus: not a wander
            box.removeAllViews()
            val on = Store.list(a, "widgets")
            val conf = Store.get(a)
            val qrs = conf.optJSONObject("qrs") ?: JSONObject()
            val order = (on + HomeConfig.WIDGETS.filter { it !in on }).filter { canShow(it, qrs) }   // Private DNS is Android 9+; a QR widget is written on the phone or the web page: only those that exist
            val big = HomeConfig.bigs(conf)
            val waiting = HomeConfig.packRows(on, big, conf.optString("note").isNotEmpty(), HomeConfig.rows(conf.optString("wplace"))).last().waiting.toSet()   // "top2": the second row's widgets have a place
            var want: View? = null
            order.forEachIndexed { i, k ->
                val r = WIDGET_ROWS.firstOrNull { it[0] == k } ?: QR_ROW
                val qr = if (k in HomeQr.KEYS) qrs.getJSONObject(k) else null
                val isOn = k in on
                val line = LinearLayout(a).apply { clipChildren = false; clipToPadding = false }
                val ic = ImageView(a).apply { setImageResource(r[1] as Int); imageTintList = ColorStateList.valueOf(if (isOn) ACCENT else DIM) }
                val state = label("", 12f, if (isOn) ACCENT else DIM).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END }
                val sub = if (qr != null) qrKind(a, qr) else a.getString(r[3] as Int)
                val word = a.getString(if (isOn) R.string.w_on else R.string.w_off).replaceFirstChar { it.uppercase() }
                // on: what the gear holds (Big · Minimal · Light); off: what the widget is
                state.text = if (moving == k) a.getString(R.string.c_moving) else if (k in waiting) "$word · ${a.getString(R.string.c_waits)}" else if (isOn) "$word · ${WidgetSettings.summary(a, conf, k)}" else "$word · $sub"
                val t = LinearLayout(a).apply {
                    orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; isFocusable = true; isClickable = true
                    setPadding(dp(14), dp(12), dp(14), dp(12))
                    background = StateListDrawable().apply {
                        addState(intArrayOf(android.R.attr.state_focused), glass(16, if (isOn) 0x408AB4F8 else 0x2EFFFFFF, Color.WHITE))
                        addState(intArrayOf(), glass(16, if (isOn) 0x268AB4F8 else 0x12FFFFFF, if (isOn) ACCENT else 0x1FFFFFFF))
                    }
                    addView(ic, LinearLayout.LayoutParams(dp(26), dp(26)))
                    addView(LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(label(if (qr != null) a.getString(R.string.w_qr_named, qr.optString("cap").ifEmpty { qrKind(a, qr) }) else a.getString(r[2] as Int), 15f, Color.WHITE).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
                        addView(state)
                    }, LinearLayout.LayoutParams(0, -2, 1f).apply { leftMargin = dp(12) })
                    onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                    setOnClickListener {
                        moving = null
                        Store.putList(a, "widgets", if (isOn) on - k else on + k)
                        fill(k)
                    }
                }
                line.addView(t, LinearLayout.LayoutParams(0, -2, 1f))
                if (isOn) {                                            // one gear: the widget's own settings, drawn from HomeConfig.options, with the widget beside them
                    val gear = LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; isFocusable = true; isClickable = true
                        contentDescription = a.getString(R.string.c_wsettings)
                        background = StateListDrawable().apply {
                            addState(intArrayOf(android.R.attr.state_focused), glass(16, CHIP_FOCUS, Color.WHITE))
                            addState(intArrayOf(), glass(16, CHIP_REST, CHIP_EDGE))
                        }
                        addView(ImageView(a).apply { setImageResource(R.drawable.ic_gear); imageTintList = ColorStateList.valueOf(Color.WHITE) }, LinearLayout.LayoutParams(dp(24), dp(24)))
                        onFocusChangeListener = View.OnFocusChangeListener { v, f -> lit(v, f) }
                        setOnClickListener {
                            moving = null
                            val title = if (qr != null) a.getString(R.string.w_qr_named, qr.optString("cap").ifEmpty { qrKind(a, qr) }) else a.getString(r[2] as Int)
                            WidgetSettings.show(a, k, title) { preview.invalidate(); fill(k, focusGear = true) }
                        }
                    }
                    line.addView(gear, LinearLayout.LayoutParams(dp(56), -1).apply { leftMargin = dp(8) })
                    if (focus == k && focusGear) want = gear
                }
                if (isOn && on.size > 1) {
                    val m = LinearLayout(a).apply {
                        orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; isFocusable = true; isClickable = true
                        contentDescription = a.getString(R.string.c_move)
                        val live = moving == k
                        background = StateListDrawable().apply {
                            addState(intArrayOf(android.R.attr.state_focused), glass(16, if (live) 0x668AB4F8 else 0x2EFFFFFF, Color.WHITE))
                            addState(intArrayOf(), glass(16, if (live) 0x408AB4F8 else 0x12FFFFFF, if (live) ACCENT else 0x1FFFFFFF))
                        }
                        for (res in intArrayOf(R.drawable.ic_up, R.drawable.ic_down)) addView(ImageView(a).apply { setImageResource(res); imageTintList = ColorStateList.valueOf(if (live) ACCENT else DIM) }, LinearLayout.LayoutParams(dp(18), dp(18)))
                        onFocusChangeListener = View.OnFocusChangeListener { v, f ->
                            lit(v, f)
                            if (!f && !building && moving == k) { moving = null; v.postDelayed({ if (v.isAttachedToWindow) fill() }, 0) }   // wandered off: back to plain
                        }
                        setOnClickListener { moving = if (moving == k) null else k; fill(k, true) }
                        setOnKeyListener { _, code, ev ->
                            if (moving != k) return@setOnKeyListener false
                            val j = when (code) { android.view.KeyEvent.KEYCODE_DPAD_UP -> on.indexOf(k) - 1; android.view.KeyEvent.KEYCODE_DPAD_DOWN -> on.indexOf(k) + 1; else -> -2 }
                            if (code == android.view.KeyEvent.KEYCODE_BACK) { if (ev.action == android.view.KeyEvent.ACTION_UP) { moving = null; fill(k, true) }; return@setOnKeyListener true }
                            if (j == -2) return@setOnKeyListener false
                            if (ev.action == android.view.KeyEvent.ACTION_DOWN && j in on.indices) {
                                val n = on.toMutableList(); n[on.indexOf(k)] = n[j]; n[j] = k
                                Store.putList(a, "widgets", n); fill(k, true)
                            }
                            true
                        }
                    }
                    line.addView(m, LinearLayout.LayoutParams(dp(56), -1).apply { leftMargin = dp(8) })
                    if (focus == k && focusMove) want = m
                }
                if (focus == k && !focusMove && !focusGear) want = t
                box.addView(line, LinearLayout.LayoutParams(-1, -2).apply { if (i > 0) topMargin = gap })
            }
            want?.requestFocus()
            preview.invalidate()
            building = false
        }
        fill()
    }

    /**
     * The result in miniature: the columns [HomeConfig.packRows] makes of the widgets on (two rows with "top2"), a big widget in the accent, small ones pale; what
     * waits is not drawn. Reads the settings when painted (the rows call invalidate after every change), never animated.
     */
    private var panelDialog: Dialog? = null
    private var panelOwner: Activity? = null
    /** The panel is hidden (not closed) while a widget's settings are open over it, and back when they close. */
    internal fun hidePanel(hide: Boolean) { panelDialog?.window?.decorView?.alpha = if (hide) 0f else 1f }

    internal class PackGlyph(c: Context) : View(c) {
        /** Each block shows its widget's icon and name (the settings dialog's strip); the Widget page's own preview stays plain. */
        var named = false
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        /** A widget drawn with an accent edge (the one whose settings are open), and each widget's own look: tonal warm, a light clock pale. */
        var mark: String? = null
        private fun drawName(cv: Canvas, k: String, x: Float, y: Float, w: Float, h: Float, lightBlock: Boolean) {
            val r = WIDGET_ROWS.firstOrNull { it[0] == k } ?: QR_ROW
            val d = resources.displayMetrics.density
            val ink = if (lightBlock) GLYPH_INK else Color.WHITE
            val ic = context.getDrawable(r[1] as Int)?.mutate()
            val s = minOf(h * 0.45f, 22 * d)
            ic?.setTint(ink); ic?.setBounds((x + 8 * d).toInt(), (y + (h - s) / 2).toInt(), (x + 8 * d + s).toInt(), (y + (h + s) / 2).toInt()); ic?.draw(cv)
            paint.style = Paint.Style.FILL; paint.color = ink; paint.textSize = 12 * resources.displayMetrics.scaledDensity; paint.textAlign = Paint.Align.LEFT
            val room = w - s - 20 * d
            if (room < 24 * d) return
            val name = context.getString(r[2] as Int)
            val n = paint.breakText(name, true, room, null)
            cv.drawText(if (n < name.length) name.take(maxOf(1, n - 1)) + "…" else name, x + 14 * d + s, y + h / 2 - (paint.descent() + paint.ascent()) / 2, paint)
        }

        override fun onDraw(cv: Canvas) {
            val conf = Store.get(context)
            val big = HomeConfig.bigs(conf)
            val lines = HomeConfig.packRows(Store.list(context, "widgets"), big, conf.optString("note").isNotEmpty(), HomeConfig.rows(conf.optString("wplace")))   // "top2": two rows, as on the screen
            val g = resources.displayMetrics.density * 4f
            if (lines[0].cols.isEmpty()) {                                         // nothing on: the frame of an empty row and why, not a bare title over nothing
                paint.style = Paint.Style.STROKE; paint.strokeWidth = g / 2; paint.color = DOOR_EDGE
                paint.pathEffect = android.graphics.DashPathEffect(floatArrayOf(g * 2, g * 1.5f), 0f)
                cv.drawRoundRect(g / 2, g / 2, width - g / 2, height - g / 2, g * 2, g * 2, paint)
                paint.style = Paint.Style.FILL; paint.pathEffect = null; paint.color = DIM; paint.textSize = 14 * resources.displayMetrics.scaledDensity
                paint.textAlign = Paint.Align.CENTER
                cv.drawText(context.getString(R.string.w_layout_empty), width / 2f, height / 2f - (paint.descent() + paint.ascent()) / 2, paint)
                return
            }
            val bandH = (height - g * (lines.size - 1)) / lines.size
            lines.forEachIndexed { r, p ->
                val sum = maxOf(HomeConfig.FLOOR, p.cols.sumOf { it.weight })
                val room = width - g * (p.cols.size - 1)
                val top = r * (bandH + g)
                var x = 0f
                for (col in p.cols) {
                    val w = room * col.weight / sum
                    val h = (bandH - g * (col.keys.size - 1)) / col.keys.size
                    col.keys.forEachIndexed { j, k ->
                        val look = HomeConfig.optValue(conf, k, "look"); val tonal = look == "tonal"
                        val pale = k == "clock" && HomeConfig.optValue(conf, k, "theme") == "light"
                        val y = top + j * (h + g)
                        paint.style = Paint.Style.FILL
                        paint.color = if (tonal) GLYPH_TONAL else if (pale) GLYPH_PALE else if (look == "solid") GLYPH_SOLID else if (look == "none") GLYPH_NONE else if (k in big) 0x668AB4F8 else 0x30FFFFFF
                        cv.drawRoundRect(x, y, x + w, y + h, g * 2, g * 2, paint)
                        if (named) drawName(cv, k, x, y, w, h, pale || tonal)
                        if (k == mark) {
                            paint.style = Paint.Style.STROKE; paint.strokeWidth = g * 0.6f; paint.color = ACCENT
                            cv.drawRoundRect(x, y, x + w, y + h, g * 2, g * 2, paint)
                        }
                    }
                    x += w + g
                }
            }
        }
    }

    /** The backgrounds' small pictures, kept between openings of the panel (about 400 KB each); let go when memory is short ([forget]). */
    private val thumbs: MutableMap<String, Bitmap> = java.util.Collections.synchronizedMap(HashMap())
    fun forget() { thumbs.clear(); ThemePreview.forget() }

    /** A background tile's width in px, the same as [show] lays them out: five to a row in the panel. */
    // 460 dp, not 600: the rows' words take under half of 600, and a wider panel hid most of the Home its changes show on
    private fun panelW(a: Activity): Int = a.resources.displayMetrics.let { minOf(it.widthPixels - (64 * it.density).toInt(), (460 * it.density).toInt()) }
    private const val WALL_COLS = 4

    private fun tileW(a: Activity): Int {
        val d = a.resources.displayMetrics.density
        val inner = panelW(a) - (56 * d).toInt()
        return (inner - (WALL_COLS - 1) * (10 * d).toInt()) / WALL_COLS
    }

    /** A new photo or another day's Bing picture is another key: made again. */
    private fun thumbKey(a: Context, k: String, w: Int) = "$k:$w" + (Walls.file(a, k)?.let { ":" + it.name + it.lastModified() } ?: "")

    /** [k]'s tile picture, made once at the tile's size with its corners (off the main thread). */
    private fun thumb(a: Context, k: String, w: Int): Bitmap? {
        val key = thumbKey(a, k, w)
        thumbs[key]?.let { return it }
        val b = (Suggest.byKey(k)?.let { Suggest.picture(a, it, w) } ?: if (k.startsWith(Suggest.PREFIX)) null else Walls.small(a, k, w, w * 9 / 16))?.let { round(it, w, w * 9 / 16, 12 * a.resources.displayMetrics.density) } ?: return null
        synchronized(thumbs) { thumbs.keys.removeAll { it.startsWith("$k:") }; thumbs[key] = b }
        return b
    }

    /** Makes the tiles' pictures beforehand (Home calls it on its own thread once it is shown), so the panel opens with them: ~100 KB each. */
    fun warm(a: Activity) {
        val w = tileW(a)
        val have = Walls.photos(a)
        for (k in HomeConfig.WALLS) if (WallArt.has(k) || k == HomeConfig.BING || k in have) thumb(a, k, w)
        for (v in Videos.list(a)) thumb(a, v.wall, w)
    }

    /** [b] cropped to [w] x [h] from its middle, with rounded corners, so its tile needs no clip or scaling of its own. */
    private fun round(b: Bitmap, w: Int, h: Int, r: Float): Bitmap {
        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val k = maxOf(w.toFloat() / b.width, h.toFloat() / b.height)
        val p = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
            shader = android.graphics.BitmapShader(b, android.graphics.Shader.TileMode.CLAMP, android.graphics.Shader.TileMode.CLAMP).apply {
                setLocalMatrix(android.graphics.Matrix().apply { setScale(k, k); postTranslate((w - b.width * k) / 2, (h - b.height * k) / 2) })
            }
        }
        Canvas(out).drawRoundRect(0f, 0f, w.toFloat(), h.toFloat(), r, r, p)
        b.recycle()
        return out
    }

    private fun ring(d: Float, w: Int, color: Int) = GradientDrawable().apply { cornerRadius = 12 * d; setStroke((w * d).toInt(), color); setColor(Color.TRANSPARENT) }

    /** What a theme sets, as short name / value rows (read only): the long press on a theme tile. */
    private fun themeRows(a: Context, conf: JSONObject): List<Pair<String, String>> {
        fun onOff(v: Boolean) = a.getString(if (v) R.string.w_on else R.string.w_off).replaceFirstChar { it.uppercase() }
        val set = conf.optJSONArray("walls"); val sizes = conf.optJSONObject("wsize")
        val wall = wallName(a, conf.optString("wall")) + if (set != null && set.length() > 1)
            " · " + a.getString(R.string.g_bg_set, set.length(), a.getString(EVERY_WORDS.getValue(conf.optString("wevery", "off"))).lowercase()) else ""
        val ws = conf.optJSONArray("widgets"); val widgets = (0 until (ws?.length() ?: 0)).map { ws!!.getString(it) }.map { k ->
            val n = a.resources.getIdentifier("w_$k", "string", a.packageName).let { if (it != 0) a.getString(it) else k }
            val parts = listOf(a.getString(if (sizes?.optString(k) == "big") R.string.th_big else R.string.th_small)) + WidgetSettings.looks(a, conf, k)
            "$n (${parts.joinToString(", ")})"
        }
        return listOf(
            a.getString(R.string.bg) to wall,
            a.getString(R.string.c_shade) to "${conf.optInt("shade", HomeConfig.SHADE_DEFAULT)}%",
            a.getString(R.string.w_widgets) to (if (widgets.isEmpty()) a.getString(R.string.th_none) else widgets.joinToString(", ")),
            a.getString(R.string.c_wplace) to a.getString(when (conf.optString("wplace")) { "left" -> R.string.c_wplace_left; "right" -> R.string.c_wplace_right; "top2" -> R.string.c_wplace_top2; else -> R.string.c_wplace_top }),
            a.getString(R.string.c_layout) to a.getString(when (conf.optString("layout")) { "left" -> R.string.c_layout_left; "right" -> R.string.c_layout_right; "shelf" -> R.string.c_layout_shelf; "clock" -> R.string.c_layout_clock; else -> R.string.c_layout_grid }),
            a.getString(R.string.c_cols) to "${conf.optInt("cols", HomeConfig.COLS_DEFAULT)}",
            a.getString(R.string.c_rows) to rowsWord(a, conf.optDouble("rows", 0.0)),
            a.getString(R.string.c_focus) to a.getString(if (conf.optString("focus") == "ring") R.string.c_focus_ring else R.string.c_focus_glass),
            a.getString(R.string.c_tstyle) to a.getString(when (conf.optString("tstyle")) { "icon" -> R.string.c_tstyle_icon; "glass" -> R.string.c_tstyle_glass; else -> R.string.c_tstyle_banner }),
            a.getString(R.string.c_accent) to conf.optString("accent").let { if (it.isEmpty()) a.getString(R.string.c_accent_none) else a.getString(a.resources.getIdentifier("c_accent_$it", "string", a.packageName).takeIf { id -> id != 0 } ?: R.string.c_accent_none) },
            a.getString(R.string.motion) to onOff(conf.optBoolean("anim", true)),
            a.getString(R.string.c_motion) to a.getString(when (conf.optString("motion")) { "calm" -> R.string.c_motion_calm; "full" -> R.string.c_motion_full; else -> R.string.c_motion_auto }),
            a.getString(R.string.clock24) to onOff(conf.optBoolean("clock24", true)),
            a.getString(R.string.greet) to onOff(conf.optBoolean("greet", true)),
        )
    }

    /** Shows a dialog whose main action is one button with the focus on it: one press of OK answers it (never for a delete: those keep the safe choice). */
    private fun android.app.AlertDialog.Builder.showOnOk() = create().also { d ->
        d.setOnShowListener { d.getButton(android.app.AlertDialog.BUTTON_POSITIVE)?.requestFocus() }
        d.show()
    }

    /** A theme's name: the person's own as saved, a ready-made one from the strings. */
    private fun themeName(a: Context, c: JSONObject, id: String): String {
        if (id == HomeConfig.BEFORE) return a.getString(R.string.th_before)
        c.optJSONArray("themes")?.let { m -> for (i in 0 until m.length()) m.getJSONObject(i).let { if (it.optString("id") == id) return it.optString("name") } }
        return HomeConfig.ready.firstOrNull { it.id == id }?.name(a.resources.locale0().language) ?: id
    }

    /** The name under a background's tile: from the strings, "Photo 3" for the person's third photo. */
    private fun wallName(a: Context, k: String): String = when {
        k == "photo" -> a.getString(R.string.wall_photo)
        HomeConfig.isPhoto(k) -> a.getString(R.string.wall_photo_n, k.removePrefix("photo").toInt())
        HomeConfig.isVideo(k) -> Videos.list(a).firstOrNull { it.wall == k }?.name?.takeIf { it.isNotBlank() } ?: a.getString(R.string.wall_video)
        HomeConfig.isSug(k) -> Suggest.wall(a, k)?.name(a.resources.locale0().language) ?: a.getString(R.string.wall_h_suggest)   // no list on this TV yet
        else -> a.resources.getIdentifier("wall_$k", "string", a.packageName).takeIf { it != 0 }?.let { a.getString(it) } ?: k
    }
}

/** FrameLayout.setForeground exists since API 1; lint reads the Kotlin property as View's (API 23). */
@android.annotation.TargetApi(23)
private fun android.widget.FrameLayout.fg(d: android.graphics.drawable.Drawable) { foreground = d }
