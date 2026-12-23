package dev.tvremote.phone

import dev.tvremote.core.remote.Remote
import dev.tvremote.phone.manage.managePage
import dev.tvremote.phone.manage.nativeState
import dev.tvremote.phone.manage.overAdb
import dev.tvremote.core.scenes.RemoteSpec
import dev.tvremote.phone.remote.entryShown
import dev.tvremote.phone.remote.flowRows
import dev.tvremote.phone.remote.keysShown
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** What the phone shows for each kind of TV: the Manage page, the ADB link, the remote's keys. */
class ManageKindTest {
    private val others = listOf(Remote.Kind.LG, Remote.Kind.SAMSUNG, Remote.Kind.ROKU, Remote.Kind.VIDAA)

    @Test fun noAdbLinkForATvWithoutAdb() {
        for (kind in others) assertNull(kind, overAdb(kind) { throw AssertionError("dialled a $kind TV") })
        assertEquals("link", overAdb(Remote.Kind.ANDROID) { "link" })
    }

    @Test fun manageOpensOnTheScenesWithoutAdb() {
        assertEquals("apps" to "x()", managePage(Remote.Kind.ANDROID, "apps", "x()"))
        assertEquals(null to null, managePage(Remote.Kind.ANDROID, null, null))
        for (kind in others) for (tab in listOf(null, "apps", "auto"))
            assertEquals("auto" to "goTo('auto','scenecard')", managePage(kind, tab, null))
    }

    @Test fun stateTellsThePageTheKind() {
        val o = nativeState(Remote.Kind.VIDAA, "1.2.3.4", "TV", true, null, setOf(19, 26))
        assertEquals("phone", o.getString("core"))
        assertEquals("vidaa", o.getString("kind"))
        assertEquals("none", o.getJSONObject("adb").getString("state"))
        assertTrue(o.isNull("is_on"))
        assertEquals("[\"POWER\",\"UP\"]", o.getJSONArray("keys").toString())
    }

    private fun entries(): Map<String, RemoteSpec.Entry> {
        val spec = RemoteSpec.parse(File("../shared/web/remote.json").readText(), "phone")
        return (spec.rows.values.flatten().flatten() + spec.menus.values.flatten()).associateBy { it.id }
    }

    @Test fun keysATvCanNeverDoAreHidden() {
        val all = entries()
        fun shown(id: String, kind: String, keys: Set<Int>? = null) = entryShown(all.getValue(id), Remote.Kind.caps(kind), keys)
        for (id in listOf("screenshot", "draw")) {
            assertTrue(id, shown(id, Remote.Kind.ANDROID))
            for (kind in others) assertFalse("$id on $kind", shown(id, kind))
        }
        assertTrue(shown("scenes", Remote.Kind.ROKU))
        assertTrue(shown("input", Remote.Kind.VIDAA))
        assertTrue(shown("input", Remote.Kind.SAMSUNG))                  // no list of inputs, but its own Source key
        assertTrue(shown("air", Remote.Kind.LG))
        assertFalse(shown("air", Remote.Kind.VIDAA))
        assertFalse(shown("settings", Remote.Kind.ROKU, setOf(3, 4)))   // a key this TV lacks
        assertTrue(shown("settings", Remote.Kind.ANDROID))              // ADB on or off: every key stays
        assertFalse(keysShown(setOf(19), 24, 25))
        assertTrue(keysShown(null, 24))
    }

    @Test fun shownKeysMoveUpFourToARow() {
        assertEquals(listOf(0, 0, 0, 0, 1), flowRows(List(5) { true }, 2, 4))
        assertEquals(listOf(0, 0, 0, 0, 0, 1), flowRows(listOf(true, false, true, true, true, true), 2, 4))
        assertEquals(listOf(0, 1, 1), flowRows(listOf(true, true, true), 2, 1))
    }
}
