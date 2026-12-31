package dev.tvremote.setup

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class DownloadsTest {
    @get:Rule val tmp = TemporaryFolder()

    @Test fun sharedStorageWhenItWorksAndNothingIsLeftInIt() {
        val shared = File(tmp.root, "shared/update")
        assertEquals(shared, Downloads.pick(shared, File(tmp.root, "own")))
        assertEquals(0, shared.list()!!.size)
    }

    /** Support 78173221: Android names the folder, nothing can make it. */
    @Test fun ownStorageWhenTheSharedFolderCannotBeMade() {
        val shared = File(tmp.newFile("notAFolder"), "update")
        val own = File(tmp.root, "own/update")
        assertEquals(own, Downloads.pick(shared, own))
        assertTrue(own.isDirectory)
        assertEquals(own, Downloads.pick(null, own))
    }
}
