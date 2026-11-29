package dev.tvremote.core

import org.junit.Test
import java.nio.file.Files
import dev.tvremote.core.remote.Atv
import dev.tvremote.core.remote.Lg
import dev.tvremote.core.remote.Remote
import dev.tvremote.core.remote.Samsung

/** A tap on a remote screen whose link was just closed is dropped, not a crash (census cb782669: Samsung.launch after close). */
class RemoteClosedTest {
    private fun pressAfterClose(r: Remote) {
        r.close()
        r.launch("netflix")
        r.text("abc")
        r.key(22, Atv.DOWN)                                         // DPAD_RIGHT held: LG schedules its repeat
        r.key(22, Atv.UP)
    }

    @Test fun samsungDropsAfterClose() {
        val dir = Files.createTempDirectory("rc").toFile()
        try { pressAfterClose(Samsung(dir, "127.0.0.1", listOf(1 to false), 1)) } finally { dir.deleteRecursively() }
    }

    @Test fun lgDropsAfterClose() {
        val dir = Files.createTempDirectory("rc").toFile()
        try { pressAfterClose(Lg(dir, "127.0.0.1", listOf(1 to false))) } finally { dir.deleteRecursively() }
    }

    @Test fun atvDropsAfterClose() {
        val dir = Files.createTempDirectory("rc").toFile()
        try { pressAfterClose(Atv(dir, "127.0.0.1")) } finally { dir.deleteRecursively() }
    }
}
