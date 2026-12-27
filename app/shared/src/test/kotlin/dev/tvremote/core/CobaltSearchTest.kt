package dev.tvremote.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import dev.tvremote.core.adb.TvShell

/** A search in a Cobalt app that was not running is sent twice (TvShell.again), run by a real sh against a fake TV. */
class CobaltSearchTest {
    private val tizen = "io.gh.reisxd.tizentube.cobalt"
    private val link = TvShell.youtube("cats")

    /** What the script printed, and each `am start` it made. */
    private fun run(script: String, running: Boolean = false, front: String = tizen): Pair<String, List<String>> {
        val fake = "exec 3>&1; am() { echo \"am \$*\" >&3; }; sleep() { :; }; pidof() { ${if (running) "echo 123" else "return 1"}; }; " +
            "dumpsys() { echo 'topResumedActivity=ActivityRecord{1 u0 $front/.Main t2}'; }; pm() { echo package:\$4; }; " +
            "cmd() { case \"\$*\" in *example.com*) ;; *) echo '  $tizen/.Main';; esac; }; "
        val p = ProcessBuilder("sh", "-c", fake + script).redirectErrorStream(true).start()
        val lines = p.inputStream.bufferedReader().readText().lines().filter { it.isNotBlank() }
        return lines.filterNot { it.startsWith("am ") }.joinToString() to lines.filter { it.startsWith("am ") }
    }

    @Test fun coldCobaltGetsTheLinkAgain() {
        for (pkg in TvShell.COBALT) {
            val (said, starts) = run(TvShell.searchIn(pkg, link, "cats"), front = pkg)
            assertEquals("url", said)
            assertEquals(pkg, 2, starts.size)
            assertEquals("am start -a android.intent.action.VIEW -d $link -p $pkg", starts[1])
        }
        assertEquals(2, run(TvShell.search("cats")).second.size)      // the plain search, in whatever app takes YouTube's links
    }

    @Test fun onceOnlyWhenRunningGoneOrNotCobalt() {
        assertEquals(1, run(TvShell.searchIn(tizen, link, "cats"), running = true).second.size)
        assertEquals(1, run(TvShell.searchIn(tizen, link, "cats"), front = "dev.tvremote.home").second.size)   // Home was pressed
        assertEquals(1, run(TvShell.searchIn("org.smarttube.stable", link, "cats"), front = "org.smarttube.stable").second.size)
        assertEquals(1, run(TvShell.searchIn(tizen, "https://fptplay.vn/tim-kiem/cats", "cats")).second.size)
        assertEquals(1, run(TvShell.search("cats"), running = true).second.size)
    }

    @Test fun withoutTheShellsStart() {
        assertNull(TvShell.searchAgain("org.smarttube.stable", link))
        assertNull(TvShell.searchAgain(tizen, "https://www.youtube.com/watch?v=x"))
        assertEquals(1, run(TvShell.searchAgain(tizen, link)!!).second.size)
    }
}
