package dev.tvremote.setup

import android.content.Context
import java.io.File
import java.io.IOException

/**
 * Where TV Setup keeps an APK it downloads. Shared storage first: the shell, which installs it, reads it there with no copy. Some
 * systems name that folder but cannot make it (LineageOS TV on a laptop, support 78173221: every TV app failed with ENOENT):
 * then the app's own cache, and the installer copies the file over ADB (Setup.install, SetupUpdate.start).
 */
object Downloads {
    fun dir(c: Context, type: String? = "update"): File =
        pick(try { c.getExternalFilesDir(type) } catch (e: Exception) { null }, File(c.cacheDir, type ?: "files"))

    /** [shared] when a file can really be made in it (it may be named and missing), else [own]. */
    internal fun pick(shared: File?, own: File): File {
        if (shared != null && works(shared)) return shared
        own.mkdirs()
        return own
    }

    private fun works(d: File): Boolean = try {
        d.mkdirs()
        File.createTempFile("try", null, d).delete()
    } catch (e: IOException) { false } catch (e: SecurityException) { false }
}
