package dev.tvremote.phone.remote

import dev.tvremote.phone.MainActivity
import dev.tvremote.phone.ir.irAvailable
import dev.tvremote.phone.ir.irOpen
import dev.tvremote.phone.ir.title
import dev.tvremote.phone.manage.web
import dev.tvremote.phone.media.askLink
import dev.tvremote.phone.media.askText
import dev.tvremote.phone.media.clipDialog
import dev.tvremote.phone.media.openInstalled
import dev.tvremote.phone.media.openLink
import dev.tvremote.phone.media.pickFile
import dev.tvremote.phone.media.pickMedia
import dev.tvremote.phone.media.quickOpen
import dev.tvremote.phone.media.micTap
import dev.tvremote.phone.media.say
import dev.tvremote.phone.media.screenOff
import dev.tvremote.phone.picker.name
import dev.tvremote.phone.picker.open
import dev.tvremote.phone.picture.airCan
import dev.tvremote.phone.picture.airMode
import dev.tvremote.phone.picture.airPick
import dev.tvremote.phone.picture.drawLit
import dev.tvremote.phone.picture.startDrawing
import dev.tvremote.phone.picture.stopDrawing
import dev.tvremote.phone.scenes.scenesMenu
import dev.tvremote.phone.scenes.setTimer
import dev.tvremote.phone.scenes.timerCustom
import dev.tvremote.phone.scenes.timerMenu
import dev.tvremote.phone.scenes.timerPlus
import dev.tvremote.phone.ui.BTN
import dev.tvremote.phone.ui.HELD
import dev.tvremote.phone.ui.IconButton
import dev.tvremote.phone.ui.box
import dev.tvremote.phone.ui.cell
import dev.tvremote.phone.ui.dp
import dev.tvremote.phone.ui.icon
import dev.tvremote.phone.ui.menu
import dev.tvremote.phone.ui.say
import dev.tvremote.phone.ui.setOn

import dev.tvremote.core.T
import android.content.Intent
import android.view.View
import android.widget.LinearLayout
import dev.tvremote.core.ontv.Home
import dev.tvremote.core.remote.Remote
import dev.tvremote.core.scenes.RemoteSpec
import dev.tvremote.core.scenes.Scenes
import dev.tvremote.core.picture.Tv

// The remote's keys and menu entries are in app/shared/web/remote.json, which the web remote draws from too (js/remote_spec.js):
// this file draws them as native views and says what each action name in the file does on the phone. Add, reorder or rename an
// entry in the file; a new action name needs a handler in [phoneActions] here and in REMOTE_DO there (tests/remote.test.js and
// RemoteSpecTest check both).

private var loaded: RemoteSpec.Spec? = null

/** remote.json for this app (it is in the app's assets next to the web page's files), read once. */
internal fun MainActivity.remoteSpec(): RemoteSpec.Spec =
    loaded ?: RemoteSpec.parse(assets.open("remote.json").use { String(it.readBytes(), Charsets.UTF_8) }, "phone").also { loaded = it }

private fun act(f: MainActivity.(String?) -> Unit) = f
private fun hook(f: MainActivity.(IconButton) -> Unit) = f

/** What each "do" in remote.json does here; `it` is the entry's "arg". */
/** The groups an entry opens ("do": "menu", "arg": its name): their titles (REMOTE_GROUPS on the page). */
private val remoteGroups = mapOf("get" to "rkey.open_get", "send" to "rkey.open_send", "timerMore" to "rkey.timer_more", "tools" to "rkey.tools", "tvkeys" to "rkey.tools_keys")

