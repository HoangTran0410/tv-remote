package dev.tvremote.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.InetAddress

class WolTest {
    @Test fun aMacWithLettersThatAreNotHexIsRefusedNotThrown() {      // toInt(16) threw on "GG": a 500 instead of "bad MAC"
        assertEquals(0, Wol.send("AA:BB:CC:DD:EE:GG"))
        assertEquals(0, Wol.send("AA:BB:CC:DD:EE"))
        assertEquals(0, Wol.send(""))
    }

    @Test fun parsesCommaSeparatedMacsAndDropsInvalidZeroAndBroadcast() {
        assertEquals(
            listOf("E4:3B:C9:57:F1:4F", "E8:51:77:EC:98:1C"),
            Wol.parseMacs(" e4-3b-c9-57-f1-4f , 00:00:00:00:00:00, ff:ff:ff:ff:ff:ff, E85177EC981C, nope, e4:3b:c9:57:f1:4f ")
        )
        assertEquals(emptyList<String>(), Wol.parseMacs("00:00:00:00:00:00, FF:FF:FF:FF:FF:FF"))
    }

    @Test fun canSendUsesOnLinkForNon24SubnetsAndAllowsUnknown() {
        val slash22 = object : Lan.Net {
            private val net = InetAddress.getByName("192.168.0.0")
            override fun onLink(ip: InetAddress) = Lan.inSubnet(ip, net, 22)
        }
        assertTrue(Wol.canSend("192.168.2.12", slash22))              // /22 subnet: different 3rd octet, still on-link
        assertFalse(Wol.canSend("10.0.0.5", slash22))
        assertTrue(Wol.canSend("192.168.2.12", null))                 // desktop / pre-API 23: send even when unsure
        assertTrue(Wol.canSend("", slash22))
    }

    @Test fun sendInvokesBindHookForEachValidMac() {
        var bound = 0
        val sent = Wol.send("E4:3B:C9:57:F1:4F, E8:51:77:EC:98:1C", "127.0.0.1") { bound++ }
        assertEquals(1, bound)
        assertTrue(sent >= 12)                                        // 2 MACs * 3 bursts * >=2 ports
    }
}
