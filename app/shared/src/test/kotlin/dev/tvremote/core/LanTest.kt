package dev.tvremote.core

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException
import java.net.InetAddress
import java.net.Socket
import java.net.URL
import java.net.URLConnection

/** Which way a TV is dialed with a VPN up: the Wi-Fi under it or the VPN's own, and what is said when neither reaches it. */
class LanTest {
    private val real = Lan.dial
    @After fun back() { Lan.dial = real; Lan.wifi = { null }; Lan.net = { Lan.wifi() }; Lan.forget() }

    private class NetOnly(val subnets: List<Pair<String, Int>>, override val vpn: Boolean = false) : Lan.Net {
        override fun onLink(ip: InetAddress) = subnets.any { (s, p) -> Lan.inSubnet(ip, InetAddress.getByName(s), p) }
    }

    private class Wifi(val subnet: String, val prefix: Int, override val vpn: Boolean = true) : Lan.Wifi {
        override fun bind(s: Socket) {}
        override fun onLink(ip: InetAddress) = Lan.inSubnet(ip, InetAddress.getByName(subnet), prefix)
        override fun open(url: URL): URLConnection = throw IOException("not here")
    }

    /** Dials [host] with [works] saying which way answers (true: the Wi-Fi); returns the ways tried, in order. */
    private fun tries(host: String, works: (Boolean) -> Boolean): Pair<List<Boolean>, Exception?> {
        val tried = ArrayList<Boolean>()
        Lan.dial = { _, _, _, w, _ -> tried.add(w != null); if (works(w != null)) Socket() else throw IOException("no route") }
        val e = try { Lan.connect(host, 5555, 100); null } catch (e: Exception) { e }
        return tried to e
    }

    @Test fun homeAddresses() {
        for (h in listOf("192.168.1.20", "10.0.0.5", "172.16.3.4", "172.31.255.1", "169.254.9.9", "fe80::1", "fd7a::5", "[fe80::2]")) assertNotNull(h, Lan.home(h))
        for (h in listOf("100.101.102.103", "172.32.0.1", "8.8.8.8", "living-room.local", "tv", "2001:db8::1", "")) assertNull(h, Lan.home(h))
    }

    @Test fun subnets() {
        val net = InetAddress.getByName("192.168.1.0")
        assertTrue(Lan.inSubnet(InetAddress.getByName("192.168.1.77"), net, 24))
        assertTrue(!Lan.inSubnet(InetAddress.getByName("192.168.2.77"), net, 24))
        assertTrue(Lan.inSubnet(InetAddress.getByName("192.168.2.77"), net, 16))
        assertTrue(Lan.inSubnet(InetAddress.getByName("10.1.2.3"), InetAddress.getByName("10.0.0.0"), 8))
        assertTrue(!Lan.inSubnet(InetAddress.getByName("10.1.2.3"), InetAddress.getByName("fe80::1"), 8))
    }

    @Test fun noVpnIsThePlainWayOnly() {
        val (tried, e) = tries("192.168.1.20") { false }
        assertEquals(listOf(false), tried)
        assertTrue("$e", e !is java.net.ConnectException || !e.message!!.contains(Lan.BLOCKED))
    }

    @Test fun aTvOnTheWifiGoesAroundTheVpnFirst() {
        Lan.wifi = { Wifi("192.168.1.0", 24) }
        assertEquals(listOf(true), tries("192.168.1.20") { it }.first)
    }

    @Test fun anotherHomeNetworkTriesTheVpnFirstThenTheWifi() {
        Lan.wifi = { Wifi("192.168.1.0", 24) }                      // 10.0.0.5: a subnet the VPN may route (Tailscale subnet router)
        assertEquals(listOf(false, true), tries("10.0.0.5") { it }.first)
        assertEquals("what worked is tried first next time", listOf(true), tries("10.0.0.5") { it }.first)
    }

    @Test fun tailscaleAndNamesStayOnTheVpn() {
        Lan.wifi = { Wifi("192.168.1.0", 24) }
        assertEquals(listOf(false), tries("100.101.102.103") { false }.first)
        assertEquals(listOf(false), tries("tv.lan") { false }.first)
    }

