package dev.tvremote.core.ontv

import dev.tvremote.core.Words
import dev.tvremote.core.adb.Pkg
import dev.tvremote.core.adb.TvShell
import dev.tvremote.home.HomeConfig
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

/**
 * "Remove everything": the TV as it was before the project's apps (the user, 2026-12-26). In this order, so that a TV is never left without
 * a home screen: Undo of Optimize TV and of the home swap, a check that a home screen other than TV Home is there, TV Home and the other
 * apps, and TV Setup last (on the TV web page it is TV Setup itself that runs this). [undo]: Setup.undo; [left]: whether Undo left an app off.
 */
class RemoveAll(private val sh: (String) -> String, private val lang: String, private val undo: () -> Unit, private val left: () -> Boolean, private val log: (String) -> Unit) {
    companion object {
        const val SETUP = RulesClient.SETUP
        private const val NAMED = "/data/local/tmp/tvr-*"
        /** Every file this project keeps on a TV, but the list of permissions the Privacy check took away: the only way to give them back. */
        const val FILES = "for f in $NAMED; do case \$f in *privacy-revoked*) ;; *) rm -rf \$f;; esac; done"
        /** What may be kept, by package, in the order shown: the apps a person may go on using without TV Setup. */
        val EXTRAS: List<Bundle.App> get() = Bundle.apps.filter { it.pkg != HomeConfig.PKG }
        private const val WAIT = 20                                   // s for TV Setup to be gone
    }

    var pause: (Long) -> Unit = { Thread.sleep(it) }
    private fun t(id: String, vararg a: Pair<String, Any?>) = Words.get(lang, id, *a)
    private fun ours(): Set<String> = Pkg.list(sh, TvUser.USER, empty = true).filter { it.startsWith("dev.tvremote.") }.toSet()   // the Phone app (dev.tvremote.phone), where a TV has it, is never touched: it may be what runs this

    /** What the dialog shows: our apps on this TV, whether the home screen changes, and a private DNS that is set. */
    fun plan(): JSONObject {
        val have = ours()
        val home = LauncherSwap(sh)
        val dns = if (sh("settings get global private_dns_mode").trim() == "hostname") sh("settings get global private_dns_specifier").trim().takeIf { it != "null" } ?: "" else ""
        return JSONObject().put("extras", JSONArray(EXTRAS.filter { it.pkg in have }.map { JSONObject().put("pkg", it.pkg).put("name", it.name) }))
            .put("home", HomeConfig.PKG in have).put("setup", SETUP in have).put("home_ok", home.others(HomeConfig.PKG).isNotEmpty() || home.state() != null).put("dns", dns)
    }

    /** [keep]: the extras that stay. [leaving] is called right before TV Setup goes: from then on a page it serves gets no more answers. */
    @Throws(IOException::class)
    fun run(keep: Set<String>, dns: Boolean, leaving: () -> Unit) {
        val swap = LauncherSwap(sh)
        val rec = swap.state()
        if (rec != null && rec.state != "rolledback" || swap.others(HomeConfig.PKG).isEmpty()) swap.rollback("user")   // before Undo, which forgets the record
        undo()
        if (left()) throw IOException("removeall:apps_off")           // their list and TV Setup stay, for a second try
        val have = ours()
        if (HomeConfig.PKG in have) {
            val back = swap.others(HomeConfig.PKG).firstOrNull { it == rec?.prev } ?: swap.others(HomeConfig.PKG).firstOrNull()
                ?: throw IOException("removeall:no_home")              // TV Home is all this TV has: it stays, and so does TV Setup
            if (swap.homeNow().substringBefore('/').let { it == HomeConfig.PKG || LauncherSwap.badHome(it) }) sh("cmd package set-home-activity $back 2>/dev/null")
            sh("am start -a android.intent.action.MAIN -c android.intent.category.HOME")
            log(t("removeall.home_back"))
            remove(HomeConfig.PKG, "TV Home")
            if (LauncherSwap.badHome(swap.homeNow())) sh("cmd package set-home-activity $back 2>/dev/null")
        }
        for (a in EXTRAS) if (a.pkg in have && a.pkg !in keep) remove(a.pkg, a.name)
        if (dns) { sh(TvShell.tvset("dns", "")); log(t("removeall.dns_back")) }
        YoutubeLinks.undo(sh)                                         // "YouTube links open with", before its mark goes with the files
        sh(FILES)
        sh("am start -a android.intent.action.MAIN -c android.intent.category.HOME")
        for (p in have.filter { it.startsWith("$SETUP.") }) remove(p, p)   // the keys and voice add-ons: no use without TV Setup
        if (SETUP !in have) return
        log(t("removeall.last"))
        leaving()
        pause(2500)                                                   // the page asks once a second: it has to hear that
        sh("(trap '' HUP PIPE; pm uninstall $SETUP) >/dev/null 2>&1 &")   // apart from this link, which may be TV Setup's own
        for (i in 0 until WAIT) { pause(1000); if (!Pkg.installed(sh, SETUP)) return }
        throw IOException("removeall:setup_stays")
    }

    private fun remove(pkg: String, name: String) {
        val said = sh("pm uninstall $pkg 2>&1").trim()
        if (Pkg.installed(sh, pkg)) throw IOException(t("removeall.stays", "name" to name) + " " + said.take(120))
        if (name != pkg) log(t("removeall.gone", "name" to name))
    }
}
