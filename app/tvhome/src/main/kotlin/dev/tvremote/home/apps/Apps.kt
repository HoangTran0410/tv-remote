package dev.tvremote.home.apps

import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.graphics.drawable.Drawable
import dev.tvremote.home.HomeConfig
import dev.tvremote.home.Target

/**
 * An app the TV can open from a home screen, with the picture it gives for one: a TV banner (16:9), else its icon. Or a shortcut
 * another app pinned here ([pin], a ShortcutInfo: [Pins]); its [pkg] is then "pin:<app>/<id>", the key of its tile.
 */
class App(val pkg: String, val orig: String, val info: ActivityInfo?, val pin: Any? = null, val members: List<String> = emptyList()) {
    /** The name shown everywhere: the person's own ([Apps.names], "names" of the settings) else the app's. */
    val label: String get() = Apps.names[pkg] ?: orig
    val renamed: Boolean get() = Apps.names.containsKey(pkg)
    /** A live widget ([LiveWidgets]) rather than an app: its pkg is "tile:<provider>/<id>", it has no pictures, a press runs its action. */
    val live: Boolean get() = HomeConfig.isLive(pkg) && !allApps
    /** TV Home's own "All apps" tile ([HomeConfig.ALL_APPS]): drawn as an app tile with the apps mark, a press opens the list of every app; nothing polls it. */
    val allApps: Boolean get() = pkg == HomeConfig.ALL_APPS
    /** A folder ([Folders]): a tile that holds [members] (installed apps' packages); a press opens a panel of them. Its pkg is "folder:<id>". */
    val folder: Boolean get() = HomeConfig.isFolder(pkg)
    /** On the grid by the settings' "tiles" (a live widget, a folder or a shortcut the picker added), not an installed app. */
    val grid: Boolean get() = live || allApps || folder || (pin != null && Target.isPin(pkg))
    var banner: Drawable? = null
    var icon: Drawable? = null

    /** Both pictures let go, for memory; [load] makes them again. */
    fun release() { banner = null; icon = null }

    fun load(c: Context) {
        Pics.of(c, pkg)?.let { banner = it; icon = null; return }     // the person's own picture ("pics") wins over the app's and a shortcut's
        if (pin != null) { pic { Pins.picture(c, this) }; return }
        val info = info ?: return
        val pm = c.packageManager
        banner = pic { shrink(c, sharp(c, info) ?: info.loadBanner(pm) ?: info.applicationInfo.loadBanner(pm), BANNER_MAX) }
        banner?.let { if (!wide(it.intrinsicWidth, it.intrinsicHeight)) banner = null }   // a square "banner" (Rockchip's Media Center, 64x64) cropped to 16:9 is a blur: the icon and name instead
        if (banner == null || dev.tvremote.home.Look.tstyle != "banner") icon = pic { shrink(c, info.loadIcon(pm), ICON_MAX) }   // icon / glass tiles draw the icon even when a banner exists: made here, off the main thread, let go with the rest
    }
}

/**
 * The banner at xhdpi or more: a 1080p TV that calls itself hdpi or tvdpi got it small, then blurred by the focused tile's 1.12x
 * (cleanyourtv's AppAdapter). Its memory goes with the rest when Home is hidden ([App.release]).
 */
private fun sharp(c: Context, info: ActivityInfo): Drawable? = pic {
    val id = info.banner.takeIf { it != 0 } ?: info.applicationInfo.banner
    if (id == 0) return@pic null
    val res = c.packageManager.getResourcesForApplication(info.applicationInfo)
    val dpi = maxOf(android.util.DisplayMetrics.DENSITY_XHIGH, c.resources.displayMetrics.densityDpi)
    sampled(c, res, id, dpi, BANNER_MAX) ?: res.getDrawableForDensity(id, dpi, null)
}

/** A picture that cannot be made (a broken file, or no memory left for it on a weak box) is none: the tile shows what is left, Home stays up. */
internal inline fun <T> pic(make: () -> T?): T? = try { make() } catch (e: Exception) { null } catch (e: OutOfMemoryError) { null }

/**
 * A picture that would come out over [max] px, read smaller straight from its file: decoded whole first and shrunk after, one
 * app's 14 MB banner took the last of a small heap (crash 43667044). Null for one that fits, or is no bitmap file (XML).
 */
internal fun sampled(c: Context, res: android.content.res.Resources, id: Int, dpi: Int, max: Int): Drawable? = pic {
    val v = android.util.TypedValue(); res.getValueForDensity(id, dpi, v, true)
    val path = v.string?.toString() ?: return@pic null
    if (path.endsWith(".xml")) return@pic null
    fun read(o: android.graphics.BitmapFactory.Options) = res.assets.openNonAssetFd(v.assetCookie, path).use { fd ->
        fd.createInputStream().use { android.graphics.BitmapFactory.decodeStream(it, null, o) } }
    val o = android.graphics.BitmapFactory.Options().apply { inJustDecodeBounds = true }
    read(o)
    val long = maxOf(o.outWidth, o.outHeight); if (long <= 0) return@pic null
    val from = if (v.density == 0) android.util.DisplayMetrics.DENSITY_DEFAULT else v.density   // 0: the plain drawable/ folder
    val drawn = if (from == android.util.TypedValue.DENSITY_NONE) long else (long.toLong() * dpi / from).toInt()   // the system scales it up to the screen's density
    if (drawn <= max) return@pic null
    var n = 1; while (long / n > max) n *= 2
    read(android.graphics.BitmapFactory.Options().apply { inSampleSize = n; inScaled = false })?.let { android.graphics.drawable.BitmapDrawable(c.resources, it) }
}

