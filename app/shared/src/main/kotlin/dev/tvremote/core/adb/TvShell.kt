package dev.tvremote.core.adb
import dev.tvremote.core.ontv.Foreground
/**
 * Shell recipes run on the TV for the Apps tab (clean, back up, restore, log) and the TV card (restart, DNS, quick settings).
 * app/shared/tests/tvshell_cases.json holds what each must give (TvShellTest); all three remotes run these, so they change
 * a TV in exactly the same way. Anything a person typed is checked
 * here first and throws IllegalArgumentException.
 */
object TvShell {
    private val PKG = Pkg.RE
    private val COMP = Regex("[A-Za-z][A-Za-z0-9_.]*/[A-Za-z0-9_.\$]+")
    private val HOST = Regex("(?=.{4,253}\$)[a-z0-9]([a-z0-9-]*[a-z0-9])?(\\.[a-z0-9]([a-z0-9-]*[a-z0-9])?)+")
    private val SINCE = Regex("[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}\\.[0-9]{3}")
    private val NUM = Regex("-?[0-9]{1,10}")
    private val PERM = Regex("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+")

    /**
     * A sentence for the TV to look up, not a command: YouTube's results when the TV has YouTube, since the Assistant of Android
     * TV knows no Vietnamese (an FPT Play box spun on it for good) and some TVs have no search at all; else the TV's own search /
     * Assistant. Prints "yt" or "gs" for what took it, nothing when nothing did. YouTube only when enabled: an FPT box ships it switched
     * off, and the link then failed with no search at all.
     */
    fun search(q: String): String {
        val s = q.trim().take(300)
        require(s.isNotEmpty()) { "empty query" }
        return "q='cmd package query-activities --brief -a android.intent.action.VIEW -c android.intent.category.BROWSABLE -d'; " +
            "u=\$(\$q " + Adb.q(youtube("x")) + " 2>/dev/null | grep /); b=\$(\$q " + Adb.q(NOT_YOUTUBE) + " 2>/dev/null | grep /); y=; " +
            "for a in \$u; do case \"\$b\" in *\"\$a\"*) ;; *) y=\${a%%/*}; break;; esac; done; " +
            "[ -z \"\$u\" ] && pm list packages -e 2>/dev/null | grep -qx package:$YOUTUBE && y=$YOUTUBE; " +   // Android 5-6: no query-activities
            "if [ -n \"\$y\" ]; then " + cold("\$y") + "if am start -a android.intent.action.VIEW -d " + Adb.q(youtube(s)) + " -p \$y 2>&1 | grep -q Error; then c=; else echo yt; fi; " +
            again(youtube(s)) +
            "else am start -a android.search.action.GLOBAL_SEARCH --es query " + Adb.q(s) + " 2>&1 | grep -q Error || echo gs; fi"
    }
    /**
     * [q] looked up inside the app [pkg] ("mở vtv3 trên fpt play"), in this order: [url] (the list's web search for it, aimed at [pkg] when
     * installed, else Android picks), the app's own SEARCH screen (found by asking the TV, [q] as `query`), else nothing. Prints "url",
     * "search" or "none"; on "none" the caller just opens the app. Nothing is pressed on the results.
     */
    fun searchIn(pkg: String, url: String?, q: String): String {
        pkg(pkg)
        val s = q.trim().take(300)
        require(s.isNotEmpty()) { "empty query" }
        require(url == null || (url.startsWith("https://") && url.length < 1000)) { "bad link" }
        val p = Adb.q(pkg)
        // [pkg] only while it is on (an FPT box keeps Google's YouTube installed but off: -p there is an error); else the app that takes
        // this link and not every link ([NOT_YOUTUBE]: browsers, Downloader), so TizenTube / SmartTube get YouTube's, not a chooser
        val pick = if (url == null) "" else "g=\$(cmd package query-activities --brief -a android.intent.action.VIEW -d '$NOT_YOUTUBE' 2>/dev/null); " +
            "for a in \$(cmd package query-activities --brief -a android.intent.action.VIEW -d " + Adb.q(url) + " 2>/dev/null | grep /); do " +
            "case \"\$g\" in *\"\$a\"*) ;; *) t=\"-p \${a%%/*}\"; break;; esac; done; "
        val words = url != null && SEARCH_LINK in url                // a search in a Cobalt app may need the link twice
        return "p=$p; r=none; t=; c=; if pm list packages -e \$p 2>/dev/null | grep -qx \"package:\$p\"; then t=\"-p \$p\"; else $pick fi; " +
            (if (words) "k=\${t#-p }; " + cold("\$k") else "") +
            (if (url != null) "am start -a android.intent.action.VIEW -d " + Adb.q(url) + " \$t 2>&1 | grep -q Error || r=url; " else "") +
            (if (words) "[ \$r = url ] || c=; " + again(url!!) else "") +
            "if [ \$r = none ] && cmd package query-activities --brief -a android.intent.action.SEARCH 2>/dev/null | grep -q \"^ *\$p/\"; then " +
            "am start -a android.intent.action.SEARCH -p \$p --es query " + Adb.q(s) + " 2>&1 | grep -q Error || r=search; fi; echo \$r"
    }
    /**
     * Shell, before a search link is sent: `c` = the package when [app] (a shell word) is one of [COBALT] and not running, else empty.
     * Cobalt apps (YouTube written for TVs) started by the link open the search page with the words lost; once running, the same
     * link works (seen on a TX3 box, TizenTube 2.0.3).
     */
    private fun cold(app: String) = "c=; case \"$app\" in " + COBALT.joinToString("|") + ") pidof $app >/dev/null 2>&1 || c=$app;; esac; "
    /** Shell, after it: 5 s later and apart from this command (nobody waits), the link once more, only while that app is still in front. */
    private fun again(url: String) = "if [ -n \"\$c\" ]; then (trap '' HUP PIPE; sleep 5; " + Foreground.CMD + " | grep -q \" \$c/\" && " +
        "am start -a android.intent.action.VIEW -d " + Adb.q(url) + " -p \$c) </dev/null >/dev/null 2>&1 & fi; "
    /**
     * For a link started without the shell (TV Setup's voice screen): what to run right after [url] started [pkg] when `pidof` found
     * it not running before. Null: this app or link needs no second send.
     */
    fun searchAgain(pkg: String, url: String): String? {
        pkg(pkg)
        return if (pkg in COBALT && SEARCH_LINK in url) "c=$pkg; " + again(url) else null
    }
    /** The only intent actions a voice command starts: a Settings screen, or Google's pairing screen (the list's "settings"; sign_voice.py checks the same). */
    private val SETTING_ACTION = Regex("^(?:android\\.settings\\.[A-Z_]+|com\\.google\\.android\\.intent\\.action\\.CONNECT_INPUT)$")