internal val phoneActions: Map<String, MainActivity.(String?) -> Unit> = mapOf(
    "shot" to act { shot() },
    "open" to act { quickOpen() },
    "apps" to act { if (kind() != dev.tvremote.core.remote.Remote.Kind.ANDROID) openInstalled() else if (!needsAdb()) managing.open(host, "apps") },   // an Android TV's apps: the Apps tab, tiles with a search
    "menu" to act { m -> menu(T(remoteGroups[m] ?: return@act), -1, remoteMenu(m!!, setOfNotNull("ir".takeIf { irAvailable() }, "roku".takeIf { kind() == Remote.Kind.ROKU }, "native".takeIf { kind() != Remote.Kind.ANDROID }))) },   // "ir": this phone has an IR LED; "native": LG, Samsung, Roku, VIDAA
    "key" to act { k -> val code = Scenes.KEYS[k] ?: return@act; if (code in Tv.OPENERS) opens(code) else press(code) },   // a key from a menu (Tools)
    "timer" to act { timerMenu() },
    "scenes" to act { scenesMenu() },
    "privacy" to act { trackingMenu() },
    "rokuScreens" to act { rokuScreens() },
    "notify" to act { if (!needsAdb()) managing.open(host, then = "fromRemote(notifyDialog)") },   // the page's dialogs (js/notify.js, dim.js, setup.js): one copy
    "draw" to act { if (drawing) stopDrawing() else startDrawing() },
    "search" to act { askText(T("remote.search_play_store"), T("phone_remote.e_g_vlc"), T("remote.search")) { openLink("market://search?c=apps&q=" + java.net.URLEncoder.encode(it, "UTF-8")) } },   // the TV's Play Store takes searches only this way
    "package" to act { askText(T("remote.package_id"), "org.videolan.vlc", T("apps.open")) { storePage(it) } },
    "link" to act { askText(T("remote.link"), "https://youtu.be/...", T("apps.open")) {
        val l = if (Regex("^[a-zA-Z][a-zA-Z0-9+.-]*:").containsMatchIn(it)) it else "https://$it"
        askLink(Home.youtubeUrl(l) ?: l) { openLink(l) }                    // the page's pin box, as when a link is shared to us
    } },
    "media" to act { pickMedia() },
    "file" to act { pickFile(arrayOf("audio/*", "video/*", "image/*")) },
    "cast" to act {
        try { startActivity(Intent("android.settings.CAST_SETTINGS")) }
        catch (e: Exception) { say(T("phone_remote.this_phone_has_no"), true) }
    },
    "store" to act { storePage(it ?: "") },
    "timerPlus" to act { timerPlus() },
    "timerCancel" to act { setTimer(0) },
    "timerCustom" to act { timerCustom() },
    "automation" to act { c -> if (!manageBlocked()) managing.open(host, "auto", c?.filter { it.isLetter() }?.let { "goTo('auto','$it')" }) },
    "clip" to act { clipDialog() },
    "screenOff" to act { screenOff() },
    "dim" to act { if (!needsAdb()) managing.open(host, then = "fromRemote(dimOpen)") },
    "audio" to act { if (!needsAdb()) managing.open(host, then = "fromRemote(audioOpen)") },
    "vbox" to act { if (!needsAdb()) managing.open(host, then = "fromRemote(videoOpen)") },
    "share" to act { if (!needsAdb()) managing.open(host, then = "fromRemote(shareDialog)") },
    "inputs" to act { inputsMenu() },
    "air" to act { if (airMode() != "mouse" && !airCan()) say(T("air.needs_adb"), true); airPick("mouse") },
    "gamespad" to act { if (!needsAdb()) gamesPointerOpen() },
    "ir" to act { irOpen(entry ?: host) },
    "manage" to act { if (!manageBlocked()) managing.open(host) },     // Tiện ích → Quản lý TV: the top-right icon, with its name
    "homeCustom" to act { if (!needsAdb()) managing.open(host, "tv", "fromRemote(homeOpen)") },   // the page's TV Home dialog: one place for it
    "rescue" to act { rescueTv() },
    "simple" to act { setSimple(true) },                             // Simple.kt: the big keys of remote.json "simple" only
    "voice" to act { micTap() },                                      // the Simple remote's Speak: the top row's mic
)

/** Things an action's button needs to know about itself once drawn (the ✏️ is lit while drawing). */
internal val phoneButtonHooks: Map<String, MainActivity.(IconButton) -> Unit> = mapOf(
    "draw" to hook { drawBtn = it; drawLit() },
    "shot" to hook { shotBtn = it },
    "air" to hook { airBtn = it; it.setOn(airMode() == "mouse", 16) },
)

