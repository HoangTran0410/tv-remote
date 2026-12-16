package dev.tvremote.setup.keys

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Support 73888863 (TCL G10, Google TV 14): `AUTO_START: ignore` kept TV Setup Keys listed and never bound; APP_AUTO_START is no op there. */
class AutoStartAppopTest {
    @Test fun theTclOpIsLifted() {
        val cmd = KeysAddon.lifts("dev.tvremote.setup.keys")
        assertTrue(cmd, cmd.contains("appops set dev.tvremote.setup.keys AUTO_START allow"))
        assertTrue(cmd, cmd.contains("ACCESS_RESTRICTED_SETTINGS allow"))
    }

    @Test fun heldIsRead() {                                          // as the TCL G10 printed it
        assertTrue(KeysAddon.held("AUTO_START: ignore; rejectTime=+19h53m19s430ms ago\n"))
        assertTrue(KeysAddon.held("AUTO_START: deny"))
    }

    @Test fun anythingElseIsNotHeld() {
        assertFalse(KeysAddon.held("AUTO_START: allow; time=+1s ago"))
        assertFalse(KeysAddon.held("Error: Unknown operation string: AUTO_START"))   // not a TCL: nothing to write again
        assertFalse(KeysAddon.held("APP_AUTO_START: ignore"))
        assertFalse(KeysAddon.held(""))
    }
}