    /**
     * Shell: starts the first of [actions] this TV has a screen for (a TV answers "Error" for one it lacks; the Bluetooth page differs per brand), else the
     * TV's settings. Prints "ok" or "fallback". An action is checked here, so a caller can never start anything else with it.
     */
    fun setting(actions: List<String>): String {
        require(actions.isNotEmpty() && actions.all { SETTING_ACTION.matches(it) }) { "not a settings page" }
        return "for a in " + actions.joinToString(" ") + "; do o=\$(am start -a \$a 2>&1); case \"\$o\" in *Error*|*xception*) ;; *) echo ok; exit 0;; esac; done; " +
            "am start -a android.settings.SETTINGS >/dev/null 2>&1; echo fallback"
    }
    /**
     * Whichever app opens YouTube's links and not every link: Google's YouTube, Cobalt (YouTube for set-top boxes: an FPT Play box switches
     * Google's off and ships it), SmartTube, ... found by asking the TV, so no list to keep. Browsers and Downloader take any link: left out
     * by also asking who opens [NOT_YOUTUBE]. None: the TV's search, last, since on a box with no Google account a press on its results does nothing.
     */
    const val YOUTUBE = "com.google.android.youtube.tv"
    const val NOT_YOUTUBE = "https://example.com/results?search_query=x"
    private const val SEARCH_LINK = "youtube.com/results?search_query="
    fun youtube(q: String) = "https://www.$SEARCH_LINK" + java.net.URLEncoder.encode(q.trim(), "UTF-8")
    /** YouTube apps built on Cobalt: TizenTube, its repack on FPT boxes, Google's YouTube for TV. SmartTube is not one. */
    val COBALT = listOf("io.gh.reisxd.tizentube.cobalt", "dev.cobalt.youtube", YOUTUBE)

