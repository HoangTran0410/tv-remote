# Flow: another launcher as the home screen

Read [README.md](README.md) first: change the row a fault belongs to, and this file in the same commit.

**Code:** `app/shared/src/main/kotlin/dev/tvremote/core/ontv/LauncherSwap.kt` (`LauncherSwap`, `LauncherWatch`),
`app/shared/src/main/kotlin/dev/tvremote/core/ontv/LauncherInstall.kt`, `app/shared/src/main/kotlin/dev/tvremote/core/ontv/Setup.kt`,
`app/shared/src/main/kotlin/dev/tvremote/core/ontv/Rescue.kt`, `app/shared/src/main/kotlin/dev/tvremote/core/manage/SetupApi.kt`,
`app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/LauncherGuard.kt`, `app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/Reoptimize.kt`,
`app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/HomeKey.kt`, `app/tvsetup/src/main/kotlin/dev/tvremote/setup/BootReceiver.kt`,
`app/shared/src/main/kotlin/dev/tvremote/core/Census.kt` (`Census.swap`).

**Tests:** `app/shared/src/test/kotlin/dev/tvremote/core/LauncherTest.kt`: each row names its test.

## The goal, for the person

Pressing Home opens the launcher they picked, on every TV, with nothing to do by hand, and the TV never ends up with no way
home (a boot loop, a black screen, no Wi-Fi). Where the TV does not let the home screen itself change, TV Setup's key filter
sends Home there instead: the person sees the same thing. An error only when neither can work, and it says the one thing to do.

## Two ways to make Home open a launcher

