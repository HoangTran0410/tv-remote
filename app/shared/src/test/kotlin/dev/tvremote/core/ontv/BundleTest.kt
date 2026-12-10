package dev.tvremote.core.ontv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Support 65513868: TV Home left only for another user still showed in `pm list packages` without `--user`, so it was never missing. */
class BundleTest {
    @Test fun listsOnlyTheUserInFront() {
        var asked = ""
        val miss = Bundle.missing { asked = it; "package:dev.tvremote.games\npackage:dev.tvremote.apps\npackage:dev.tvremote.channels\n" }
        assertTrue(asked, asked.contains("--user "))
        assertEquals(listOf(dev.tvremote.home.HomeConfig.PKG), miss.map { it.pkg })
    }
}