    const val CLEAN = "a=\$(stat -f -c '%a %S' /data); pm trim-caches 999G >/dev/null 2>&1; sleep 2; echo \$a \$(stat -f -c '%a %S' /data)"

    const val REBOOT_PREP = "case \"\$(settings get secure always_on_vpn_app)\" in com.tailscale.ipn) ;; *) " +
            "pm path com.tailscale.ipn >/dev/null 2>&1 && ip addr | grep -qE 'inet 100\\.(6[4-9]|[7-9][0-9]|1[01][0-9]|12[0-7])\\.' " +
            "&& { settings put secure always_on_vpn_app com.tailscale.ipn; settings put secure always_on_vpn_lockdown 0; };; esac; echo ok"

    private const val HOME_LIST = "cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.HOME"
    private const val HOME_NOW = "{ " + dev.tvremote.core.ontv.LauncherSwap.RESOLVE_HOME + "; } | tail -n 1"

    /**
     * Shell test: does the TV resolve names right now? A name made up on the spot, that the wildcard services sslip.io and
     * nip.io answer with the address written in it: never in the TV's cache, so a DNS that stopped working cannot pass on
     * answers it gave earlier (www.google.com passed that way on a Sony with Tailscale, and YouTube then failed for good).
     */
    const val NAMES_WORK = "{ r=t\$RANDOM\$RANDOM; timeout 5 ping -c 1 -W 3 \$r.1.2.3.4.sslip.io 2>&1 | grep -q '^PING ' || " +
            "timeout 5 ping -c 1 -W 3 \$r.1.2.3.4.nip.io 2>&1 | grep -q '^PING '; }"

    /** Where TV Setup notes a DNS filter it turned off because names stopped resolving with it ("<host> <seconds>"). */
    const val DNS_OFF = "tvr_dns_off"

    const val TVSET_READ = "echo sdk \$(getprop ro.build.version.sdk); echo dns_mode \$(settings get global private_dns_mode); " +
            "echo dns_host \$(settings get global private_dns_specifier); echo dns_off \$(settings get global $DNS_OFF); echo sleep \$(settings get secure sleep_timeout); " +
            "echo saver \$(settings get secure screensaver_enabled); echo saver_after \$(settings get system screen_off_timeout); " +
            "wm density; echo home \$(" + HOME_NOW + "); " + HOME_LIST + " | grep / | sed 's/^ */launcher /'"

    const val BOOT = "cmd package query-receivers --brief -a android.intent.action.BOOT_COMPLETED 2>/dev/null | grep / | sed 's/^ *//'"

    // then the live system and media volumes with their range: the volume_* keys are what Android last saved, often stale
    const val SETTINGS_READ = "for n in global secure system; do settings list \$n 2>/dev/null | sed \"s/^/\$n /\"; done; " +
        "for s in 1 3; do echo \"vol \$s \$(cmd media_session volume --stream \$s --get 2>/dev/null | grep 'volume is')\"; done"

    fun appInfo(pkg: String): String {
        pkg(pkg)
        return "p=$pkg; dumpsys package \$p | sed -n '/^Packages:/,\$p'; printf '\\043~\\043\\n'; pidof \$p; printf '\\043~\\043\\n'; " +
            "dumpsys meminfo \$p 2>/dev/null | grep -m1 -E '^ *TOTAL'; printf '\\043~\\043\\n'; $BOOT | grep \"^\$p/\""
    }

