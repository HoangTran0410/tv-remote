package dev.tvremote.core.ontv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class YoutubeLinksTest {
    private val stock = "com.google.android.youtube.tv"
    private val smart = "org.smarttube.stable"
    private val head = "priority=0 preferredOrder=0 match=0x608000 specificIndex=-1 isDefault=true\n"
    private fun answer(sdk: Int, now: String) = "sdk $sdk\n$head  $stock/.Main\n$head  $smart/.Splash\n$head  com.android.chrome/.Main\n$head  com.x.tvweb/.Main\n" +
        "#~#\n$head  com.x.tvweb/.Main\n#~#\n$head$now\n"

    @Test fun appsAreTheOnesThatAreNotBrowsers() {
        val s = YoutubeLinks.parse(answer(34, "$smart/.Splash"))
        assertEquals(listOf(stock, smart), s.apps)
        assertEquals(smart, s.now)
        assertEquals("", YoutubeLinks.parse(answer(34, "android/com.android.internal.app.ResolverActivity")).now)
        assertEquals("", YoutubeLinks.parse(answer(30, "No activity found")).now)
    }

    @Test(expected = java.io.IOException::class) fun noAnswerIsNotAnEmptyList() { YoutubeLinks.parse("") }

    @Test fun android12GivesOneAndShutsTheOthers() {
        val c = YoutubeLinks.command(34, listOf(smart, stock), smart)
        assertTrue(c, c.indexOf("set-app-links-allowed --user \$u --package $stock false") < c.indexOf("--package $smart true all"))
        assertTrue(c, "pm set-app-links-allowed --user \$u --package $smart true" in c && c.endsWith("touch ${YoutubeLinks.MARK}"))
        val undo = YoutubeLinks.command(34, listOf(smart, stock), "")
        for (p in listOf(smart, stock)) assertTrue(undo, "--package $p true 2>&1" in undo && "--package $p false all" in undo)
        assertTrue(undo, undo.endsWith("rm -f ${YoutubeLinks.MARK}"))
    }

    @Test fun upToAndroid11UsesSetAppLink() {
        val c = YoutubeLinks.command(30, listOf(smart, stock), smart)
        assertTrue(c, "pm set-app-link --user \$u $stock undefined" in c && "pm set-app-link --user \$u $smart always" in c)
        assertTrue(c, "set-app-links" !in c)
        assertTrue("always" !in YoutubeLinks.command(30, listOf(smart, stock), ""))
    }

    @Test(expected = IllegalArgumentException::class) fun onlyAListedApp() { YoutubeLinks.command(34, listOf(stock, smart), "x.y; reboot") }

    @Test fun chooseReadsBackAndUndoNeedsTheMark() {
        val asked = ArrayList<String>()
        val sh: (String) -> String = { asked.add(it); if (it == YoutubeLinks.READ) answer(34, "$stock/.Main") else "" }
        assertEquals(stock, YoutubeLinks.choose(sh, smart).now)      // the TV did not change: that is what is answered
        assertEquals(3, asked.size)
        asked.clear(); YoutubeLinks.undo(sh)
        assertEquals(1, asked.size)
    }
}
