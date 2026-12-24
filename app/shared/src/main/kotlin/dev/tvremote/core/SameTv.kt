package dev.tvremote.core

import dev.tvremote.core.picture.Tv
/**
 * One TV saved twice: picked once on the home Wi-Fi and once over Tailscale, it would be two rows, and an action on
 * several TVs would run twice on it. Both apps fold such rows into one with this rule.
 */
object SameTv {
    /** A saved TV: the address it is saved under, and what was learnt about it once connected (any may be ""). */
    data class Tv(val host: String, val lan: String = "", val ts: String = "", val mac: String = "") {
        val addresses: Set<String> get() = setOf(host, lan, ts).filter { it.isNotEmpty() }.toSet()
    }

    fun same(a: Tv, b: Tv): Boolean {
        if (a.host.isEmpty() || b.host.isEmpty()) return false
        if (a.mac.isNotEmpty() && b.mac.isNotEmpty()) {
            val ma = Wol.parseMacs(a.mac).ifEmpty { a.mac.split(',').map { it.trim().uppercase() }.filter { it.isNotEmpty() } }
            val mb = Wol.parseMacs(b.mac).ifEmpty { b.mac.split(',').map { it.trim().uppercase() }.filter { it.isNotEmpty() } }
            if (ma.isNotEmpty() && mb.isNotEmpty()) return ma.any { it in mb }
        }
        // by address only through the one a row is saved under: two homes can both have a TV at 192.168.1.5
        return a.host in b.addresses || b.host in a.addresses
    }

    /** The saved TV that [found] (a scan's answer: its address as [Tv.host], its Tailscale one as [Tv.ts] when known) is, or
     *  null for a new one: the scan lists only new TVs. Case table: app/shared/tests/found_saved_cases.json (the page too). */
    fun saved(found: Tv, saved: List<Tv>): Tv? = saved.firstOrNull { same(it, found) }

    /** [items] in their order, each with the later ones that are the same TV: the first is kept, the others fold into it. */
    fun <T> groups(items: List<T>, tv: (T) -> Tv): List<Pair<T, List<T>>> {
        val left = items.toMutableList()
        val out = ArrayList<Pair<T, List<T>>>()
        while (left.isNotEmpty()) {
            val keep = left.removeAt(0)
            val dup = left.filter { same(tv(keep), tv(it)) }
            left.removeAll(dup)
            out.add(keep to dup)
        }
        return out
    }
}