    fun perm(pkg: String, name: String, on: Boolean): String {
        pkg(pkg)
        if (!name.matches(PERM)) throw IllegalArgumentException("bad permission")
        return "pm ${if (on) "grant" else "revoke"} $pkg $name 2>&1 && echo ok"
    }

    fun backup(pkg: String): String {
        pkg(pkg)                                                      // exec 2>/dev/null: ADB sends stderr in the same stream, and dumpsys's
                                                                      // "Failed to write ... Broken pipe" (grep -m1 ends early) began every .tar, so none restored
        return "exec 2>/dev/null; trap '' HUP PIPE; p=$pkg; d=/data/local/tmp/tvr-bk-\$\$; rm -rf \$d; mkdir -p \$d/apk && cd \$d || exit 1; " +
            "for f in \$(pm path \$p | sed 's/^package://'); do ln -s \"\$f\" apk/\${f##*/}; done; " +
            "for k in obb data; do [ -d /sdcard/Android/\$k/\$p ] && ln -s /sdcard/Android/\$k/\$p \$k; done; " +
            "echo \$p > package.txt; dumpsys package \$p | grep -m1 versionName | cut -d= -f2 > version.txt; " +
            "tar -chf - * 2>/dev/null; cd /; rm -rf \$d"
    }

    fun restore(tar: String): String {
        if (!tar.matches(Regex("/data/local/tmp/tvr-rs-[0-9a-f]{8}\\.tar"))) throw IllegalArgumentException("bad restore path")
        return "t=$tar; d=\${t%.tar}; rm -rf \$d; mkdir -p \$d && cd \$d && tar -xf \$t 2>/dev/null; " +
            "ls apk/*.apk >/dev/null 2>&1 || { echo 'not a backup'; cd /; rm -rf \$d \$t; exit; }; " +
            "p=\$(cat package.txt 2>/dev/null); echo \"\$p\" | grep -qE '^" + Pkg.PATTERN + "\$' || p=; " +
            "s=\$(pm install-create -r | tr -dc 0-9); " +
            "for f in apk/*.apk; do cat \$f | pm install-write -S \$(stat -c %s \$f) \$s \${f##*/} - >/dev/null; done; " +
            "pm install-commit \$s 2>&1; " +
            "[ -n \"\$p\" ] && for k in obb data; do [ -d \$k ] && mkdir -p /sdcard/Android/\$k/\$p && cp -R \$k/. /sdcard/Android/\$k/\$p/; done; " +
            "cd /; rm -rf \$d \$t; echo package \$p"
    }

    fun log(pkg: String, since: String = ""): String {
        pkg(pkg)
        if (since.isNotEmpty() && !since.matches(SINCE)) throw IllegalArgumentException("bad time")
        val pick = if (since.isNotEmpty()) "-T '$since'" else "-t 300"
        return "p=\$(pidof $pkg); echo pid \$p; [ -n \"\$p\" ] && logcat -d -v threadtime --pid=\${p%% *} $pick | tail -n 500"
    }

    /**
     * The settings list (Health tab) changes simple settings. These stay read-only, here and on the page (js/tvread.js
     * settingLocked, the same pattern): a wrong value could cut the TV off from every remote (ADB, Wi-Fi, DNS, proxy, VPN),
     * leave it without a keyboard or stuck in a screen reader, open it to unknown apps, or break its first setup.
     */
    val SET_LOCKED = Regex("(?i).*(adb|develop|debug|provision|setup|verif|install|package|vpn|dns|proxy|wifi|airplane|bluetooth|mobile|tether|captive|ntp|" +
        "lock|password|policy|service|input_method|accessibility_enabled|touch_exploration|location|android_id|_uri|component|hidden_api|database|locale|" +
        "density|volume|boot|hdr|formats|user|" +
        "fac|zram|usb_mass|netstats|standby|safe_volume|shop|tuner|tcl|miracast|always_on_vpn|maintenance|earc_status).*")   // the TCL's list: factory flags, vendor switches, the Tailscale VPN
    /** ADB and Wireless debugging may be turned on (nothing is lost, the remotes only gain a way in), never off: js/tvread.js ON_ONLY */
    val ON_ONLY = mapOf("adb_enabled" to "1", "adb_wifi_enabled" to "1")
    /** Volumes in the settings list: Android's saved copy, so they go through the volume command ([Scenes.volume]), not `settings put` */
    val VOLUME = mapOf("volume_system" to 1, "volume_music" to 3)            // the others follow the media volume on a TV
    private val SET_NAME = Regex("[A-Za-z][A-Za-z0-9_.]{0,80}")
    private val SET_VALUE = Regex("[A-Za-z0-9 ._:+-]{0,100}")