internal fun MainActivity.storePage(id: String) = openLink("https://play.google.com/store/apps/details?id=$id")

/** What the connected TV can do: an LG or Samsung TV lacks ADB, the Play Store and some keys (Remote.Kind). */
internal fun MainActivity.kind(): String = basic?.kind ?: Remote.Kind.ANDROID
internal fun MainActivity.caps(): Set<String> = Remote.Kind.caps(kind())

/** Manage (its Scenes) opens for every kind of TV (Managing.open); only an Android TV with ADB still off is told to turn it on. */
internal fun MainActivity.manageBlocked(): Boolean = kind() == Remote.Kind.ANDROID && needsAdb()

/** The buttons drawn from remote.json, to hide those this kind of TV can never do ([kindRows], from layoutRemote). */
private val drawn = ArrayList<Pair<IconButton, RemoteSpec.Entry>>()

/** The hand-laid keys (power, the volume and channel bars, ⌫, Enter, the numbers) by name: the view and its key codes. */
internal val handKeys = HashMap<String, Pair<View, IntArray>>()

/** Rows of keys that close up when one is hidden; with [flow] > 0 the keys also move up, [flow] to a row. */
internal class KeyRows(val rows: List<LinearLayout>, val flow: Int = 0)
internal val keyRows = HashMap<String, KeyRows>()

/** The middle of the remote chosen again: the mouse pad is only for a TV that has a pointer (buildRemote). */
internal var midFit: (() -> Unit)? = null

/** A toast for what only an Android TV does (MainActivity.needsAdb). */
internal fun MainActivity.kindOff() =
    android.widget.Toast.makeText(this, T("core.only_android"), android.widget.Toast.LENGTH_SHORT).show()

/** Whether a TV with these [caps] and [keys] (null: every key) can ever do [e]. */
internal fun entryShown(e: RemoteSpec.Entry, caps: Set<String>, keys: Set<Int>?): Boolean {
    if (!e.can(caps)) return false
    val code = Scenes.KEYS[e.key ?: e.arg.takeIf { e.action == "key" } ?: return true] ?: return true
    return keysShown(keys, code)
}

internal fun keysShown(keys: Set<Int>?, vararg codes: Int): Boolean = keys == null || codes.any { it in keys }

/** The row each key goes to, [per] shown keys to a row; hidden ones stay in order beside their neighbours. */
internal fun flowRows(shown: List<Boolean>, rows: Int, per: Int): List<Int> {
    var n = 0
    return shown.map { s -> minOf(n / per, rows - 1).also { if (s) n++ } }
}

/** The keys this TV has: null for every key (an Android TV, ADB on or off). */
internal fun MainActivity.tvKeys(): Set<Int>? = basic?.takeIf { kind() != Remote.Kind.ANDROID }?.keys

/** Hides what this kind of TV can never do and closes the rows up; another TV brings the keys back. */
internal fun MainActivity.kindRows() {
    val caps = caps()
    val keys = tvKeys()
    for ((b, e0) in drawn) {
        val e = e0.forKind(kind())                                    // remote.json "kinds": a VIDAA's Settings key reads Menu
        if (e0.kinds.isNotEmpty()) { b.setIcon("@" + e.icon, b.currentTextColor); b.contentDescription = e.words(); b.caption = e.words() }
        b.visibility = if (entryShown(e, caps, keys)) View.VISIBLE else View.GONE
    }
    for ((v, codes) in handKeys.values) v.visibility = if (keysShown(keys, *codes)) View.VISIBLE else View.GONE
    for (block in keyRows.values) closeUp(block)
    midFit?.invoke()
}