| Way | What is done on the TV | The record (`LauncherSwap.REC`) |
|---|---|---|
| **swap** | the TV's own launchers and the setup wizard's Home off, the new one the HOME role, Home pressed and checked | `off` = what went off, `why` = "" |
| **key** (`LauncherSwap.byKey`) | nothing off; TV Setup's rule `homekey` = the launcher (`HomeKey`: a short Home press opens it, a long one is the TV's own), then up to `LauncherSwap.KEYS_WAIT` s for its key filter to run (`keys` in TV Setup's rules state, `KeysBridge.bound`; the add-on TV Setup Keys goes in first); the role set (not for `boot`) | `off` = [], `why` = `key`, kept once the filter runs; `LauncherSwap.via` says why |

The key way needs TV Setup 0.26.3+ (`SetupNeed` "homekey"). Without it: `SetupNeed.Missing`, every client's one
Install / Update TV Setup question (Optimize TV too: its other steps are done by then); nothing stays off.

## Entry points: all call `LauncherSwap.take`

| Where | Code | After |
|---|---|---|
| Optimize TV (TV Setup, phone, computer) | `app/shared/src/main/kotlin/dev/tvremote/core/ontv/Setup.kt:takeHome` | log "Home screen: TV Home" (`LauncherSwap.homeOpens`); via `wifi` adds `launcher.key_wifi` (forget the Wi-Fi, join again, Optimize again: a full swap) |
| Launcher gallery (page, TV Setup) | `app/shared/src/main/kotlin/dev/tvremote/core/ontv/LauncherInstall.kt:run` | swap: the 30 s Keep question; key: kept at once |
| Settings page, Home screen | `app/shared/src/main/kotlin/dev/tvremote/core/manage/SetupApi.kt:homeSet` | answers `LauncherSwap.homeOpens`; the TV's own launcher picked = the way back |
| A firmware update (TV Setup, daily) | `app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/Reoptimize.kt:homeBack` | swap: chosen again, or `take` again; key: nothing (the rule survives updates) |

Via `home` and `wifi_unknown` (TVs the swap does not know yet) go to the census: `home:key:<via>`, `launcher:key:<via>`.

## LauncherSwap.take(pkg): the cases, in order

Cases (`app/shared/src/main/kotlin/dev/tvremote/core/ontv/LauncherSwap.kt:WHYS`): crash, home, timeout, interrupted, user, wifi, wifi_unknown, cast, zte, users, nowizard, mitv, board, boot, keys, key, system_crash

| # | Told apart by | Way | Test |
|---|---|---|---|
| 0 | not a launcher (no HOME activity) | none: false, nothing touched | `aPackageWithNoHomeActivityIsRefusedUntouched` |
| 1 | a key-way record from before | its rule is dropped and its record forgotten first (a failed pick below then leaves no record naming the old launcher), then the rows below | `theWayBackFromTheKeyFilterLetsHomePassAndANewPickReplacesIt` |
| 2 | Chromecast / Google TV Streamer (`LauncherSwap.CAST_HOSTS`): the wizard off breaks casting | key, via `cast` | `aChromecastKeepsItsWizardForCastingAndTvSetupTakesHome` |
| 3 | `com.control.device` (a ZTE box that factory-resets with no system launcher on) | key, via `zte` | `aZteBoxWithItsResetWatchdogKeepsItsLauncherOn` |
| 3b | 2+ Android users (a Google TV profile), any brand: launcherx off is a crash loop, RescueParty resets settings, then "Can't load Android system" and a factory reset (Skyworth's remote service asks launcherx's provider per hotkey, cleanyourtv issue 2973; a TCL G10, Google TV 14, support 65513868) | key, via `users` | `aSecondUserKeepsLauncherxOn` |
| 3c | Xiaomi PatchWall `com.mitv.tvhome` on Android 14+ (MiTV OS 4): MiTvSystemUI reads it on every volume press, off = an NPE, SystemUI restarts, the screen goes blank as if the TV turned off (MiTV-ASTR0, cleanyourtv PR 3848) | key, via `mitv` | `aXiaomiOnAndroid14KeepsPatchWallOnForItsVolumeKeys` |
| 3d | this TV crash-looped after an earlier swap (S1 left `LauncherSwap.CRASHED`; a Condor AI PONT, Android TV 11, census a2c93330, launcherx off with tvlauncher): never a second swap | key, via `system_crash` | `aTvThatCrashLoopedAfterASwapIsNeverSwappedAgain` |
| 3e | launcherx among the home screens but no setup wizard, Android 10-11: a box that is not a real Google TV; 3 of 3 such swaps failed (census: Condor a2c93330 and KOBRA X1 11559f21 `system_crash`, p281 874f1ceb `timeout`) | key, via `nowizard` | `launcherxOnABoxThatIsNoGoogleTvStaysOn` |
| 4 | a MOKA board (`LauncherSwap.NO_SWAP`): the wizard comes back each boot, a boot loop | key, via `board` | `aMokaBoardGetsHomeByTheKeyFilterAndNothingIsTouched` |
| 5 | no FallbackHome, the launcher not direct-boot aware: a black screen at boot | key, via `boot`, the role NOT set | `noFallbackHomeNeedsALauncherThatStartsBeforeTheUnlock` |
| 6 | the wizard's Home cannot go off alone, and a saved Wi-Fi is the wizard's (`LauncherSwap.wifiSafe` false): off = offline | everything back on, key, via `wifi` (issue #9, a TCL) | `aWizardHoldingTheWifiLeavesHomeToTheKeyFilter` |
| 7 | same, the Wi-Fi's owner cannot be read (`LauncherSwap.wifiSafe` null) | key, via `wifi_unknown` | `aWizardHoldingTheWifiLeavesHomeToTheKeyFilter` |
| 8 | swapped, but Home lands elsewhere (the wizard, a stock launcher, a picker) | everything back on, key, via `home` | `aHomeThatDoesNotLandIsPutBackAndTheKeyFilterHasIt`, `homeIsWhatTheHomeKeyOpensNotOnlyTheRole` |
| 9 | swapped, Home lands on it | swap: pending (the Keep question) or kept | `swapMakesItHomeAndRecordsWhatWentOff` |
| 10 | a step hung so long the watchdog rolled back meanwhile | false, `interrupted` | `aSwapThatOutlivedTheWatchdogIsUndoneAgain` |
| 11 | rows 2-8 with TV Setup older than 0.26.3, or none | `SetupNeed.Missing`, nothing stays off | `aTvSetupTooOldForTheKeyFilterIsAskedForAndNothingStaysOff` |
| 12 | rows 2-8, TV Setup did not take the rule | false, `refused` = the via: the words `launcher.why_<via>` | `everyReasonHasWords` |
| 13 | rows 2-8, the rule taken but the key filter not running after `KEYS_WAIT` s (issue #9, TCLs: Optimize said "through TV Setup", Home went to the TCL launcher; a TCL G10 with 2 users: TCL's `AUTO_START` op held the add-on unbound, lifted by `KeysAddon.lifts` + `KeyFix.rebind` since support 73888863) | the rule dropped, no record kept, false, `refused` = `keys`: "kept its own home screen" + turn on TV Setup Keys in Accessibility; to the census (`home:keys`) | `aKeyFilterThatNeverStartsIsNotCalledHome`, `aKeyFilterThatComesUpWhileTheAddOnGoesInKeepsHome` |

The launcher picked is opened with the Home intent (`-a MAIN -c HOME -n`), never by its name alone: an intent with no action crashed a WINBOX
box's own launcher (`LauncherH616` `onNewIntent`, support 41574561, 2027-01-02).

## After: the watchdog (`LauncherWatch.check` in TV Setup's `LauncherGuard`, every 3 s while a record is active)

| Record | Seen | Then | The person sees | Test |
|---|---|---|---|---|
| swap, pending | no answer in time | rollback `timeout` | the "went back" notice | `watchdogWaitsForPendingThenRollsBackOnTimeout` |
| swap | Home on the wizard / a picker / the fallback, or the wizard on again (an Acer at boot, a TCL in seconds) | rollback, then key, via `home` | nothing: Home still opens the launcher | `theWizardWholeBackOnAfterABootGoesToTheKeyFilter`, `theWizardsHomeBackOnAfterABootGoesToTheKeyFilter` |
| swap | same, but the key filter does not run (row 13) | rollback, nothing kept | the notice, why `keys` | `theWatchdogSaysSoWhenTheKeyFilterCannotTakeHomeBack` |
| swap | the launcher was uninstalled | rollback `home` (no launcher for the key way) | notice | `watchdogRollsBackOnABadHomeAndOnlyAfterKeepToo` |
| swap or key | the launcher crashed twice in 5 min | rollback `crash` | notice | `theKeyWayIsGuardedForCrashesOnly` |
| key | where Android sends Home | ignored: Home is the filter's | | `theWizardWholeBackOnAfterABootGoesToTheKeyFilter` |
| key | the TV's own home screen came to the front by itself in the last few seconds (Back out of an app, an app closing; an AOC), not after a long Home: `LauncherWatch.cameHome` | `HomeKey.landed` opens the launcher picked | the launcher picked | `theTvsOwnHomeComingUpByItselfOpensTheLauncherPickedInTheKeyWay` |

### The system parts after a swap (a TV that boot-loops cannot say so: the next boot looks back)

`LauncherWatch.system`, from `LauncherGuard` every 30 s while the record is the swap way (`Rec.swapWay`: launcherx or the wizard in `off`),
`kept`, and its first boot not yet seen fine (`Rec.ok`). One shell call, `LauncherWatch.LOOK` (about 25 ms, under 1 KB on the API 34
emulator): dropbox's `system_server_crash`, `system_app_crash`, `system_app_native_crash`, `system_server_native_crash`, `SYSTEM_TOMBSTONE`
lines (the TV's local time, read in its own zone), the rescue properties, the reboot history, the uptime. Pure decision: `LauncherWatch.systemLoop`.
`BootReceiver` starts TV Setup after a boot while that look is due (`LauncherGuard.watching`), so it runs even where nothing else wants TV Setup.

| # | Seen | Then | The person sees | Test |
|---|---|---|---|---|
| S1 | 3 system crashes within 10 min since the swap, or a rescue level > 0 / an attempted reboot or factory reset in the properties, or 4 reboots within 30 min of the swap | rollback `system_crash` (leaves `LauncherSwap.CRASHED`: row 3d), then `byKey` via `system_crash`; the census hears `rolledback` | nothing when the key way takes Home; else the notice `launcher.why_system_crash` | `aCrashLoopAfterTheSwapPutsTheTvsOwnHomeBackAndKeepsHomeOnTheLauncherPicked`, `dropboxCrashesOfSystemPartsSinceTheSwapAreALoop` |
| S2 | a boot after the swap has run 5 min with none of S1 | `Rec.ok`, never looked at again; the census hears `ok` once | | `aFirstBootThatRanFineEndsTheLookingOnce` |
| S3 | the key way, a rolled-back swap, a swap older than 6 h | not looked at | | `theKeyWayAndARolledBackSwapAreNeverLookedAt` |

### What the census hears (`Census.swap`, `POST /v1/swap`, same switch and install id as the ping; off: no thread, no shell call)

`began` (swap way only, in `LauncherSwap.take` just before the first `pm disable`, waiting up to 3.5 s so it leaves the TV first; a failure never
blocks the swap), `ok` (S2), `rolledback` (in `LauncherSwap.rollback`, with the why, for a swap-way record that was not already rolled back).
Sent by whichever client runs `take` / `rollback` (Phone and Computer apps too: their own switch and id, `app` says which); `ok` and the watchdog's
`rolledback` come from TV Setup. Test: `theCensusHearsBeganBeforeAnythingIsTurnedOffThenRolledBack`, `theCensusHearsOkOnceAndNothingWithTheSwitchOff`.

Key way at boot and on waking (`HomeKey.trigger`, before the watchdog starts): the TV's own home screen on the screen (Google's
launchers, or any of `HomeKey.own`: an AOC's launcher was not one of Google's, so it stayed after a reboot) opens the launcher picked.

## The way back: always `LauncherSwap.rollback`

It turns on what the record turned off, chooses the home before, and drops the `homekey` rule of a key-way record (`LauncherSwap.dropKey`).
Called by: Keep's Go back and the notice (`user`), the gallery's "Use the TV's own home screen", the Settings page when the TV's own
launcher is picked, Optimize's Undo (`app/shared/src/main/kotlin/dev/tvremote/core/ontv/Setup.kt:undo`, before the record is deleted), the watchdog.
Optimize's Undo turns its own apps on first, each within `Setup.SLOW` s (`timeout`, toybox): one that hangs pm is skipped, named and
kept on Optimize's record, three in a row stop it (`undoSkipsAnAppThatHangsAndNamesIt`); the rollback after it is unchanged.
"Remove everything" (`app/shared/src/main/kotlin/dev/tvremote/core/ontv/RemoveAll.kt:run`): the rollback, then Optimize's Undo. It stops there, with nothing
uninstalled, while an app is still off or the TV has no other home screen; TV Home goes only after Home is set to the old one, TV Setup last.
A Chromecast or ZTE sent to the key way by 0.32.1 or older has no record: `LauncherSwap.dropKey` tells them by the TV itself
(`aChromecastSentByAnOlderVersionWithNoRecordStillLetsHomePass`). A launcher uninstalled while it has the key: `HomeKey.pkg` finds no
home activity and Home passes to the TV's own.
No record: the TV's own launchers that are off are read with `Pkg.list` (`pm list packages -d`); a read the TV did not answer (the
package service stalled: "Failure calling service", an empty reply) is asked once more after 2 s, then the rollback throws "rollback not
done" and turns nothing on from a guess (the record is kept; the watchdog or the person tries again) (`PkgAskTest`).
Every `pm enable` / `disable-user` / `list` here and in Optimize carries `TvUser.USER` (the user in front, `am get-current-user`, 0 on
Android 7 and older): on a Google TV with a profile switched in, user 0 alone was changed and read back (measured, dev/decisions/tv-setup.md
"Profiles"). Optimize's plan refuses (`optimize.cant_check_apps`) when the Settings / input handlers cannot be listed (`Activities`, the
`dumpsys package` resolver table on Android 8 and older), so nothing the TV needs is offered for turning off.

## "What does Home open?": `LauncherSwap.homeOpens`

A kept key-way record whose launcher is still there: that launcher; else the HOME role (`LauncherSwap.homeNow`). Used where a person
reads it or where Home is pressed for them: Optimize's log, the Settings page (`app/shared/src/main/kotlin/dev/tvremote/core/manage/SetupApi.kt:tvsetRead`),
"TV frozen" (`app/shared/src/main/kotlin/dev/tvremote/core/ontv/Rescue.kt:run`: `input keyevent` passes the filter by, so it opens TV Home itself).
The Phone app's Home (`app/shared/src/main/kotlin/dev/tvremote/core/ontv/RulesClient.kt:homeByKey`): in the key way, on any brand, it asks TV Setup to open
the launcher; injected plainly it would show the TV's own home until the watchdog's look (support 14963934).
Checkout's "never wipe the home screen" and uninstall's "never the home screen" read the role: in the key way the TV's own launcher
is still the system's home.

## Asking Android which app is Home

Every question goes with MATCH_DEFAULT_ONLY: `LauncherSwap.RESOLVE_HOME`'s fallback (`--query-flags 0x10000`, then without it
where an older Android lacks the flag) and TV Setup's own `resolveActivity(HOME)` (`app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/HomeBar.kt:homes`,
`app/tvsetup/src/main/kotlin/dev/tvremote/setup/home/HomeKeys.kt:defaultHome`, `app/tvsetup/src/main/kotlin/dev/tvremote/setup/rules/Kids.kt:free`).
A TV with a HOME entry that is not DEFAULT (a remote's updater, `com.telink.lt/.BtOtaUpdate` on a Haier, cleanyourtv #4068):
the shell's question without the flag drops the saved Home, Home then opens Android's picker; an app's answers the picker
("android"), so kids mode locked the launcher picked and the Home bar took it for an app. Measured on the API 34 emulator
2026-11-17; `app/shared/tests/home_resolve.test.js` fails on a question without the flag.