private const val BANNER_MAX = 1280                                   // px, the long side: a tile is ~440 px wide at 1080p, x1.12 focused
private const val ICON_MAX = 512

/**
 * [d] no bigger than [max] px on its long side. An app's picture is drawn as it comes, and a huge one (4096x7280, an image put
 * in a low-density folder and scaled up for the screen) is over what the screen may draw at once: Home crashed on every frame
 * ("Canvas: trying to draw too large bitmap", a globe_ATV box on Android 8). Small pictures and vectors come back as they are.
 */
fun shrink(c: Context, d: Drawable?, max: Int): Drawable? {
    if (d !is android.graphics.drawable.BitmapDrawable) return d
    val b = d.bitmap ?: return d
    val long = maxOf(b.width, b.height); if (long <= max) return d
    val k = max.toFloat() / long
    return android.graphics.drawable.BitmapDrawable(c.resources, android.graphics.Bitmap.createScaledBitmap(b, maxOf(1, (b.width * k).toInt()), maxOf(1, (b.height * k).toInt()), true))
}

/** Wide enough to fill a 16:9 tile; no size of its own (a colour, a shape) fills any tile. cleanyourtv #324. */
fun wide(w: Int, h: Int) = w <= 0 || h <= 0 || w >= h * 1.4f

object Apps {
    /** The person's names for apps (HomeConfig "names"); HomeActivity keeps it in step with the settings. */
    @Volatile var names: Map<String, String> = emptyMap()

    /**
     * TV apps first (LEANBACK_LAUNCHER), then phone apps that have a launcher entry; not this one. A phone-only entry of the
     * firmware's own (never updated) is left out: makers leave such tools behind (a Hisense FPT Play box: SystemNotification,
     * screen zoom, an updater test, Contacts, Camera), the TV's own home does not show them either. Chrome put on by hand stays.
     */
    fun list(c: Context): List<App> {
        val out = LinkedHashMap<String, App>()
        for (cat in CATS) for (ri in found(c, cat, null)) accept(c, cat, ri, out)
        return out.values.sortedBy { it.label.lowercase() }
    }

    private var namesAt = 0L
    private var namesNow: Set<String> = emptySet()

    /** The packages [list] draws from, no labels (cheap: kept 3 s): what a kids home's allow list is measured against. */
    @Synchronized fun packages(c: Context): Set<String> {
        val now = System.currentTimeMillis()
        if (now - namesAt > 3000) { namesNow = CATS.flatMap { cat -> found(c, cat, null).map { it.activityInfo.packageName } }.toSet() - c.packageName; namesAt = now }
        return namesNow
    }

    @Synchronized fun forgetPackages() { namesAt = 0L }

    /** The one app [pkg], as [list] would have it; null when this screen would not list it (or it is gone). */
    fun one(c: Context, pkg: String): App? {
        val out = LinkedHashMap<String, App>()
        for (cat in CATS) { for (ri in found(c, cat, pkg)) accept(c, cat, ri, out); if (out.isNotEmpty()) break }
        return out[pkg]
    }

    private val CATS = listOf(Intent.CATEGORY_LEANBACK_LAUNCHER, Intent.CATEGORY_LAUNCHER)

    private fun found(c: Context, cat: String, pkg: String?): List<android.content.pm.ResolveInfo> = try {
        c.packageManager.queryIntentActivities(Intent(Intent.ACTION_MAIN).addCategory(cat).apply { if (pkg != null) setPackage(pkg) }, 0)
    } catch (e: Exception) { emptyList() }

    private fun accept(c: Context, cat: String, ri: android.content.pm.ResolveInfo, out: MutableMap<String, App>) {
        val p = ri.activityInfo.packageName
        if (p == c.packageName || p in out) return
        if ((cat == Intent.CATEGORY_LAUNCHER || p.startsWith("com.example.")) && firmware(ri.activityInfo.applicationInfo)) return   // Android's samples a maker shipped (SystemUpdaterSample has a TV entry)
        out[p] = App(p, ri.loadLabel(c.packageManager).toString().trim(), ri.activityInfo)
    }

    private fun firmware(a: android.content.pm.ApplicationInfo) =
        a.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM != 0 && a.flags and android.content.pm.ApplicationInfo.FLAG_UPDATED_SYSTEM_APP == 0

    fun launch(c: Context, pkg: String, o: android.os.Bundle? = null): Boolean {
        val pm = c.packageManager
        val i = pm.getLeanbackLaunchIntentForPackage(pkg) ?: pm.getLaunchIntentForPackage(pkg) ?: return false
        return try { c.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), o); true } catch (e: Exception) { false }
    }
}
