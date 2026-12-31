package dev.tvremote.setup.health

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** What the card about support's reply says (what is kept and what is new: SupportInboxTest). */
class SupportThreadTest {
    @Test fun cardTextIsShort() {
        assertEquals("short", SupportThread.cut(" short "))
        val c = SupportThread.cut("word ".repeat(100))
        assertTrue(c.length <= 112 && c.endsWith("…"))
    }
}
