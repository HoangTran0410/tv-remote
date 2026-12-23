package dev.tvremote.home

import android.content.Context
import android.os.Environment
import java.io.File

/**
 * TV Home's folder on shared storage (clients put wallpapers, photos and pictures there over ADB). `getExternalFilesDir` makes the
 * folder on every storage volume each time it is asked, and one bad USB drive (read-only NTFS) held it for 48 s (cleanyourtv): at a
 * cold start that is a Home that hangs. So the folder is named directly, and Android is asked only while it is not there yet.
 */
object SharedFiles {
    @Suppress("DEPRECATION")                                          // the same path getExternalFilesDir answers, without its walk over the volumes
    fun dir(c: Context, root: File = Environment.getExternalStorageDirectory()): File? =
        File(root, "Android/data/${c.packageName}/files").takeIf { it.isDirectory } ?: c.getExternalFilesDir(null)
}
