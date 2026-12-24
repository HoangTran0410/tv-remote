package dev.tvremote.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import dev.tvremote.core.picture.Tv

class SameTvTest {
    private val home = SameTv.Tv("100.64.0.7", lan = "192.168.1.5", mac = "AA:BB:CC:00:00:01")

    @Test fun picked_on_wifi_and_over_tailscale() {
        assertTrue(SameTv.same(home, SameTv.Tv("192.168.1.5")))
        assertTrue(SameTv.same(SameTv.Tv("192.168.1.5", ts = "100.64.0.7"), SameTv.Tv("100.64.0.7")))
        assertTrue(SameTv.same(home, SameTv.Tv("192.168.1.9", mac = "aa:bb:cc:00:00:01")))   // a new IP from the router
        assertTrue(SameTv.same(home, SameTv.Tv("192.168.1.9", mac = "AA:BB:CC:00:00:01,DD:EE:FF:00:00:02")))   // multi-MAC saved row
        assertFalse(SameTv.same(home, SameTv.Tv("192.168.1.9", mac = "AA:BB:CC:00:00:02,DD:EE:FF:00:00:03")))
    }

    @Test fun two_homes_with_the_same_wifi_address() {
        assertFalse(SameTv.same(home, SameTv.Tv("100.64.0.9", lan = "192.168.1.5")))
        assertFalse(SameTv.same(home, SameTv.Tv("192.168.1.5", mac = "AA:BB:CC:00:00:02")))
        assertFalse(SameTv.same(SameTv.Tv(""), SameTv.Tv("")))
    }

    /** The page holds the same table (tests/found_tv.test.js). */
    @Test fun a_scan_lists_only_tvs_not_saved() {
        val cases = org.json.JSONObject(java.io.File("tests/found_saved_cases.json").readText()).getJSONArray("cases")
        for (i in 0 until cases.length()) {
            val c = cases.getJSONObject(i)
            fun tv(o: org.json.JSONObject, host: String, ts: String) = SameTv.Tv(o.optString(host), lan = o.optString("lan"), ts = o.optString(ts))
            val saved = c.getJSONArray("saved").let { a -> (0 until a.length()).map { tv(a.getJSONObject(it), "host", "ts") } }
            val want = if (c.isNull("is")) null else c.getString("is")
            assertEquals(c.getString("name"), want, SameTv.saved(tv(c.getJSONObject("found"), "ip", "tailscale"), saved)?.host)
        }
    }

    @Test fun groups_keep_the_first_and_its_order() {
        val g = SameTv.groups(listOf(SameTv.Tv("192.168.1.5"), SameTv.Tv("10.0.0.2"), home)) { it }
        assertEquals(listOf("192.168.1.5", "10.0.0.2"), g.map { it.first.host })
        assertEquals(listOf("100.64.0.7"), g[0].second.map { it.host })
    }
}