    fun setting(table: String, name: String, value: String): String {
        if (table !in setOf("global", "secure", "system")) throw IllegalArgumentException("bad table")
        if (!name.matches(SET_NAME)) throw IllegalArgumentException("bad name")
        val only = ON_ONLY[name]
        if (only != null) { if (table != "global" || value != only) throw IllegalArgumentException("locked") }
        else if (SET_LOCKED.matches(name)) throw IllegalArgumentException("locked")
        if (!value.matches(SET_VALUE)) throw IllegalArgumentException("bad value")
        if (only != null)                                               // Android turns Wireless debugging back off without Wi-Fi: say so
            return "settings put global $name '$value'; sleep 1; [ \"\$(settings get global $name)\" = '$value' ] && echo ok || echo 'turned itself back off'"
        return "settings put $table $name '$value'; echo ok"
    }

    fun tvset(key: String, raw: String): String {
        var value = raw.trim()
        when (key) {
            "dns" -> {
                if (value.isEmpty()) return "settings put global private_dns_mode opportunistic; settings delete global private_dns_specifier >/dev/null 2>&1; settings delete global $DNS_OFF >/dev/null 2>&1; echo ok"
                value = value.lowercase(java.util.Locale.ROOT)
                if (!value.matches(HOST)) throw IllegalArgumentException("bad DNS name")
                return "trap '' HUP PIPE; m=\$(settings get global private_dns_mode); h=\$(settings get global private_dns_specifier); " +
                    "settings put global private_dns_specifier $value; settings put global private_dns_mode hostname; " +
                    "e=\$((\$(date +%s)+30)); while [ \$(date +%s) -lt \$e ]; do sleep 2; " +
                    "$NAMES_WORK && { settings delete global $DNS_OFF >/dev/null 2>&1; echo ok; exit; }; done; " +
                    "if [ \"\$h\" = null ]; then settings delete global private_dns_specifier >/dev/null 2>&1; else settings put global private_dns_specifier \"\$h\"; fi; " +
                    "[ \"\$m\" = null ] && m=opportunistic; settings put global private_dns_mode \$m; echo failed"
            }
            "sleep" -> return "settings put secure sleep_timeout ${int(value, 60000, 86400000, -1)}; echo ok"
            "saver" -> {
                if (value == "off") return "settings put secure screensaver_enabled 0; echo ok"
                return "settings put secure screensaver_enabled 1; settings put system screen_off_timeout ${int(value, 60000, 86400000)}; echo ok"
            }
            "density" -> {
                if (value == "reset") return "wm density reset; echo ok"
                return "wm density ${int(value, 100, 800)}; echo ok"
            }
            "home" -> {
                if (!value.matches(COMP)) throw IllegalArgumentException("bad home screen")
                return "$HOME_LIST | grep -qF '$value' || { echo 'not a home screen'; exit; }; " +
                    "cmd package set-home-activity '$value' >/dev/null 2>&1; echo home \$($HOME_NOW)"
            }
        }
        throw IllegalArgumentException("unknown setting")
    }

    private fun pkg(pkg: String) { if (!pkg.matches(PKG)) throw IllegalArgumentException("bad package name") }

    private fun int(value: String, lo: Long, hi: Long, also: Long? = null): Long {
        if (!value.matches(NUM)) throw IllegalArgumentException("bad number")
        val n = value.toLong()
        if (n != also && n !in lo..hi) throw IllegalArgumentException("out of range")
        return n
    }
}