private fun MainActivity.closeUp(block: KeyRows) {
    val buttons = block.rows.map { row -> (0 until row.childCount).map { row.getChildAt(it) }.filterIsInstance<android.widget.Button>() }
    val all = buttons.flatten()
    if (all.isEmpty()) return
    val gap = all.maxOf { (it.layoutParams as LinearLayout.LayoutParams).leftMargin }.let { if (it > 0) it else dp(6) }
    val height = all[0].layoutParams.height
    val at = if (block.flow > 0) flowRows(all.map { it.visibility == View.VISIBLE }, block.rows.size, block.flow)
             else buttons.flatMapIndexed { i, b -> List(b.size) { i } }
    if (block.flow > 0) block.rows.forEach { it.removeAllViews() }
    block.rows.forEachIndexed { i, row ->
        var shown = 0
        for (b in all.filterIndexed { n, _ -> at[n] == i }) {
            val p = b.layoutParams as LinearLayout.LayoutParams
            p.leftMargin = if (b.visibility == View.VISIBLE && shown++ > 0) gap else 0
            if (block.flow > 0) row.addView(b, p) else b.layoutParams = p
        }
        if (block.flow > 0) for (n in shown until block.flow) row.addView(View(this), LinearLayout.LayoutParams(0, height, 1f).apply { leftMargin = gap })   // a short last row keeps the others' key width
        else if (row.weightSum > 0) row.weightSum = maxOf(1, shown).toFloat()
        row.visibility = if (shown > 0) View.VISIBLE else View.GONE
    }
}

/** A row of the remote's keys from remote.json: one icon button each, the key held / tapped like the hand-made ones, or the action run. */
internal fun MainActivity.remoteRow(name: String, index: Int, height: Int, minKeys: Int = 4): LinearLayout {
    val row = LinearLayout(this)
    row.weightSum = maxOf(minKeys.toFloat(), remoteSpec().rows[name]!![index].size.toFloat())   // a short row keeps the others' key width
    remoteSpec().rows[name]!![index].forEachIndexed { i, e -> row.addView(remoteKey(e, 16), cell(height, i > 0)) }
    for (i in row.childCount until minKeys) row.addView(View(this), cell(height, true))   // empty cells: their gaps too, or the short row's keys come out wider
    return captioned(row)
}

/** One key of remote.json as a button: the key held / tapped like the hand-made ones, or the action run. [radius]: its corners, for the held look. */
internal fun MainActivity.remoteKey(e: RemoteSpec.Entry, radius: Int): IconButton {
    val b = icon("@" + e.icon, e.words(), BTN)
    val action = e.action
    if (action != null) {
        val run = phoneActions[action] ?: error("remote.json: no phone handler for \"$action\"")
        b.setOnClickListener { run(this, e.arg) }
        phoneButtonHooks[action]?.invoke(this, b)
    } else {
        val code = Scenes.KEYS[e.key] ?: error("remote.json: unknown key ${e.key}")
        if (e.key == "POWER") b.setOnClickListener { powerTap() }   // never held; standby asks first (the top row's)
        else if (code in Tv.OPENERS) {
            val held = box(HELD, radius)
            b.setOnClickListener { flash(b, held); opens(code) }
        } else bindKey(b, code, box(HELD, radius))
    }
    drawn.removeAll { it.second.id == e.id }; drawn.add(b to e)
    return b
}

/** A menu from remote.json for [menu]: [conditions] says which "when" entries show, [lists] stands in for each "expand" entry. */
internal fun MainActivity.remoteMenu(name: String, conditions: Set<String> = emptySet(), lists: Map<String, () -> List<Triple<String, String, () -> Unit>>> = emptyMap()): List<Triple<String, String, () -> Unit>> {
    val items = ArrayList<Triple<String, String, () -> Unit>>()
    val caps = caps()
    for (e in remoteSpec().menus[name]!!) {
        if (e.whenCond != null && e.whenCond !in conditions || !entryShown(e, caps, tvKeys())) continue   // what this TV cannot do is left out
        if (e.expand != null) { lists[e.expand]?.let { items.addAll(it()) }; continue }
        if (e.action == "menu") {                                     // a group: opened with the same conditions and lists
            val sub = remoteMenu(e.arg ?: "", conditions, lists)
            if (sub.size == 1) items.add(sub[0])                      // a group of one is that one (an LG: the screen off only)
            else if (sub.isNotEmpty()) items.add(Triple("@" + e.icon + "|" + e.words(), e.subWords()) { menu(T(remoteGroups[e.arg] ?: ""), -1, sub) })
            continue                                                  // none: nothing in it on this TV
        }
        val act = e.action ?: "key"                                   // an entry with a "key" (Menu, Info, Subtitles) is the key action with that key
        val arg = if (e.action == null) e.key else e.arg
        val run = phoneActions[act] ?: error("remote.json: no phone handler for \"$act\"")
        items.add(Triple("@" + e.icon + (if (e.tint.isEmpty()) "" else ":" + e.tint) + "|" + e.words(), e.subWords()) { run(this, arg) })
    }
    return items
}