    @Test fun neitherWaySaysTheVpnIsInTheWay() {
        Lan.wifi = { Wifi("192.168.1.0", 24) }
        val (tried, e) = tries("192.168.1.20") { false }
        assertEquals(listOf(true, false), tried)
        if (e == null) fail("connected")
        assertTrue(e!!.message!!.contains(Lan.BLOCKED))
        assertTrue(Errors.say(e, "en").contains("VPN"))
        assertTrue(Errors.say(e, "vi").contains("VPN"))
    }

    @Test fun withTheMobileDataAsTheWayOutATvOnTheWifiIsDialedOnTheWifi() {
        Lan.wifi = { Wifi("192.168.1.0", 24, vpn = false) }         // Wi-Fi "without Internet", or switched to 4G while it is weak
        assertEquals(listOf(true), tries("192.168.1.20") { it }.first)
        val (tried, e) = tries("192.168.1.21") { false }
        assertEquals(listOf(true, false), tried)
        assertTrue("no VPN to blame: $e", e != null && !e.message!!.contains(Lan.BLOCKED))
    }

    @Test fun tailnetAddresses() {
        for (h in listOf("100.64.0.0", "100.101.102.103", "100.127.255.254", "living-room.ts.net")) assertTrue(h, Lan.tailnet(h))
        for (h in listOf("100.63.255.255", "100.128.0.0", "192.168.1.5", "8.8.8.8", "")) assertFalse(h, Lan.tailnet(h))
    }

    @Test fun reachableSkipsOffLinkAfterFailureAndTailnetWithoutVpn() {
        Lan.net = { NetOnly(listOf("192.168.1.0" to 24), vpn = false) }
        assertTrue(Lan.reachable("192.168.1.20"))
        // Off-link private IPs are tried once per network (routed VLANs / meshes without VPN)
        assertTrue(Lan.reachable("192.168.2.20"))
        assertTrue(Lan.reachable("10.0.0.5"))
        // Tailscale is skipped immediately without a VPN
        assertFalse(Lan.reachable("100.101.102.103"))
        assertFalse(Lan.reachable("tv.ts.net"))
        assertTrue(Lan.reachable("8.8.8.8"))
        assertTrue(Lan.reachable("tv.lan"))
        assertEquals(true, Lan.onLink("192.168.1.20"))
        assertEquals(false, Lan.onLink("192.168.2.20"))

        // Recording failure skips off-link private IPs until the network changes; on-link stays probed
        Lan.recordProbe("192.168.1.20", false)
        Lan.recordProbe("192.168.2.20", false)
        Lan.recordProbe("10.0.0.5", true)
        assertTrue(Lan.reachable("192.168.1.20"))
        assertFalse(Lan.reachable("192.168.2.20"))
        assertTrue(Lan.reachable("10.0.0.5"))

        // Network change clears cached off-link failures
        Lan.networkChanged()
        assertTrue(Lan.reachable("192.168.2.20"))

        // Mobile data only (no Wi-Fi/Ethernet subnets, no VPN)
        Lan.net = { NetOnly(emptyList(), vpn = false) }
        assertTrue(Lan.reachable("192.168.1.20"))
        Lan.recordProbe("192.168.1.20", false)
        assertFalse(Lan.reachable("192.168.1.20"))
        assertFalse(Lan.reachable("100.101.102.103"))
        assertTrue(Lan.reachable("8.8.8.8"))
        assertEquals(false, Lan.onLink("192.168.1.20"))

        // Non-/24 subnet (/22 covers 192.168.0.0 - 192.168.3.255)
        Lan.networkChanged()
        Lan.net = { NetOnly(listOf("192.168.0.0" to 22), vpn = false) }
        assertTrue(Lan.reachable("192.168.2.50"))
        Lan.recordProbe("192.168.4.50", false)
        assertFalse(Lan.reachable("192.168.4.50"))
    }

    @Test fun reachableAllowsAllWithVpnOrUnknownNet() {
        for (subnets in listOf(listOf("192.168.1.0" to 24), emptyList())) {
            Lan.net = { NetOnly(subnets, vpn = true) }
            assertTrue(Lan.reachable("192.168.1.20"))
            assertTrue(Lan.reachable("10.0.0.5"))
            assertTrue(Lan.reachable("100.101.102.103"))
            assertTrue(Lan.reachable("tv.ts.net"))
        }

        // Desktop / pre-API 23 (no Lan.Net provider)
        Lan.net = { null }
        assertTrue(Lan.reachable("192.168.1.20"))
        assertTrue(Lan.reachable("100.101.102.103"))
        assertNull(Lan.onLink("192.168.1.20"))
    }
}
