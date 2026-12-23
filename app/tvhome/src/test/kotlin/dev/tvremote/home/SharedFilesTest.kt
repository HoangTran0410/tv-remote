package dev.tvremote.home

import android.content.Context
import android.content.ContextWrapper
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.io.File

/** The shared folder is named without asking Android once it exists, and Android is asked (which creates it) while it does not. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class SharedFilesTest {
    @get:Rule val tmp = TemporaryFolder()

    private class Counting(c: Context, val made: File) : ContextWrapper(c) {
        var asked = 0
        override fun getExternalFilesDir(type: String?): File { asked++; return made.also { it.mkdirs() } }
    }

    @Test fun anExistingFolderIsNotAskedFor() {
        val c = Counting(RuntimeEnvironment.getApplication(), File(tmp.root, "made"))
        val there = File(tmp.root, "Android/data/${c.packageName}/files").apply { mkdirs() }
        assertEquals(there, SharedFiles.dir(c, tmp.root))
        assertEquals(0, c.asked)
    }

    @Test fun aMissingFolderIsMadeByAndroid() {
        val made = File(tmp.root, "made")
        val c = Counting(RuntimeEnvironment.getApplication(), made)
        assertEquals(made, SharedFiles.dir(c, tmp.root))
        assertEquals(1, c.asked)
    }
}
