package dev.tvremote.core.ontv

import dev.tvremote.core.adb.Adb
import dev.tvremote.core.adb.Pkg
import dev.tvremote.core.adb.TvShell
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

/**
 * "YouTube links open with", for the whole TV: which app a youtube.com link from any app goes to (dev/flows/voice.md). Android's own
 * link settings, by version: up to 11 `set-app-link`; from 12 the chosen app gets the links and the other YouTube apps have link
 * opening turned off, since a verified app (Google's YouTube) beats the person's choice. What the TV does is always read back.
 */
object YoutubeLinks {
    const val LINK = "https://www.youtube.com/watch?v=jNQXAC9IVRw"
    /** Left while a choice made here is in force, so "Remove everything" only undoes what was set here. */
    const val MARK = "/data/local/tmp/tvr-ytlinks"

    // one command: sdk, who takes a YouTube link, who takes any link, what really opens it. MATCH_ALL (131072): from Android 12 an app
    // the links are not given to is left out without it. MATCH_DEFAULT_ONLY (65536): as a link from an app is resolved.
    val READ = "s=\$(getprop ro.build.version.sdk); f=; [ \"\$s\" -ge 31 ] && f='--query-flags 131072'; " +
        "q=\"cmd package query-activities --brief \$f -a android.intent.action.VIEW -c android.intent.category.BROWSABLE -d\"; " +
        "echo sdk \$s; \$q " + Adb.q(LINK) + " 2>&1; echo '#~#'; \$q " + Adb.q(TvShell.NOT_YOUTUBE) + " 2>&1; echo '#~#'; " +
        "cmd package resolve-activity --brief --query-flags 65536 -a android.intent.action.VIEW -c android.intent.category.BROWSABLE -d " + Adb.q(LINK) + " 2>&1"

    /** [now]: the package that opens the link, "" when the TV asks which app (or has none). */
    data class State(val sdk: Int, val apps: List<String>, val now: String) {
        fun json(): JSONObject = JSONObject().put("apps", JSONArray(apps)).put("now", now)
    }

    fun parse(out: String): State {
        val part = out.replace("\r", "").split("#~#")
        val sdk = Regex("(?m)^sdk (\\d+)").find(part[0])?.groupValues?.get(1)?.toIntOrNull()
        if (part.size < 3 || sdk == null) throw IOException("not connected")
        val apps = Home.youtubeApps(Home.queryPackages(part[0]), Home.queryPackages(part[1]))
        val now = Home.queryPackages(part[2]).lastOrNull().takeUnless { it == "android" || "ResolverActivity" in part[2] } ?: ""
        return State(sdk, apps, now)
    }

    fun read(sh: (String) -> String): State = parse(sh(READ))

    /** The commands that give YouTube's links to [pkg] among [apps]; [pkg] "": every app back to how Android has it. */
    fun command(sdk: Int, apps: List<String>, pkg: String): String {
        require(apps.all { Pkg.valid(it) } && (pkg.isEmpty() || pkg in apps)) { "bad app" }
        val u = "--user \$u"
        // the chosen app last: a verified one among the others would keep the links while still allowed
        val cmds = apps.sortedBy { it == pkg }.flatMap { a ->
            if (sdk < 31) listOf("pm set-app-link $u $a " + if (a == pkg) "always" else "undefined")
            else if (pkg.isEmpty()) listOf("pm set-app-links-allowed $u --package $a true", "pm set-app-links-user-selection $u --package $a false all")
            else if (a == pkg) listOf("pm set-app-links-allowed $u --package $a true", "pm set-app-links-user-selection $u --package $a true all")
            else listOf("pm set-app-links-allowed $u --package $a false")
        }
        return "u=" + TvUser.ID + "; " + cmds.joinToString("; ") { "$it 2>&1" } + "; " + if (pkg.isEmpty()) "rm -f $MARK" else "touch $MARK"
    }

    /** Sets the choice and answers what the TV does now. */
    @Throws(IOException::class)
    fun choose(sh: (String) -> String, pkg: String): State {
        val have = read(sh)
        require(pkg.isEmpty() || pkg in have.apps) { "that app does not open YouTube links" }
        val said = sh(command(have.sdk, have.apps, pkg))
        val now = read(sh)
        if (Pkg.failed(said) && (pkg.isEmpty() || now.now != pkg)) throw IOException(said.trim().lines().first().take(160))
        return now
    }

    /** "Remove everything": back to the TV's own way, only when a choice was made here. */
    fun undo(sh: (String) -> String) {
        if (sh("ls $MARK 2>/dev/null").trim() == MARK) choose(sh, "")
    }
}