/**
 * LG, Samsung, Roku, VIDAA let no app switch their tracking off: the paths in their own menus (the guide's #tracking-other; the page's
 * trackingMenu), each a tap that opens Settings on the TV and this list again, so the path stays in front of the person.
 */
internal fun MainActivity.trackingMenu() {
    val k = kind(); if (k == Remote.Kind.ANDROID) return
    val open: () -> Unit = { press(Scenes.KEYS[if (k == Remote.Kind.ROKU) "HOME" else "SETTINGS"]!!); window.decorView.postDelayed({ trackingMenu() }, 300) }
    menu(T("track.title", "tv" to Remote.Kind.name(k)), 0, listOf(
        Triple("@settings|" + T("track.open"), T("track.open_sub"), open),
        Triple("@eye|" + T("track.acr"), T("track.${k}_acr"), open),
        Triple("@tag|" + T("track.ads"), T("track.${k}_ads"), open),
        Triple("@mic|" + T("track.mic"), T("track.${k}_mic"), open),
        Triple("@guide|" + T("track.guide"), T("track.guide_sub")) { web("https://tvremote.pages.dev/guide#tracking-other") }))
}

/**
 * Roku's hidden screens (remote.json "roku"; the page's rokuScreens): Home and arrows one by one with a pause between, the press times
 * laid out from the start so a slow answer does not stretch the gaps. A dialog says where it is and stops on Cancel.
 */
internal fun MainActivity.rokuScreens() {
    val r = remoteSpec().roku
    val tv = basic?.keys?.contains(Scenes.KEYS["VOL_UP"]) == true     // a Roku TV, not a stick
    menu(T("roku.title"), -1, r.screens.filter { !it.tvOnly || tv }.map { x ->
        Triple("@tv|" + T(x.t), "") {
            val go = { rokuSend(x.keys, r.gap, r.homeGap) }
            val ask = x.ask
            if (ask == null) go() else dev.tvremote.phone.ui.Popup.Builder(this).setMessage(T(ask)).setPositiveButton(T(x.askOk ?: "common.ok")) { _, _ -> go() }
                .setNegativeButton(T("common.cancel"), null).show()
        }
    })
}

private fun MainActivity.rokuSend(keys: List<String>, gap: Long, homeGap: Long) {
    var stop = false
    val dlg = dev.tvremote.phone.ui.Popup.Builder(this).setMessage(T("roku.sending", "n" to 1, "total" to keys.size))
        .setNegativeButton(T("common.cancel")) { _, _ -> stop = true }.setOnCancelListener { stop = true }.show()
    var at = android.os.SystemClock.uptimeMillis()
    fun step(i: Int) {
        if (stop) return
        if (i >= keys.size) { dlg.dismiss(); say(T("roku.done"), false); return }
        dlg.setMessage(T("roku.sending", "n" to i + 1, "total" to keys.size))
        press(Scenes.KEYS[keys[i]] ?: return, feel = false)
        val g = if (keys[i] == "HOME" && keys.getOrNull(i + 1) == "HOME") homeGap else gap
        at = maxOf(at + g, android.os.SystemClock.uptimeMillis() + g / 2)   // a stalled main thread: at least half a gap, not the rest at once
        window.decorView.postDelayed({ step(i + 1) }, maxOf(0L, at - android.os.SystemClock.uptimeMillis()))
    }
    step(0)
}
