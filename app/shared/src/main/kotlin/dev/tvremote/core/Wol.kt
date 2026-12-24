package dev.tvremote.core
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.NetworkInterface
import java.util.Collections

/** The Wake-on-LAN magic packet: the one place it is built and sent (Phone Wake, Computer Wake, Hisense VIDAA connect). */
object Wol {
    private val HEX12 = Regex("[0-9a-fA-F]{12}")
    @Volatile var bindUdp: (DatagramSocket) -> Unit = {}

    /** Normalizes one or more comma-separated MACs to uppercase `AA:BB:CC:DD:EE:FF`, dropping invalid, all-zero, and broadcast entries. */
    fun parseMacs(raw: String): List<String> {
        if (raw.isBlank()) return emptyList()
        val out = LinkedHashSet<String>()
        for (part in raw.split(',')) {
            val hex = part.filter { it.isLetterOrDigit() }
            if (!HEX12.matches(hex)) continue
            val upper = hex.uppercase()
            if (upper == "000000000000" || upper == "FFFFFFFFFFFF") continue
            out.add(upper.chunked(2).joinToString(":"))
        }
        return out.toList()
    }

    /**
     * Whether a broadcast from here can reach the TV whose home address is [lan]: on this device's Wi-Fi or Ethernet, or on a subnet of any
     * of its interfaces ([subnets]): a phone sharing its own hotspot with the TV has no Network for it, and Android 5/6 cannot say ([n] null).
     */
    fun canSend(lan: String, n: Lan.Net? = Lan.net(), subnets: () -> List<Pair<InetAddress, Int>> = ::ownSubnets): Boolean {
        val ip = Lan.home(lan) ?: return false
        return Lan.onLink(lan, n) == true || subnets().any { (a, prefix) -> Lan.inSubnet(ip, a, prefix) }
    }

    /** The address and prefix of each interface that is up. */
    private fun ownSubnets(): List<Pair<InetAddress, Int>> = try {
        Collections.list(NetworkInterface.getNetworkInterfaces()).filter { it.isUp && !it.isLoopback && !it.isPointToPoint }   // a VPN's tun carries no broadcast
            .flatMap { ni -> ni.interfaceAddresses.map { it.address to it.networkPrefixLength.toInt() } }
    } catch (e: Exception) { emptyList() }

    /**
     * [mac] (one or more comma-separated, any separators) woken by broadcasts to `255.255.255.255`, [lan]'s `.255`, and every active
     * interface's broadcast address, on UDP 9 and 7; returns packets sent. [bind] puts the socket on Wi-Fi under a VPN.
     */
    fun send(mac: String, lan: String = "", bind: (DatagramSocket) -> Unit = bindUdp): Int {
        val macs = parseMacs(mac)
        if (macs.isEmpty()) return 0                                  // "GG" would throw in toInt(16): a 500 instead of "bad MAC"
        val targets = LinkedHashSet<InetAddress>()
        try {
            targets.add(InetAddress.getByName("255.255.255.255"))
            if (lan.count { it == '.' } == 3) targets.add(InetAddress.getByName(lan.substringBeforeLast('.') + ".255"))
            for (ni in Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (ni.isUp && !ni.isLoopback)
                    for (a in ni.interfaceAddresses) a.broadcast?.let { targets.add(it) }
            }
        } catch (ignored: Exception) {
        }
        var sent = 0
        try {
            DatagramSocket().use { s ->
                s.broadcast = true
                try { bind(s) } catch (ignored: Exception) { }
                for (m in macs) {
                    val raw = m.filter { it.isLetterOrDigit() }.chunked(2).map { it.toInt(16).toByte() }.toByteArray()
                    val pkt = ByteArray(6) { 0xff.toByte() } + (1..16).flatMap { raw.toList() }
                    repeat(3) {
                        for (ip in targets) for (port in intArrayOf(9, 7)) try {
                            s.send(DatagramPacket(pkt, pkt.size, ip, port))
                            sent++
                        } catch (ignored: Exception) {
                        }
                        try { Thread.sleep(100) } catch (ignored: InterruptedException) { }   // 3 bursts: UDP gets lost
                    }
                }
            }
        } catch (ignored: Exception) {
        }
        return sent
    }
}
