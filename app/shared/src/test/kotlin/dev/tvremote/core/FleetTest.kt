package dev.tvremote.core

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.File

/** Fleet reads each case of tests/fleet_cases.json as the table says. */
class FleetTest {
    private val cases = JSONObject(File("tests/fleet_cases.json").readText())

    @Test fun command() = assertEquals(cases.getString("INFO"), Fleet.INFO)

    @Test fun parse() {
        val all = cases.getJSONArray("cases")
        for (i in 0 until all.length()) {
            val c = all.getJSONObject(i)
            val want = c.getJSONObject("info")
            val got = Fleet.parse(c.getString("out"))
            val apps = want.getJSONArray("apps")
            assertEquals(Fleet.Info(want.getString("model"), want.getString("android"), want.getInt("sdk"), want.getLong("disk_total"),
                want.getLong("disk_free"), want.getLong("ram"), List(apps.length()) { apps.getString(it) }, want.getString("setup")), got)
        }
    }

    @Test fun refused() {
        assertNull(Fleet.canUninstall("com.esaba.downloader"))
        for (bad in listOf("", "com.x;reboot", "../x", "com.x\n", "dev.tvremote.setup")) assertNotNull(bad, Fleet.canUninstall(bad))
    }

    private fun tar(vararg e: Pair<String, Int>): ByteArray {                  // ustar: 512-byte header, data padded to 512
        val o = java.io.ByteArrayOutputStream()
        for ((name, size) in e) {
            val h = ByteArray(512); name.toByteArray().copyInto(h)
            String.format("%011o", size).toByteArray().copyInto(h, 124)
            "ustar".toByteArray().copyInto(h, 257); o.write(h)
            o.write(ByteArray((size + 511) / 512 * 512))
        }
        o.write(ByteArray(1024)); return o.toByteArray()
    }

    @Test fun readApps() {
        val d = kotlin.io.path.createTempDirectory().toFile()
        val good = Fleet.readApps(listOf("a.b"), d) { _, out -> out.write(tar("apk/base.apk" to 700, "data/x" to 3)) }
        assertEquals(listOf("a.b.tar"), good.map { it.name })
        assertEquals(1, Fleet.tarApks(good[0]))
        val e = runCatching { Fleet.readApps(listOf("gone.app"), d) { _, out -> out.write(tar("apk/base.apk" to 0)) } }.exceptionOrNull()
        assertEquals("copy:gone gone.app", e?.message)                // an app not on the TV: an empty apk/, no file left
        assertEquals(false, File(d, "gone.app.tar").exists())
        assertNotNull(runCatching { Fleet.readApps(listOf("x;rm"), d) { _, _ -> } }.exceptionOrNull())
        d.deleteRecursively()
    }
}
