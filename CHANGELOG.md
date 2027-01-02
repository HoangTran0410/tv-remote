# Changelog / Nhật ký thay đổi

Ba số phiên bản, mỗi số chỉ tăng khi phần của nó đổi: `VERSION` (bản phát hành và app máy tính), `app/android/VERSION` (app điện thoại), `app/tv/VERSION` (app TV). Bản phát hành kèm file cài nằm ở [Releases](https://github.com/HoangTran0410/tv-remote/releases); các app tự kiểm tra bản mới ở đó.

Three version numbers, each bumped only when its own part changes: `VERSION` (the release and the computer app), `app/android/VERSION` (phone app), `app/tv/VERSION` (TV app). Releases with the install files are on the [Releases](https://github.com/HoangTran0410/tv-remote/releases) page; the apps check there for updates.

## Unreleased

- TV Home: changing the focus style from a phone left the app or the clock you were on with no ring (or two) until the next key press; the clock's ring now has the accent colour too.
- Uninstalling an app that came with the TV said only "DELETE_FAILED_INTERNAL_ERROR": now it says the app is part of the TV's software and to turn it off instead.
- Launchers: picking a home screen that was already open could crash that launcher (a WINBOX box's own one): it is now opened the way the Home key does.

## 0.66.1 - 2027-01-02

Web 0.66.1 · Phone app 0.63.1 · TV app 0.64.1 · TV Home 0.40.2 · TV Channels 0.30.0 · TV Games 0.30.0 · TV Apps 0.14.0

- Computer app on an old Mac (macOS 11): its window only said the browser needs an update, which did not help. TV Remote now opens in your browser instead, and the window says so.
- TV Setup: on a TV whose shared storage cannot be written (LineageOS TV on a laptop), TV Home, TV Channels, TV Games, TV Apps and updates failed with "No such file or directory". They now install from the app's own storage.
- Finding TVs with Wireless debugging: a phone with Wireless debugging on could be taken for an older TV on the same network, and that TV was then reported as "not paired" when its network ADB was simply off. TV Setup now says where to turn "ADB over network" back on.
- TV Setup on a box whose ADB is on but stuck (an X96 mini): it told you to turn on ADB debugging, which was already on. It now says to unplug the box for 10 seconds, and the self-check no longer says "ADB answers".
- TV Home, Manage from phone: the page now speaks TV Home's language instead of the phone's, and changing it under System > Language changes the page too.
- TV Home settings on every page: the preview and the theme pictures could turn blank (plain blue boxes) after the phone took its graphics memory back. They now draw themselves again.
- TV Home settings open before the pictures have come from the TV; a light passes over each preview still waiting for its picture. Manage from phone sends a third of the data, and a phone keeps the page until TV Home is updated.
- TV Home themes: every ready-made theme now shows apps as banners, like the live widgets beside them. Apply a theme again to get it.
- TV Home: the focus ring was missing on the clock and greeting after a theme changed the focus style, until a restart.

## 0.66.0 - 2026-12-31

Web 0.66.0 · Phone app 0.63.0 · TV app 0.64.0 · TV Home 0.40.1 · TV Channels 0.30.0 · TV Games 0.30.0 · TV Apps 0.14.0

- Phone app and computer app: support can now answer a support code. The reply opens in the app, with a line to write back; with the phone app closed it comes as a notification. Nothing is asked for unless you sent a code.
- Changing the home screen on an Android 10-11 box that has the Google TV home screen but is not a real Google TV: the TV's own launcher now stays on and the Home key opens yours. Turning it off made such boxes crash.

## 0.65.2 - 2026-12-30

Web 0.65.2 · Phone app 0.62.2 · TV app 0.63.2 · TV Home 0.40.1 · TV Channels 0.30.0 · TV Games 0.30.0 · TV Apps 0.14.0

- Notify the TV: record a voice message (up to 1 minute) in the phone or computer app and the TV plays it with a card; OK on the remote plays it again. It can be set for later, too (needs TV Setup 0.63.2).
- Telegram: send the bot a voice message and the TV plays it, from anywhere, an iPhone included (needs TV Setup 0.63.2).
- Notify the TV: ready sentences ("Dinner is ready!", "Call me back, please"...) and the last ones you sent, one tap each.
- TV Home screensaver: "Lunar date on the screensaver" (Customize, Screensaver) turns the lunar day and animal year on or off. It now starts off, except where TV Home is in Vietnamese or Chinese, or the TV in Korean (#53, thanks to balkie31).

## 0.65.1 - 2026-12-29

Web 0.65.1 · Phone app 0.62.1 · TV app 0.63.1 · TV Home 0.40.0 · TV Channels 0.30.0 · TV Games 0.30.0 · TV Apps 0.14.0

- Phone app: updating no longer closes the app on a phone that cannot open Android's install screen; it offers the download in the browser instead.
- TV Setup connects again as soon as the TV's ADB port is back, instead of waiting a minute or more; an app limit or the sleep timer could miss its moment in between.
- TV Setup on a phone no longer installs TV Setup Keys and turns on its accessibility service by itself; where it was on for no reason, it is turned off.
- Remote on the web page: Draw on the TV, Apps and Customize TV Home no longer show an error when pressed before the page has finished loading; the press waits for the page.
- TV Setup: a log sent to support now says why the last update of TV Setup did not install.

## 0.65.0 - 2026-12-27

Web 0.65.0 · Phone app 0.62.0 · TV app 0.63.0 · TV Home 0.40.0 · TV Channels 0.30.0 · TV Games 0.30.0 · TV Apps 0.14.0

- Xiaomi and TCL TVs: TV Home and TV Setup now also ask for permission to start by themselves, so the TV is less likely to hold them back (it does nothing on TVs without this permission; not tried on a Xiaomi yet). When ADB does not answer on a Xiaomi, TV Setup says that some models turn ADB off each time they power on.
- Voice search in TizenTube searches for your words; it only opened the app before. A TizenTube or YouTube that was not running yet gets the search a second time after 5 seconds, so the words are not lost.
- Setup tab, TV card: "YouTube links open with" picks which YouTube app links from any app on the TV go to (needs ADB; shown with two or more YouTube apps).
- Android 7.0 and older: updates, apps, themes and voice packs download again. These TVs do not know the certificate GitHub and our site use now ("Trust anchor for certification path not found"). A TV that has this problem needs one update by hand (from the Phone or Computer app); after that it updates by itself.
- TV Home: a new Layout setting for the apps: a full-width grid, a block on the left or on the right, one row that scrolls sideways, or a big clock in the middle. Ready-made themes now use different layouts.
- TV Home themes: seven new painted ones (Tet, Ha Long Bay, Lacquer, Rice terraces, Lantern river, Sand dunes, Northern lights). Nine weaker ones left the list; a TV using one of them keeps its look.
- Setup tab, Optimize TV: "Remove everything" puts the TV back as it was before our apps. It turns the apps back on, brings back the old home screen, then uninstalls TV Home, TV Setup and the other apps (untick the ones to keep). Nothing is uninstalled unless the old home screen is there.
- Undo gives back the animation speeds the TV had, not always 1.0x.
- TV Home themes: "Default" first in the list, back to the look right after installing. TV Homes already installed get it from the site.
- Phone app: Home opens TV Home at once on a TV that keeps its own home screen (a Xiaomi with Google TV); Google TV showed for about 3 seconds first.
- Sound output: a TV that does not let ADB switch it (Android 10, most on Android 11) says so and offers its own sound settings; every choice failed with an error before.

## 0.64.0 - 2026-12-25

Web 0.64.0 · Phone app 0.61.0 · TV app 0.62.0 · TV Home 0.39.0 · TV Channels 0.29.0 · TV Games 0.29.0 · TV Apps 0.13.0

- Phone app: "Video on the TV" with Sound on sends the phone's microphone again; it always said the microphone was busy or missing.
- TV Home, TV Channels, TV Games: every move with the arrow keys makes the TV's click sound; the app grid, the widgets and the settings pages were silent while the top bar clicked.
- Phone and Computer apps: "Scan the Wi-Fi" lists only TVs you have not saved yet, and with a TV saved, scanning and typing an IP fold into one "Add a TV" button (#50, thanks to stevene1919).
- Phone app, LG, Samsung, Roku and VIDAA TVs: Manage opens on Scenes, so scenes can be made, edited and run with no Android TV; remote buttons the TV can never do are hidden (#51, thanks to stevene1919).
- Phone app: Wake reaches the TV with a VPN on; Phone and Computer apps: Wake tries every network card of the TV (Wi-Fi and cable) when more than one is known (#48, thanks to stevene1919).
- Hisense VIDAA TVs are labelled "beta" like the other brands, no longer "not tested on a real TV" (#52, thanks to stevene1919).
- Hisense VIDAA TVs: Wake also turns the screen on from Fast Boot standby (#48, thanks to stevene1919).
- TV Setup, Phone and Computer apps: an ADB key file the app may no longer open is made again instead of crashing at every start.
- TV Setup: Dim the screen keeps its strength on TVs that drew the tint fully opaque (a 15 % yellow covered the whole picture).
- Hisense VIDAA TVs: app icons, YouTube links open on the TV, holding OK or Mute works as a long press, and the sign-in renews itself before it runs out (thanks to stevene1919, #47).
- Roku and VIDAA TVs: a link the TV cannot open is said so, instead of "opened".
- Phone app, Quick talk: a tap says to hold the button, a slow speech service gets more time, and one that fails opens Google's dialog instead of saying "Heard nothing" (#49).
- TV Home: an app with a very large banner no longer crashes it on a TV with little memory.
- TV Setup opened on a phone: when it cannot connect it offers the Phone app, instead of opening Developer options over that question.
- TV Home: on Coocaa TVs whose Inputs list is empty, a second place that lists the sources is tried.
- TV Home: it no longer hangs at start when a faulty USB drive (read-only NTFS) is plugged in.
- TV Home: wallpapers and screensaver photos saved in a wide colour range (Display P3, AdobeRGB) no longer make the screen stutter.
- Guide: what to switch on when TV Setup stops after a restart on a Hisense Android 11 TV.

## 0.63.4 - 2026-12-18

Web 0.63.4 · Phone app 0.60.3 · TV app 0.61.4 · TV Home 0.38.3 · TV Channels 0.28.3 · TV Games 0.28.3 · TV Apps 0.12.3

- TV Setup: a TV whose system crashed after a home screen swap (and was put back) gets the launcher by the remote's Home key from then on, never a second swap.
- Phone app: Find code has a Previous button, so one Next too many no longer loses the code that worked.
- TV Channels and TV Home: cleaning the picture caches no longer crashes when a file changes during the cleanup (seen once in TV Channels).

## 0.63.3 - 2026-12-16

Web 0.63.3 · Phone app 0.60.2 · TV app 0.61.3 · TV Home 0.38.2 · TV Channels 0.28.2 · TV Games 0.28.2 · TV Apps 0.12.2

- TV Setup: on TCL TVs (seen on a G10, Google TV 14) the key filter is now allowed to start, so Home can open TV Home on TVs with two profiles; it was blocked by TCL's auto-start switch and the swap gave up with "kept its own home screen".

## 0.63.2 - 2026-12-13

Web 0.63.2 · Phone app 0.60.2 · TV app 0.61.2 · TV Home 0.38.2 · TV Channels 0.28.2 · TV Games 0.28.2 · TV Apps 0.12.2

- TV Home: with "Keep clock and date in place" on, the top row no longer jumps a few pixels at the start of each scroll step.
- TV Games: the language list (and any long menu) scrolls to the focused row, and the D-pad stays inside the menu instead of moving the library behind it.
- TV Setup: OK on the TV Setup Voice banner, once it is installed, opens the same menu as the other apps (Open, Update, Automatic updates); before it always opened the Voice screen, so an old copy could not be updated there.
- The self-check says plainly when the address typed is the Wi-Fi router (it answers DNS on port 53, a TV never does), with where to find the TV's own address, instead of "off" or "no Wi-Fi".
- Scenes: adding a "Switch input" step no longer fails with an error (the input list became a button and was still read as a list).
- TV Home: an **All apps** tile, added from ＋ Add (no TV Setup needed). OK opens a list of every app, the ones hidden from the grid too (a limited profile sees only what it allows); OK opens one, hold OK adds a hidden one to the grid. Nothing runs while the tile is not on the grid.

## 0.63.1 - 2026-12-11

Web 0.63.1 · Phone app 0.60.1 · TV app 0.61.1 · TV Home 0.38.1 · TV Channels 0.28.1 · TV Games 0.28.1 · TV Apps 0.12.1

- TV Setup watches the first boots after TV Home is made the home screen by turning Google TV's own home screen off: if system apps keep crashing (3 in 10 minutes, a rescue level, or repeated reboots) it puts the TV's home screen back and sends Home to TV Home through TV Setup instead. With "Send anonymous stats" on, it also tells the census that a swap began, came up fine, or was rolled back (model, Android version, launcher; no address or name), so a TV that never comes back is noticed.
- Manage on the TV: a time or date field (Bedtime, limits) can now be set with the remote: OK starts editing, arrows change the hour, minute and AM/PM, OK or Back ends it (before, the arrows left the field) (#46).

## 0.63.0 - 2026-12-10

Web 0.63.0 · Phone app 0.60.0 · TV app 0.61.0 · TV Home 0.38.0 · TV Channels 0.28.0 · TV Games 0.28.0 · TV Apps 0.12.0

- Making TV Home (or any launcher) the home screen no longer turns off Google TV's own home screen on a TV with more than one profile; Home is sent there through TV Setup instead. With it off, a TCL Google TV crashed at every start until a factory reset
- TV Setup: Install TV Home (and the other TV apps) works again when a TV update left the app only for another user profile; it said installed but nothing changed
- TV Home widgets get "OK opens" (issue #44): OK on a widget can open an app you pick (say your own weather app) instead of its own screen or menu; hold OK or Menu still opens the widget's menu. Set it in the widget's ⚙ on the TV or from the phone or computer app (not on Recently opened or Now playing, whose OK acts on what is inside them).
- TV Home's weather map follows the weather widget's unit: °F shows °F and mph (issue #44); it was always °C and km/h.

## 0.62.2 - 2026-12-08

Web 0.62.2 · Phone app 0.59.2 · TV app 0.60.2 · TV Home 0.37.2 · TV Channels 0.27.1 · TV Games 0.27.1 · TV Apps 0.11.1

- The TV's own Manage page (Files tab): "Send files from a phone" sits beside the file pickers most TVs cannot use; one scan opens the Files upload in the folder the TV shows, through a one-time invite. An APK sent there installs from the list.
- Optimize TV knows China-market TVs better (Coocaa, Skyworth, TCL/FFalcon, Xiaomi, Hisense/Vidda, XGIMI, Formovie, OnePlus): 15 more safe suggestions and 12 more never-disable patterns from GenTV's device reports (MIT).
- Guide, Turn on ADB by hand: steps for China-market TVs by brand and model (Xiaomi PatchWall, TCL/FFalcon, Coocaa, Skyworth, Hisense/Vidda).
- Chinese (简体中文) is a new UI language for every app and the web page: `app/shared/i18n/zh.json` and `app/shared/i18n/apps/zh/`, picked in Settings > Language (or shown automatically on a Chinese-language phone, computer or TV).

## 0.62.1 - 2026-12-08

Web 0.62.1 · Phone app 0.59.1 · TV app 0.60.1 · TV Home 0.37.1 · TV Channels 0.27.0 · TV Games 0.27.0 · TV Apps 0.11.0
- Move to a new TV and Copy settings carry every TV Home profile's home screen (look, apps, folders, widgets) as well as its limits, matched by name; a profile the new TV lacks is made (5 at most), QR codes and own photos stay behind. An older TV Home restores the main home only and says so (needs the next TV Home).
- Move to a new TV: the backup file keeps each TV Home profile's own limits and locks; restoring puts them on the profile of the same name (one the new TV lacks is named, main is never touched). The Auto tab's For row marks a limited profile with a lock.
- TV Home profiles each get their own limits (app limits, schedules, locks, kids mode, total time, bedtime, volume): the Auto tab shows a For chip row when the TV has two profiles or more, and a profile with no limit is not limited; the PIN and the sleep timer stay shared.
- TV picture: Full screen where the browser refuses it (a WebView, a page in a frame) now fills the page instead of doing nothing; ✕ or Esc leaves.
- TV Home: Look → Widget height (Compact / Normal / Tall) and Space between apps (Tight / Normal / Wide), so the second row of apps fits under the widgets, issue #45.
- TV Home: profiles, a home screen of its own for each person (adults, kids): a button in the top bar switches, each profile has its own limits (set in TV Setup, Auto tab): a limited profile shows a lock, asks the PIN to leave it or change it, and can show only the apps you pick, issue #46.
- TV Home: the weather widget can show °F (its ⚙ → Temperature unit), issue #44.
- TV Home: pinning a link from the phone or computer works while another app is playing (it failed with "could not pin this link").
- TV Home: "Opens with" lists every app that takes the link (SmartTube, TizenTube…), also on TVs where YouTube is set to always open them.

- Kids mode → Total TV time: time windows, each with its own most minutes (06:00–12:00 at most 1 h, 17:00–21:00 at most 2 h); outside them no limit (needs TV Setup 0.60.1)
- Health → Sleep: tap a day to see when the TV was turned on and off, and for how long
- TV Home: the photo frame reads its photos again a minute later when none could be read (after a power cut the TV's storage can come after Home), instead of staying empty until photos are added again (#32)
- TV Home: the photo frame's and the tiles' own pictures are kept in TV Home's own storage, out of reach of other apps' cleaners; photos lost at power cuts on a Xiaomi TV (#32)

## 0.62.0 - 2026-12-06

Web 0.62.0 · Phone app 0.59.0 · TV app 0.60.0 · TV Home 0.37.0 · TV Channels 0.27.0 · TV Games 0.27.0 · TV Apps 0.11.0
- Phone app: a saved TV that got a new address on the same Wi-Fi is found again by itself; while away from home, TVs that cannot be reached from there are not tried (#40, by StevenE)
- Files: 📤 Send to other TVs: a file or folder goes straight from this TV to the saved TVs you tick, all at once, into the same folder, with progress and Stop (phone and computer apps)
- Several TVs: 📤 Copy apps from one TV to the others (each app read once, then installed on each TV, with progress and Stop); Install APK also takes a 💾 .tar backup
- Apps: a backup (💾 .tar) restores again, here or on another TV; every backup began with an error line from the TV and was refused as "not a backup"
- Several TVs: the app list opens as soon as one TV answers and grows as the others do (a TV that is off no longer holds the rest back); the asking box names the TVs still waited for and has Cancel. On the computer, each TV's row shows as it answers
- Phone app: the remote screen loses its Disconnect button (Back and ‹ do the same)

- Phone app: the “Look at the TV” screen scrolls with big fonts or a large display size (the Later button was off the screen), and the key's code wraps between pairs
- Phone app: the list of TVs no longer keeps dialing a saved TV the phone cannot reach (a Tailscale address with Tailscale off, a home address while on another network), and finds a saved TV again after the router gives it a new address (thanks @stevene1919, #40)

## 0.61.0 - 2026-12-05

Web 0.61.0 · Phone app 0.58.0 · TV app 0.59.0 · TV Home 0.37.0 · TV Channels 0.27.0 · TV Games 0.27.0 · TV Apps 0.11.0

- Wireless debugging pairing box (phone, computer, web): the pairing address also takes "ip port" and "192 168 1 5 38429" (a number pad has no colon), and a port above 65535 gets the plain "enter IP:port and code" words; the web address box now lets you type names.
- Phone app: an LG, Samsung, Roku or VIDAA TV (or an Android TV on its remote link only) that does not answer now gets the self-check (off, other Wi-Fi, moved to a new address, VPN) instead of one guess.
- Computer app and web page: the typed TV address is checked like the phone's box: "192 168 1 5", a name (tv.local, a Tailscale name) and "ip:port" work, a Downloader code or a wrong address says what is wrong in plain words instead of "not an IP address".
- Anonymous reports (stats ping, crash, support) now carry the SHA-256 of the APK's signing certificate (the same for every install of a build); the census worker marks reports from builds signed by another key (forks) so they can be told apart. Nothing is blocked.
- Sound output: More keys → Tools → Sound output lists the TV's outputs (speakers, HDMI ARC / eARC, optical, headphones, Bluetooth) and a tap switches to one (Android 10+); a button to the TV's own sound settings is always there.
- Sound output: Back returns to Tools, two outputs with the same name are told apart, only the one in use is ticked, a refused or vanished output refreshes the list, and a TV whose sound screen cannot be opened says so instead of doing nothing.
- Pasting more than 500 characters onto the TV now says the rest was cut; right-clicking the picture as a guest who may only watch no longer sends Back; Ctrl+Enter in Notify can no longer send a message twice.
- Switching TV while a page was still reading the old one (Health: sleep, readings, locked apps; TV tab: remote buttons; Apps: open apps) left the new TV's card empty until the next refresh, and TV Apps showed the old TV's list for a moment; the new TV is now read at once.

## 0.60.1 - 2026-12-04

Web 0.60.1 · Phone app 0.57.1 · TV app 0.58.1 · TV Home 0.36.2 · TV Channels 0.26.2 · TV Games 0.26.2 · TV Apps 0.10.2

- Find a feature: every result shows its icon; "support" / "support code" now finds Let support look at this TV (the top bar's 👁️ Support). The phone app's Manage screen had no way to it (no top bar): its TV tab has a Remote support card.
- LG TVs (#36): newer webOS firmware closed the connection with "invalid origin"; the apps no longer send an Origin header to LG TVs, as other webOS libraries do.
- VIDAA TVs (#39, thanks @stevene1919): pairing also tries the other makers' VIDAA logins (Toshiba, Sharp, Loewe, Philips...), says when another phone is already pairing, and reads more of the TV's state (screensaver, home screen, live TV).
- Phone app: a phone whose video decoder refuses the TV's picture (Samsung Galaxy A20) no longer closes the app; it tries Android's own decoder, else says the picture could not start.
- TV Setup: on a TV whose ADB port is open but USB debugging is off (a HiSilicon TV on Android 9), it no longer says "tick Always allow" for a question that can never show; it says to turn on USB debugging.
- TV Home: no crash (divide by zero) drawing Play Next pictures on a screen with no room for a grid tile; the same guard in picture loading of TV Home and TV Channels.
- Turkish (Türkçe) is a new UI language for every app and the web page: `app/shared/i18n/tr.json` and `app/shared/i18n/apps/tr/`, picked in Settings > Language (or shown automatically on a Turkish-language phone or TV).
- Typing on the TV (#31): a text field that already had text when the app connected now shows that text in the box, instead of an empty box until the focus moved.

## 0.60.0 - 2026-12-01

Web 0.60.0 · Phone app 0.57.0 · TV app 0.58.0 · TV Home 0.36.1 · TV Channels 0.26.1 · TV Games 0.26.1 · TV Apps 0.10.1

- Video on the TV: **Play now** plays a file from the phone or computer at once, sent like the camera, instead of waiting for the whole file (259 MB over 4G took most of an hour); the window shows how far a picked file has been sent.
- Draw on the TV, a picture: a photo saved as WebP or PNG (Google Photos) goes as JPEG, ~200 KB instead of 2-3 MB; "Sending the picture…" then "The picture is on the TV" say when it got there; in the phone app Cancel is an ✕ so "✓ Put on TV" no longer pushes the size buttons off.

## 0.59.1 - 2026-12-01

Web 0.59.1 · Phone app 0.56.1 · TV app 0.57.1 · TV Home 0.36.1 · TV Channels 0.26.1 · TV Games 0.26.1 · TV Apps 0.10.1

- Video on the TV: the phone's camera now shows over a video already playing (YouTube on a Sony BRAVIA held the TV's video decoder, and the box closed with "the TV cannot play this video"); TV Setup falls back to the TV's software decoder, from the frames it already has, so the picture comes at once; the camera sends a full frame every 2 seconds, not every 60 frames (on a slow phone link that was 15 seconds).
- realme phones: an error inside the phone's own screen recorder no longer shows a crash box in the apps.
- A TV whose own ADB keeps crashing and restarting (seen on Allwinner A18S boxes) is now told so, with what to try, by TV Setup and the self-check, instead of "turn on ADB debugging" when it is already on.
- Samsung and LG TVs: tapping a key or an app just as the link to the TV closed no longer crashes the phone app; the tap is dropped.
- Typing into the TV's text box (phone app and computer app): new setting "Change only the letters you edited (newer TVs)", off by default. On, an edit (a paste in the middle too) goes as one select-and-replace of the changed letters, with the TV's own counters, instead of Backspaces back to it and the rest typed again (#31, #34; the way Libremote does it). A TV that does not confirm it gets the Backspaces as before, for that field. Off, nothing changes; the TV's clipboard is never used for typing.
- TV Home: the clock widget has a Time zone option (Widgets > Clock > settings, on the TV and on the page). Pick one of about 75 cities, shown as "City · UTC +1", and the widget's time, date, weekday and dial show that city; the default is still the TV's own time (PR #35 by R3vll).
- Air Mouse (phone app): a new option (the hand button at the foot of the scroll strip, off by default) makes the pointer move only while the Aim button is held or a finger is held on the pad, so carrying the phone or putting it down no longer sends the pointer across the TV. Off, it steers hands-free as before.

## 0.59.0 - 2026-11-29

Web 0.59.0 · Phone app 0.56.0 · TV app 0.57.0 · TV Home 0.36.0 · TV Channels 0.26.0 · TV Games 0.26.0 · TV Apps 0.10.0

- Optimize TV on a TV with little memory (under 2.5 GB) offers to stop apps you installed but have not opened for 2 weeks from running in the background (ticked; read from TV Setup's app use, at least 7 days of it). They still open and play as before; Undo gives it back. Apps that work without being opened are never picked: a foreground service (casting, AirPlay, sync), a VPN, a TV input (live channels), a device admin (parental control), besides keyboards, accessibility, screensavers.
- Optimize TV's new switch "Every night, also stop apps that go unused" (low-memory TVs, off by default; needs the next TV Setup): its nightly upkeep then stops apps that have gone 2 weeks unopened, with the same picks; the Health tab's night line counts them, and Undo turns the switch off and gives them back.
- LG TVs: the app waits for the TV's answer to its first hello before asking anything else, and a set that still hangs up at once is tried again with the plain pairing request alone (#36). The log now says why a TV closed the connection.
- Installing an APK on Android 7 TVs no longer fails with "not an APK file": the check read the file's first bytes with a `head -c` that Android 7 does not have (#37).

## 0.58.0 - 2026-11-28

Web 0.58.0 · Phone app 0.55.0 · TV app 0.56.0 · TV Home 0.36.0 · TV Channels 0.26.0 · TV Games 0.26.0 · TV Apps 0.10.0

- Phone app, Air Mouse: the gesture help in the middle of the pad is a short two-column list (gesture, what it does) instead of one long sentence that wrapped unevenly.
- An install the TV never answered (ADB dropped during it) now says "The TV stopped answering midway" instead of an empty "could not install:".

- The self-check: a TV whose ADB port opens but never answers is now "ADB is on, but it does not let this app in" (restart the TV), not "the TV's remote service does not answer".

- TV Home tab: opening TV Home's settings no longer fails on a TV whose browser is older than Chrome 92 (Android 12 boxes with an old WebView).

- Typing into the TV's text box (phone app and computer app): the TV now ends up with exactly what the box says, also after an edit in the middle of a long text (a URL with its first letter changed lost letters, or had its end typed twice, #31). The app sends a few keys at a time and checks what the TV says it holds before the next ones.
- The text box keeps the cursor where you put it when the TV reports its text back.
- Draw on the TV: a GIF put on the TV now plays there instead of standing still (up to 2.5 MB and 1280 pixels; bigger ones stay still). Needs the new TV Setup; an older one shows its first frame.

## 0.57.0 - 2026-11-21

Web 0.57.0 · Phone app 0.54.0 · TV app 0.55.0 · TV Home 0.36.0 · TV Channels 0.26.0 · TV Games 0.26.0 · TV Apps 0.10.0

- Scenes: "Voice phrases", "Start at" and "Start when" are easier to tap on a phone (the whole row, as tall as a button).
- TV Home: the lunar widget in a narrow spot (two rows of widgets) no longer cuts its date and year to "1…": the moon, then the day's square, give their room up.
- Optimize TV: an app the TV will not let be turned off may no longer run in the background instead (only apps already chosen); Undo gives it back.
- Installing an APK while the TV shows Google Play Protect's question: the install no longer waits in silence, it says what to press on the TV.
- TV Home: no crash when a tile is taken out of its row (a row rebuilt) just as it gets the focus.
- Typing with ADB on (Android TV, #31): when the TV reports a text field, text goes through the TV's keyboard service, so Enter submits the field instead of pressing the on-screen key and the text already in it can be edited. Computer app: once the remote is paired (Setup tab). Phone app: an extra, off by default (Settings → About → "Type straight into the TV's text box"); turning it on pairs the remote once with the code the TV shows.
- Telegram: in a paired group only the group's admins can control the TV; other members still see alerts, and a command or button of theirs gets a short "only admins" note.
- TV Home: with two rows of widgets over the grid, Down from the widgets now scrolls the focused app tile into view, and Up from the grid shows the whole widget area again (the top row was cut off).
- Rules on the TV: an app schedule alone, a PIN alone, or a daily total set only for other days now keep working after the TV restarts; a schedule window across midnight (22:00-02:00) gives its minutes once, not again at midnight; bedtime, limits and schedules wait while the TV's clock is still wrong after boot, and a snooze or a wrong-PIN wait set on a wrong clock no longer lasts a year; home screens can no longer be limited, scheduled or locked; with no rule set, TV Setup's watcher stops.
- Automation: when the TV is set to another time zone, the page says so, and the times shown and "turn off at 23:30" use the TV's clock (also in the phone app).
- Telegram: buttons tapped while the bot was off (or TV Setup was not running) no longer run when it comes back (an old "Turn off" or "more time" tap was carried out); a scene runs beside the bot, so commands sent during a long scene are not lost; wrong pairing codes are counted per chat, so a stranger cannot lock pairing for everyone (30 wrong in all still lock it).
- Scenes: the same scene started again while it runs (a second tap, its time and its event together, a chat) is skipped with "still running" instead of running twice; a scene with both a time and "Start when" no longer starts itself again through its own steps; scenes from the phone app's widget, tiles and icon shortcuts are no longer cut after 2 minutes.
- Typing without ADB: Send no longer doubles the TV field's text on the web page; Enter right after live typing waits for the TV to have the letters (Google Play no longer jumps to Install); letters typed fast or right after a Backspace are no longer lost (each waits for the TV to show the one before); emoji delete and change cleanly; the phone app keeps accents and capitals when the TV reports no field.
- Draw on the TV: ⏱ sets how long the drawing stays after the last stroke (10 min, 30 min, 1 hour, or until cleared, which survives a TV restart); TV Setup shows a Clear the drawing tile meanwhile.
- TV Home: a suggested background (a slideshow, a video) picked on the phone or computer no longer turns into Night, nor is skipped in a rotating set, on a TV that had never opened its own Background page: TV Home fetches the list then.
- TV Home: with widgets in two rows, the second row's widgets are no longer marked "waiting for room" (TV and page), the layout previews show both rows, and the apps no longer jump down a row at start.
- TV Home: Quick keys' "Other key" no longer takes Space or a gamepad's A / B / X / Y; the page no longer lists a key that is dead only on another TV.
- Draw on the TV fixes: ✓ no longer drops the last stroke or a picture just placed; a 💬 message is not placed when drawing could not start; strokes from two phones or pages no longer join; many pictures no longer run TV Setup out of memory (the oldest go); a kept drawing is never brought back empty, after a Clear, or lost when it could not be shown.
- TV Setup: after "Allow USB debugging?" went unanswered three times its background jobs stop asking until someone opens TV Setup or uses the web page (it came back every few minutes, all night); a TV that never lets it in is tried less and less often (up to every 10 min); a single slow start of the TV's own ADB is tried again after 2 s instead of a minute.
- TV Home's power, cache and WebView actions use TV Setup's ADB link instead of dialling their own, which asked the question again and could hang for minutes.
- One command that hangs no longer drops the whole ADB connection (copies and the picture on it went with it); a TV is marked "one client at a time" only on that TV's own sign, and the mark expires after 30 days.
- The self-check says "ADB is on, but it does not let this app in" (restart the TV) when port 5555 answers but ADB fails, instead of "the error was momentary".

## 0.56.0 - 2026-11-20

Web 0.56.0 · Phone app 0.53.0 · TV app 0.54.0 · TV Home 0.35.0 · TV Channels 0.25.0 · TV Games 0.25.0 · TV Apps 0.9.0

- TV Home and the page: "Pick several backgrounds" switch at the top of the Background page (off: tap picks one; on: tick several, they take turns at the time you pick).
- TV Home: the suggested backgrounds (Việt Nam and art slideshows, calm videos, live pages) join the rotating set with your photos and pictures; the Suggested group has "Select all" too.
- Typing without ADB (Phone and Computer apps, Android TV): when the TV reports a text field, all text goes through it (not only accents), the box starts with the text already in the field, edits reach it as Backspaces then the new text (checked on a Sony BRAVIA), and Enter submits; Enter is held back when the app has already moved on by itself (Google Play jumps to Install on an exact match). Apps with their own keyboard (Downloader) still get key presses.
- TV Home: "Select all" for each group of backgrounds (your photos, videos, scenes, colours) while the background changes by itself, up to 40; it says when the set is full.
- TV Home: Quick keys has an "Other key" tile: press any remote key (play, channel, Info...) to give it an app; it works on TV Home's screen only, so in other apps the key keeps its job. Home, Back, arrows, OK, volume and power are never taken.
- TV Home: widgets can sit in two rows above the apps (Widgets position → "Above the apps, 2 rows"), for more widgets on the first screen.

## 0.55.1 - 2026-11-17

Web 0.55.1 · Phone app 0.52.1 · TV app 0.53.1 · TV Home 0.34.0 · TV Channels 0.24.0 · TV Games 0.24.0 · TV Apps 0.8.0

- TV Home stays the home screen on TVs with a hidden HOME entry (a remote's updater, cleanyourtv #4068): every "which app is Home?" now asks with MATCH_DEFAULT_ONLY, so Android no longer drops the saved Home and opens its picker.

## 0.55.0 - 2026-11-16

Web 0.55.0 · Phone app 0.52.0 · TV app 0.53.0 · TV Home 0.34.0 · TV Channels 0.24.0 · TV Games 0.24.0 · TV Apps 0.8.0

- Video on the TV: a 🔊 Sound switch sends the phone's or computer's microphone along with its camera (off at first; needs TV Setup 0.53.0)
- Feature search: Video on the TV, Send a notification, the TV's clipboard and Screen off now open the feature itself, also in the phone app's Manage screen (it used to open the guide there)
- Setup tab: "Move to a new TV" and "Copy settings to another TV" are now one card, To another TV, with two choices: the whole TV by file, or some settings; the setting groups wrap instead of hiding off the side on a phone
- TV Setup: a phone or computer dropping its connection while drawing on the TV or showing a video no longer shows an error box on the TV
- When TV Setup cannot reach ADB, the message now names the last error instead of only "still connecting"
- The web page no longer shows an error box for a browser add-on's own script errors
- The web page's now playing bar no longer throws when something else took it off the page

## 0.54.0 - 2026-11-14

Web 0.54.0 · Phone app 0.51.0 · TV app 0.52.0 · TV Home 0.34.0 · TV Channels 0.24.0 · TV Games 0.24.0 · TV Apps 0.8.0

- TV Channels: "Pin to home screen" is always offered. When the home screen is another launcher (Google TV's own after a reset), it says so and offers "Use TV Home": TV Setup switches the home screen, and the channel is pinned on return
- TV Setup's screen: an app update blocked by Google Play Protect says so in words instead of showing "launcher:install:INSTALL_FAILED_VERIFICATION_FAILURE".
- TV Home's bar over an app now opens after an hour in the same film too (it looked only at the last 15 minutes)
- TV Home stops its timers under a screensaver on Android 10 and older; the photo screensaver no longer retries unreadable pictures every half second
- A sleep timer set while the TV's clock ran ahead is dropped once the clock is corrected; double press / hold timers no longer fire twice when two keys are held
- Page fixes: "+30 min" no longer says "done" when the TV refused it; Telegram history shows the wrong-code alert by name and stops polling while the tab is hidden; Russian and Arabic counts use the right plural forms; running lines scroll the right way in Arabic; the update check stops retrying after the Computer app quits.
- Fixes: a dropped Android TV connection (TV still starting, weak Wi-Fi) is retried instead of being taken for "not paired", and a wrong pairing code is no longer reported for a network error; keys queued while reconnecting are dropped after 1.5 s instead of all firing at once; a screenshot that stalls is an error, not a cut picture; Telegram sends no longer get cut by Stop and do not act on updates after it is switched off; the Home Assistant / Shortcuts "power on" answers at once instead of waiting up to 60 s; the phone app stops probing the TV's ADB port while in the background.

- Telegram `/week`: screen time of the last 7 days (bars per day, daily average, top 5 apps). TV Setup drops usage days dated in the future (a box that booted with a wrong year) and no longer cuts real history when its clock is ahead.
- TV Home screensaver: a photo slideshow (Customize → Screensaver, or the web page) from the wallpaper photos you sent, the TV's Pictures or DCIM folder, or a USB stick; crossfade every 20 s, optional clock, off by default.
- More time for kids: the Telegram "app closed" / "TV time is up" alert has 30 min / 1 hour / Today buttons (Full chats), and a parent's grant for one app now also lifts that app's daily limit and its schedule until it ends (it only lifted the PIN before); on the page, an app outside its schedule window gets "+30 min" and shows "Open until". A grant never lasts more than a day, so a TV clock jump cannot keep it. Needs TV Setup 0.51.1 or newer.
- Telegram: /help, /start and a plain message come with buttons (remote, status, playing, apps, scenes, TV off); slow commands show "typing…", a TV silent for 20 s gets one "still waiting" line, and a failed command says so instead of staying quiet.
- Remote keys: a double press and a hold per key (color keys, YouTube / Netflix / Prime buttons, Menu, Info, Guide) can each open an app, a shortcut or a scene, set in Quick keys on the page. Off by default; only a key with a double press waits 0.3 s, the others stay instant. Needs TV Setup 0.51.1.
- Xiaomi TVs on Android 14: a new home screen no longer turns PatchWall off (with it off, every volume press blanked the screen); Home reaches it through TV Setup's key filter instead.
- TV Home: a switch to keep the clock, date and top buttons in place while the apps scroll under them (off by default; Customize > Look, the header's menu and the page). Apps and widgets fade out as they pass under it.
- Clearer names for Quick keys in every language: "Quick keys & power-on" for the card, "press a remote key to open an app" for what it does.
- TV Setup, TV Home: on boxes that keep switching TV Setup's key filter off (many cheap Android 10 boxes), TV Home's Quick keys and the web page now say the keys work only on TV Home, instead of claiming they work in every app.

## 0.53.0 - 2026-11-12

Web 0.53.0 · Phone app 0.50.0 · TV app 0.51.0 · TV Home 0.33.0 · TV Channels 0.23.0 · TV Games 0.24.0 · TV Apps 0.8.0

- TV Setup: on Android 14 boxes (ADT-3) where the key add-on lost its "restricted settings" permission, dead keys, the mic button and the Home bar stopped working after three tries; TV Setup now gives that permission back over ADB before trying again.
- TV Home: a "Now playing" widget. Music or a video playing behind Home (SmartTube, Spotify...) shows its app and title; OK pauses or plays it, and an app paused behind Home plays again. With nothing playing it shows the last one played (OK opens that app), never a blank box. Read by TV Setup over ADB (needs TV Setup 0.50.1).

## 0.52.0 - 2026-11-11

Web 0.52.0 · Phone app 0.49.0 · TV app 0.50.0 · TV Home 0.32.0 · TV Channels 0.23.0 · TV Games 0.24.0 · TV Apps 0.8.0

- Find a feature: 🔍 Find at the end of the tab bar (computer app, the phone app's Manage screen, the TV web page and Manage on the TV) searches every card and Settings section by name and by the user guide's words, in any language the page speaks; a pick opens its tab and lights the card (#29).
- TV Setup: no longer jumps back to the home screen every few seconds when the TV says it is asking "Allow USB debugging?" but shows no box; it steps aside once, then stays and says to turn USB debugging off and on.
- TV Setup: after "Send to support", support's replies show on the TV (a notice, then Connection → Support replies: the talk and a QR code to answer from a phone, tvremote.pages.dev/support). It checks every 6 hours, only while a code is kept.
- Wi-Fi scan: an Android box whose media player answers like a Hisense (ports 38400 / 18400) is no longer listed as a Hisense VIDAA TV unless its remote port 36669 answers; it is reached over ADB instead.
- Hisense VIDAA and Roku: "the TV did not answer on port …" is said in the app's language, with what to do (turn the TV on, same Wi-Fi).
- Computer app: no error when the page was swapped while the Now playing bar ticks (census 3cefc344).
- TV Channels: the programme guide no longer crashes when the TV empties the app's cache while it loads (census 7128da05).
- TV Home: the on-screen keyboard's ◀ ▶ keys in a text field (Customize > greeting words) move the cursor again; they used to leave the page and close the keyboard mid-press, and Gboard then kept sending the arrow until the TV was unplugged.
- Phone app: no crash when a box with no picture-in-picture gets the remote's Window key (census e13f5371).
- Optimize TV: Undo gives each app 20 s to come back on; one that hangs is skipped and named, and stays on the list for the next Undo.

## 0.51.0 - 2026-11-09

Web 0.51.0 · Phone app 0.48.0 · TV app 0.49.0 · TV Home 0.31.0 · TV Channels 0.22.0 · TV Games 0.23.0 · TV Apps 0.7.0

- TV Setup: the sleep timer, bedtime, app limits, app schedule, timed scenes and the PIN lock ran again: 0.48.0 (v0.50.0) never started its rule watcher, a start call lost into a comment; it is now made and started in one call.
- Send a notification: "Remind me later": in 10 min, 20 min or 1 hour; TV Setup keeps it and shows it on time, with every phone and computer off (#27).
- Kids mode has a plain way off: a "Turn off kids mode" button in the Kids mode card, and a tile on TV Setup's own screen that asks the PIN (#28).
- Mic key: pick the language the TV's own speech recognizer listens in (TV settings → mic key), when it is not the TV's language; TV Setup passes it to the recognizer on each request.
- Saving a file the page makes (Move to a new TV backup, TV copy, a TV Home theme, a screenshot) works in the Phone app and the Computer app's window: the page hands it to its own server (`/api/hold`) and downloads a normal link, as `blob:` links saved nothing there (#25).
- Phone app: Install an APK lets you pick `.apk` files again (the picker greyed them out, #26).
- TV Setup: the key add-on turned off in the TV's Settings is left off (it was written back 3 times and reported keyfix_refused, census 456d47c9); turned on again, its key filter comes back at once instead of after a restart

## 0.50.0 - 2026-11-08

Web 0.50.0 · Phone app 0.47.0 · TV app 0.48.0 · TV Home 0.31.0 · TV Channels 0.22.0 · TV Games 0.23.0 · TV Apps 0.7.0

- TV Home and TV Setup: a new switch, “Ask for the PIN to change TV Home” (off by default; TV Home settings and the Manage page): the TV asks the PIN before Customize, the long-OK menus, + Add, folders and move; a right code opens it for 10 minutes. No PIN or an old TV Setup: nothing is asked. Phones and computers are not asked (issue #24).
- TV Setup: when a rule cannot close an app or turn the TV off while ADB debugging is on, it no longer says "ADB debugging is off"; it says TV Setup can't connect to ADB and to choose Reconnect.
- TV Setup: no false “key filter taken out” report (keyfix_refused): two checks running at once counted the second as the system taking the filter out, while it stayed on.
- TV Setup: when “Allow USB debugging?” runs out of time on Android 11+, it also says that some TVs never show it and points to Wireless debugging, which needs no question.
- TV Setup and the page: an NVIDIA SHIELD whose ADB is refused is told to turn on its own “Network debugging” switch (TV Setup opens Developer options), not sent to Wireless debugging.
- All pages: when one of the page's scripts does not load (a weak TV dropped it), the page loads again once by itself instead of showing a "not defined" error; a second failure says to open the page again.
- TV web page and Phone app: "Turn ADB on for this TV" shows the steps by hand, not buttons that only the Computer app can carry out (they answered "not found").

- Phone app: the drawing bar has the Video on the TV button, as the web page's has.
- Video on the TV: a new video sent while one plays no longer reads as stopped on the page (TV Setup let the old player go on its main thread, 5 s and more on a TCL), the small copy keeps the new video's shape, and the buttons stay on one line on a narrow phone (Rotate shows its icon only).
- TV Home: Back in "Choose apps" after ticking asks Save or Discard, instead of dropping the changes.
- Video on the TV: "Rotate" turns the picture 90°, so an upright phone video fills the TV (TV Setup 0.47.1).
- Video on the TV: a video file now plays on TVs whose storage shuts the shell out of app folders (a TCL on Android 11 said "Permission denied"); TV Setup 0.47.1 takes the file in itself.

## 0.49.1 - 2026-11-07

Web 0.49.1 · Phone app 0.46.0 · TV app 0.47.0 · TV Home 0.30.1 · TV Channels 0.21.0 · TV Games 0.23.0 · TV Apps 0.7.0

- Fix: TV Home 0.30.0 closed once when a TV with a screen lock was unlocked after starting.

## 0.49.0 - 2026-11-07

Web 0.49.0 · Phone app 0.46.0 · TV app 0.47.0 · TV Home 0.30.0 · TV Channels 0.21.0 · TV Games 0.23.0 · TV Apps 0.7.0

- Fix: the warnings of the sleep timer, bedtime, app limits and "turn off when idle" opened inside TV Setup's own screen when TV Setup had been left open, so TV Setup (or its PIN screen) came up and hid the warning; they now open over the app being watched (seen on the FPT box).
- A scene can start by itself on an event, next to "Start at": **Start when** an app opens (e.g. YouTube opens, volume 15) or the TV turns on from standby. TV Setup 0.46.1 and later runs it on the TV; one run per opening, a scene that opens its own app does not start itself again, and with no such scene nothing extra runs.
- Move to a new TV (phone app, TV web page, Computer app; TV tab): one backup file with scenes, the home screen and quick keys, bedtime, limits, schedules, app locks (the list only), favourite channels, the apps Optimize TV turned off and the list of installed apps. On the new TV the page shows what the file holds, you tick what to restore, each part goes back through its own route and a part that fails says so while the rest go on; apps are only listed, with a button to the store or TV Apps. PINs and Telegram keys are never in the file. New `/api/backup` and `/api/backup/restore` carry the TV-side parts.
- Turn off when nobody uses it (Automation tab, next to Sleep timer): after 1, 2, 3 or 4 hours with no key pressed the TV asks "Still watching?" for a minute, then goes to standby; any key keeps it on. Off by default (nothing runs, nothing is read). TV Setup reads the TV's own last-key time once, when the deadline could first have come; Android's attentive timeout is not used (measured on the Google TV emulator: no warning, and it depends on the stay-awake flag). Playing video is not skipped. Needs TV Setup 0.46.1. It travels with Copy settings and the backup file (to a TV Setup 0.46.1 or newer).
- TV Home customize page (phone app, TV web page, Computer app): a TV Home that answers a read or a change without its settings no longer throws "Cannot read properties of undefined (themesBuiltin)"; the page keeps what it shows.
- A TV that drops the ADB link (`adb connection lost: EOFException`; TCL, Skyworth, Xiaomi) no longer fails the page's request: Manage redials once and runs the command again when it never reached the TV, or when it only reads (dumpsys, pm list, getprop, settings get ...); installs, keys and launches are never repeated.

- A package question the TV did not answer (a weak box whose system_server stalls: "Failure calling service package", "Could not access the Package Manager", nothing) is no longer read as an answer, neither "installed" nor "not installed" nor an empty app list. Optimize's checks, Undo, a launcher rollback (retries once after 2 s, then stays undone and says so), TV Setup's version check (never "Install TV Setup" from a failed read), the launcher gallery and TV Apps now stop with an error instead of deciding wrongly. A turned-off launcher / TV app shows "Turned off on the TV", and Use / Open turns it back on first.
- Remote keys: a colour or app key can now open TV Remote's voice command ("Voice command" next to the apps in Quick keys), for TVs like the Xiaomi Mi TV A2 where the Assistant button belongs to the system (issue #18). Needs TV Setup 0.46.1; works with "Mic button opens TV Remote voice" off.
- Optimize TV, the Apps tab, scenes and the home-screen swap now work on Android 5-8 TVs, which have no `cmd package query-activities`: they read the package manager's own table instead, and Optimize refuses to turn anything off (with a plain message) when the TV cannot say which apps are Settings or inputs.
- Send the log, Let support look and TV Setup's Send to support first ask "What went wrong?": Can't connect / A key does nothing / An app won't open / Picture or sound / Something else, plus an optional few words. Both are optional and go at the top of the report, so support knows what you hit.
- Google TV with a profile switched in: Optimize TV, Undo, the Apps list, Reoptimize and the launcher swap turn apps off and on, and read the list, for the profile in front (they acted on the first profile only, so an app turned off still showed for the second one).
- A step that fails while ADB still works (a bad link to pin, the TV not answering one command, a full disk on the phone) now says what failed, not "no ADB connection to the TV yet".
- Wireless debugging: a pairing the TV forgot now says "pair again" instead of a raw "Failure in SSL library", and a TLS port that went away is forgotten instead of being dialled on every try.
- Installing TV Games / TV Channels / TV Apps while GitHub cannot be reached says so, instead of "it comes in the next release".
- Phone app: the address box checks what is typed (IPv4, "192 168 1 5" read as dots, a host name, [IPv6]) and says what an address looks like instead of dialing "42" or a Downloader code; an empty address no longer dials localhost on resume (support: `failed to connect to ip6-localhost/::1`).
- Playing a link in TV Channels, opening a pin and Tailscale bring back an app that is turned off (or kept for another profile) and try once more, as Open does; TV Channels turned off is no longer called "too old". TVs before Android 7 fall back to plainer commands.
- TV Setup: an unanswered "Allow USB debugging?" is asked 3 times, not every few minutes forever over what is playing; then it says it stopped and asks again when TV Setup is opened or a button on the page is used.
- TV Setup: a timed-out link to the TV's own ADB says the TV's ADB is not answering (switch debugging off and on, or restart), not "the network is slow".
- Census: "TV Setup ADB ..." reports are no longer sent from Fire TV (blocked by Amazon), and `crashes.py --new` hides them unless `--adb`.
- The TV's web page no longer posts the Computer-app-only `/api/assist` stop (a 404) when the ADB help closes.

- First setup with ADB off: the Setup tab's steps and the phone app's How to connect put the remote buttons first (they work at once, no ADB) and ADB after them as an optional "more"; README Quick start has the same order.
- Computer app: a scan that finds no TV now offers three buttons: Install on the TV (the Downloader code, then the step-by-step guide), Type the IP and Scan again.
- The "can't reach the TV" banner has a Send the log button next to its fix, for the cases the self-check cannot solve.
- Phones: the small buttons in lists and card heads (Open / Wake / Delete on a saved TV, ⋯) get a 44 px touch area; they look the same.
- Telegram history in Settings: a double-tapped More no longer adds the same rows twice, and rows of the chat (or TV) left meanwhile no longer land in the new list.
- Setup tab steps: switching TV no longer carries over a pairing started on the old one, nor draws the old TV's steps under the new one.
- Words: Russian counts use the right form for 2-4 (22-24 …) everywhere; Russian has the scene "Add to TV Home" words; the voice settings say the offline commands come in Vietnamese or English (with both sizes, ru/fr); Vietnamese stream errors and the RAM card in plain words; the guest check-out in Russian no longer reads "evict"; Vietnamese says "app" and, in the Files tab, "tệp" throughout.
- After picking another TV, a slow answer from the old one no longer replaces the new TV's cards, apps, settings or Health figures.
- The TV's web page: pairing tells a wrong code, too many wrong codes and no network apart, instead of always "the code has expired".
- Several TVs: one missed progress check no longer freezes the install lines and hides Stop; after ten it says the connection was lost.
- Copy buttons work on the TV's plain-http web page too (the kids mode backup codes, the app log, the TV's clipboard).
- Safari 14 to 15.3 (no dialog support) now get "The browser needs an update" instead of questions that silently do nothing.
- Health, its RAM apps, the Setup tab's TV settings and the Apps list: a first read that fails says so, with Try again, instead of a spinner or a blank list.
- Searching Apps, Files, Quick launch and Open apps ignores accents ("truyen hinh" finds "Truyền hình").
- The page loads only its own language's words before it draws; English and Vietnamese only when a word is missing.
- TV Setup: a timed scene that finds no ADB at its minute is tried again for 5 minutes instead of being dropped.
- TV Setup: the sleep timer, bedtime, limits and app locks keep running after an unexpected error in a check.
- TV Setup: when the system takes the key filter out right after it was turned on, TV Setup looks again a few times instead of giving up until the next reboot.
- TV Setup updates itself on each TV at its own moment within a day of a release (three days on Android 10 and older), so a bad release can be pulled before it reaches most TVs; Update now still installs at once.
- Voice: when TV Setup Voice cannot load its speech model, the TV's own recognizer listens instead of the mic giving up for 10 minutes.
- Support: the report sent to support hides link keys (?k=, pass=), tokens and emails in the log; remote support may only read a fixed list of system dumps.
- Home Assistant / Shortcuts in the Computer app: `tv=` (a saved TV's name or address) aims a call at that TV instead of the one selected in the window; an unknown name answers 404 with the list of saved TVs. Without `tv=` nothing changes. TV Setup's hook (one TV) refuses `tv=` rather than act on the wrong TV.
- Android TV remote link (keys without ADB): a TV that vanished without closing the link (plug pulled, router restarted) is noticed after 20 s of no pings and dialled again, instead of showing "connected" for about 15 minutes.
- App names refresh in the background again (a comment had swallowed the thread's start): an app installed since the last run no longer shows its package name.
- Computer app: switching TVs while a touch or typing request was under way could leave a picture session (scrcpy) running on the old TV until the app quit.
- Wake-on-LAN refuses a MAC with letters that are not hex ("bad MAC") instead of a server error.
- Lighter on the TV: the Setup tab's status no longer re-reads the TV's facts after every key press; Health reads the Bluetooth dump once a minute, not twice, and the model/Android/chip once per connection; See every TV at a glance reads make, model and Android once per connection.
- Support sessions: the Computer app's saved-TV list leaves out each TV's web-page pass and SSH relay settings, and the log scrubber blanks `setup_pass` and `relay_*`.
- Optimize TV's restore script names the TV's own ADB port (a BeeCube on 5877), and TV Setup's update report lists every known ADB port.
- Home screen: a failed pick after a launcher set "through TV Setup" no longer leaves the old launcher's record behind (Settings and the watchdog named a launcher Home no longer opened).
- Blocked apps (was "Locked apps", so the name no longer clashes with PIN-locked apps): Unblock now lifts the block under the Android user (Google TV profile) it was set for, not only user 0.
- Words sent by the apps (not the page) pick plural forms per language as the page does: Russian 2-4 / 22-24 and Arabic's forms are right.
- TV Home: the widget row is no longer rebuilt every minute while nothing on it changed (less idle CPU on weak boxes).
- Site: the TV-only install (Downloader code) shows in the hero, a short link `tvremote.pages.dev/dl/tv-setup.apk` for TVs without Google Play, a one-line note on Android's warning under the download buttons, the live demo has an English address (`/en/demo/`), and the version pill no longer sits at "NEW" when GitHub's API limit is hit.
- Phone app: a remote in notifications and on the lock screen (Settings → Notifications, off by default): Volume down / up, Play / Pause, Mute and Power for the TV used last, through the same connection as the remote screen when it is open. It closes its connection 2 minutes after a press and goes away after 2 hours unused, when switched off, or when no TV is saved (issue #8).
- TV Home: a Photo frame widget shows your own photos one after another with a fade (up to 10, added and removed from the phone, 30 s each by default).
- Simple remote (Tools → Simple remote), for older people: only big keys with words under them (Power, arrows + OK, Back, Home, volume, Mute, channel, Speak), everything else hidden; leaving takes a 2-second hold on a small button. Remembered per device (the page in the browser, the phone app in its settings). The keys are one list in remote.json the page and the phone app both draw. Share → Share the TV can make a link that opens straight in it (`?simple=1`).
- The Setup tab's TV Home, TV Channels and TV Games cards hide Open and "installed" when ADB goes away, instead of leaving a button that answers "no ADB connection".
- Open on the TV Games / TV Channels card brings the app back when the TV had it turned off or kept it for another profile (no icon on the TV, yet "installed"), then opens it; an app's own error ("TV Games is not on this TV", a full photo frame …) is no longer shown as "no ADB connection to the TV yet".

## 0.48.0 - 2026-11-07

Web 0.48.0 · Phone app 0.45.0 · TV app 0.46.0 · TV Home 0.29.1 · TV Channels 0.20.0 · TV Games 0.22.0 · TV Apps 0.6.0

- The 👁️ Support button (let support look at this TV for 30 minutes) sits in the top bar now, not at the bottom of the Setup tab's TV card.
- Draw on the TV: a 🎞️ Video button beside Picture and Text opens the Video on TV box (a video or a camera in a frame on the TV).
- TV Home photos on the TV's web page: holding OK to delete a photo no longer throws when the list was drawn again meanwhile.

- TV health shows "Locked apps" when another package (usually the Google TV launcher) has suspended apps ("App isn't available... managed by Google TV"): who locked which apps, and an Unlock button that asks first, then resets the locking app (clearing it makes Android lift all its locks; `pm unsuspend` only lifts the shell's own). One filtered `dumpsys package` read a minute while Health is open; nothing shows or runs more when no app is locked. The same card sits on top of the Apps tab, and a locked app's ⋯ menu has Unlock (Google TV Home is protected from Clear data there). Proved on a TCL G10 (Android 12): clearing the Google TV launcher lifted all its locks.

- Scenes can start by themselves: the scene editor has an optional "Start at" (a time plus weekdays to repeat, or one date). TV Setup keeps and starts them on the TV, so the phone and computer need not be on; with no timed scene nothing runs for it. A run missed while the TV was off or its clock jumped is skipped, not made up. Needs a newer TV Setup (the page offers the update).

- ADB on a port other than 5555 (BeeCube Extreme2 uses 5877): TV Setup dials the TV's own port, the phone and computer apps try 5877 too; any other port can be typed with the address (`192.168.1.5:5877`, or a comma on a phone's number pad) and is kept for that TV

- Health → Now: four views, updated every 2 seconds while open (nothing runs once it is left). This TV: CPU, RAM and storage rings, a 60 s network chart and the facts in two columns (on for, screen, Android, patch, Wi-Fi, signal, MAC with copy); CPU: the apps / system / storage-wait split, each core, the apps running; RAM: in use / cached / free, swap, apps by memory with Stop; Network: the speed now, totals since start, open connections and each app's traffic

## 0.47.1 - 2026-11-06

Web 0.47.1 · Phone app 0.44.1 · TV app 0.45.1 · TV Home 0.29.1 · TV Channels 0.20.0 · TV Games 0.22.0 · TV Apps 0.6.0

- Web page: an error from a script the hosting app evaluates (Zalo's in-app browser) no longer shows an error box or a crash report
- Roku: Tools has "Roku hidden screens" (platform and CPU, Wi-Fi, network, HDMI, developer mode, installed apps, force restart and more); the app sends each secret key sequence over ECP with a pause between presses, shows progress and can be cancelled, and asks before a restart
- TV Home: a TCL remote's Netflix, YouTube, Prime Video and Apple TV buttons open their app on the home screen again when the stock launcher is off
- Installing an APK on a TV without room now opens one dialog instead of a one-line error: what the APK needs against what the TV has free, a "Clear cache and try again" button, and the 5 apps using the most space with Clear data and Uninstall (Remove updates for updated system apps); Android 14's "not enough space" from pm is now recognised as a full TV (new `/api/storage`, 0.15 s)
- TV Home settings page: a picture upload whose answer came back incomplete no longer breaks the page until it is reopened
- TV Setup, Phone and Computer apps: an ADB key file cut short (power lost while it was written) no longer stops the app at every start; a new key is made and the TV asks to allow it once more
- Phone app: on an LG, Samsung, Roku or VIDAA TV the Menu key no longer starts the "turn on ADB" help ("did Settings open?" then ADB steps and an ADB connection attempt); no ADB help or Manage screen opens for a TV without ADB.
- Send the log page: the confirmation scrolls into view after Send.

## 0.47.0 - 2026-11-05

Web 0.47.0 · Phone app 0.44.0 · TV app 0.45.0 · TV Home 0.29.0 · TV Channels 0.20.0 · TV Games 0.22.0 · TV Apps 0.6.0

- Voice: when TV Setup Voice cannot load its speech model, the mic card says so ("Speech model could not load") instead of "No network for speech recognition".
- TV Setup: the sleep timer no longer clears itself, and Telegram no longer says "slept", when the TV could not be turned off (ADB down): it keeps trying; the same for the "app closed" alert. One word on screen per failure and one report per version. The key filter checks that the overlay permission really took, and the "turn ADB back on" switch shows off when its permission is missing.
- Silent failures now say so: the Dim dialog tells you when the TV does not answer (and a failing slider once, not on every move), Talk to the TV no longer says "Sent" when the voice upload failed, and the phone app's Open link over ADB says when the TV has no app for it.
- ADB: `delayed_ack` (adb's own, for TVs that list it, Android 12+ here): a stream may have a window of bytes in flight instead of one packet, so pictures, file pushes, installs and the scrcpy-server push stop crawling on a slow or distant link (Tailscale on 5G, 25-53 ms ping); on a 50 ms round trip a 30 MB read from the TV went from 9.3 s to 1.9 s. Older TVs keep the one-packet way. `dev/test/slowlink.js` adds delay and a bandwidth cap between a client and an emulator.
- Picture and sound no longer fail in silence: the page and phone stop listening with a reason when the sound decoder fails (it is first made again) or the connection cannot be kept; a browser that mutes the sound (a call, a background tab) is resumed or told so; a refused sound capture on Android 11 or newer says so instead of "needs Android 11"; a TV with no Opus encoder now sends PCM to the web page; why the picture ended (a failed encoder list, a decoder that cannot restart) reaches the page; sound gaps (count and length) go to the log and to `?stats=1`.
- TV Games: a real keyboard on the TV plays as two pads, each half its own player with its own slot (A: W A S D, J K U I, Q E, Enter, Tab; B: arrows and the number pad, or , . / ; [ ] on a laptop); the Back card lists the keys when a keyboard is plugged in. The TV remote, Map remote keys and menus are untouched.
- TV Games: Game Boy, Game Boy Color, Mega Drive / Genesis, Master System, Game Gear and PC Engine (cores downloaded when first needed: Gambatte, clownmdemu, SMS Plus, Beetle PCE Fast; all free licences, no non-commercial core). Phone pad layouts: Mega Drive A B C X Y Z, PC Engine I II Run, Master System 1 2. Free homebrew: Tobu Tobu Girl Deluxe (Game Boy).
- TV Games: SNES, Game Boy Advance and PlayStation cores are now on the download server and switched on (they were listed but off).
- TV Home: beside a widget column, widgets with nothing to show (a timer not set) no longer rebuild the screen without end; a clock widget with no room leaves the top bar's clock on; icon / glass tiles load their icons at start off the main thread; 9 ready-made themes tuned after a design review (focus ring where the accent met the wallpaper, darker shade on busy photos, fewer columns where icons were too small).
- TV Home: the Market widget can show Vietnam's fuel prices (RON 95, E5 RON 92, diesel, per litre) next to gold, with the change since the last price move; its own switch, off by default. Read from Saigon Petro's site, else Petrolimex's table on webgia.com, every 3 hours while the widget is on screen.
- TV Home: a theme file imported on the page keeps where the widgets sit and the custom colours; a theme saved before the newer choices still shows as the one in use; icon / glass tiles load their icons off the main thread; the theme's details list where the widgets sit; App rows is hidden beside a widget column (it did nothing there).
- TV Home: the 16 ready-made themes redone with the new choices, each its own layout (widgets above, in a left or right column), tile style and accent colour; previews re-shot. Beside a column every app row shows (a theme's row count no longer left one lone row), and the column fits three widgets under the clock.
- TV Home: where the widgets go (Customize > Grid, and the page: "Widgets position"): above the apps (as before), left or right of the apps as a column of full-size widgets (the grid keeps its tile size and shows fewer columns). The D-pad moves between the column and the grid, and the theme previews draw it.
- TV Home: two new look choices a theme can hold, so themes can differ by more than the wallpaper: App tiles (Banner as before, Icon = the app's icon large with its name and no card, Frosted glass = a translucent card with icon and name) and an Accent colour (8 colours; tints the focus ring or glass rim, the clock's date, the calendar's today and the top bar's rule). Off by default: nothing changes until chosen. In the TV's Customize > Look and on the page; the theme previews draw them. The focus choice "Blue ring" is now just "Ring".
- TV Home: one clock on the screen. A clock widget takes over the top bar's time (and, with a calendar widget, its date); the clock beside the analog face says the weekday and date in words instead of repeating the time, and the face no longer draws a small date in its dial.
- TV Home: the one-time "Hold OK" tip no longer covers the widgets: when the first row sits low it shows beside the gear. Match day and Tết themes lose their second date widget.
- TV Home: a widget alone in its column shows its full form (the weather's forecast, not a tall card with one number), and with a centered grid the widget row is centered over it too.

## 0.46.0 - 2026-11-05

Web 0.46.0 · Phone app 0.43.0 · TV app 0.44.0 · TV Home 0.28.0 · TV Channels 0.19.0 · TV Games 0.21.0 · TV Apps 0.5.0
- TV Setup Voice: Netflix, Spotify, SmartTube, TizenTube and Zing TV can now be opened by voice offline (each has a name the Vietnamese model knows, e.g. "nét phích"); TV360 in English.

- Phone app: no more crash when the ADB link is checked before it finished connecting.
- TV Setup Voice (on-TV speech) now hears searches and song or film names: a sentence the command list cannot hold used to come out as forced command words ("Ngày xưa anh nói" became "nghệ xoá hẹn noi phút"); the same sound is also decoded freely and used when the commands do not understand the grammar text. Commands stay exact and instant. A new choice in TV Setup's voice settings (the page and the TV screen): "Commands only (fast)" is the default and runs none of it; "Commands + free speech (slower, finds searches right)" turns it on. The add-on grows by about 14 MB either way (Vietnamese 39 MB, English 47 MB); a search on a weak box can take a few seconds more.
- Voice commands: pick which installed app "search …" opens and searches in (SmartTube, YouTube; TizenTube is only opened, it takes no search words) and which app the word "YouTube" means; both default to today's behaviour. A scene can have its own voice phrases ("Voice phrases" in the scene editor, up to 5): saying one runs the scene, and TV Setup's offline voice hears them too.
- TV Setup: says when the remote's mic button cannot reach it (on a Bluetooth voice remote with the Google app on, a warning "if the mic button still opens Google" until a real mic press reaches TV Setup; or another app is the default for voice search) on the page's mic card, in its log and in its Optimize menu; one button turns the Google app off over ADB (Optimize TV's Undo turns it back on), or opens that app's settings without ADB. Nothing is checked while the mic option is off.
- Phone app away from home (Tailscale): the TV's picture comes from TV Setup on the TV instead of over ADB from the phone, so it stops stuttering on mobile data at every size; touches go the same way. Without TV Setup, or if its picture does not come, it works over ADB as before.
- Phone app 🎧 on TVs with no Opus encoder (NVIDIA Shield): the sound is sent as AAC instead; it used to stay silent while scrcpy-server died at once.
- "Software" encoder found on TVs that mark Google's encoder "hybrid" (NVIDIA Shield); it found none there.
- The picture never asks the TV for a key frame before the first frame came: scrcpy-server died on it on a stuck TV, and every client then started it again and again.
- Arabic (العربية): the phone app, the web page (TV web page, computer app, the phone's Manage screen) and the TV apps' words; the web page turns right to left, while the remote's arrows, number keys, media keys and the TV's picture keep their sides.
- Phone app away from home: a quick tap on the picture reaches the TV as one tap (it could arrive as a long press over mobile data); a pass TV Setup no longer takes is dropped and fetched again; the sound's HQ setting works when the TV sends AAC.
- The TV's encoder list is kept per TV, so 🎧 starts about a second sooner after the first time.

## 0.45.0 - 2026-11-05

Web 0.45.0 · Phone app 0.42.0 · TV app 0.43.0 · TV Home 0.27.0 · TV Channels 0.18.3 · TV Games 0.20.0 · TV Apps 0.4.1

- TV Home: the ready-made themes are redone, 16 that each serve one person and look different at a glance: Easy to read (huge clock, 4 tiles), Kids, Guest TV (hotel / Airbnb), Daylight office, Morning briefing (news, weather, air, gold), Art frame (paintings, almost no words), See-through, Fireplace (video), Gamer, Tech, Match day, Cinema, Tết, Bedtime, OLED night and Vietnam. They use the centered grid, own colour walls, the clock faces, widget looks, the news / air / recent / ad-block widgets and live tiles; a theme from the old list (Modern, Calm, Nature, Rice terraces, Sunset beach and its video, Ha Long video, City night, Minimal) is gone from the list, but a TV that had it keeps its look (the look is saved in the settings, not the theme's name).
- TV Home: an optional Inputs button in the top bar, next to Wi-Fi and Settings (off by default; Customize > Look > On the home screen, and the page), opening the same Inputs list as the Control Center (issue #19).
- TV Home: coming back from another app no longer shows the wallpaper blurry for about a second before it turns sharp; the photo that was on screen stays (memory use is the same).
- TV Setup: the remote's mic button now reaches TV Setup on TVs with no ADB (Coocaa Android 14): with the mic option on, TV Setup is offered for the mic key (the first press asks which app to use: pick TV Setup, then Always); with it off, TV Setup is never offered. The Setup tab says so.
- TV Home: Customize has six pages, grouped the same on the TV and the page: Look (header, what shows, motion and focus, app grid, add / edit the home screen), Screensaver (with the screen shift), Keys & startup, System (another launcher, Language as a row that opens the list); "Send anonymous stats" left TV Home (it stays in TV Setup and the app Settings).
- TV Home: the screensaver can go fully black during night hours for hours you choose, in 30-minute steps (Customize → Screensaver, or the page: a switch plus From and To), for OLED screens; off by default.
- TV Home: a "Center the app grid" switch puts short rows of app tiles in the middle instead of at the left; off by default, part of themes.
- TV Home: Quick settings > Turn off the TV > Power off works on boxes with no ADB (Android 14 without port 5555, not paired): when TV Setup Keys is on it opens the system's own power menu to pick from (never powers off by itself); when it is off, the TV says to turn it on in Settings > Accessibility. Needs TV Setup and TV Setup Keys updated together.
- TV Home: give an app tile its own picture (hold OK > Own picture; set from the phone or computer page under Pictures of apps, shrunk to 480x270 and kept under 300 KB on the TV); "Use the app's own picture" puts the original back. Off until you set one.
- At power-on: a new choice "Last app used" opens the app that was open when the TV turned off (TV Home and system screens do not count). Its own setting, off by default; picking it or a fixed app turns the other off. Needs the new TV Setup (offered only when TV Setup reports it).
- Memory limits: "Free memory by itself" closes background apps (the Free RAM button's action; never the app on screen, TV Home, TV Setup, the keyboard or Must keep apps) when memory stays over the chosen level, at most once per 10 minutes. Off by default; uses the check the full memory notice already runs.
- TV Home: new option (off by default) "Home key in an app: show the app bar" (Customize, Keys & startup): Home pressed over an app shows a glass bar with Home, the Dock apps and the apps opened last (never the app already open), and a slim ⚙ at the end that opens this option, over the running app; OK opens one, Back closes it, Home again goes to TV Home. Works through TV Setup's key filter, and Home sent from the TV web page (or the Computer app when its remote link is down) meets the bar too (flow: `dev/flows/home-bar.md`).
- Messages to the TV can be read aloud: "Read it aloud" in Notify (and as a scene step), `speak=1` on the Home Assistant / Shortcuts notify call, and `/speak` in Telegram. TV Setup reads it in the sender's language (the text's own letters first: Vietnamese, Russian, Thai ...; else the page's, Telegram's or the call's `lang=`; else the TV's), trying the next one when the TV has no voice for it, and only starts the voice engine for that message. With no engine or no voice for the language the card still shows and the sender is told what to install. Needs the next TV Setup (the app asks to update).
- TV Games: web games played only with phones no longer let the TV sleep or start its screensaver mid-game; retro games no longer keep the screen on forever when nobody plays. Both stay on until 10 minutes after the last press.
- TV Games: Suggestions come in rows: the web games made for TV Games first, then one row per retro genre.

## 0.44.2 - 2026-11-04

Web 0.44.2 · Phone app 0.41.2 · TV app 0.42.2 · TV Home 0.26.1 · TV Channels 0.18.3 · TV Games 0.19.1 · TV Apps 0.4.1

- Safer API: deleting, renaming or installing a file needs its path (an empty request no longer deletes the Download folder); an APK whose package name is not a real name is refused before any command uses it; the launcher actions answer only POST; TV Setup's API answers only its own page (not another page on the same TV, such as a web game).
- Fixes: a job that hits a memory error ends instead of showing "running" for ever; a photo upload cut short is not set as the background; an empty request does not switch the anonymous stats on.
- Installing or updating TV Home, TV Channels and TV Games shows in Progress with the download % and a Stop button (it used to wait silently until done).
- Pressing Install twice (two tabs, a double tap) on TV Apps, a launcher, these apps or Optimize TV runs it once; two installs at the same time no longer delete each other's file.
- A failed download from GitHub or the site says the Internet could not be reached, not "ADB is not on yet".
- TV Setup's web server: one device on the network can hold at most 16 connections, and a request body must arrive within 10 s, so a slow or stuck device cannot block everyone else.

## 0.44.1 - 2026-11-04

Web 0.44.1 · Phone app 0.41.1 · TV app 0.42.1 · TV Home 0.26.1 · TV Channels 0.18.3 · TV Games 0.19.1 · TV Apps 0.4.1
- The web page tries the remote's key list a second time when a busy TV drops the first answer, instead of showing no keys and an error box.
- When the TV's picture service cannot start, the error now says the TV's own reason, so the log and crash report show why.

- TV Home: the app row opens where it stays; the widgets fade in above it instead of pushing it down when their numbers come
- TV apps and the web page on the TV: the D-pad focus scrolls to the middle of a list, so the rows beyond it stay in sight; it glides there instead of jumping
- TV Home, Prayer times: the Morocco method (Ministry of Habous: Fajr 19°, Isha 17°, Dhuhr and Maghrib +5 min), the default in Morocco (#17).
- Telegram: a black /shot (YouTube, Netflix and other protected video) comes with a line saying why.

## 0.44.0 - 2026-11-03

Web 0.44.0 · Phone app 0.41.0 · TV app 0.42.0 · TV Home 0.26.0 · TV Channels 0.18.2 · TV Games 0.19.0 · TV Apps 0.4.0

- TV Games, Pool: losing on the 8-ball with a foul now says which foul (the cue ball fell, or another ball was hit first).
- Video on the TV (More keys → Tools): a video file or the phone's / computer's camera plays in a box over every app; drag the box to move it and its corner to resize it while it plays. Needs TV Setup 0.42.0.
- Fixed: the page stopped with an error when the TV did not answer the check for "Allow USB debugging?" (0.43.0).
- Computer app: Quit closes the app within 5 s even when its window does not close (seen now and then on Windows).

## 0.43.0 - 2026-11-03

Web 0.43.0 · Phone app 0.40.0 · TV app 0.41.0 · TV Home 0.26.0 · TV Channels 0.18.2 · TV Games 0.19.0 · TV Apps 0.4.0

- Phone app: back from another app, a connection that died meanwhile (Tailscale, Wi-Fi) is noticed within 2.5 s and made again at once, instead of a black picture until it timed out. Folding cards on the page keep their title on its own row; Add, Refresh and the like sit under it.
- TV Apps: TV Setup Voice is in the list. Install takes you to TV Setup's voice settings, which install it; on a TV without TV Setup it says to install TV Setup first, with a button for it. A jump to a folded card on the page now opens it.
- Phone app: no longer warms the phone left open on the remote or Manage. Long names and package names slide three times and rest (they slid forever, keeping the phone drawing ~50 frames a second); in a list only the lines on screen slide.
- Who may use ADB: revoke one device at a time (Android 11+); the card folds like the Setup tab's others, sits above All settings, and shows its two lists in two boxes.
- TV Apps: leaving the screen while TV Setup installs an app no longer reports a crash (the install goes on).
- A ⋯ menu no longer opens under the phone app's small TV player (Rename was hidden and a tap closed Manage): it opens above when below is covered, and scrolls when neither side fits.
- Apps tab: Rename in the app's ⋯ menu (only with TV Home on the TV) writes the same name TV Home's own Rename uses, and the list shows names given on TV Home (TizenTube as "YouTube without ads") without waiting for the next read.
- TV Setup Keys gets its own icon and banner (a key) instead of the green Android robot. An updated app's new logo now shows in the Apps tab on the next opening, not after a day (the picture's link changes with the app), and an app installed since the last look shows its name, not the last part of its package ("voice").
- Who may use ADB (Setup tab): lists the keys the TV allows (fingerprint, name, yours marked) and who is connected, and revokes them all after a warning. When another device asks "Allow USB debugging?", the page shows its fingerprint and you pick Allow (with or without Always) or Decline; nothing is allowed by itself.
- Install split-APK bundles (.apks, .xapk, .apkm) from the Files tab, a link or the phone: only the parts that fit the TV (chip, screen density, language) are installed in one session, a .xapk's .obb files are copied beside it, and the result says whether the app is new or an update. A locked or incomplete bundle gets a plain error.
- TV Setup on a Fire TV: says Amazon blocks apps on the TV from its own ADB (since 2024) and points to the phone or computer app, instead of asking to turn on ADB that is already on.
- French and Russian: Ask an AI writes its request in the page's language (it was Vietnamese); dates, times and speech follow the page's language too.
- TV Games: the phone pad and Add games pages speak every language of the apps (they were Vietnamese or English); Add games says arcade .zip files work too, not only .nes.
- TV Games: on a TV whose graphics refuse what retro games need (NM-TVBOX1), a game says so instead of the app closing; web games still work.

## 0.42.0 - 2026-11-03

Web 0.42.0 · Phone app 0.39.0 · TV app 0.40.0 · TV Home 0.26.0 · TV Channels 0.18.2 · TV Games 0.18.0 · TV Apps 0.3.1

- Voice on the TV: with TV Setup Voice on, a TV whose Google recognizer has no network now hears you with TV Setup Voice at once ("say it again"), instead of "No network for speech". The guide says which one listens when.

- Voice on the TV: pick who listens to the mic button, Google or TV Setup Voice (faster, private): chips on the Setup tab's Remote buttons card, and TV Home's Quick settings mic tile now switches between the two. Without TV Setup Voice the tile opens a TV Setup screen showing what it does, with Install and use. TV Setup's More TV apps row lists TV Setup Voice.
- TV Home: a widget with nothing to show (the timer with no timer set) no longer lifts the app grid away from the bottom.
- TV Home: the site's picture, slideshow and video themes no longer get a web page under them after you come back to Home (two captions on Earth from above, ~60 MB more memory on the FPT box).
- TV Home folders: Move inside an open folder carries the app with the arrows (OK saves, Back cancels), instead of one menu per step; Right on the last app stays there instead of jumping up a row.
- TV Setup Voice in English too (tv-voice-en.apk, 36 MB, its own app beside the 25 MB Vietnamese one): pick the language on the Setup tab or in TV Voice's details on the TV; adding one keeps the other, Remove takes out only the one in use.
- TV Setup: OK on TV Home, Channels, Games or Apps in the More TV apps row opens its details (Open, Update, Automatic updates for that app alone, Remove) instead of opening the app; the row fades at its edges when more apps sit past them, and a focused app gets a ring instead of growing (it was cut at the top and bottom). The Update button at the top is gone: TV Setup's own tile in that row does it.
- Settings: a button beside a field (Tailscale's Save) no longer drops its icon above its word on a narrow screen.
- TV Setup: the More TV apps row scrolls sideways and starts with TV Setup itself (OK opens its Update menu); downloads show a progress bar under the log, and TV Setup Voice's install shows in the log whoever started it.

## 0.41.0 - 2026-11-03

Web 0.41.0 · Phone app 0.38.0 · TV app 0.39.0 · TV Home 0.25.0 · TV Channels 0.18.2 · TV Games 0.18.0 · TV Apps 0.3.1

- Settings: each part is its own card on a darker (or greyer) background, so the parts no longer run together; the language chips wrap instead of hiding the last one.
- Settings: the Home Assistant · Shortcuts card says it works from Android too (the HTTP Shortcuts app), not only iPhone; the guide has the steps for both in one table.
- TV Setup: Cancel on its own "Allow USB debugging?" no longer brings the question back without end: its background jobs (guards, updates, keys) wait a minute after a refused or failed connection before asking again; "Try again" on the page still asks at once.
- TV Home: back to "Same as the TV" after another language, the date and the language page followed the TV's language again only after a restart (they read TV Home's own last choice back as the TV's).
- Settings: the long parts (anonymous stats, Home Assistant, Telegram, About, remote help, Get the app) fold to their title and one line of what is chosen; the short picks stay at the top. The Telegram token box is full size (a password box had no style).
- TV Home: a folder's menu has "Choose what's in it" (the picker with its tiles ticked: tick to add, untick to take out); before, a folder only grew one tile at a time from each tile's menu.
- TV Home: + Add lists the row's widgets as it lists live widgets: one that is off is added and focused (one hidden from its own menu comes back there too, not only through Customize); one already on says "Added" and a press goes to it. Live widgets say "Added" too (was "Already on the home screen").
- TV Home: Back out of + Add or the edit mode opened from Customize returns to Customize, on the door you came through (one level; Back again goes Home).
- TV Home: scrolling Home by touch (the phone app's touch, a mouse) shows the rows below the first; they stayed hidden until the remote's focus went down.
- TV Home: an app locked by TV Home's own PIN before TV Setup came shows as locked in TV Setup's Lock & limits page, and Unlock there clears it.
- TV Home: the Control Center over an app opens Home's own Customize panel and sources menu; Customize from the screensaver's settings opens Home's + Add menu and Edit mode (Edit did nothing there); turning the power-on app off from a tile's menu also clears it in Quick keys.
- TV Home: Customize → Add to home screen opens the same + Add menu as the grid's tile (new folder, links, channels, live widgets too); a shortcut's name no longer gets cut off under its picture in the picker.
- TV Games: arcade games (FinalBurn Neo, downloaded on the first one): upload your own .zip under its romset name (Neo Geo needs neogeo.zip beside it), Coin on the pad, Press Start puts a coin in; seven free arcade games from mamedev.org in Suggestions.
- TV Home folders: Right at the end of a row goes on to the next row and Left at its start back to the previous one, as on the home grid.
- TV Home: the clock no longer stops on TVs whose firmware stops the minute tick after standby (a TCL on Android 9); before Android 12 it checks itself once a minute.
- Optimize TV: four more suggestions (Hisense hotel menu, AI picture book, Migu preload; Changhong retail demo); never offered to turn off: Philips Mimi sound, Skyworth remote updater, Hisense voice and smart-home parts, the Android 14 SDK sandbox.
- Optimize TV: seven more suggestions from cleanyourtv (Android 14 ad services x3, Google partner attribution, a Xiaomi projector installer, two manuals).

- TV Setup: the phone app's download QR sits behind a button (it opens on a card), so the screen shows one QR: "scan the QR" can no longer be read off the wrong one.
- TV Setup: with ADB debugging on, no network ADB port and Wireless debugging off (Android 11+), the TV opens the Wireless debugging page by itself, once (Developer options if that page is missing)
- TV Home Quick settings in Android's look: each tile's icon on a disc, lit when it is on (sleep timer, kids mode, network, mic, Bluetooth); the brightness bar is a thick pill filled with soft glass, the sun inside its fill, and the colour button beside it is round; the overlay colour list fits a 1080p screen (its last colour was cut off).
- TV Setup's home screen no longer shows bedtime, limits or the sleep timer beside the link status; they live on Manage → Automation.
- Phone app: the ADB banner names the button it shows (How to turn it on); while the TV asks to allow, only Try again.
- Card titles in sentence case, larger and dark instead of small grey capitals (easier to read with accents).
- ADB banners in plain words ("Some features are off · The remote buttons still work", "Look at the TV"), two buttons, one banner at a time: hidden while the self-check banner shows and on first setup, whose step 1 says the same.
- First-time setup steps in one plain line each.
- Kids mode: clearer choices ("Lock some apps" / "Kids' apps only"), Google Authenticator and Telegram folded under "Other ways to unlock", and a line saying what Open for a while does.
- Automation and Setup tabs: each card folds to its title and one line: what is on ("Off at 22:30", "3 apps"), else what the card is for; a card that is on starts open, a tap on a title opens or folds it, and the choice is kept in that browser. Automation's cards sit in columns again on a wide screen (a CSS rule meant to weigh nothing outweighed them).
- Kids mode: a Quick setup at the top of its card sets a parent's preset in one go (apps for kids, TV time a day, a bedtime, a PIN) through the existing Kids mode, Total TV time and Bedtime rules, and "Undo" takes back only what it set, leaving rules made by hand. What it set is kept on the TV, so every phone and computer shows the same. The Kids mode card is now split into boxed parts with icons (Quick setup, App lock, Unlock on the TV with, Open for a while). Needs the next TV Setup.
- New "Set up your TV" card at the top of the TV tab (Phone app, Computer app, TV web page): ADB, TV Setup, TV Home as the home screen, the remote's mic button, Quick keys, TV Channels and TV Games, each one tick or one button (install, update, turn on). It reads what the page already loaded, runs nothing by itself, and hides once done or with Hide (per TV).
- Copy settings to another TV (Setup tab, Phone app, Computer app, TV web page): tick the groups (look, home screen, quick keys, bedtime and volume, app limits, schedules, daily total, app locks), take them from one TV, switch to the other, see what changes, apply. Apps the other TV lacks, own photo walls and QR codes are left out; app locks ask for a new PIN. A saved file carries them to another TV's web page.
- TV Setup on a Chromecast with Google TV (ADB debugging on, no network ADB port): the TV now says to turn on Wireless debugging and pair once, instead of "unplug it and try again"
- TV Home: no more crash when an app changed while the dock was being edited from the phone or the web page (an app could land in the dock and the grid at once)

## 0.40.4 - 2026-11-02

Web 0.40.4 · Phone app 0.37.4 · TV app 0.38.4 · TV Home 0.24.3 · TV Channels 0.18.2 · TV Games 0.17.1 · TV Apps 0.3.1

- Phone picture: no more black picture restarting every 5 s with TV boxes whose encoder does not say "no frame is held" (an A95X F3 Air, #16): the app adds that to the stream's header, so the phone's decoder shows each frame at once; a picture that keeps dying right after it starts stops after 3 tries instead of looping

## 0.40.3 - 2026-11-02

Web 0.40.3 · Phone app 0.37.3 · TV app 0.38.3 · TV Home 0.24.3 · TV Channels 0.18.2 · TV Games 0.17.1 · TV Apps 0.3.1

- Phone and computer apps: a TV whose ADB takes one connection at a time (RCA and other Realtek TVs on Android 7) now works: the app shares one connection instead of saying ADB is off (seen in the kevscec/tv-remote-rca fork)
- Page: no "X is not defined" error box on a slow TV: the server's answers are handled once every script of the page is read (census 91edf904, 5b47665e)
- Apps: the task manager no longer stops an app whose accessibility service is on (a remote button mapper, a screen reader); on some Android 11 TVs that restarted the whole system
- Optimize TV: TV Home no longer turns off the stock launcher on Skyworth / Coocaa Google TVs with more than one profile (their remote service crashed on every hotkey until the TV reset its settings); Home goes through TV Setup there instead
- Optimize TV: six more brand apps suggested (Vu / Hisense viewing data, Zeasn ads, Coocaa promo messages, an HTC app store, a Vestel app watcher, Sony's partner tab), from cleanyourtv's newest lists
- TV Home: + Add opens in about a third of the time (FPT box: 150-230 ms to 55-70 ms: it no longer works out which app opens each pinned link, and the channel apps' list is kept until apps change); a folder opens with a short fade and grow
- TV Home: an app in a folder that was unticked in Choose apps (or hidden from the page) no longer sits both in the folder and under + Add, counted as not on the home screen; hiding an app now takes it out of its folder
- TV Home: menu rows keep their whole name and shorten the hint on the right instead (French showed "Nouvea…", "Ajouter u…" in + Add)
- TV Home: a new folder lists every shortcut on the grid (YouTube videos, TV Channels channels pinned through Android); only those added from + Add showed before
- TV Setup: Manage on the TV no longer says "Controller connected" and loses the remote on boxes whose IR remote calls itself a gamepad (FPT); the page leaves the Gamepad API alone on the TV
- TV Home: live widgets and shortcuts no longer offer "Hide" (they showed nowhere after it, not even under + Add, and + Add counted them as apps); one hidden before comes back on the grid; they keep "Remove from the home screen"
- TV Home: channel avatars in "Pin from YouTube" and on their pinned tiles are drawn larger (round logos were a small dot)
- Voice: "open the app X" / "mở ứng dụng X" opens the installed app whose name is closest, a few letters off or split differently ("Việt MyTV" opens VietMITV); without the word "app" names still match strictly
- Phone app: the TV's picture no longer stays black with a box whose encoder stamps its frames out of order (an A95X F3 Air): the phone rebuilt its decoder every 0.6 s, thinking it lagged (#16)

## 0.40.2 - 2026-11-01

Web 0.40.2 · Phone app 0.37.2 · TV app 0.38.2 · TV Home 0.24.2 · TV Channels 0.18.1 · TV Games 0.17.0 · TV Apps 0.3.0

- TV Setup: no longer sends itself back to the home screen every few seconds on a TV that keeps an "Allow USB debugging?" question in its history without showing it (a TCL, Android 12): it steps aside once per question and comes back when none shows
- TV Setup: a daily limit can no longer be set on TV Setup itself (from Telegram, Home Assistant or voice), and one kept from before is ignored: used up, it closed TV Setup every 15 seconds
- TV Home: links and shortcuts pinned to the home screen go into folders like any tile (the menu had no "Put in a folder" for them), and the page's grid order and folders list them too
- Ludo: the board fits the TV screen (it showed zoomed and cut off in TV Games, whose window reports a larger size once the page overflows it) (#15)

## 0.40.1 - 2026-11-01

Web 0.40.1 · Phone app 0.37.1 · TV app 0.38.1 · TV Home 0.24.1 · TV Channels 0.18.1 · TV Games 0.17.0 · TV Apps 0.3.0

- Web page: no more "Node.contains must be an instance of Node" error in Safari when the page scrolls with a ⋯ menu open
- TV Home: a YouTube pin whose picture could not be fetched asks once more after 1.5 s, and pinning the same link again gives a tile without a picture its picture
- Voice: a tile pinned to TV Home a moment ago opens by its name at once (TV Home's pins are asked again on each mic press, not every 5 minutes)
- TV Channels: Vietnamese stations' own public streams as backups (VTV5 regions, Cần Thơ, Đồng Tháp, Lâm Đồng, Quảng Ninh) and as new channels (Lào Cai, VOV5, VOV traffic Hà Nội and TP.HCM, Cần Thơ Radio 2); refreshing the list reads the site's provider list again
- TV Home Quick settings laid out by use: Customize and Sleep timer as big tiles, Network / Inputs / Mic button / Kids mode as small ones, TV settings a round button; the Mic button tile picks who answers the remote's mic (TV Remote or the TV's default) and shows only with a remote that has one; Quick settings and the pin / link screens follow TV Home's language
- Voice: "mở HBO" / "open Rick Roll" opens a tile pinned on TV Home by the name on the grid (a link pin goes to the app that opens it); an app named in full wins over a tile, a tile named in full over a loose app match, and a list of at most 3 shows only when two or more targets match equally ("mở vtv3" never asks).
- Voice: "mở cài đặt" now really opens the TV's Settings (it pressed a key the TV ignored), and "mở wifi" / "bluetooth" / "âm thanh" / "ngày giờ" / "ứng dụng" / "bộ nhớ" / "ngôn ngữ" / "bàn phím" / "phụ đề" / "nhà phát triển" / "trợ năng" (and English) open those pages; the pages are data in the signed phrases list.
- TV Home: a pinned link's tile menu has its link (press to change it) inside On the home screen, right after Rename. The web page's Rename lists pinned links and shortcuts too (Rick Roll, a TV Channels channel), with the icon of the app that opens them.
- Voice search in an app that is off or missing (Google's YouTube on FPT boxes) goes to the app that opens its links instead (TizenTube, SmartTube), not to an error or a chooser.
- TV Home > Customize > Wallpaper (and the web page's): "Your photos" is the first part, the site's live pages (Global wind) sit beside Bing under Online, and the site's list of suggestions is asked again after an hour instead of a day, so new slideshows show up the same day.
- Voice: "open X on Y" ("mở vtv3 trên fpt play", "open cats on YouTube") searches X inside the app Y, by voice and by the Ask the TV box, on the phone, computer, TV web page and the TV mic button. The app's web search link comes from the signed voice list (FPT Play, YouTube), else the app's own search screen, else the app is only opened and it says so; nothing is pressed on the results. The list gained the words that join them (on, in, trên, trong, ở).
- Home Assistant · Shortcuts link: `minutes=15&for=<app>` gives more time today to an app with a limit (or to the daily TV time without `for=`), so a learning site can unlock YouTube once a quiz is passed (#14).
- TV mic button: a sentence that is no command now searches (YouTube, else the TV's own search) instead of ending on "Did not understand"; an app said by its full name opens on the first pause, without waiting for the recognizer's end. The search from the phone and the page skips a YouTube that is installed but switched off (FPT boxes), so it reaches the TV's search.
- TV mic button: on Google TV boxes that hand the mic button to the Assistant before any app sees it (FPT Play box), "Mic button" now makes TV Remote the TV's assistant while it is on, and gives Google's back when it goes off.
- TV mic button: clear steps on the card (listening with a live sound graph, heard, doing) and a faster end: the sentence ends when its words stop changing for 0.9 s, playing media pauses while listening, and the final text is not waited for over 1.2 s. The first press no longer freezes the card for 2-4 s (the app names and sentences are read ahead), and volume and mute act at once instead of after ~1 s a press.
- Voice search (phone, computer, TV mic button) finds the TV's YouTube app by the links it opens, not by its name: an FPT Play box's YouTube (Cobalt) now gets the search, where it fell to Google TV's search (results that did nothing when pressed) or failed on the phone.
- TV mic button: when Google's recognizer sends back no word for 3.5 s, the card asks to say it again and listens afresh once, instead of waiting out 8-10 s; cancelling it no longer sends the mic button back to the Assistant for 10 minutes.
- TV mic button: the 1.2 s pause that ends listening now reaches Google TV's recognizer (it read the value only as a whole number and waited its own longer time).
- TV mic button on TVs with no speech recognition: a new option "Understand speech on the TV itself" (TV Setup card, off by default) installs TV Setup Voice, a 25 MB offline recognizer for Vietnamese (Vosk), and removes it when switched off. It is also used when Google's recognizer hears nothing. The card no longer freezes for 1-2 s when it switches over, and the sound graph ignores steady noise such as a fan.
- TV mic button: when Android hands the assistant back to Google by itself (its app switched on again or updated), TV Remote takes the mic button back at once instead of at the next connection; an assistant the person picked stays theirs. The sound graph moves with the voice the recognizer hears and the words as they come, on boxes whose remote microphone reports a level that does not follow the voice (FPT).

## 0.40.0 - 2026-11-01

Web 0.40.0 · Phone app 0.37.0 · TV app 0.38.0 · TV Home 0.24.0 · TV Channels 0.18.0 · TV Games 0.17.0 · TV Apps 0.3.0

- TV Home: fixed a loop that could keep the main thread at 100% CPU for hours (the TV turned slow and stopped answering keys) when the focus glass waited for an item that was never laid out; it now waits for that item's layout instead of retrying at once.
- TV Home backgrounds: two new slideshows, "Famous paintings" (24 public-domain landscapes: Monet, Van Gogh, Hokusai, Turner…) and "Earth from above" (24 Google Earth View pictures, imagery owners credited). They come from the site, so TV Home needs no update.
- Phone app: the live picture no longer stays black on phones whose decoder reports frames with size 0 (a Poco F6, issue #10); a decoder that gives no frame is made again more plainly, then Android's software one; the log names the decoder.
- TV Home: smoother steps down the grid: the page scrolls only as far as the next row needs, eased at both ends, and the app name fades in on low-RAM TVs too (it popped in before).
- Optimize TV: 8 more packages suggested (Google Calendar sync, Gallery, Fire TV Channels row, on-screen manuals, Hisense weather card, TCL art and tips promos), picked from CleanTV's stats with every risky kind left out.
- French (Français) in every app and the web page (issue #12).
- TV Channels: channel categories in the app's language (only Vietnamese had them before; Russian showed English).
- TV Home: the app picker's section header says "Widgets" again (one id was used for two words).

## 0.39.0 - 2026-10-31

Web 0.39.0 · Phone app 0.36.0 · TV app 0.37.0 · TV Home 0.23.0 · TV Channels 0.17.0 · TV Games 0.16.0 · TV Apps 0.2.0

- TV Home: a video background loops with no pause at the end (was about 0.1 s on the FPT box).
- TV Home: a video background from a web link that is too heavy for the TV (4K60, a high bitrate) is made light on the TV first instead of playing as stripes; light links still start at once.
- TV Home: a video background whose last scene differs from its first can fade into it at the loop instead of jumping (Wallpaper: "Fade when the video starts over"; on for the site's scenery videos)
- TV Home: 5 new suggested video backgrounds that loop seamlessly (pastel, colour flow, pink waves, glow dots, stardust)
- Picture: on Android 9 and older, "Use Software" now really picks the TV's software encoder (it found none there and ran the hardware one again); the log names the encoder used
- Computer app: TVs found by the scan are listed under the IP field, so a TV appearing mid-scan no longer moves the field under the pointer

## 0.38.0 - 2026-10-31

Web 0.38.0 · Phone app 0.35.0 · TV app 0.36.0 · TV Home 0.22.0 · TV Channels 0.17.0 · TV Games 0.16.0 · TV Apps 0.2.0

- TV Home: a video background turns over without the long freeze: the picture holds about 0.1 s at the loop point (was about 0.3 s on the FPT box, more on longer clips), and the second player is gone.
- TV Home: a folder can hold any tile on the grid, not only apps (live widgets and pinned shortcuts or links too): every tile's menu has Put in a folder with New folder first, and + Add → New folder lists them beside the apps. The page (Customize TV Home, Look, Folders; and each live widget or shortcut row) does the same.
- TV Home: switching off the power-on app forgets the app too, so "Open even over another app" can no longer open an app that was switched off.
- TV Home: a pinned link's menu shows where it goes; pressing it lets you change the link in place (same spot, remote key and your own name), no more delete and add again.
- TV Home: a tile opened by a remote key shows which key on its corner (a colour dot, the number, or the key's icon), beside the lock.
- TV Home: an app with a huge picture (thousands of pixels) no longer crashes the home screen: banners and icons are scaled down before they are drawn.
- Phone and Computer apps, VIDAA: a TV added by its address keeps its name in Saved TVs (the name is asked for before the link is ready); more VIDAA tests from the hisense_vidaa project (thanks @stevene1919, #11).
- Hisense (VIDAA): "Screen off" works without ADB (the backlight goes off, the sound plays; any key brings the picture back).
- Watch: when the picture stays all black while nothing plays, the page offers the software encoder (some boxes' hardware encoders send black frames, a ZTE B860H).
- Hisense (VIDAA): the TV's MAC is now learned from `eth0` / `wlan0` and from plain 12-digit values (VIDAA U6.1 TVs such as the 58A53FXVT), both interfaces are kept and woken with Wake-on-LAN; apps launch by name whatever the punctuation or case ("Stan.", "Spotify : Music & Podcasts").
- TV Home: a "Sun sky" background that goes from night to dawn, day and dusk with the sun where the Weather widget's place is (else the time zone), worked out on the TV with no network and repainted every 5 minutes; nothing runs unless it is the background.
- TV Home: burn-in care for OLED TVs: the "Black" background is true #000, and a new option (off by default) moves the home screen 1 dp every minute inside a 6 dp square.
- TV Home: a Prayer times widget: the next prayer's time large with its countdown, the three after it with a sun or moon (laid out like the weather widget), and the Hijri date as the title, all worked out on the TV with no internet. Choose the method (MWL, ISNA, Egypt, Makkah, Karachi, JAKIM, Kemenag, Singapore, Turkey, Tehran; by default from the TV's time zone), the Asr school and a Hijri day adjust.
- TV Home: folders on the app grid. A folder is a tile showing up to 4 small icons and its name; OK opens a panel of its apps (Back closes, each app keeps its menu, PIN locks and limits still apply). Made from + Add > New folder (a name, then its apps ticked) or an app's menu (Put in a folder), renamed, moved on the grid, emptied or deleted from the TV or from the page's Customize > Folders (create, rename, delete, add / take out an app, move between folders, reorder inside one). An empty folder disappears; deleting one puts its apps back on the grid.
- Listening on the phone or the web page ("Only this device"): on Android 13+ TVs the TV's speakers now go quiet too, like Roku's Private Listening. The TV's music volume goes to 0 while you listen and comes back exactly as it was when you stop; a crash or a dropped link is undone at the next connection. If the TV keeps its volume, or the playing app refuses capture, the TV keeps playing and the app says so.
- Home Assistant / Shortcuts: `/api/hook` has a `notify` action (`notify=Someone at the door&title=Doorbell&seconds=10`) that puts a message card on the TV screen, the same as the page's "Send a message". Needs TV Setup on the TV.
- TV Home: a remote key (a colour key, the Settings key even while it works, or a dead Apps key) can open Quick settings (the Control Center) over any app; pick "Quick settings" in Quick keys or on the page. Needs TV Setup and TV Home; Back closes it and the app beneath keeps running.
- A Hisense VIDAA TV's Settings key on the remote now reads "Menu" with the menu icon, on the web remote and the Phone app; it already sent the TV's Menu key (#8).
- TV Setup: a TV whose clock jumps ahead with no network time no longer forgets paired browsers, and never stamps them with the wrong year.
- TV Channels: one long OK on a channel opens one menu, not two stacked; a stream check saved while the clock was ahead no longer sticks for a year.
- TV Apps: the old JAR (v1) signature check reads only the real signer of each signed block, so a bundled library's file or a certificate chain no longer refuses an install.
- TV Home: the Weather map says when there is no network and loads by itself once it is back (it showed an unreadable error page); a wall video that got a passing server error is tried again after 5 minutes.
- Computer app: the Tailscale scan finds peers again when `tailscale status` prints a lot (it waited for a full pipe and found none).
- Files: an upload of unknown length goes to a `.part` file and moves in whole, so a failed one no longer truncates a file already there; download and install jobs are named in the page's language.
- Page: the custom sleep time sits in order with the presets; the "DNS filter turned off" note is one short line with the date in the page's language.
- When nobody answers the TV's "Allow USB debugging?" question, the page and TV Setup now say the TV is asking (tick Always allow, then Allow) instead of "ADB error: timeout" and "turn on ADB debugging"; other ADB errors are shown in plain words instead of raw socket text.
- TV Channels keeps its reminders when a box boots with the clock a year ahead (they were all deleted as past), and arms them again once the clock is set.
- Downloaded lists (channels, guide, games, themes, links, wallpapers, Downloader codes) are fetched again on boxes that saved them while their clock was ahead; before, they looked fresh until that date came.
- Phone app: the progress card (installs, downloads) rises above the floating TV picture on Manage instead of sitting under it with its Stop button hidden.
- The app list and the file browser no longer show the previous TV's answer after switching TVs, or an older folder after opening two quickly.
- Quick launch, Health > Settings and Automation no longer show (or edit) the previous TV's values after switching TVs; a TV that stops answering no longer leaves the page waiting for ever.
- TV web page: after Start, the pairing-code box is cleared and ready to type in.
- Phone app: when Android ends the Manage page's web view (low memory), the page loads again instead of the whole app closing; an update downloaded while the app was rebuilt still installs.
- TV Setup: a clock that jumps (boxes that boot in the wrong year) no longer locks pairing, forgets web pairings, mutes bedtime and limit warnings, keeps "updating" for ever or skips a failed TV Setup update for good.
- TV Home: Weather, Market and News refresh again after a clock jump; a web background no longer loads while Home is away; a video background that is too big or refused is not downloaded again on every loop.
- TV Apps: an APK's old-style (v1) signature must match the maker's certificate too; Cancel pressed right after Install stops the install.
- TV Channels: a stream that fails while the network is down is no longer marked dead for 6 hours; faster lists on weak boxes (favourites, search).
- Uploading a file to the TV that fails or is stopped no longer deletes the file that was already there under that name.
- Computer app: an unreadable TV list is kept as `tvs.json.bad` instead of being overwritten; pressing Update twice no longer starts two installs; a reply to a browser that stopped reading no longer holds the server.

## 0.37.1 - 2026-10-30

Web 0.37.1 · Phone app 0.34.0 · TV app 0.35.0 · TV Home 0.21.1 · TV Channels 0.16.0 · TV Games 0.15.1 · TV Apps 0.1.0

- TV Home no longer crashes when a TV starts it right after a reboot, before Android has unlocked its storage (0.21.0 read its pinned shortcuts too early; seen on a Xiaomi TV).

## 0.37.0 - 2026-10-30

Web 0.37.0 · Phone app 0.34.0 · TV app 0.35.0 · TV Home 0.21.0 · TV Channels 0.16.0 · TV Games 0.15.1 · TV Apps 0.1.0
- TV Apps joins the other TV apps: TV Setup installs it with them once it has ADB and keeps it up to date, its banner is in TV Setup's More TV apps row (the words for the focused banner now sit under the row, so they are not cut), and it is in each release as tv-apps.apk.
- TV Apps (Apps tab → Browse apps): free, open-source apps for the TV (SmartTube, TizenTube, Kodi, VLC, Jellyfin, Just Player, Nova, mpv, Moonlight, LocalSend), each downloaded from its maker's own release, checked against its maker's signing certificate and installed in one tap; the list is signed and updated on the site without a new release.
- TV Apps on the TV (new app, `dev.tvremote.apps`): the same list with the remote, a pill per category, hold OK for Open / Install again / Details; installs with no question through TV Setup's ADB link, else through Android's installer (it explains "Install unknown apps" first and goes on once allowed).
- TV Home: the Control Center has a brightness bar (a sun icon; OK to change it, Left / Right in steps of 10 %, Back when done; 100 % = no tint) and a button beside it to pick the tint colour (Dark, Blue light filter, Yellow, Sepia, Night red, Blue; a colour picked while off comes on light, at 90 %); shown when TV Setup is new enough, so a dim left on is always one press from Home.
- Remote: Dim the screen moves into More keys → Tools (sun icon); the Sleep timer menu has Screen off directly instead of a TV screen submenu.
- TV Home: the weather map's layers are icon buttons with one line naming the focused one, plus Play / Pause for the forecast (Windy's own play button sat on the map, out of the remote's reach); the next days get their room back.
- Open a link on the remote (and a link shared to the Phone app) opens the pin box for any link, not only YouTube: what opens it on the TV, Pin to TV Home, Try on the TV; an app's own link is pinned under the app's name instead of the link's host.
- TV Home: pin any link, not only YouTube: a web page or an app's own link. The paste page first shows which app (name and logo) or browser the TV opens it with, lets you pick the default when several can, and has Try on the TV; nothing that opens it, or a link of a kind that could reach an app's hidden screens (intent:, file:, content:, javascript:), is not pinned. + Add has an Add a link row at the top, where a link can also be typed or pasted on the TV (or sent from the TV Remote app's keyboard); badges on shortcut pictures are 40 % of the picture and left off when the picture is the app's own icon.
- TV Home: a shortcut in + Add and on the grid shows its own picture with its app's logo in a corner; + Add lists new shortcuts (a scene just saved) at once without reopening TV Home, and opens faster; the group is named "Scenes & shortcuts".
- Scenes: "Add to TV Home" in the scene editor puts the scene on TV Home as a tile; opening the tile runs it on the TV and TV Home's + Add lists the saved scenes under App shortcuts (needs the next TV Setup; the Phone app, the Computer app and the TV web page all have the button).
- Pool: while the balls roll the shooter's phone says so instead of showing a Fire that does nothing.
- TV Games web games: a name changed on the phone shows in the game at once (lobby, scores, turn lines).
- Pool (TV Games): the cue holds still while A is held, so the press jolting the phone (Tilt, the Phone app's gyroscope pointer) no longer swings it; with ball in hand one press sets the ball down and a hold shoots at once.

## 0.36.1 - 2026-10-30

Web 0.36.1 · Phone app 0.33.2 · TV app 0.34.2 · TV Home 0.20.2 · TV Channels 0.15.2 · TV Games 0.15.1

- TV Setup and the other apps: an error inside the TV's own system while a screen closes (seen on Allwinner H616 boxes) no longer shows an error box.
- Home screen: where TV Setup has to take over the Home button (a TCL that keeps its setup app), Optimize TV and the launcher gallery now wait for TV Setup's key filter to really run, and say plainly when it did not start instead of "Home opens TV Home through TV Setup" (issue #9).
- TV Channels: leaving the channel list while it still loads, or a TV with a full disk, no longer closes the app.
- TV Setup's Manage screen and the web page work again on TV boxes with an old WebView (and older iPhones): one piece of code they could not read stopped the page.
- TV Home: a firmware that fails while pinning a shortcut no longer closes TV Home.
- Phone app: turning "Listen on the phone" on and off at once no longer closes the app.
- TV Setup: when Google Play Protect blocks one build of TV Home, TV Channels or TV Games, the automatic update no longer tries that file again every few hours (each try showed "Harmful app blocked" on the TV); the next release is tried by itself.
- Hisense / Toshiba (VIDAA): a TV in standby is woken with Wake-on-LAN (its network address is kept from the first connection), the TV's own name is shown instead of the model, and the Guide, Apps, YouTube, Netflix and Prime Video keys work.

## 0.36.0 - 2026-10-30

Web 0.36.0 · Phone app 0.33.1 · TV app 0.34.1 · TV Home 0.20.1 · TV Channels 0.15.1 · TV Games 0.15.0

- TV Games: a TV remote that calls itself a joystick (the FPT Play remote: one axis, its mic) no longer takes a player's seat, and a game pad that takes a seat starts with no name instead of the last phone's.
- TV Games: the lobby can send a player out: Up picks a seat, OK sends them out (Back keeps everyone); the phone says so and joins again on a tap. A pad page closed for good frees its seat at once.

## 0.35.1 - 2026-10-29

Web 0.35.1 · Phone app 0.33.1 · TV app 0.34.1 · TV Home 0.20.1 · TV Channels 0.15.1 · TV Games 0.14.0

- TV Channels: holding Up / Down (or CH+ / CH-) changes one channel per press, not one per key repeat; a play link without the feed (`tvchannels://play/VTV1.vn`) opens the channel.
- Web page: an error from a script the browser itself puts in the page no longer shows the error box or is reported.
- Phone and computer apps: a TV showing TV Channels, TV Home or TV Games said "Showing Dev"; it names the app now.
- Hisense / Toshiba (VIDAA): pairing said "the TV did not show a code" while the code was on screen, on firmwares that refuse wildcard MQTT subscriptions; every answer is now subscribed by name too.
- Phone app: the remote and Settings screens no longer stretch and bounce when swiped past their end.
- TV Home: right after the screensaver, the home screen could show only the wallpaper and an empty focus frame for a few seconds (Android 14, FPT Play box); coming back from the screensaver or an app it now shows at once, no fade-in.

## 0.35.0 - 2026-10-29

Web 0.35.0 · Phone app 0.33.0 · TV app 0.34.0 · TV Home 0.20.0 · TV Channels 0.15.0 · TV Games 0.14.0

- TV Channels: add an m3u link on the TV itself (**Add an m3u link**; open the TV Remote app on your phone to paste it quickly), Menu on a list renames or deletes it. Before, links could only be added from the phone app, the computer app or the TV web page.
- TV Channels: Cinemax (the US feed in Vietnam's list) showed Vietnam's Cinemax guide from TV360: a guide matched by name now applies only to that country's channels. A link straight to such a channel (a pin, a reminder) said it was gone; it opens now.
- TV Channels: with the network down, channels were marked "not working" for 6 hours and logos never came back; now nothing is marked offline. A list that failed once is asked again when opened; a broken iptv-org answer (a captive Wi-Fi page) no longer replaces the saved list.
- TV Channels: search no longer lists a channel twice (this country and "Other countries"); OK on an empty link box says what to type.
- TV Channels: a play link (TV Home pin, Play Next) to a channel in your groups or the last one watched opens it; Retry after "not found" looks again; the info banner no longer stays up after coming back to the app.

## 0.34.0 - 2026-10-29

Web 0.34.0 · app điện thoại 0.33.0 · app TV 0.34.0 · TV Home 0.20.0 · TV Channels 0.14.0 · TV Games 0.14.0

**Tiếng Việt**
- App điện thoại: TV cùng Wi-Fi bị báo "không thấy · TV tắt?" khi điện thoại đi Internet bằng 4G (Wi-Fi "không có Internet", hoặc Wi-Fi yếu nên máy tự chuyển sang 4G): app giờ luôn gọi TV qua Wi-Fi. TV chưa trả lời thì hiện "đang thử lại…"; mạng vừa đổi là hỏi lại ngay; bấm Quét Wi-Fi cũng làm mới các TV đã lưu.
- TV Setup, cho hỗ trợ xem: log và trạng thái máy lớn (cả logcat của TV) giờ gửi được, cắt bớt phần cũ thay vì báo "không gửi được"; gửi lỗi thì thử lại một lần.
- TV Setup, cho hỗ trợ xem: TV Setup tự cập nhật hay bị tắt giữa chừng thì việc cho xem vẫn chạy tiếp với đúng mã cũ (trước đây lặng lẽ dừng); đã bấm Dừng thì không mở lại.
- Hỗ trợ từ xa cho app điện thoại và app máy tính: Giới thiệu → "Cho hỗ trợ xem app này" (máy tính: Cài đặt → Giới thiệu → "Cho xem app này") ra mã 8 số; trong 30 phút người hỗ trợ đọc trạng thái app, nhật ký, mạng (điện thoại: mọi mạng, mạng nào đang ra Internet, các TV đã lưu và tự kiểm tra), không đổi gì. Bấm Dừng bất cứ lúc nào.
- "Cho hỗ trợ xem TV này" giờ mở được từ điện thoại, máy tính và trang web của TV (tab Thiết lập, thẻ TV), không phải ra TV bấm Kết nối nữa. Cần TV Setup mới (tự hỏi cập nhật).
- Cài đặt → Giới thiệu: hết khoảng trống lớn dưới mã QR "Tải app".
- TV và điện thoại Android 5–6: TV Channels, TV Games, TV Home, TV Setup và app điện thoại hết văng ở những chỗ gọi tính năng chỉ Android 7+ mới có (TV Channels văng khi mở danh sách kênh trên Android 6).
- TV Home: đóng Tùy chỉnh khi ảnh xem trước còn đang vẽ không còn báo lỗi; lỗi của chính Android (trợ lý giọng nói bị chặn, đồng hồ khi đóng màn hình) không còn hiện bảng lỗi.
- TV Games: trên vài TV Android 14 (Haier) app không còn văng khi điện thoại vừa kết nối làm tay cầm.
- App điện thoại: nhập file remote hồng ngoại mà lỡ chọn file lớn (video) không còn văng, chỉ báo không có remote nào; ngắt kết nối ADB đúng lúc một luồng đang đóng không còn báo lỗi.
- Trang quản lý: cài app thẳng lên TV mà lỗi giờ hiện đúng lời khuyên (trước đây báo lỗi khác); mở tab từ app điện thoại trước khi trang tải xong không còn báo lỗi.

**English**
- Phone app: a TV on the same Wi-Fi showed "no answer · TV off?" while the phone went online through mobile data (Wi-Fi "without Internet", or a weak Wi-Fi the phone switched away from): the app now always reaches the TV on the Wi-Fi. A TV that does not answer shows "trying again…"; a network change asks again at once; Scan Wi-Fi also refreshes the saved TVs.
- TV Setup, letting support look: big logs and dumps (the TV's whole logcat too) now arrive, cut to their newest part instead of "answer not delivered"; a lost answer is sent once more.
- TV Setup, letting support look: when TV Setup updates itself or is killed mid-way, support goes on with the same code (it used to stop quietly); after Stop it stays stopped.
- Remote support for the Phone and Computer apps: About → "Let support look at this app" (computer: Settings → About → "Let them see this app") gives an 8-digit code; for 30 minutes support reads the app's state, log and network (phone: every network, which one goes online, the saved TVs and the self-check), changing nothing. Stop any time.
- "Let support see this TV" now opens from the phone, the computer and the TV web page (Setup tab, TV card), not only on the TV under Connection. Needs a newer TV Setup (offered).
- Settings → About: no more big empty gap under the "Get the app" QR code.
- TVs and phones on Android 5–6: TV Channels, TV Games, TV Home, TV Setup and the Phone app no longer crash where they called something only Android 7+ has (TV Channels crashed opening the channel list on Android 6).
- TV Home: closing Customize while previews are still drawing no longer shows an error; Android's own errors (the voice assistant refused, the clock as a screen closes) no longer show the error box.
- TV Games: on some Android 14 TVs (Haier) the app no longer crashes as a phone joins as a pad.
- Phone app: importing an IR remote file and picking a big file by mistake (a video) no longer crashes, it says no remote was found; ADB dropping just as a stream closes no longer shows an error.
- The manage page: a failed direct install on the TV now shows the right advice (it showed another error); opening a tab from the Phone app before the page has loaded no longer shows an error.

## 0.33.1 - 2026-10-29

Web 0.33.1 · app điện thoại 0.32.1 · app TV 0.33.1 · TV Home 0.19.1 · TV Channels 0.13.1 · TV Games 0.13.1

**Tiếng Việt**
- TV Home, hình nền là trang web (chạy thật): đổi sang địa chỉ khác thì cứ lần thứ hai trang mới không hiện, chỉ còn nền màu tới 2 phút (issue #1). Trang mới giờ hiện ngay mỗi lần đổi.
- TV không cho đổi màn hình chính (TV Setup chuyển nút Home sang TV Home): khởi động lại TV, hay bấm Back thoát khỏi một app (ví dụ cài đặt Wi-Fi mở từ TV Home) là lại về màn hình chính của TV, gặp trên TV AOC. Giờ TV Home tự mở lại ngay; nhấn giữ Home vẫn vào màn hình chính của TV.

**English**
- TV Home, a live web page as the background: every other change of address left the gradient instead of the new page for up to 2 minutes (issue #1). The new page now shows at once every time.
- TVs where the home screen cannot be swapped (TV Setup sends Home to TV Home): a restart, or Back out of an app (Wi-Fi settings opened from TV Home), landed on the TV's own home screen again, seen on an AOC TV. TV Home now comes back at once; holding Home still opens the TV's own.

## 0.33.0 - 2026-10-29

Web 0.33.0 · app điện thoại 0.32.0 · app TV 0.33.0 · TV Home 0.19.0 · TV Channels 0.13.0 · TV Games 0.13.0

**Tiếng Việt**
- App điện thoại và máy tính: mở remote khi TV đang chờ lại bật TV lên như trước 0.32.1; chỉ phần chạy nền của TV Setup là không bấm nút nguồn.
- TV Hisense (VIDAA): ghép nối thử tiếp cách đăng nhập khác khi TV không hiện mã hoặc ngắt kết nối, và không lỡ mã truy cập TV gửi sớm (góp ý ở issue #8).
- App điện thoại và máy tính: TV chưa có TV Setup thì hiện thanh mời cài (một chạm, không cần Downloader), có nút ẩn hẳn cho TV đó.
- Đổi màn hình chính trên box ZTE (B866F): không tắt launcher gốc nữa, vì box tự khôi phục cài đặt gốc khi thiếu nó; nút Home do TV Setup chuyển. Tối ưu TV giữ lại vài gói mà tắt đi là TV hỏng (Dangbei, ZTE).
- Remote cho TV LG, Samsung, Roku, VIDAA: Thêm › Tiện ích › **Tắt theo dõi** mở Cài đặt của TV và hiện đường dẫn tới từng công tắc (theo dõi nội dung đang xem, quảng cáo, micro).
- Trang hướng dẫn: nút **Chép hướng dẫn cho AI**, dán vào ChatGPT, Claude, Gemini… để AI dẫn từng bước. AI đọc bản Markdown (mục lục một dòng mỗi mục, rồi chỉ trang cần), ít hơn ~25 lần so với đọc cả trang.
- Đổi màn hình chính (Tối ưu TV, kho launcher, trang Cài đặt): TV không cho đổi hẳn (TCL giữ Wi-Fi trong trình cài đặt, tự giành lại Home, bo MOKA, Chromecast, ZTE) thì nút Home vẫn mở launcher đã chọn, qua TV Setup, không còn báo "đã quay lại" (issue #9). Mọi trường hợp ghi trong `dev/flows/home-screen.md`.

**English**
- Phone and computer apps: opening the remote while the TV is in standby turns it on again, as before 0.32.1; only TV Setup's background link never presses Power.
- Hisense (VIDAA) TVs: pairing tries the next kind of login when the TV shows no code or hangs up, and keeps a token the TV sends early (issue #8).
- Phone and computer apps: a TV without TV Setup gets a bar offering to install it (one tap, no Downloader), with a button to hide it for good on that TV.
- Home screen on a ZTE box (B866F): its own launcher stays on, since the box factory-resets without it; TV Setup sends the Home key instead. Optimize TV keeps a few packages that break the TV when off (Dangbei, ZTE).
- Remote for LG, Samsung, Roku, VIDAA TVs: More › Tools › **Turn off tracking** opens the TV's Settings and shows the path to each switch (what you watch, ads, mic).
- User guide: a **Copy the guide for AI** button to paste into ChatGPT, Claude, Gemini… so it walks you through. The AI reads a Markdown copy (one line per topic, then only the page it needs), ~25x fewer tokens than the whole page.
- Changing the home screen (Optimize TV, the launcher gallery, the Settings page): where the TV will not let it change fully (a TCL whose setup wizard holds the Wi-Fi or takes Home back, MOKA boards, Chromecast, ZTE), Home still opens the chosen launcher through TV Setup, with no "went back" notice (issue #9). Every case is in `dev/flows/home-screen.md`.

## 0.32.1 - 2026-10-28

Web 0.32.1 · app điện thoại 0.31.0 · app TV 0.32.1 · TV Home 0.19.0 · TV Channels 0.13.0 · TV Games 0.13.0

**Tiếng Việt**
- TV không còn tự bật giữa đêm khi TV Setup tự cập nhật hoặc nối lại: phiên điều khiển chạy nền không bấm nút nguồn nữa.

**English**
- The TV no longer turns itself on at night when TV Setup updates itself or reconnects: the background control link no longer presses Power.

## 0.32.0 - 2026-10-28

Web 0.32.0 · app điện thoại 0.31.0 · app TV 0.32.0 · TV Home 0.19.0 · TV Channels 0.13.0 · TV Games 0.13.0

**Tiếng Việt**
- Remote > Mở trên TV > **Mở link**: link YouTube hỏi luôn Ghim lên TV hay Mở trên TV (như khi chia sẻ link sang TV Remote).
- TV Home > Phím nhanh: nút **Tự mở TV Home khi bật TV** (mặc định tắt; tên app thay chỗ TV Home nếu ô "Khi bật TV" đã chọn app). Mỗi lần bật TV sẽ về TV Home (hoặc app ở ô "Khi bật TV"), kể cả khi TV tự vào HDMI hay app cũ; trừ lúc đang cast. Cũng có trên trang web (Phím & khởi động). Cần TV Setup mới.
- TV Home: nút Cài đặt mở được trên TV giấu màn Cài đặt chuẩn (máy chiếu HY300, Xiaomi, TCL, Fire TV); không mở được thì báo bằng chữ thay vì im lặng.
- TV Home > Giao diện: tùy chọn **Chỉ hiện cổng HDMI/AV đang cắm** (mặc định tắt): cổng trống nằm sau "Nguồn vào khác".
- TV Home: đồ thị mạng không còn tự đánh thức mỗi 2 giây khi không có widget mạng.
- Chữ dễ hiểu hơn ở mọi ngôn ngữ: "Nguồn vào" thay "Ngõ vào", "Bật TV" thay "Đánh thức", "màn hình chính" thay "launcher" (khi nói về màn hình), "nhật ký", "bộ nhớ tạm"; tiếng Anh và tiếng Nga sửa chỗ dịch máy, số đếm đúng số ít/nhiều, 4 dòng tiếng Nga còn thiếu.
- TV Home: nút "Thêm" luôn có nhóm "Live widget" với đủ mọi live widget, cái đã đặt ghi "Đã có trên màn hình chính" (trước đây còn một cái thì nó nằm lẫn trong danh sách); hàng phía trên lưới app gọi chung là "widget" ở mọi nơi, không còn "thẻ".
- Sửa 11 lỗi văng từ báo cáo lỗi: hộp thoại mở sau khi màn hình đã đóng, TV Games khi trình duyệt từ chối chứng chỉ (Android 11), app điện thoại trên Android 6, đồ hoạ trên WebView cũ, TV Setup khi mất kết nối ADB, TV Home khi đóng.

**English**
- Remote > Open on TV > **Open a link**: a YouTube link asks Pin to TV or Open on TV (as when a link is shared to TV Remote).
- TV Home > Quick keys: an **Auto-open TV Home at power-on** switch (off by default; it names the "At power-on" app instead when one is set). Every power-on goes to TV Home (or the "At power-on" app) even if the TV woke into HDMI or its last app; a cast is kept. Also on the web page (Keys & startup). Needs a newer TV Setup.
- TV Home: Settings opens on TVs that hide the standard Settings screen (HY300 projectors, Xiaomi, TCL, Fire TV); if nothing opens it says so instead of doing nothing.
- TV Home > Look: **Show only plugged-in HDMI/AV inputs** (off by default): empty ports go behind "More inputs".
- TV Home: the network graph no longer wakes every 2 seconds when no network widget is shown.
- Plainer words in every language: no code words ("Still picture", "Display over other apps", "link" instead of token), one name per thing ("Turn off" apps), US spelling, counts right for 1; Russian fixes (grammar, plurals, four missing lines); Vietnamese everyday words.
- TV Home: "Add" always has a "Live widgets" group listing every live widget, the placed ones marked "Already on the home screen" (with one left it used to sit loose in the list); the row above the app grid is called "widget" everywhere, no more "card".
- 11 crashes from the crash reports fixed: a dialog opened after its screen closed, TV Games when a browser refuses its certificate (Android 11), the phone app on Android 6, drawing on an old WebView, TV Setup when the ADB link drops, TV Home while closing.

## 0.31.0 - 2026-10-28

Web 0.31.0 · app điện thoại 0.30.0 · app TV 0.31.0 · TV Home 0.18.0 · TV Channels 0.12.0 · TV Games 0.12.0

**Tiếng Việt**
- TV Home: bảng "+ Thêm" gom theo nhóm: Ghim kênh, video (VTVgo, TV360, FPT Play, YouTube, TV Channels), Live widget, Lối tắt của app, Hàng Xem tiếp đã tắt mở trang riêng (chỉ 1 mục thì vẫn hiện thẳng, Back về đúng dòng); logo app ở góc ô ghim cách mép như hàng Xem tiếp (trước sát mép); app ẩn vào "Chọn app…" thay vì mỗi app một dòng (sau lần chạy đầu ẩn gần hết app, danh sách dài quá màn hình).
- TV Home lần đầu chạy hỏi "Chọn app hiện trên màn hình chính": app quen thuộc (YouTube, Netflix, FPT Play, VTVgo, Kodi...) chọn sẵn, bấm Xong là có màn hình gọn; app còn lại nằm trong + Thêm ("Chưa có trên lưới"), mở lại màn chọn từ + Thêm hoặc Tùy chỉnh. Máy đã cài thì lưới giữ nguyên; app cài sau vẫn hiện trên lưới.
- Ghim kênh, video, playlist YouTube lên TV Home hoặc mở ngay trên TV: TV Home > + Thêm > **Ghim từ YouTube** (32 kênh gợi ý, hoặc quét QR để dán link từ điện thoại), tab TV > Màn hình chính > Ghim từ YouTube (app điện thoại, app máy tính, web của TV), hoặc Chia sẻ link YouTube sang TV Remote. Mở bằng app YouTube nào TV đang có (SmartTube, TizenTube, bản gốc…; đổi ở menu ô ghim), không mở nhầm app tải về hay trình duyệt. Cần TV Home bản mới (app hỏi cập nhật).
- TV Home ghim được kênh FPT Play (+ Thêm > Ghim kênh FPT Play): 93 kênh (VTV, HTV, HTVC, ANTV, địa phương, quốc tế), bấm là mở thẳng kênh đó trong FPT Play, cả app Android TV lẫn app có sẵn trên box FPT.
- TV Home: hai thẻ nhỏ xếp chồng (đồng hồ trên, thời tiết dưới) giờ bấm xuống tới được thẻ dưới; cài đặt thẻ hiện đủ mọi lựa chọn (mặt đồng hồ thứ 5 bị cắt), cả trên TV lẫn trang web.
- TV Setup: **Thử phím remote** (Tối ưu TV > Thử phím remote, TV Home > Phím nhanh > Thử phím, hoặc nút ở thẻ Nút remote trên trang web): màn hình trên TV hiện từng phím remote bấm, tên dễ đọc (OK, Back, Home, âm lượng, số, phím màu, nút YouTube/Netflix, mic...), mã phím, scan code, thiết bị gửi, nhấn / nhả / giữ lâu / lặp, 12 phím gần nhất, và TV Setup có đổi phím đó không. HOME và nút app hiện qua bộ lọc phím (tự bật trong lúc thử). Giữ OK 2 giây để gán phím vừa bấm trong Phím nhanh. Thoát: giữ Back 2 giây hoặc nhấn Back 2 lần nhanh.
- TV Home có 2 thẻ mới: **Mở gần đây** (4-6 app vừa mở, bấm OK mở app, Trái / Phải chuyển icon; cần TV Setup mới và quyền truy cập dữ liệu dùng) và **Chặn quảng cáo** (DNS riêng trỏ tới AdGuard / Mullvad / ControlD: bấm OK để bật / tắt, tắt thì trả về cài đặt cũ; nếu TV không dùng được DNS đó (vd hộp FPT) thì sau ~10 giây tự trả về như cũ, mạng không bị mất; chặn ở mức tên miền, không chặn quảng cáo phát trong video YouTube; Android 9 trở lên, cần cấp quyền một lần từ app điện thoại / máy tính).

**English**
- TV Home: "+ Add" groups what it offers: pin channels, videos (VTVgo, TV360, FPT Play, YouTube, TV Channels), live widgets, app shortcuts and Play Next rows turned off each open a page of their own (one alone stays a row, Back comes up to its row); the app icon in a pin's corner sits as far from the edge as on the Play Next row (it touched the edge); hidden apps are "Choose apps…", not a row each (after the first run hid most apps, the list ran off the screen).
- A first run of TV Home asks "Choose the apps on your home screen": well-known apps (YouTube, Netflix, FPT Play, VTVgo, Kodi...) are ticked, Done gives a clean screen; the others wait in + Add ("Not on the grid"); the same screen reopens from + Add or Customize. An existing setup keeps its grid; an app installed later still shows on the grid.
- Pin YouTube channels, videos and playlists to TV Home, or open them on the TV now: TV Home > + Add > **Pin from YouTube** (32 suggested channels, or scan the QR to paste a link from your phone), TV tab > Home screen > Pin from YouTube (Phone app, Computer app, TV web page), or share a YouTube link to TV Remote. Opens in whichever YouTube app the TV has (SmartTube, TizenTube, stock...; change it in the tile's menu), never a downloader or a browser. Needs a newer TV Home (the app asks to update).
- TV Home pins FPT Play channels too (+ Add > Pin an FPT Play channel): 93 channels (VTV, HTV, HTVC, ANTV, provinces, abroad), each opens that channel in FPT Play, the Android TV app or an FPT box's own.
- TV Home: two small cards stacked (clock over weather) now reach the lower one with Down; a card's settings show every choice (the 5th clock face was cut), on the TV and on the web page.
- TV Setup: **Test remote keys** (Optimize TV > Test remote keys, TV Home > Quick keys > Test keys, or the button in the Remote buttons card on the web page): a TV screen shows each remote key as it is pressed, with a readable name (OK, Back, Home, volume, digits, colour keys, YouTube/Netflix buttons, mic...), key code, scan code, the device that sent it, press / release / long press / repeat, the last 12 keys, and whether TV Setup changes that key. HOME and app buttons show through the key filter (switched on while testing). Hold OK for 2 s to assign the key just pressed in Quick keys. Exit: hold Back for 2 s or press Back twice quickly.
- TV Home gets two new cards: **Recently opened** (the last 4-6 apps, OK opens one, Left / Right move between icons; needs a newer TV Setup with usage access) and **Ad blocking** (Private DNS set to AdGuard / Mullvad / ControlD: OK turns it on / off, off puts back what was there; a TV that cannot use that DNS (an FPT box) is put back on its own in ~10 s, the network is never lost; DNS-level, it blocks ad domains, not the ads YouTube plays inside videos; Android 9+, needs the one-time permission from the phone or computer app).

## 0.30.0 - 2026-10-27

Web 0.30.0 · app điện thoại 0.29.0 · app TV 0.30.0 · TV Home 0.17.0 · TV Channels 0.12.0 · TV Games 0.12.0

**Tiếng Việt**
- TV Home: ẩn / hiện lại mục Xem tiếp của một app ngay trong menu của app đó (giữ OK > Trên màn hình chính), không chỉ trong ô + (Thêm); icon app trên mục Xem tiếp và ô ghim được bo góc (VTVgo trước đây vuông).
- TV Setup: màn "hết giờ" hiện đè lên app không còn bị tắt ngay khi phím OK đang bấm trong game rơi vào nó (1,5 s đầu không nhận bấm); trước đây trông như app tự văng mà không có lý do.
- TV Games: 2 game đối kháng. **Võ đài** (game web, 2-4 người, máy tự điền chỗ trống): A đấm, B đá, X chưởng, giữ Y đỡ; nối combo A A A, A A B, B B, xuống + B quét chân, đá bay trên không, đủ 3 vạch nộ thì X ra tuyệt chiêu; thắng 2 ván là thắng trận. **Super Tilt Bro** (game NES tự làm kiểu Smash, 2 người, giấy phép WTFPL) trong mục game tự làm.
- TV Games: game mới **Máy bay giấy** (1-4 người, 3D thật bằng WebGL nhưng nhẹ cho box yếu, TV không có WebGL thì vẽ kiểu 2D; đường bay có khúc cua, đồi lên xuống, cảnh đồng quê hai bên): cầm điện thoại như vô lăng để rẽ, ngả về sau để bay lên, bay qua vòng (vòng vàng +3), né mây giông. Hộp quà "?" kiểu Mario Kart (càng đứng sau càng dễ ra đồ mạnh): đạn giấy ×3 bắn phá mây, tên lửa đuổi người dẫn đầu, khiên, nam châm hút vòng, gọi giông trước mặt đối thủ; A dùng đồ, B lộn vòng (né mây và tên lửa). Điểm bay từ vòng lên ô điểm của người đó trên đầu màn hình. Không bật nghiêng thì kéo trên bàn di hoặc dùng cần analog. Ghế trống thì máy chơi.
- TV Games: game web không còn tính một lần bấm trái/phải thành nhiều bước (ở sảnh, một lần bấm từng thêm 3 máy); trang game luôn được tải bản mới khi mở.
- Hộp cập nhật của app điện thoại gọn và dễ đọc hơn: "Đang dùng bản …", công tắc **Tự cập nhật** ngay trong hộp, vài dòng "Có gì mới" đúng ngôn ngữ của bạn (dòng về app điện thoại lên đầu) thay vì cả trang ghi chú song ngữ bị cắt, link xem đầy đủ trên GitHub, nút "Cập nhật lên x.y.z". App máy tính cũng hỏi bằng các dòng ngắn đó.
- TV Home ghim được kênh của VTVgo và TV360 lên màn hình chính (+ Thêm > Ghim kênh VTVgo / TV360): mỗi ô mang logo kênh, bấm là mở thẳng kênh đó trong app. Danh sách kênh và app nằm trên trang web, thêm app mới không cần cập nhật TV Home.
- Huy hiệu app trên ô lối tắt nằm góc dưới phải như hàng Xem tiếp; ghim một mục Xem tiếp không còn bị 2 huy hiệu.
- Tùy chỉnh TV Home có khung xem trước màn hình TV ở trên cùng, vẽ lại theo từng thay đổi (nền thật đang chiếu, đồng hồ, widget, số cột).
- TV Setup ghi số bản của TV Home, TV Channels, TV Games trên từng ô (thay chữ “Đã cài”).
- App TV: chọn launcher chưa có trên TV (mở trang Google Play) không còn làm app tắt ngang trên một số TV (Sony BRAVIA, TCL).
- Tối ưu TV báo lỗi rõ hơn: TV tự khởi động lại hay mất kết nối giữa chừng thì chờ TV tối đa 1,5 phút, dừng lại và nói app nào vừa tắt gây ra, bấm Hoàn tác để bật lại. App mà TV không cho tắt được liệt kê riêng, không còn đếm là đã tắt.
- Đổi launcher bị từ chối từ đầu (mạng Wi-Fi do trình cài đặt ban đầu lưu, Chromecast…): báo "TV giữ launcher cũ" thay vì "TV đã quay về launcher của TV", vì TV không bị đổi gì.
- Launcher mới không giữ được nút Home: nói rõ nút Home đang mở app nào và nên làm gì tiếp.
- App điện thoại tự cập nhật ngầm trên Android 12+: tải bản mới qua Wi-Fi, cài lúc không dùng app, không hỏi. Lần đầu sau khi tải từ trình duyệt vẫn hỏi một lần.
- Trang web không còn hiện "Có bản mới" cho TV Setup và TV Home khi TV Setup tự cập nhật được; chỉ hiện nếu sau 3 ngày TV vẫn chưa lên bản mới.
- Video làm hình nền TV Home: hết đứng hình ở mỗi lần lặp (trước ~0,5 s đến vài giây, nay ~0,05–0,15 s); video từ web được giữ lại trên TV sau lần chiếu đầu, không tải lại mỗi lần về Home. Hình nền không còn tiếng (bỏ mục Âm thanh / Âm lượng video).
- Ảnh nền có thêm cách hiện "Hiện trọn ảnh": ảnh dọc không bị cắt, hai bên là chính ảnh đó làm mờ. Chọn khi gửi ảnh, trong Tùy chỉnh > Hình nền trên TV hoặc trên trang web.

**English**
- TV Home: an app's Play Next items are hidden or shown again from the app's own menu (hold OK > On the home screen), not only from + (Add); the app icon on Play Next items and pinned cards now has round corners (VTVgo's was square).
- TV Setup: the "time is up" screen over an app no longer goes away at once when an OK meant for the game lands on it (it ignores presses for its first 1.5 s); before, the app seemed to close with no reason shown.
- TV Games: 2 fighting games. **Dojo Duel** (web game, 2-4 players, CPUs fill empty seats): A punches, B kicks, X throws a fireball, hold Y to block; combos A A A, A A B, B B, down + B sweeps, a dive kick in the air, X with a full meter of 3 bars is the super; first to 2 rounds wins. **Super Tilt Bro** (a Smash-like NES homebrew for 2, WTFPL) under homebrew.
- TV Games: new game **Paper Planes** (1-4 players, real WebGL 3D kept light for weak boxes, drawn in 2D where a TV has no WebGL; the course bends and rolls over hills past a countryside): hold the phone like a wheel to steer, tilt it back to climb, fly through rings (gold +3), dodge storm clouds. Mario Kart "?" boxes (the further behind, the better the odds): paper balls ×3 that pop storms, a rocket at the leader, a shield, a magnet for rings, a storm called up in front of the others; A uses it, B rolls (dodges storms and rockets). Points fly from the ring to that player's score at the top. Without tilt, drag the touchpad or use a stick. CPUs take empty seats.
- TV Games: web games no longer count one left/right press as several (the lobby added 3 CPUs per press); game pages are always fetched fresh on open.
- The phone app's update popup is shorter and easier to read: "You have …", the **Update by itself** switch right in it, a few "What's new" lines in your language (the phone app's first) instead of both languages' whole notes cut off, a link to all changes on GitHub, an "Update to x.y.z" button. The computer app asks with the same short lines.
- TV Home pins VTVgo and TV360 channels to the home screen (+ Add > Pin a VTVgo / TV360 channel): each tile has the channel's logo and opens that channel in the app. The list of apps and channels lives on the site, so a new app needs no TV Home update.
- The app badge on shortcut tiles sits bottom-right, as on the Play Next row; a pinned Play Next item no longer gets two badges.
- Customize TV Home has a preview of the TV screen pinned at the top, redrawn with each change (the real background on screen, clock, widgets, columns).
- TV Setup shows the version of TV Home, TV Channels and TV Games on each tile (instead of “Installed”).
- TV app: picking a launcher that is not on the TV yet (opens its Google Play page) no longer closes the app on some TVs (Sony BRAVIA, TCL).
- Optimize TV explains errors better: if the TV restarts or drops the link midway, it waits up to 1.5 minutes, stops, names the app just turned off and points to Undo. Apps the TV refuses to turn off are listed, not counted as off.
- A launcher change refused from the start (the Wi-Fi saved by the TV's first-setup app, a Chromecast…): says "The TV kept its own launcher" instead of "went back", as nothing on the TV changed.
- A new launcher that cannot keep the Home button: says which app Home opens and what to do next.
- The phone app updates itself quietly on Android 12+: downloads over Wi-Fi, installs while the app is not in use, no question. After a browser install it still asks once.
- The web page no longer shows "New version" for TV Setup and TV Home when TV Setup updates them itself; only if the TV is still behind after 3 days.
- TV Home video backgrounds: no more freeze at each loop (was ~0.5 s to seconds, now ~0.05-0.15 s); a web video is kept on the TV after its first play instead of downloaded again on each return to Home. Backgrounds have no sound now (Video sound / volume removed).
- Photo backgrounds can be shown whole ("Whole photo"): a portrait photo is not cut, its sides show the same photo blurred. Chosen when sending a photo, or in Customize > Background on the TV or the web page.

## 0.29.0 - 2026-10-27

Web 0.29.0 · app điện thoại 0.28.0 · app TV 0.29.0 · TV Home 0.16.0 · TV Channels 0.11.0 · TV Games 0.11.0

**Tiếng Việt**
- TV Home: các bảng (menu ô app, Tùy chỉnh, Trung tâm điều khiển) nhẹ và mượt hơn trên máy yếu. Đo trên FPT Play (bản release):
  - Menu ô app: CPU 1,3 → 0,5 s; mỗi lần di chuyển vẽ ~1 khung thay vì ~22.
  - Mở Tùy chỉnh: CPU 2,9 → 1,4 s, ít hơn ~950 view (+16 MB → +5 MB).
  - Trang Hình nền: CPU 3,5 → 1,8 s, khung chậm nhất 121 → 89 ms.
  - "Phủ tối hình nền": 6 nấc vẽ 53 khung thay vì 230, không còn đọc lại ảnh nền mỗi nấc.
- TV Home > Tùy chỉnh trông giống Trung tâm điều khiển: icon trắng thay ô màu, cùng cỡ chữ và bo góc.
- TV Home mượt hơn trên máy yếu: ảnh nền (cả lúc slideshow đổi ảnh) được vẽ và đưa lên GPU ở luồng riêng, không còn khựng focus. Trên FPT Play: khung chậm nhất 550 → ~100 ms, lúc slideshow đổi ảnh còn ~40-70 ms (giật 4,1% → 2,8%); lớp mờ của thẻ đổi cùng lúc với ảnh nền; ít RAM hơn (bỏ một bản ảnh nền 8 MB giữ thừa; 188 → ~70-100 MB). Máy RAM 2 GB trở xuống tự dùng hiệu ứng "nhẹ" (hiệu ứng đầy đủ tốn gấp đôi CPU ở đó).
- App điện thoại và app máy tính: TV trả lời chậm một lần (đang đứng máy) không còn làm app chuyển hẳn sang cách đọc bàn phím TV nặng (~0,8 s CPU của Gboard mỗi giây trên FPT Play); cách nhẹ được thử lại.
- Game bài trên TV Games (Tiến lên, Mèo nổ, Colors): bài bay thật. Đánh bài thì bay từ tay (hoặc từ ghế) ra bàn, rút bài thì bay từ chồng bài về tay và lật mặt, chia bài ở đầu ván có từng lá một. Chọn / bỏ chọn một lá thì lá trượt lên xuống mượt (cả trên điện thoại lẫn bảng remote trên TV) thay vì nhảy ngay. Chỉ dùng transform/opacity nên TV box yếu vẫn mượt; tắt khi máy bật "giảm chuyển động".
- TV Games: 15 game NES/homebrew có logo pixel-art riêng (chữ pixel, sprite 8-bit, nền tối có scanline, nhãn NES) thay cho logo bóng bẩy, khớp với hình ảnh trong game; game web giữ logo cũ.
- TV Home: mọi thẻ widget và phần đầu trang (giờ, câu chào) đều chọn được bằng D-pad. Thẻ có màn riêng (thời tiết, tin, thị trường) thì OK mở màn đó; thẻ khác thì OK mở menu tuỳ chỉnh của thẻ.
- TV Home: kiểu focus "Kính" giờ trượt tới mọi chỗ chọn được (thẻ widget, đầu trang, nút trên thanh trên cùng), không còn bốn kiểu focus khác nhau; sang hình khác (ô app → thẻ → câu chào → nút tròn) kính bay và biến hình, không chỉ mờ dần. Kính chỉ vẽ lại khi đổi hình (một lần mỗi hình, giữ sẵn 4), lúc trượt chỉ dịch và phóng trên GPU. Đổi hình không còn layout lại cả trang: trên box FPT kính chỉ tốn hơn viền ~4% CPU (trước ~14%).
- Game web (Sumo húc, và mọi game có ánh sáng): không còn làm đầy RAM tới mức đứng TV; sàn Sumo co lại từng khung hình tạo một ảnh sáng mới mỗi khung và giữ mãi.
- TV Games: game gửi từ điện thoại khi thẻ QR "Thêm game" đang mở giờ hiện ngay khi đóng thẻ (đã chọn sẵn), không phải mở lại app.
- Remote (app máy tính, trang web): giữ phím Enter, mũi tên, Esc, Home 0,4 giây = giữ phím đó trên TV (menu nhấn giữ, cuộn nhanh), như giữ nút trên trang.
- TV Home: khung chọn của đầu trang chỉ rộng vừa giờ và câu chào (trước kéo tới sát thanh trên cùng); đổi câu chào lúc đang chạy không còn bị cắt ngắn bằng dòng cũ.
- TV Home: ô trong hàng "Xem tiếp" khi được chọn không còn bị cắt vuông (mất viền, mất kính, ảnh bên trong tràn ra); giờ phóng to như ô app.
- TV Home > Tùy chỉnh > Giao diện: "Câu chào" và "Dòng dưới" mỗi cái là một dòng, OK mở các tuỳ chọn của nó (nội dung, cỡ, màu, đậm, nghiêng, in hoa) ngay bên dưới.
- TV Home, Hình nền có mục **Gợi ý**: slideshow Việt Nam, 11 video êm (lò sưởi, cực quang, bể cá, Dải Ngân Hà, biển mây, Hạ Long…), các ảnh của site và một trang web sống (gió toàn cầu). Danh sách nằm trên site (`docs/home/wallpapers.json`, có chữ ký), thêm mẫu mới không cần ra bản app. Có trên TV và trang cài đặt TV Home.
- TV Home, màu nền **Tự chọn**: 1 màu (trơn) hoặc 2–4 màu chuyển dần, chọn từng màu và 9 hướng (chéo, dọc, ngang, toả từ giữa). Trên TV đổi bằng ◀ ▶ và thấy ngay trên màn hình chính; trên điện thoại / máy tính dùng bảng chọn màu.
- TV Home, widget kiểu StandBy của iPhone: đồng hồ thêm mặt **Hiện đại** (vạch từng phút, thứ + ngày màu đỏ trong mặt) và **Số** (màn đen, dòng ngày đỏ trên giờ to); lịch thêm kiểu **Ngày** (thứ màu đỏ, ngày thật to, ngày âm bên dưới). Chọn trong Cài đặt thẻ trên TV, điện thoại hoặc máy tính. Vẫn vẽ lại mỗi phút một lần, không tốn CPU.
- TV Home, đầu trang thành **2 dòng tự chọn**: mỗi dòng là lời chào, ngày, ngày âm, hoặc tự viết với chữ chèn `{weekday}` `{day}` `{month}` `{lunar}` `{canchi}`…; mỗi dòng có cỡ chữ, đậm, nghiêng, in hoa, màu riêng (vd. "THỨ BA, 27 THÁNG 10" / "18/9 ÂM LỊCH · BÍNH NGỌ").
- Trang cài đặt TV Home gọn hơn: chia khối theo chủ đề, ô bật/tắt thành công tắc, nút Lưu chỉ hiện khi có sửa.
- Màn chờ của TV Home thêm 2 kiểu StandBy: **Hiện đại** (mặt đồng hồ kim bên cạnh thứ, ngày to, tháng, ngày âm) và **Số** (màn số to). Chọn ở Hệ thống, trên TV hoặc điện thoại / máy tính.
- Tiếng Nga (Русский) cho mọi app và trang web, nhờ @DygDyg (PR #7). Nút chọn ngôn ngữ hiện tên bằng chính ngôn ngữ đó, lấy từ `langs.json`.
- Ghim game (TV Games) hay kênh (TV Channels) ra TV Home: ảnh giờ nét (Android thu mọi icon lối tắt về ~127 px, nên ô ~330 px bị mờ; app ghim giữ thêm một ảnh 640×360 chỉ TV Home đọc được, TV Home vẽ nó đúng cỡ ô theo số cột: ~0,25 MB mỗi ô), và góc dưới có logo app đã ghim. Ô đã ghim trước đây: ghim lại để nét.
- TV Games: mỗi game có logo riêng (hình vẽ + tên) thay cho ảnh chụp màn hình, nhìn là biết game gì; cả trên TV Home khi ghim.
- Bản đồ thời tiết của TV Home: lớp Mây thay bằng Vệ tinh (ảnh vệ tinh thật, mới vài phút, thấy cả mây).
- Lời chào của TV Home tự chọn được: Theo giờ ("Chào buổi tối"), Kèm tên ("Chào buổi tối, Hoàng") hay Tự viết; chỉnh trên TV Home (Giao diện) hoặc trong cài đặt TV Home ở app điện thoại, app máy tính, web của TV.
- Thêm một ngôn ngữ chỉ cần thêm file dịch vào MỘT thư mục (`app/shared/i18n/`: trang web, và `apps/<mã>/` cho TV Home, Channels, Games, TV Setup Keys, app điện thoại) cùng một dòng trong `langs.json`; các `strings.xml` viết tay không còn, danh sách ngôn ngữ trong app là một (nút chọn ngôn ngữ của trang, của TV Home, Channels, Games và app điện thoại đọc từ đó).

**English**
- TV Home: the panels (the tile menu, Customize, the Control Center) are lighter and smoother on weak boxes. Measured on an FPT Play box (release build):
  - The tile menu: CPU 1.3 → 0.5 s; a focus move draws ~1 frame instead of ~22.
  - Opening Customize: CPU 2.9 → 1.4 s, ~950 fewer views (+16 MB → +5 MB).
  - The Background page: CPU 3.5 → 1.8 s, worst frame 121 → 89 ms.
  - "Dim the background": 6 steps draw 53 frames instead of 230, and the wallpaper is no longer read again on each step.
- TV Home > Customize looks like the Control Center: white icons instead of coloured chips, the same text sizes and corners.
- TV Home is smoother on weak TVs: the wallpaper (also each slideshow change) is painted and sent to the GPU on its own thread, the focus no longer stalls. FPT Play: slowest frame 550 → ~100 ms, ~40-70 ms on a slideshow change (janky frames 4.1% → 2.8%); the cards' frost changes together with the wallpaper; less memory (an unused 8 MB copy of the wallpaper dropped; 188 → ~70-100 MB). TVs with 2 GB of RAM or less get "calm" motion by default (full motion took twice the CPU there).
- Phone and Computer apps: one slow answer from the TV (a frozen box) no longer switches them for good to the heavy way of reading the TV keyboard (~0.8 s of Gboard's CPU every second on the FPT Play); the light way is tried again.
- Card games in TV Games (Tiến lên, Boom Cats, Colors): cards really fly. A played card flies from the hand (or the seat) to the table, a drawn one from the deck to the hand and turns over, a new game deals one card at a time. Picking and un-picking a card slides it up and down smoothly (on the phone and in the TV remote panel) instead of jumping. transform/opacity only, so weak TV boxes stay smooth; off under "reduce motion".
- TV Games: the 15 NES / homebrew games get their own pixel-art logos (pixel-font title, 8-bit sprite, dark scanline background, NES badge) instead of the glossy ones, matching how they look in play; web games keep theirs.
- TV Home: every widget card and the header (clock, greeting) take the D-pad focus. Cards with a screen (weather, news, market) open it on OK; the others open their own settings menu.
- TV Home: the "Glass" focus now glides to every stop (widget cards, the header, the top-bar buttons), not four different focus looks; to another shape (app tile → card → header → round button) it flies and morphs, not only fades. The glass is redrawn only when the shape changes (once per shape, 4 kept); gliding is a GPU move and scale. A new shape no longer lays out the whole page: on the FPT box the glass costs ~4% more CPU than the ring (was ~14%).
- Web games (Sumo Bump, and every game with lights): no longer fill the memory until the TV freezes; Sumo's floor, shrinking each frame, made a new light picture each frame and kept them all.
- TV Games: a game sent from a phone while the "Add game" QR card is open now shows (focused) as soon as the card closes, no reopening the app.
- Remote (Computer app, web page): holding Enter, an arrow, Esc or Home 0.4 s holds that key on the TV (long-press menus, fast scrolling), as holding the page's keys does.
- TV Home: the header's focus is only as wide as the clock and its words (it reached the top bar); a greeting changed live is no longer cut to the old line's width.
- TV Home: a focused Play Next tile is no longer cut square (no ring, no glass, its picture spilling); it grows like an app tile.
- TV Home > Customize > Look: "Greeting" and "Second line" are one row each; OK opens its options (content, size, colour, bold, italic, capitals) under it.
- TV Home, Wallpaper gets **Suggested**: the Việt Nam slideshow, 11 calm videos (fireplace, aurora, aquarium, Milky Way, sea of clouds, Ha Long…), the site's pictures and a live page (Earth winds). The list lives on the site (`docs/home/wallpapers.json`, signed): new ones need no app release. On the TV and in the page's TV Home settings.
- TV Home, a **Custom** colour background: one colour (plain) or 2–4 blended, each colour and 9 directions (diagonal, down, across, from the middle). On the TV ◀ ▶ change it live on the home screen; the phone / computer use a colour picker.
- TV Home, iPhone StandBy-style widgets: the clock adds a **Modern** face (every minute ticked, weekday + day in red in the dial) and **Digital** (a black screen, red date line over big digits); the calendar adds a **Date** layout (weekday in red, the day huge, the lunar date under it). Pick them in the card's settings on the TV, phone or computer. Still redrawn once a minute: no CPU cost.
- TV Home, the header becomes **two lines of your own**: each the greeting, the date, the lunar date, or your own words with `{weekday}` `{day}` `{month}` `{lunar}` `{canchi}`…; each with its own size, bold, italic, capitals and colour (e.g. "TUESDAY, 27 OCTOBER" / "LUNAR 18/9 · BÍNH NGỌ").
- TV Home settings page tidier: blocks by subject, on/off boxes become switches, Save shows only while something changed.
- TV Home's screensaver adds two StandBy looks: **Modern** (the analog face beside the weekday, a big day, the month, the lunar date) and **Digital** (big digits). Pick in System, on the TV or a phone / computer.
- Russian (Русский) in every app and the web page, by @DygDyg (PR #7). The language picker shows each language by its own name, from `langs.json`.
- Pinning a game (TV Games) or a channel (TV Channels) to TV Home: the picture is sharp now (Android shrinks every shortcut icon to ~127 px, so a ~330 px tile was blurry; the pinning app keeps a 640×360 copy only TV Home can read, and TV Home draws it at the tile's size for its column count: ~0.25 MB a tile), with the source app's logo in the corner. Older pins: pin again to make them sharp.
- TV Games: every game has its own logo (a drawing + its name) instead of a screenshot, so you know the game at a glance; pinned to TV Home too.
- TV Home's weather map: the Clouds layer is now Satellite (real satellite pictures, minutes old, clouds included).
- TV Home's greeting can be chosen: Time of day ("Good evening"), With a name ("Good evening, Sam") or My own words; set on TV Home (Look) or in TV Home settings on the phone app, computer app and TV web page.
- Adding a language is now translation files in ONE folder (`app/shared/i18n/`: the page, and `apps/<code>/` for TV Home, Channels, Games, TV Setup Keys and the phone app) plus one line in `langs.json`; the hand-written `strings.xml` are gone and every language picker (the page, TV Home, Channels, Games, the phone app) reads the one list.

## 0.28.0 - 2026-10-26

Web 0.28.0 · app điện thoại 0.27.0 · app TV 0.28.0 · TV Home 0.15.0 · TV Channels 0.10.0 · TV Games 0.10.0

**Tiếng Việt**
- Sửa lỗi văng app từ báo cáo lỗi: TV Setup không chạy được trên Android 7 (Fire TV, Bravia 2015); TV Setup bị tắt khi mở lại trên một số TV TCL; menu của TV Setup / TV Home trên Android 7; TV Games và bản đồ thời tiết trên TV không có WebView (giờ báo một dòng thay vì văng).
- Trang quản lý trên trình duyệt cũ (Chrome 80–85) không còn trống; app máy tính không còn lỗi khi danh sách TV vẽ xong quá nhanh.
- TV có WebView bị tắt (bởi app dọn rác, hay tắt tay): TV Setup tự bật lại khi khởi động; TV Games, bản đồ thời tiết và hình nền web của TV Home cũng nhờ TV Setup bật lại rồi mở tiếp. Không có gì để bật: nút mở CH Play. Bật WebView không làm TV chậm: nó chỉ tốn RAM khi đang mở trang.
- Thoát game web của TV Games, bản đồ thời tiết hay hình nền web: tiến trình hiển thị của WebView (~100 MB) giờ được tắt hẳn, trước đây nó nằm lại tới khi app bị đóng (đo trên hộp FPT 2 GB).
- Bản đồ thời tiết của TV Home nhẹ hơn trên box yếu: tắt hạt gió chạy liên tục (từ ~20 khung/giây vẽ lại còn 0 khi đứng yên), đổi lớp mưa / gió / nhiệt độ ngay trong trang thay vì tải lại, bỏ các request phân tích của Windy.
- TV Games, Cờ tỷ phú: xúc xắc lăn thật rồi dừng đúng mặt, quân cờ nhảy từng ô tới chỗ đến (tiền, thẻ, nút trên điện thoại chờ quân cờ đáp xong); ô vừa được mua / xây / thế chấp nảy lên một nhịp. Tôn trọng chế độ giảm chuyển động.
- TV Games, hiệu ứng nhẹ cho Cờ caro (quân nảy lên, đường thắng vẽ nối các quân), Đố vui (đáp án đúng nảy, sai rung, điểm nảy), Tiến lên (chặt đập xuống, bảng kết quả rơi vào), Bài màu và Mèo nổ (bài đánh ra nảy, chồng bài nảy khi rút); chỉ dùng transform / opacity, tôn trọng chế độ giảm chuyển động. Bi-a đã có hiệu ứng bi vào lỗ.

**English**
- Crash fixes from the crash reports: TV Setup could not run on Android 7 (Fire TV, Bravia 2015); TV Setup was closed when opened again on some TCL TVs; TV Setup / TV Home menus on Android 7; TV Games and the weather map on TVs without a WebView (now one line instead of a crash).
- The manage page no longer goes blank on older browsers (Chrome 80–85); the computer app no longer errors when the TV list is drawn very fast.
- A TV whose WebView was switched off (by a cleaner app or by hand): TV Setup turns it back on when it starts; TV Games, the weather map and TV Home's web wallpaper also ask TV Setup to turn it on, then carry on. Nothing to turn on: a button opens Play Store. An enabled WebView does not slow the TV: it only uses memory while a page is open.
- Leaving a TV Games web game, the weather map or a web wallpaper now ends the WebView's renderer process (~100 MB); before, it stayed until the app was closed (measured on a 2 GB FPT box).
- TV Home's weather map is lighter on weak boxes: the always-running wind particles are off (from ~20 redrawn frames/s to 0 when still), rain / wind / temperature switch inside the open page instead of reloading it, and Windy's analytics requests are dropped.
- TV Games, Tycoon: the dice now tumble and settle on the rolled faces and the token hops square by square (cash, cards and the phones' buttons wait until it lands); a square pops when it is bought / built on / mortgaged. Honours reduced motion.
- TV Games, light effects for Gomoku (stone pops in, the winning line is drawn stone to stone), Quiz (right answer pops, wrong ones shake, score bumps), Tiến lên (a chop slams down, the result card drops in), Color Cards and Exploding Cats (a played card pops, the deck pops on a draw); transform / opacity only, reduced motion respected. Pool already had its pocket effect.

## 0.27.0 - 2026-10-26

Web 0.27.0 · app điện thoại 0.26.3 · app TV 0.27.0 · TV Home 0.14.0 · TV Channels 0.10.0 · TV Games 0.9.0

**Tiếng Việt**
- Theme có sẵn của TV Home (tải từ site, không cần cập nhật app): thêm theme "Trong veo" (ảnh Bing mỗi ngày, widget không nền); "Khung ảnh", "Ruộng bậc thang", "Hoàng hôn biển (video)", "Vịnh Hạ Long (video)" giờ dùng widget không nền.
- TV Channels: kênh ghim ra màn hình chính không còn mang icon TV Channels khi tải logo chậm (dùng logo đã có sẵn); kênh đã ghim thiếu logo tự nhận logo khi mở TV Channels lần sau, TV Home vẽ lại ngay.
- TV Home: bỏ giới hạn 6 (app yêu thích + kênh ghim) khi ghim shortcut, ghim bao nhiêu cũng được; thông báo đổi thành "Đã thêm ra màn hình chính".
- TV Setup: khi bạn bật "Cho hỗ trợ xem", đội hỗ trợ đọc được phím nào remote gửi (để sửa remote lạ mà không cần bạn mô tả); chỉ đọc, hết giờ là thôi.
- TV Setup: nút lạ trên remote của một đời TV (vd. nút Input gửi mã khác) giờ được sửa từ danh sách trên site, không cần cập nhật app.
- Gán phím: nút YouTube / Netflix / Prime cũng gán được app khác.

**English**
- TV Home's ready-made themes (read from the site, no app update needed): new "See-through" theme (the day's Bing picture, cards with no background); "Photo frame", "Rice terraces", "Sunset beach (video)", "Ha Long Bay (video)" now use cards with no background.
- TV Channels: a channel pinned to the home screen no longer gets the TV Channels icon when its logo is slow (the logo already shown is used); pins missing their logo get it the next time TV Channels opens, and TV Home redraws them at once.
- TV Home: no more limit of 6 (favourite apps + pins) on pinned shortcuts; the message now says "On the home screen".
- TV Setup: while you let support look, support can read which keys your remote sends (to fix an unusual remote without asking you to describe it); read-only, ends with the session.
- TV Setup: an odd button on one TV model's remote (e.g. an Input button that sends another code) is now fixed from a list on the site, with no app update.
- Assign keys: the YouTube / Netflix / Prime buttons can be given another app too.

## 0.26.3 - 2026-10-26

Web 0.26.3 · app điện thoại 0.26.3 · app TV 0.26.3 · TV Home 0.13.1 · TV Channels 0.9.0 · TV Games 0.9.0

**Tiếng Việt**
- TV Home: mỗi widget (cả đồng hồ) chọn được nền: Kính, Tông màu, Màu đặc hoặc Không nền (chữ nằm thẳng trên hình nền, có bóng cho dễ đọc). Chọn trong cài đặt của widget hoặc menu của nó trên TV (Kiểu thẻ).
- TV Home: khi bật chế độ trẻ em, mọi app cần PIN đều có icon khóa (trước chỉ app khóa riêng mới có, nên trông như không app nào bị khóa).
- TV Home: ô Khóa trẻ em ở Trung tâm điều khiển giờ mở thẳng danh sách app trẻ được mở (sau PIN); trước chỉ bật/tắt. Giữ OK cũng mở. Sửa lỗi "stopped is not defined" khi trang Quản lý trên TV vừa mở.
- TV Setup: mở Quản lý trên TV giờ hỏi trước "Quản lý bằng cách nào?": quét QR để quản lý trên điện thoại (gõ, cuộn dễ hơn) hoặc tiếp tục trên TV.
- TV Home: TV Setup có icon khóa khi nó hỏi PIN; widget sống của TV Setup (Dọn RAM, Hẹn giờ tắt…) không còn icon khóa vì chúng chạy tại chỗ, widget của app khác theo khóa của app đó.
- TV Home: bấm widget "Đã xem" mở tab Sức khỏe (sau PIN) thay vì báo "cần TV Setup mới hơn"; khi thật sự cần bản mới, hiện hộp chọn Cập nhật / Mở TV Setup thay vì toast.
- TV Home: hàng Xem tiếp vẽ lại: poster dọc (Stremio…) to, có nền mờ và tên phim bên cạnh; ảnh ngang phủ kín ô; có thanh tiến độ đã xem.
- TV Home: đồng hồ trong thẻ hẹp không còn bị cắt thành "11:…".
- TV Setup: TV chỉ có Gỡ lỗi không dây (Chromecast with Google TV) giờ chỉ từng bước: cài app điện thoại, đường dẫn tới Ghép nối bằng mã, kèm link hướng dẫn.
- TV Setup: tự ghép với chính TV qua Gỡ lỗi không dây, từ trang web của TV trên bất kỳ máy nào (cả iPhone, máy tính): bấm 📡 Ghép bằng Gỡ lỗi không dây, gõ IP:cổng và mã. Sau đó tự kết nối, khởi động lại TV thì tự bật lại. App nặng hơn ~2 MB.
- TV Setup: Gửi cho hỗ trợ kèm mọi cài đặt của app (bỏ PIN, token, tin nhắn) và log của chính nó; khi cho hỗ trợ xem, người hỗ trợ chạy được lệnh chỉ đọc (settings get, dumpsys, getprop…), không cần thêm trường mới cho mỗi tính năng.
- TV Setup: Chromecast, Google TV Streamer: chọn TV Home (hay launcher khác) làm màn hình chính giờ được, không cần Button Mapper: TV Setup cho phím Home mở launcher đó, giữ Home vẫn như cũ, cast vẫn chạy. Chọn lại launcher Google TV là bỏ.
- TV Setup: phím số gán app giờ chạy cả trong app khác khi giữ 2 giây (bấm nhanh vẫn là của app đó, vd. đổi kênh). Phím gán mở app ngoài TV Home thì hiện "TV Setup đã mở YouTube (phím đỏ)" để biết không phải TV lỗi.
- TV Setup: TV Android 14: phím gán app (phím màu, phím số) đôi khi bấm không mở gì vì Android chặn mở app từ nền. TV Setup giờ tự xin quyền qua ADB.
- TV Home: giữ một app, mục "Trên màn hình chính" giờ có "Sửa màn hình chính".

**English**
- TV Home: each widget (the clock too) picks its background: Glass, Tonal, Solid or None (the words right on the wallpaper, with a shadow to stay readable). In the widget's settings, or its menu on the TV (Look).
- TV Home: in kids mode every app that asks the PIN shows the lock (only apps locked one by one did, so nothing looked locked).
- TV Home: the Control Center's kids lock tile now opens the list of apps a child may open (behind the PIN); it only switched before. Long OK too. Fixed "stopped is not defined" when Manage opened on the TV.
- TV Setup: opening Manage on the TV first asks "How do you want to manage?": scan a QR to manage on a phone (easier to type and scroll) or go on on the TV.
- TV Home: TV Setup shows the lock when it asks the PIN; TV Setup's live widgets (Free RAM, Sleep timer…) no longer show one since they act in place, other apps' widgets follow that app's lock.
- TV Home: the "Watched" widget opens Health (behind the PIN) instead of "needs a newer TV Setup"; when a newer one is really needed, a choice of Update / Open TV Setup replaces the toast.
- TV Home: the Play Next row redrawn: tall posters (Stremio…) big on a blurred backdrop with the title beside; wide pictures fill the tile; a progress bar shows how far you watched.
- TV Home: the clock in a narrow card no longer cuts to "11:…".
- TV Setup: on a TV with Wireless debugging only (Chromecast with Google TV) it now gives the steps: install the phone app, the path to Pair with code, and a guide link.
- TV Setup: pairs with its own TV through Wireless debugging, from the TV web page on any device (iPhone and computer too): press 📡 Pair with Wireless debugging, type the IP:port and code. It then connects by itself and turns it back on after a restart. The app is ~2 MB larger.
- TV Setup: Send to support carries all the app's settings (PIN, tokens, messages left out) and its own log; while support looks, they can run read-only commands (settings get, dumpsys, getprop…), no new field per feature.
- TV Setup: on a Chromecast or Google TV Streamer, TV Home (or another launcher) can now be the home screen with no Button Mapper: TV Setup makes Home open it, holding Home works as before and casting still works. Pick Google TV's launcher again to undo.
- TV Setup: number keys given an app now work in other apps too when held 2 s (a quick press stays the app's, e.g. a channel number). A key opening its app outside TV Home says "TV Setup opened YouTube (Red key)", so it is not a fault.
- TV Setup: on Android 14 TVs a key given an app (colour or number keys) could open nothing, as Android blocks background app starts. TV Setup now grants itself the permission over ADB.
- TV Home: hold an app: "On the home screen" now has "Edit home screen".

## 0.26.2 - 2026-10-26

Web 0.26.2 · app điện thoại 0.26.2 · app TV 0.26.2 · TV Home 0.13.0 · TV Channels 0.9.0 · TV Games 0.9.0

**Tiếng Việt**
- TV chỉ có "Gỡ lỗi không dây" (Chromecast with Google TV Android 14, một số TCL): TV Setup trước đây không có ADB nên gán phím, mở app khi bật TV, hẹn giờ không chạy. Giờ app điện thoại / máy tính đã ghép mã tự mở cổng cho TV Setup mỗi lần kết nối (TV khởi động lại thì mở lại), và TV Setup chỉ đúng cách khi thiếu.

**English**
- TVs with Wireless debugging only (Chromecast with Google TV on Android 14, some TCL): TV Setup had no ADB, so key mapping, the app on power-on and timers did nothing. A paired phone or computer app now opens the port for TV Setup on each connection (again after the TV restarts), and TV Setup says so when it is missing.

## 0.26.1 - 2026-10-26

Web 0.26.1 · app điện thoại 0.26.1 · app TV 0.26.1 · TV Home 0.13.0 · TV Channels 0.9.0 · TV Games 0.9.0

**Tiếng Việt**
- TV Setup: màn nhập PIN hiện lại icon Xóa và Thoát (2 nút dưới cùng trống từ bản 0.23); cùng lỗi với mọi nút chỉ có một icon trong app.
- TV Setup: khóa app và chế độ trẻ em không còn bị "tắt ngầm" trên TV từng khởi động với đồng hồ sai (box FPT tưởng là năm 2027 lúc mới bật): trước đó TV Setup không thấy app nào được mở, nên mở khóa một lần là không hỏi PIN lại, và mọi app đều mở được ở chế độ trẻ em; thống kê dùng trong ngày cũng đứng ở 0.
- TV Setup: hàng TV Home / TV Channels / TV Games ghi "Có bản mới" khi bản phát hành mới hơn bản trên TV; bấm vào để cập nhật ngay (hoặc mở app).
- App điện thoại, web: không còn báo "TV Setup x chạy lỗi, TV đã tự quay về bản cũ" khi TV đã chạy bản đó hoặc bản mới hơn (cài lại bằng cách khác).

**English**
- TV Setup: the PIN pad shows its Delete and Close icons again (the two bottom keys were blank since 0.23); the same fix for every icon-only label in the apps.
- TV Setup: the app lock and kids mode no longer go quietly off on a TV that once booted with a wrong clock (an FPT box that thought it was 2027 at power-on): TV Setup saw no app being opened, so once unlocked it never asked the PIN again and kids mode let every app open; the day's usage stayed at 0 too.
- TV Setup: the TV Home / TV Channels / TV Games row says "Update" when the latest release is newer than the copy on the TV; press it to update at once (or open the app).
- Phone app, web: no more "TV Setup x failed, the TV went back" banner when the TV already runs that version or a newer one (put there another way).

## 0.26.0 - 2026-10-26

Web 0.26.0 · app điện thoại 0.26.0 · app TV 0.26.0 · TV Home 0.13.0 · TV Channels 0.9.0 · TV Games 0.9.0

**Tiếng Việt**
- TV Setup: nút "Dùng launcher gốc của TV" (trước là "↩ Về launcher của TV", nằm cạnh Đóng nên dễ bấm nhầm) giờ hỏi lại trước khi đổi màn hình chính.
- TV Home: không gì bị ép hiện trên màn hình chính. Tuỳ chỉnh (trên TV và trong app/web) có công tắc cho đồng hồ, ngày, nút Wi-Fi, nút cài đặt, ô Thêm, ô gợi ý TV Setup và hàng Xem tiếp (mặc định vẫn bật hết). Hàng Xem tiếp không còn lặp các kênh yêu thích của TV Channels.
- Ít hộp thoại cập nhật hơn: TV Setup tự cập nhật TV Home, TV Channels, TV Games ngầm qua ADB (kiểm tra mỗi 3 giờ; khi TV bật thì chỉ khi app không đang mở và Channels / Games không dùng trong 30 phút qua), còn các app chờ TV Setup tối đa 3 ngày rồi mới tự hỏi (nếu TV Setup bật tự cập nhật và có ADB).
- TV Home: giữ OK (hoặc phím Menu) trên một phần tử của màn hình chính mở menu nhỏ của nó, đổi ngay tại chỗ và thấy kết quả liền (cỡ, kiểu thẻ, ẩn, đổi chỗ, nút, ô Thêm, ô gợi ý, hàng Xem tiếp). Đồng hồ, ngày, thẻ thụ động chỉ chọn được trong "Sửa màn hình chính" (có trong các menu đó và trong Tuỳ chỉnh); phím mũi tên ngoài chế độ đó không đổi.
- TV Home: di chuyển app khi có hàng Xem tiếp không còn làm lệch lưới (hàng Xem tiếp giữ nguyên chỗ, app nhảy qua nó).
- TV Home: hàng Xem tiếp có chỗ đặt (trên cùng, dưới hàng đầu, sau hàng cuối - mặc định, hoặc xen vào lưới) trong menu của nó, trong Tuỳ chỉnh và trong app/web; ở ba chỗ đầu nó là một hàng cuộn ngang tới 20 mục. Thêm "Ghim vào lưới" biến một mục thành ô app thường, và "Không hiện mục của {app}".
- TV Home (thử trên box FPT): menu một phần tử giờ trả focus về đúng chỗ, đang Sửa thì có "Xong, thoát sửa", thoát Sửa bằng Back không còn mất focus, icon app trên ô Xem tiếp không bị cắt khi được chọn, ô Xem tiếp đã ghim ghi đúng app nguồn (không phải TV Home).
- TV Setup: TV không có ADB không còn bị báo là "cập nhật ngầm được".
- TV Home: slideshow ghi tên địa danh một thứ tiếng (theo ngôn ngữ của bạn); bỏ tên tác giả ảnh Unsplash, ghi công ảnh CC BY mờ và nhỏ hơn.
- TV Home: nhiều cột thì huy hiệu, tên dưới ô và chữ trên ô không ảnh co theo ô (không che logo, không cắt chữ ô Thêm); ô không ảnh ghi tên app bên dưới.
- Trang web: sửa lỗi "fleetCheck is not defined" khi danh sách TV hiện trước khi trang tải xong.

**English**
- TV Setup: "Use the TV's own launcher" (was "↩ Back to the TV's own", beside Close and easy to press by mistake) now asks before it changes the home screen.
- TV Home: nothing is forced onto the home screen. Customize (on the TV and in the app/web) has a switch for the clock, the date, the Wi-Fi button, the settings button, the Add tile, the Get TV Setup tile and the Play Next row (all on by default). The Play Next row no longer repeats TV Channels' favourites.
- Fewer update popups: TV Setup quietly updates TV Home, TV Channels and TV Games over ADB (checked every 3 hours; with the TV on, only when the app is not open and Channels / Games were not used in the last 30 minutes), and the apps leave a new release to TV Setup for up to 3 days before asking themselves (when TV Setup has auto-update on and ADB).
- TV Home: hold OK (or the Menu key) on an element of the home screen for its small menu, changed in place and seen at once (size, card style, hide, move, buttons, Add tile, Get TV Setup tile, Play Next row). The clock, the date and passive cards take focus only in "Edit home screen" (in those menus and in Customize); the D-pad outside that mode is unchanged.
- TV Home: moving an app with the Play Next row shown no longer scrambles the grid (the row stays put, apps step over it).
- TV Home: the Play Next row can sit on top, under the first row, after the last row (default) or among the tiles - set in its menu, in Customize and in the app/web page; in the first three it is a sideways-scrolling row of up to 20 items. New "Pin to the grid" turns an item into a normal app tile, and "Don't show {app}'s items". All long-press menus now share one glass look.
- TV Home (tried on an FPT box): an element menu gives the focus back to its element, in Edit it offers "Done editing", leaving Edit with Back no longer loses the focus, the app icon on a focused Play Next tile is no longer cut, a pinned Play Next tile names its own app (not TV Home).
- TV Setup: a TV without ADB is no longer reported as able to update quietly.
- TV Home: the slideshow names a place in one language (yours); Unsplash photos without the author's name, CC BY credits softer and smaller.
- TV Home: with many columns the badge, the name under a tile and a pictureless tile's words shrink with the tile (no logo hidden, the Add tile's name not cut); a pictureless tile names its app below.
- Web page: fixed "fleetCheck is not defined" when the TV list was drawn before the page had loaded.

## 0.25.0 - 2026-10-26

Web 0.25.0 · app điện thoại 0.25.0 · app TV 0.25.0 · TV Home 0.12.0 · TV Channels 0.8.0 · TV Games 0.8.0

**Tiếng Việt**
- Chủ đề TV Home: ảnh Ruộng bậc thang, Hoàng hôn biển, Đêm thành phố, Dải Ngân Hà và hai video mới (Unsplash, Pexels), gọn và ít chi tiết sau các ô; slideshow Việt Nam có 12 ảnh mới.
- TV Home: hàng **Xem tiếp và kênh** dưới hàng app, như màn hình chính của Android TV: kênh và chương trình mà các app chia sẻ (VTV Go, YouTube, TV Channels…). Bấm để mở thẳng, phím Menu để ẩn hàng của một app, bật lại ở ô +. Cần Android 8 trở lên; quyền được cấp sẵn khi cài TV Home qua ADB.
- TV Channels: kênh yêu thích thành một hàng trên màn hình chính của TV, 3 kênh vừa xem vào Xem tiếp.
- Web của TV: TV chưa có ADB thì không tự hiện được mã ghép đôi; trang giờ bảo mở app TV Setup, mã nằm ở màn hình chính.
- Tự kiểm tra: box của nhà mạng (FPT, Viettel) được báo thẳng là nhà mạng khóa Tùy chọn nhà phát triển, không còn gợi ý cách của TCL.
- TV Setup: Kết nối → **Gửi cho hỗ trợ** gửi thông số TV và nhật ký, hiện mã 8 số để đọc cho người giúp. **Cho hỗ trợ xem 30 phút**: người giúp chỉ đọc được trạng thái TV, không bấm hay đổi gì, dừng được bất cứ lúc nào. Không cần Tailscale hay TeamViewer. Gửi được 20 lần mỗi ngày, TV báo còn bao nhiêu lần.
- TV Setup: mục **Hệ sinh thái** trên màn chính hiện TV Home, TV Channels, TV Games, đã cài hay chưa; bấm để mở hoặc cài. TV không có ADB vẫn cài được (Android hỏi một lần). Màn chính bỏ tên các mục, nút Cập nhật lên góc trên: ô nhật ký rộng gấp đôi. Dưới tên app ghi bản đang dùng; nút Cập nhật nói rõ **Đã là bản mới nhất** hay **Cập nhật lên x.y.z** (sáng lên khi có bản mới).
- TV Home: TV Setup, TV Games, TV Channels đứng đầu hàng yêu thích khi mới cài (chuyển chỗ thoải mái, không bị kéo lại). Chưa có TV Setup thì lưới có ô **Cài TV Setup**, bấm để cài hoặc tắt gợi ý.
- Logo: banner của TV Setup, TV Home, TV Channels, TV Games cùng một kiểu, dễ nhận ra là một nhà.
- Tối ưu TV: thêm gói từ cleanyourtv (quảng cáo, nhật ký Philips), giữ Action Menu của Sony và điều khiển qua mạng của Philips, không đụng app test nhà máy.
- Trang web: “TV hỗ trợ” đổi thành **TV đã dùng**; TV Android / Google TV không có trong danh sách vẫn dùng được.

**English**
- TV Home themes: new Rice terraces, Sunset beach, City night and Milky Way photos and two new videos (Unsplash, Pexels), calm behind the tiles; the Việt Nam slideshow has 12 new pictures.
- TV Home: a **Play Next and channels** row under the apps, as on Android TV's own home screen: the channels and programmes apps share (VTV Go, YouTube, TV Channels…). Press to open, Menu hides one app's row, + brings it back. Android 8 and up; the permission is granted when TV Home is installed over ADB.
- TV Channels: favourites become a row on the TV's home screen, the last 3 channels watched go to Play Next.
- TV web page: a TV with no ADB cannot put up the pairing code by itself; the page now says to open TV Setup, whose main screen shows it.
- Self-check: ISP boxes (FPT, Viettel) are told plainly that the provider locked Developer options, no more TCL hint.
- TV Setup: Connection → **Send to support** sends the TV's details and log and shows an 8-digit code to read to whoever helps. **Let support look for 30 min**: they can only read the TV's state, never press or change anything; stop it any time. No Tailscale or TeamViewer needed. 20 sends a day; the TV says how many are left.
- TV Setup: a **More TV apps** row on the main screen shows TV Home, TV Channels and TV Games, installed or not; press to open or install. Works without ADB too (Android asks once). The main screen drops its section names and Update moves to the top: the log box is twice as tall. The version in use sits under the name; the Update tile says **Up to date** or **Update to x.y.z** (lit when there is one).
- TV Home: TV Setup, TV Games and TV Channels come first among the favourites on a new install (move them anywhere, they stay put). Without TV Setup the grid shows a **Get TV Setup** tile: install it, or turn the tip off.
- Logos: TV Setup, TV Home, TV Channels and TV Games banners share one style, easy to spot as one family.
- Optimize TV: more packages from cleanyourtv (ads, Philips logging); Sony's Action Menu and Philips' network control are kept; factory test apps are never touched.
- Site: “Supported TVs” is now **TVs in use**; an Android / Google TV not on the list still works.

## 0.24.1 - 2026-10-25

Web 0.24.1 · app điện thoại 0.24.1 · app TV 0.24.1 · TV Home 0.11.0 · TV Channels 0.7.0 · TV Games 0.7.0

**Tiếng Việt**
- TV Setup: “Cập nhật ngay” không còn đòi ADB. TV không có ADB thì TV Setup cập nhật bằng trình cài của Android, giống TV Home.
- Cập nhật TV Setup từ điện thoại hoặc máy tính: bản mới chạy được nhưng chưa nối được ADB riêng thì được giữ lại, không bị tự quay về bản cũ nữa.
- Thống kê ẩn danh (nếu bật): TV Setup không nối được ADB quá 3 phút, hoặc một bản cập nhật bị gỡ, thì gửi kèm thông số máy và trạng thái ADB để tìm lỗi trên TV không ai với tới được.

**English**
- TV Setup: “Update now” no longer needs ADB. Without it, TV Setup updates through Android's installer, like TV Home.
- Updating TV Setup from a phone or computer: a new version that runs but has no ADB of its own yet is kept, not rolled back.
- Anonymous stats (when on): TV Setup that cannot reach ADB for 3 minutes, or an update that was rolled back, sends the TV's model and ADB state, to find faults on TVs nobody here can reach.

## 0.24.0 - 2026-10-25

Web 0.24.0 · app điện thoại 0.24.0 · app TV 0.24.0 · TV Home 0.11.0 · TV Channels 0.7.0 · TV Games 0.7.0

**Tiếng Việt**
- TV Setup: khi “Gỡ lỗi ADB” đã bật mà box vẫn không cho kết nối (vài box FPT Play chỉ mở ADB qua cáp), TV Setup nói đúng như vậy và chỉ cách làm, thay vì bảo bật lại một thứ đã bật.
- TV Setup trên box nhà mạng (FPT Play, Viettel): mở thẳng Tùy chọn nhà phát triển như trước, không bảo bấm 7 lần vào “Bản dựng” (box đòi mật khẩu); trang bị khóa thì nói rõ.
- Bật ADB bằng phím: danh sách “Mở Cài đặt qua màn hình chính khác” có thêm TV Home của dự án, đứng đầu: đã cài thì mở (bánh răng mở Cài đặt), chưa cài thì cài qua Downloader như TV Setup.
- TV Setup: có ADB là tự cài TV Home, TV Channels, TV Games (thiếu cái nào cài cái đó), rồi hỏi một lần có giữ TV Home làm màn hình chính không: không bấm gì thì TV quay lại như cũ.
- TV Setup: “Mở Tùy chọn nhà phát triển” luôn mở thẳng trang đó trên mọi TV; trang báo “không dùng được” thì mới chỉ cách bấm 7 lần vào “Bản dựng” (trừ box nhà mạng).
- TV Home: logo của app vừa tự cập nhật (TV Setup) không còn biến thành biểu tượng Android mặc định sau một lúc.

**English**
- TV Setup: when “ADB debugging” is on but the box still refuses the connection (some FPT Play boxes open ADB over the cable only), TV Setup now says so and what to do, instead of asking to turn on what is already on.
- TV Setup on Internet provider boxes (FPT Play, Viettel): opens Developer options directly again, never asks for the 7 presses on “Build” (the box asks for a password); says so when the page is locked.
- Turning ADB on with keys: the “other home screen” list now has the project’s own TV Home first: opens it if installed (its gear opens Settings), otherwise installs it through Downloader like TV Setup.
- TV Setup: once it has ADB it installs TV Home, TV Channels and TV Games (whichever are missing), then asks once whether to keep TV Home as the home screen; press nothing and the TV goes back.
- TV Setup: “Open Developer options” always opens that page directly, on every TV; only when it says “not available” does it point at the 7 presses on “Build” (never on provider boxes).
- TV Home: an app that just updated itself (TV Setup) no longer turns into Android's default icon after a while.

## 0.23.0 - 2026-10-25

Web 0.23.0 · app điện thoại 0.23.0 · app TV 0.23.0 · TV Home 0.10.0 · TV Channels 0.7.0 · TV Games 0.7.0

**Tiếng Việt**
- TV Channels: mỗi thể loại ở thanh bên (Tin tức, Thể thao, Thiếu nhi, Phim…) có icon riêng, nhìn lướt là thấy.
- TV Games: đầu màn chính gọn lại — Làm mới, số ô mỗi hàng, Ngôn ngữ và Nhóm mới gom vào một nút **Cài đặt** (bánh răng) cạnh ô tìm kiếm, thay cho 3 nút tròn và nút "＋ Nhóm".
- TV Setup, TV Home, TV Games, TV Channels, app điện thoại: các ký hiệu chữ ✓ ✗ ✕ ⏻ ▶ ♪ ★ trên màn hình gốc đổi thành icon nét (không còn lệch cỡ hay ra ô vuông trên TV thiếu font).
- Trang web (app máy tính, app điện thoại, web của TV): các ký hiệu chữ ✓ ✕ ✗ ⏻ ⚠ ★ đổi thành icon nét như các nút khác (ký hiệu chữ mỗi TV/máy vẽ một kiểu, TV cũ có khi không có); ngôi sao kênh yêu thích tô đầy khi bật.
- TV Home → Bảng điều khiển nhanh: ô **Bluetooth** giờ mở đúng màn ghép nối phụ kiện của Android TV (trước đây trên FPT Play và các TV Android 12+ nó rơi về trang Cài đặt chính vì thiếu quyền “Thiết bị lân cận”). Quyền được cấp qua ADB khi cài TV Home; cài kiểu khác thì TV hỏi một lần.
- TV Home, chủ đề: tệp `.tvtheme.json` giờ **kèm ảnh/video riêng** của chủ đề (hộp “Kèm ảnh/video”, hiện dung lượng; mỗi mục tối đa 60 MB); nhập lại thì tự gửi từng ảnh/video lên TV, có tiến độ và nút Hủy (hủy hoặc lỗi thì gỡ phần vừa thêm). Tệp cũ vẫn đọc được. Gửi chủ đề lên kho cộng đồng giờ mang **đủ các ảnh trong vòng xoay** (tối đa 10, tự nén ≤1920 px và ≤350 KB) thay vì chỉ một ảnh; video vẫn chưa gửi được. Thẻ chủ đề có nhãn “▶ Video”, “🖼 ×N”, “🖼 Trình chiếu” (trang web và trang Chủ đề của TV Home).
- TV Home: giao diện mẫu **Việt Nam**: nền là 15 ảnh đẹp khắp đất nước (Hạ Long, Hội An, Tràng An, Huế, Cầu Vàng, Sa Pa…), đổi mỗi 5 phút, chú thích song ngữ ở góc trên bên phải (nguồn Wikimedia Commons, ghi tác giả và giấy phép); vẽ thẳng bằng ảnh có sẵn nên không nặng như WebView (TV Home cũ vẫn chạy qua trang web). Thêm hai giao diện video: **Vịnh Hạ Long (video)** và **Hoàng hôn biển (video)**.
- Tối ưu TV: nút **Lưu script khôi phục** tải file `.sh` chạy bằng adb trên máy tính, làm lại các bước Hoàn tác (bật lại app, trả màn hình chính cũ) khi app hỏng hoặc đã xoá; chỉ hiện khi TV đã tối ưu.
- Đổi màn hình chính: TV bo mạch MOKA (Kalley, PRISM+) hoặc không có màn hình chờ khi khởi động được báo đúng lý do, không còn nói “TV mở lại màn hình chính của nó”.
- TV Setup cài nhầm trên điện thoại: hiện một lần hộp “Đây là điện thoại” với nút tải / mở app điện thoại hoặc “Vẫn dùng ở đây” (nhớ, không hỏi lại).
- Xiaomi MiTV-MOOQ0: nút Nguồn vào của điều khiển (gửi KEYCODE_MEDIA_RECORD) mở danh sách nguồn vào qua TV Setup; chỉ trên model này, TV khác không đổi (cleanyourtv #1368).
- Tự kiểm tra: Fire TV chưa hoàn tất cài đặt ban đầu (`user_setup_complete` = 0, nút Home/Alexa chết) được báo ở đầu trang, bấm **Sửa** mới chạy `settings put secure user_setup_complete 1`.
- Hướng dẫn: thêm 2 dòng trong Lỗi thường gặp (Fire TV nút Home/Alexa; Cài đặt TV đứng ở trang giọng nói: `pm clear com.google.android.tts`).
- Danh sách TV trên trang web không còn đếm điện thoại/máy tính bảng chạy TV Setup hoặc TV Home (vẫn lưu, chỉ không liệt kê).
- TV Home, Cài đặt nhanh: các nút nguồn thành một hàng 2 nút tròn (Dọn RAM, Tắt TV: menu Màn chờ, Tắt màn hình, Khởi động lại, Tắt hẳn; Màn chờ chạy ngay, không cần TV Setup) + dòng CPU/RAM nhỏ (thấp hơn; bỏ Chế độ chờ); ô Mạng hiện tên Wi-Fi; ô Nguồn vào chỉ hiện khi TV có nguồn vào (thật, đọc như menu Nguồn vào; thêm Coocaa và app Live TV), hộp không có thì thành ô Bluetooth; ô Khoá trẻ em: bật thì chạm để tắt qua màn hình mã PIN của TV Setup, chưa có PIN thì chạm mở thẳng chỗ đặt PIN; chưa có TV Setup thì các ô vẫn mờ, chạm ra cách cài (Downloader).
- TV Home: Cài đặt nhanh vẽ lại giống Tùy chỉnh và menu giữ OK (bảng kính 460 dp, ô 16 dp, chữ 15/12 sp, thay vì 600 dp); thanh trên chỉ còn nút Mạng và Cài đặt: nút Nguồn vào và nút Nguồn chuyển vào Cài đặt nhanh (thêm **Chế độ chờ**); bỏ công tắc “Nút nguồn” trong Tùy chỉnh và trang web.
- TV Home: gợi ý một lần “Giữ OK hoặc bấm ☰ trên một app để xem thêm” dưới hàng app đầu; tắt bằng ✕ hoặc khi đã mở menu của app.
- App máy tính (Mac): mở từ thư mục Tải xuống thì hỏi “Chuyển TV Remote vào Applications?” (mỗi bản một lần) để tự cập nhật được; thẻ cập nhật cũng có nút **Chuyển vào Applications**. Bản chép được kiểm tra, bản cũ vào Thùng rác, dữ liệu giữ nguyên.
- Thống kê ẩn danh: TV Home gửi thống kê hằng ngày (TV chỉ cài TV Home cũng được đếm); TV Home, Kênh TV, Game TV gửi lỗi. Theo công tắc **Gửi thống kê ẩn danh** của TV Setup; không có TV Setup thì TV Home có công tắc ở Tùy chỉnh → Hệ thống (Kênh TV, Game TV: bật sẵn, chưa có công tắc).
- Báo lỗi tự động: lỗi hiện trong hộp/hộp thoại “Có lỗi xảy ra” giờ cũng được gửi ẩn danh (cùng công tắc **Gửi thống kê ẩn danh**; tắt thì không gửi) kèm hãng/model/bản Android hoặc hệ điều hành; đã xóa IP, đường dẫn thư mục, khóa, email trước khi gửi, mỗi lỗi gửi một lần mỗi lần chạy. Hộp báo thêm dòng “Đã gửi báo lỗi”. TV Home, TV Channels, TV Games chưa có công tắc nên không gửi
- TV Home, điều khiển: bấm Xuống từ nút trên cùng giờ vào thẻ ngay bên dưới thay vì nhảy thẳng xuống lưới app (thẻ không bấm được như Âm lịch thì bỏ qua, không còn nhảy chéo sang thẻ bên kia); từ thẻ Xuống vào cột gần nhất của lưới.
- TV Home: nút Cài đặt mở **Cài đặt nhanh**: Mạng (Wi-Fi/cáp + IP), Nguồn vào, Hẹn giờ tắt, Khoá trẻ em, Cài đặt TV, Tùy chỉnh TV Home; nút Tắt nguồn / Khởi động lại (bấm hai lần) / Tắt màn hình / Dọn RAM và dòng CPU · RAM. Khoá, hẹn giờ, nguồn, CPU cần TV Setup (không có thì mờ)
- TV Home, chủ đề: **Chia sẻ lên cửa hàng** (nút trong ⓘ của chủ đề bạn tự lưu, trên điện thoại/máy tính): chụp màn hình TV Home với giao diện đó (kèm ảnh nền riêng dưới 1 MB), có tiến trình và nút Hủy; chủ đề được duyệt rồi hiện ở nhóm **Cộng đồng** (kèm “bởi” tên người gửi) trên web và trong danh sách chủ đề của TV Home
- TV Home, chủ đề: xuất ra tệp `<tên>.tvtheme.json` (nút trong ⓘ của từng chủ đề, cả chủ đề có sẵn) và "Nhập chủ đề" đọc tệp đó thành chủ đề của bạn; ảnh/video nền riêng không đi theo tệp (dùng nền mặc định, có báo)
- TV Home: mọi thẻ trừ đồng hồ (lịch, dùng nhiều, hẹn giờ, thị trường, tin tức, thẻ QR) có thêm kiểu "tonal" (thẻ ấm, một đường vẽ chung với thời tiết/hệ thống/âm lịch/không khí), chọn trong ⚙ của thẻ ở mọi app. Giao diện Tết: lịch âm + lịch tháng cùng tonal; giao diện Buổi sáng: đồng hồ sáng cho cùng một họ.
- TV Home: trình đọc tin cắt phần tóm tắt theo dòng nguyên, dòng cuối kết thúc bằng "…" (trước đây hở nửa dòng ở mép); tên thẻ trong dải ⚙ của web không còn bị gạch ngang
- Gửi lên TV, phát video: box FPT không còn đứng im (bản chép cho trình phát của TV Setup giờ đọc được).
- Sức khỏe → Quyền riêng tư: mỗi app có menu ⋯ như tab Ứng dụng; app TV cần (Trợ lý Google, bàn phím) giờ thu từng quyền được (vd micro) trong Chi tiết & quyền, có hỏi trước, cho lại được.
- Chi tiết app: TV có hồ sơ thứ hai không còn hiện sai quyền (micro báo "Không" dù đang cấp).
- Tên app đặt lại trên TV Home hiện đúng ở mọi danh sách app (Lịch mở app, Ứng dụng...).
- TV Home → Chủ đề: nút ⓘ mở bảng "chủ đề chỉnh gì" ngay trên màn hình (trước hiện tận cuối trang, như không bấm được).
- Chủ đề: chia sẻ lên cửa hàng bị từ chối khi ảnh xem trước gần 150 KB; ảnh JPEG progressive khi nhập giờ được chuyển lại đúng chuẩn; video WebM trong tệp chủ đề mang đúng loại `video/webm`; nhãn Video / ×N dùng icon thay emoji (emoji hiện sai trên nhiều font).
- App điện thoại → Quản lý: thông báo, hộp lỗi và thẻ tiến độ không còn bị hình TV nổi che (nằm ngay trên nó).
- Tối ưu TV / Ứng dụng: không tắt app Android luôn giữ chạy (PERSISTENT: tắt cũng tự bật lại), Google partner setup, các app cài đặt ban đầu, bàn phím phụ, âm thanh Dolby (theo danh sách của tv-detox).
- Chủ đề: ảnh xem trước chỉ vẽ khi cuộn tới (TV Home và trang web), ít tốn bộ nhớ hơn khi có nhiều chủ đề cộng đồng.

**English**
- TV Channels: each category in the side list (News, Sports, Kids, Movies…) has its own icon, found at a glance.
- TV Games: a tidier main screen header — Refresh, tiles per row, Language and New folder moved into one **Settings** (gear) button beside search, instead of three round buttons and a "＋ Folder" pill.
- TV Setup, TV Home, TV Games, TV Channels, Phone app: the plain marks ✓ ✗ ✕ ⏻ ▶ ♪ ★ on native screens are line icons now (no odd sizes or empty boxes on TVs whose font lacks them).
- The web page (Computer app, Phone app, the TV's page): the text marks ✓ ✕ ✗ ⏻ ⚠ ★ became line icons like the other buttons' (each TV or computer draws a text mark its own way, an old TV sometimes not at all); a favourite channel's star is filled.
- TV Home → Quick settings: the **Bluetooth** tile opens Android TV's accessory pairing screen again (on FPT Play and other Android 12+ TVs it fell to the main Settings page for want of the "Nearby devices" permission). The permission is granted over ADB when TV Home is installed; installed another way, the TV asks once.
- TV Home themes: a `.tvtheme.json` file can now **carry the theme's own photos and videos** (an “Include photos/videos” box showing the size; 60 MB per item); importing uploads each one to the TV with progress and a Cancel button (a cancel or an error removes what was just added). Old files still import. Sharing a theme to the community store now sends **every photo of the rotation** (max 10, each re-encoded to ≤1920 px and ≤350 KB) instead of one; videos still cannot be shared. Theme tiles show “▶ Video”, “🖼 ×N”, “🖼 Slideshow” tags (web page and TV Home's Themes page).
- TV Home: a **Vietnam** ready-made theme: the background turns through 15 of the country's loveliest places (Ha Long, Hoi An, Trang An, Hue, Golden Bridge, Sa Pa...) every 5 minutes with a bilingual caption in the top right corner (Wikimedia Commons, author and licence shown); drawn natively from cached pictures, not in a WebView (older TV Homes run it through the web page). Two video themes added: **Ha Long Bay (video)** and **Sunset beach (video)**.
- Optimize TV: **Save restore script** downloads a `.sh` that does Undo's steps with only adb on a computer (apps back on, the old home screen chosen again), for when our apps are broken or gone; shown only once the TV is optimized.
- Changing the home screen: MOKA-board TVs (Kalley, PRISM+) and TVs with no stand-in screen at startup now get the real reason, not "the TV opened its own home screen".
- TV Setup installed on a phone by mistake: a one-time “This is a phone” box with a button to get / open the phone app, or “Use it here anyway” (remembered, never asked again).
- Xiaomi MiTV-MOOQ0: the remote's Input button (sends KEYCODE_MEDIA_RECORD) opens the inputs list through TV Setup; this model only, other TVs unchanged (cleanyourtv #1368).
- Self-check: a Fire TV whose first setup never finished (`user_setup_complete` = 0, Home/Alexa buttons dead) is reported at the top of the page; `settings put secure user_setup_complete 1` runs only after you press **Fix**.
- Guide: two more rows in Common problems (Fire TV Home/Alexa buttons; TV Settings frozen on the speech page: `pm clear com.google.android.tts`).
- The site's TV list no longer counts phones and tablets that run TV Setup or TV Home (still stored, just not listed).
- TV Home Quick settings: the power buttons are 2 round buttons (Clear RAM, Turn off the TV: a menu of Screensaver, Screen off, Restart, Power off; the Screensaver runs at once, no TV Setup) + a small CPU/RAM line; the Network tile shows the Wi-Fi name; the Inputs tile shows only where the TV has inputs (read as the Inputs menu does; plus Coocaa and Live TV apps), a box without them gets a Bluetooth tile; input names are cleaned (Philips "Xbox&GAME_CONSOLE", "null"), TCL and XGIMI panels are tried when the list is empty; Kids lock tile: when on, a tap turns it off through TV Setup's PIN screen, with no PIN a tap opens the place to set one; without TV Setup the tiles stay greyed and a tap shows how to install it (Downloader).
- TV Home: Quick settings is redrawn like Customize and the hold-OK menu (glass panel 460 dp, 16 dp tiles, 15/12 sp text, was 600 dp); the top bar keeps only Network and Settings: the Inputs and Power buttons moved into Quick settings (new **Standby**); the "Power button" switch is gone from Customize and the web page.
- TV Home: a one-time tip “Hold OK or press ☰ on an app for more options” under the first row of apps; gone after ✕ or once an app menu was opened.
- Computer app (Mac): opened from Downloads it asks "Move TV Remote to Applications?" (once per version) so it can update itself; the update card has a **Move to Applications** button too. The copy is checked, the old one goes to the Trash, your data stays.
- Themes: previews are drawn only when scrolled near (TV Home and web page); less memory with many community themes.
- Anonymous stats: TV Home sends the daily stats (a TV with only TV Home is counted now); TV Home, TV Channels and TV Games send error reports. They follow TV Setup's **Send anonymous stats** switch; without TV Setup, TV Home has its own in Customize → System (Channels and Games: on, no switch yet).
- Automatic error reports: an error shown in the “Something went wrong” box / dialog is now also sent anonymously (same **Send anonymous stats** switch; off sends nothing) with brand/model/Android or OS; IPs, folder paths, keys and emails are removed before sending, each error once per run. The box adds “Error report sent”. TV Home, TV Channels and TV Games have no such switch, so they send nothing
- TV Home, D-pad: Down from the top buttons now lands on the card right below instead of skipping to the app grid (a card with nothing to press, like the lunar calendar, is passed by rather than jumping across to the other card); from a card, Down goes to the grid's nearest column.
- TV Home: the Settings button opens the **Quick settings**: Network (Wi-Fi/Ethernet + IP), Inputs, Sleep timer, Kids lock, TV settings, Customize TV Home; Power off / Restart (two presses) / Screen off / Clear RAM and a CPU · RAM line. Lock, timer, power and CPU need TV Setup (greyed without it)
- TV Home themes: **Share to the store** (a button in ⓘ of your own themes, on the phone or computer): takes a screenshot of TV Home in that look (with your own photo background, under 1 MB), with progress and Cancel; an approved theme shows in a **Community** group (with “by” the sender) on the web and in TV Home's own theme list
- TV Home themes: export a theme to a `<name>.tvtheme.json` file (button in each theme's ⓘ, ready-made ones too) and "Import theme" reads one back as your own theme; your own photo/video backgrounds do not travel in the file (the default is used, with a note)
- TV Home: every card except the clock (calendar, most used, timer, market, news, QR cards) now has the "tonal" look (warm card, one shared drawing path with weather / system / lunar / air), chosen in the card's ⚙ on every client. Tết theme: lunar + calendar both tonal; Morning theme: light clock to match the tonal family.
- TV Home: the news reader cuts the summary at whole lines, the last ending in "…" (no half line at the edge); card names in the web ⚙ strip are no longer struck through
- Send to TV, play a video: the FPT box no longer sits still (the copy for TV Setup's player is now readable).
- Health → Privacy: every app has the Apps tab's ⋯ menu; an app the TV needs (Google's assistant, the keyboard) can now lose one permission (e.g. the microphone) in Details & permissions, asked first, given back the same way.
- App details: a TV with a second profile no longer shows the wrong grants (the microphone read "No" while held).
- Names given to apps on TV Home show in every app list (App schedule, Apps...).
- TV Home → Themes: ⓘ opens what a theme sets right on screen (it used to appear at the very bottom, as if nothing happened).
- Themes: sharing to the store was refused when the preview came near 150 KB; progressive JPEGs are re-encoded on import; WebM videos in a theme file are labelled `video/webm`; the Video / ×N tags use icons instead of emoji (emoji draw wrong on many fonts).
- Phone app → Manage: toasts, the error box and the jobs card are no longer hidden by the floating TV picture (they sit just above it).
- Optimize TV / Apps: never turns off an app Android keeps running (PERSISTENT: it would not stay off), Google partner setup, the setup and keyboard helpers, Dolby audio (from tv-detox's list).

## 0.22.1 - 2026-10-25

Web 0.22.1 · app điện thoại 0.22.0 · app TV 0.22.0 · TV Home 0.9.1 · TV Channels 0.6.0 · TV Games 0.6.0

**Tiếng Việt**
- TV Home, giao diện có hình nền ảnh (Tết...): hiện ngay thay vì chờ rất lâu trên box yếu (không còn mở WebView; ảnh tải một lần rồi lưu, lần sau và khi mất mạng hiện tức thì), có nhãn "Đang tải hình nền…" trong lúc chờ; mở trang Giao diện thì ảnh được tải sẵn.

**English**
- TV Home, picture-background themes (Tết...): the background now shows at once instead of taking very long on a weak box (no WebView; the picture is downloaded once and kept, so the next pick or an offline start is instant), with a small "Loading background…" chip meanwhile; opening the Themes page pre-loads their pictures.

## 0.22.0 - 2026-10-25

Web 0.22.0 · app điện thoại 0.22.0 · app TV 0.22.0 · TV Home 0.9.0 · TV Channels 0.6.0 · TV Games 0.6.0

**Tiếng Việt**
- TV Home, 3 thứ mới: thẻ **Thị trường** (giá vàng SJC và nhẫn 9999 theo lượng, tỷ giá USD/EUR/JPY/KRW/CNY/GBP của Vietcombank, tuỳ chọn Bitcoin; dạng thẻ hoặc dòng chạy chữ; lấy thẳng từ BTMC (hoặc PNJ) / Vietcombank / Binance, không qua máy chủ nào, làm mới mỗi ~20 phút, mất mạng thì giữ số cũ kèm giờ cập nhật), thẻ **Tin tức** (tiêu đề + ảnh từ RSS VnExpress, Tuổi Trẻ, Thanh Niên, Dân Trí, VietnamNet; máy tiếng Anh dùng BBC, NPR, Guardian, Al Jazeera; thêm tối đa 5 link RSS của bạn từ điện thoại; bấm OK mở màn hình đọc chữ lớn với ảnh, tóm tắt, nguồn, giờ và nút mở bằng trình duyệt nếu TV có) và **bản đồ thời tiết** (bấm OK ở thẻ Thời tiết: bản đồ Windy toàn màn hình tại thành phố của bạn, chọn lớp mưa / gió / nhiệt độ / mây / PM2.5, kèm dự báo vài ngày; Back để đóng). Địa chỉ nguồn nằm trong danh sách ký số `docs/home/feeds.json` nên đổi được không cần APK mới. Thẻ Thời tiết và Tin tức giờ dừng được bằng phím mũi tên (viền trắng).
- TV Home, Thêm vào màn hình chính: lối tắt đã ghim (VTV1...) giờ hiện trong danh sách, có dấu ✓, nhấn để gỡ (hoặc ghim lại); "＋ Thêm" không mời lại lối tắt đã ở trên lưới. Nhãn "Trực tiếp" đổi thành "Widget". Phím nhanh: bỏ nút "Mở app khi bật TV"; ô "Khi bật TV" quyết định (chọn app = bật, xoá = tắt), cả trang web.
- TV Home, giao diện dựng sẵn: ảnh nền thật, đẹp hơn cho 8 giao diện (Ruộng bậc thang xanh mướt, Hoàng hôn biển, Đêm Hồng Kông, Bóng đá, Rạp phim, Tết, Bé vui, Đi ngủ), thay ảnh khô cằn / nền vẽ phẳng / video mờ. Ảnh từ Wikimedia Commons (ghi tác giả + giấy phép trong `docs/home/wallpapers.json`), đặt trên trang web của dự án và cũng có trong thư viện hình nền.
- TV Home, Tuỳ chỉnh → Phím nhanh: dùng chung bàn phím với "Gán phím điều khiển" (1-9, 0, 4 phím màu, rồi Khi bật TV và các phím remote không có); ô đã gán hiện banner/icon app to, nút số hoặc màu thật trên remote chọn đúng ô; ô trực tiếp có icon riêng.
- TV Home, Widget: mỗi thẻ đang bật có MỘT nút ⚙ thay cho nút cỡ và nút kiểu; mở hộp cài đặt riêng của thẻ (vẽ từ một bảng chung `HomeConfig.options`), xem trước thật + dải bố cục có thẻ này được viền, đổi tới đâu áp dụng ngay vào màn hình chính. Đồng hồ có cỡ, mặt (cổ điển / tối giản / La Mã) và giao diện (tối / sáng) độc lập nhau; thời tiết, hệ thống, lịch âm, không khí có cỡ và kiểu thẻ. Có trên app TV Home và trang web. Cài đặt cũ (`wstyle`) tự chuyển sang `wopt`.
- TV Home, sửa lỗi sập khi di chuyển ô (hộp FPT: "The specified child already has a parent"): lối tắt đã ghim nằm trong cả hai danh sách nên bị thêm vào lưới hai lần.
- TV Home: lối tắt ghim (VTV1...) có mục Di chuyển như app, chung một thứ tự với app; khi di chuyển màn hình tự cuộn theo ô đang cầm (cả hai chiều, cả ô trực tiếp).
- TV Channels: logo kênh ghim ra Home nét hơn (ảnh đúng cỡ máy cho, vừa giữa thẻ; logo trắng dùng thẻ tối).
- TV Home, ô trực tiếp "Xem tiếp kênh" thiết kế lại cho xem từ xa: logo và tên kênh to, một dòng chương trình đang chiếu kèm thanh tiến độ mảnh; nhấn giữ ô trực tiếp có thêm dòng app cung cấp (tên + biểu tượng, nhấn để mở).
- TV Home: ô "App đã ẩn" thành ô ＋ Thêm: một bảng gồm app đã ẩn (OK hiện lại), ô trực tiếp, lối tắt và nút ghim kênh từ TV Channels; mục thêm nằm cuối lưới, đang chọn sẵn để di chuyển ngay.
- TV Home, Tuỳ chỉnh → Hình nền: bỏ nút "Ảnh hoặc video từ điện thoại", thay bằng ô ＋ ngay trong lưới "Ảnh của bạn" (ô đầu, cùng cỡ các ô khác; chưa có ảnh nào thì lưới chỉ có ô này); bấm OK mở mã QR như trước.
- TV Home, Tuỳ chỉnh → Hình nền (cả app TV Home và trang web): khi đang tự đổi, đầu trang có dòng "Đổi lần lượt N nền · mỗi 6 giờ · đang hiện: tên", hình đang hiện có nhãn "Đang hiện" riêng (✓ chỉ là có trong vòng xoay) và trang mở sẵn ở hình đó; tắt tự đổi thì chỉ còn một dấu.
- Thống kê ẩn danh (mới, bật sẵn): mỗi ngày một lần mỗi app gửi hãng, model, chip và bản Android của TV, bản của app, ADB / hình / Tối ưu TV có chạy được không, kèm một mã ngẫu nhiên, để biết TV nào chạy tốt. Không gửi địa chỉ IP, số serial, tên TV, app đã cài hay tài khoản. Tắt ở Cài đặt → Gửi thống kê ẩn danh (trang web, app máy tính, TV) hoặc Cài đặt → Quyền riêng tư (app điện thoại); tắt thì không gửi gì cả.
- Trang web, tab Thiết lập: thẻ mới "Nút remote" chứa 2 công tắc "Giữ 2 giây để đổi nguồn / mở Cài đặt" và "Nút mic mở giọng nói TV Remote" (trước nằm lẫn trong tab Sức khoẻ, hai thẻ dính sát nhau); mô tả ngắn lại (Bật / Tắt mỗi cái một dòng). Mọi chỗ chứa nhiều thẻ giờ tự có khoảng cách; kiểm tra tự động bắt thẻ dính nhau.
- TV Home, bảng tuỳ chỉnh: Giao diện và Bố cục gộp thành một trang "Giao diện" (hai phần: Hiển thị, Lưới ứng dụng), cả trên TV lẫn trang cài đặt; không mất tuỳ chọn nào.
- TV Home, nền Trang web nhẹ hơn: trang chỉ là một video (link thẳng tới file .mp4 / .webm / .m3u8, trang nền vòng lặp của TV Remote, hoặc trang có đúng một thẻ video) giờ được TV phát bằng trình phát của máy (phần cứng, không mở trình duyệt); trang thật vẫn dùng WebView và tạm dừng khi màn hình chờ chạy đè lên. Bảng chọn nền ghi chú trang web tốn RAM nhất, video nhẹ hơn.
- TV Setup, Nút mic trên điều khiển TV (mới, mặc định tắt): bật ở tab Sức khoẻ hoặc trong TV Setup, nút mic mở giọng nói của TV Remote ngay trên TV (hiện chữ đang nghe và việc sẽ làm; phím, âm lượng, mở app, kênh, hẹn giờ, cảnh) thay vì Trợ lý Google. TV không có nhận giọng nói hoặc mất mạng thì nút giữ như cũ. Cần TV Setup mới (cả TV Setup Keys).
- TV Games: khi TV Games bị đóng đột ngột (hết giới hạn thời gian của TV Setup, trình dọn app) tay cầm trên điện thoại hiện ngay "TV Games đã đóng trên TV" sau khoảng 1,2 giây (trước đây chỉ "Đang kết nối lại…", 15 giây sau mới có chữ), tự thử lại và tự vào lại trong 3 giây sau khi mở lại.
- Bi-a (TV Games): bi vào lỗ có hiệu ứng (bi thu nhỏ rơi vào lỗ, vòng sáng và tia lửa theo màu bi); phím giữ ở các game arcade (Sumo, Tank...) không còn bị nhả giữa chừng khi remote gửi cặp nhấn/nhả.
- App điện thoại, Nói nhanh (mới): nút Nói trên remote. Lần đầu chọn "Giữ để nói (nhanh)" hoặc "Bấm rồi nói (như cũ)", nhớ lựa chọn; đổi lại bằng chip "Cách cũ", bấm giữ nút Nói, hoặc Cài đặt → Nút Nói. Giữ nút to và nói, không có hộp thoại; thấy chữ đang nghe và, phía TRÊN ngón tay, danh sách việc câu đó sẽ làm (phím, âm lượng, mở app / kênh, hẹn giờ, cảnh) cập nhật từng chữ; thả ra là gửi ngay, kéo ra xa rồi thả là hủy. Dùng gói giọng nói offline nếu máy có, micro hỏi lần đầu kèm lý do, từ chối thì quay về cách cũ. Bản web chưa có.
- Bi-a (TV Games): khi chưa tới lượt, màn hình tay cầm trên điện thoại hiện "Lượt của <tên>" thay vì để trống.
- Bi-a (TV Games): giữ OK để nạp lực không còn bị tụt về 0 giữa chừng khi điều khiển gửi lặp phím hoặc cặp nhấn/nhả liên tục (TV Remote qua ADB, một số remote vật lý); thả OK mới bắn.
- TV Karaoke (app mới, bản đầu 0.1.0, chưa vào release): TV hiện mã QR, điện thoại quét để tìm bài (khóa API YouTube tùy chọn, không có thì dùng kết quả công khai), cả nhà thêm vào hàng đợi chung; TV phát toàn màn hình bằng trình phát nhúng chính thức của YouTube, bài không cho nhúng thì tự bỏ qua và báo trên điện thoại. Chưa có micro: cắm mic karaoke Bluetooth/USB vào TV hoặc loa.
- Sức khỏe → Lịch sử: "Mất mạng" chỉ tô đỏ đúng đoạn mất mạng (trước đây một lần mất mạng không có dòng "có lại" kéo đỏ cả biểu đồ); thẻ "App bị dừng, bị treo" có khoảng cách như các thẻ khác.
- TV Home: hình nền video hoặc trang web đang tải không còn hiện nút play xám của WebView; chủ đề video hiện ảnh nhỏ của nó (làm mờ) tới khi video chạy.
- TV Home: giữ OK trên app mở menu có nhóm: Trên màn hình chính, Khởi động & phím (mở khi bật TV, gán phím điều khiển), Khóa & giới hạn (khóa app, giới hạn mỗi ngày 15-120 phút, đã dùng hôm nay; hỏi mã PIN phụ huynh của TV Setup, dùng chung với tab Ứng dụng), Bảo trì (dừng, xóa bộ nhớ đệm, thông tin, gỡ). Mỗi nhóm mở trong cùng một khung (có dòng Quay lại, nút Back về menu chính); gán phím vẽ như remote (bàn phím số, 4 phím màu, app đang giữ từng phím) và bấm thẳng phím số / phím màu trên remote để gán nhanh. Huy hiệu trên ô cập nhật ngay. TV Setup cũ chỉ ẩn nhóm Khóa & giới hạn.
- TV Home, menu giữ OK: bật/tắt không còn đóng khung (vẽ lại đúng dòng, giữ focus); Xóa bộ nhớ đệm chạy nền có "Đang dọn…" và nút hủy (Android 14 không cho xóa bộ nhớ đệm trong app từ xa: dọn phần ngoài rồi chỉ tới Thông tin app, thay vì treo); mã PIN phụ huynh nhập bằng bàn phím số như màn PIN của TV Setup, hỏi một lần khi vào Khóa & giới hạn, luôn báo sai mã (còn mấy lần) / phải chờ / chưa có PIN (TV Home không tự tạo PIN: đặt từ app điện thoại hoặc máy tính); "Đã dùng hôm nay" mở biểu đồ 7 ngày và nút Xem chi tiết (TV Setup → Sức khỏe → Lịch sử).
- TV Home → Chủ đề: ảnh xem trước là bản thu nhỏ của màn hình chính thật (nền, đồng hồ, thẻ, lưới app ở đáy, live widget; không vẽ tên app hay lời chào); chủ đề có sẵn hiện đúng ảnh nền, chủ đề của bạn giữ ảnh nền nhỏ chụp lúc lưu.
- Gửi APK trùng app hệ thống của TV: nút "Cài thành app riêng" viết lại file thành `<gói>.copy` (nhãn thêm " (2)"), ký lại bằng khóa riêng của máy này và cài cạnh app có sẵn; chạy thử 5 giây, tự đóng thì báo và có nút Gỡ. Không xong với file .apks / .xapk.
- TV Home: đổi tên app (giữ OK trên app → Đổi tên, hoặc tab TV Home → Bố cục → Tên app riêng trên điện thoại/máy tính); tên mới hiện khi chọn ô, như mọi app, phân biệt hai app trùng tên như hai YouTube.
- Cài APK trùng app có sẵn trong TV (app hệ thống) báo rõ: app có sẵn nên không thể thay hay gỡ, và có thể cài bản đổi tên gói bên cạnh; thay lời khuyên "gỡ bản đang có" không làm được. Lời báo sai chip ("thường là armeabi-v7a") nay nêu đúng chip của TV.
- Tab Ứng dụng: gõ tìm cũng tìm trong app hệ thống, kết quả nằm trong nhóm gập "App hệ thống (N)" dưới danh sách (tự mở khi danh sách thường trống), mỗi dòng vẫn ghi tên gói.
- TV Home: 18 chủ đề có sẵn, mỗi cái cho một kiểu người xem (Buổi sáng, Khung ảnh, Game thủ, Bóng đá, Bé vui, Dễ nhìn, Tết, Đi ngủ, Rạp phim...); chủ đề có thể đặt sẵn live widget (Đi ngủ: Hẹn giờ tắt ở đầu; Game thủ: Dọn RAM; Bóng đá: Xem tiếp kênh), thêm vào đầu và giữ nguyên ô bạn đã ghim, thiếu app thì bỏ qua. Ba chủ đề dùng nền web: ảnh Sa Pa và hai video (biển, thành phố đêm) qua `docs/home/loop.html` (nguồn Wikimedia Commons, CC0); Rạp phim bỏ nền đen phẳng. Danh sách ký có `rev`: bản của app mới hơn site thì site chưa deploy không ghi đè.
- Trang Chủ đề (TV và web): lời nhắc ở đầu trang, rồi "Chủ đề của bạn" (không có thì không có tiêu đề), nút "Lưu giao diện đang có thành chủ đề", rồi các chủ đề có sẵn; tiêu điểm đầu tiên rơi vào mục đầu trang.
- TV Home: app được đặt tự mở khi bật TV có huy hiệu ⏻ xanh trên ô, nhìn trang chủ là biết.
- Đã bỏ "Chế độ 1 app nặng" (Health): đo trên TV 1,8 GB RAM, app bị bỏ lại chỉ giữ ~40 MB, đóng đi thì lần mở sau chậm gấp 7-8 lần (khởi động nguội 1216 ms thay vì 159 ms); Android tự dọn khi cần. TV còn giữ cài đặt cũ thì bỏ qua.
- VIDAA ghi rõ "thử nghiệm, chưa thử trên TV thật" ở danh sách TV tìm thấy (web và app điện thoại) và bảng README.
- Tab Ứng dụng: "Cần giữ" chỉ đánh dấu TV Setup (và TV Setup Keys), Tailscale, và TV Home khi nó là màn hình chính; TV Channels, TV Games, app điện thoại là app thường (dừng, tắt, gỡ được). Bộ dọn RAM vẫn không đóng TV Home.
- TV Home: đồng hồ lớn đứng cạnh hai thẻ lớn khác hiện ngày ngắn ("CN, 25/10") thay vì cắt ngày dài; chủ đề Hiện đại dùng đồng hồ nhỏ, mặt kim đầy thẻ.
- TV Home: chủ đề mới "Hiện đại" (đầu danh sách: nền xanh đêm, đồng hồ kim, thời tiết và lịch âm cỡ lớn, lời chào). Các chủ đề có sẵn giờ nằm trong danh sách ký của trang web (`docs/home/themes.json`), thêm hay sửa không cần app mới; app giữ bản cũ và bản đóng gói khi không có mạng. Hộp thoại chi tiết chủ đề (và các thông báo một nút) mở với tiêu điểm ở nút OK: bấm OK một lần là đóng.
- App điện thoại, Cài đặt: các nút bật/tắt (nút âm lượng, Rung, Bàn phím TV, Tự kiểm tra bản mới) là vòng tròn, bật thì tròn xanh có dấu tích, thay cho ✓ / ✗ trơn.
- Gửi lên TV > Phát nhạc / tệp khác: video và nhạc mở bằng trình phát của TV Setup (giữ đúng tỉ lệ khung hình, viền đen, tự phát lại; OK = tạm dừng, trái/phải = ±10 giây, Back = đóng) thay vì trình phát có sẵn của TV hay kéo giãn video dọc và chỉ phát một lần. TV Setup cũ vẫn dùng trình phát của TV.
- TV Home: thẻ sống "Đã xem" (TV Setup): số giờ TV đã bật màn hình hôm nay trong vòng tròn (đầy ở 8 giờ, vàng từ 6 giờ, đỏ từ 10 giờ), "Hôm qua …" bên dưới; dùng đúng số của thẻ "App dùng nhiều". Cần TV Setup mới (bản cũ không có thẻ này trong danh sách).
- TV Home chủ đề: nhìn đang dùng chưa lưu thì tự giữ lại ở ô "Giao diện trước" trước khi đổi chủ đề; chủ đề của bạn nằm riêng mục "Chủ đề của bạn"; lưu có đặt tên (bàn phím TV); giữ OK trên chủ đề (web: nút ⓘ) xem nó chỉnh gì.
- TV Home hình nền: chia mục Trên mạng, Ảnh của bạn, Video của bạn, Cảnh vẽ, Màu; cài đặt video nằm trong mục Video, chỉ hiện khi có video.
- TV Home: đóng hộp Telegram hay Quản lý từ điện thoại không còn làm lớp tối nháy.
- TV Home: áp dụng chủ đề rồi mở trang Widget, danh sách giờ khớp với phần Kết quả (trước còn hiện widget cũ đang bật).
- TV Home: thẻ Lịch âm nhỏ mà rộng đặt "Tết sau N ngày" sang bên phải thay vì hai dòng chen nhau.
- Clipboard của TV: clipboard trống giờ hiện ô trống thay vì lỗi "TV không trả lời".
- Chuột bay (app điện thoại): nút nhỏ ở cuối dải cuộn đổi bên cho người thuận tay trái (dải cuộn sang trái, nút đóng sang phải); nhớ lựa chọn.
- TV Home: thẻ Điều khiển bằng Telegram ghi rõ cần TV Setup bản nào và TV đang có bản nào (trước chỉ ghi "bản mới nhất").
- TV Home: video nền nặng không còn ra file hỏng trên TV yếu. Trên BRAVIA, nén video 1080p60 ra 27 Mbps toàn khung hỏng (nền xanh nhòe). Giờ TV hạ xuống 30 fps khi chip không làm nổi, tự kiểm tra file vừa nén (bitrate và giải mã thử), hỏng thì nén lại ở 720p30.
- TV Home: thẻ "tông màu" (kiểu Google TV) cho Thời tiết, Hệ thống, Lịch âm, Không khí: nền kem đặc, số lớn, huy hiệu răng cưa; chọn ở Tùy chỉnh > Widget ("Kiểu thẻ") hoặc trang web. Thẻ Không khí mới (chỉ số AQI + PM2.5 từ Open-Meteo, cùng nơi ở với thời tiết). Lịch âm báo ngày lễ tới và còn bao nhiêu ngày (tính offline, cả lễ dương và âm). Mặc định vẫn là kiểu kính.
- Remote hồng ngoại (app điện thoại): bấm giữ phím giờ là bấm giữ thật, như remote của TV. Trước đây giữ OK chỉ gửi một lần nên TV mở app thay vì hiện menu của app. Giờ mọi phím trừ Nguồn gửi tiếp khi giữ (NEC: mã lặp ngắn mỗi 108 ms, giao thức khác: cùng khung theo nhịp của nó).
- TV Home: chủ đề. 6 giao diện có sẵn (Dịu mắt, Rạp phim, Ban ngày, Thiên nhiên, Công nghệ, Tối giản) và nút "Lưu giao diện này" (tối đa 12, đặt tên): một lần bấm đổi cả hình nền và bộ xoay, độ phủ tối, widget cùng cỡ và kiểu, số cột và hàng, viền chọn, chuyển động, đồng hồ. Không đụng tới app, thẻ QR, phím, ngôn ngữ. Lưu trên TV; có ở Tùy chỉnh trên TV, trang web (app điện thoại, app máy tính, web của TV) và trang QR. Chủ đề giữ ảnh / video của nó: xoá ảnh hoặc video đang nằm trong chủ đề bị từ chối.
- TV Home: video hoặc GIF làm hình nền (MP4 / WebM / GIF, tối đa 200 MB, thư viện tối đa 12 mục): xem trước đúng tỉ lệ màn hình TV, GIF và video nặng được làm nhẹ trên TV (H.264, giải mã bằng phần cứng), chọn tốc độ khung hình và kích thước, bật tiếng + âm lượng, tạm dừng khi mở app khác.
- TV Home: video nền chạy nhẹ hơn và tự đo trên chính TV: đổi TextureView sang SurfaceView (emulator: CPU máy chủ 465% → 290%, TV Home 5% → 0-1%, 852 → 14 khung vẽ trong 28 s), và 20 s sau mỗi lần chạy TV Home đo số khung hình thật so với tốc độ của clip + CPU của nó. Thẻ Hình nền hiện một dòng ("Mượt · 30 fps · CPU 6%" / "Giật: 14/30 fps — thử 720p hoặc 24 fps"); chậm dưới 60% hai lần liên tiếp thì TV Home tự trả về ảnh tĩnh (chọn lại video để thử lại).
- Thư viện launcher trong TV Setup mở nhanh hơn: 2,5–3,6 s → ~0,4 s (emulator). List hiện ngay, ảnh tải 4 ảnh một lúc rồi điền dần; list và ảnh được lưu lại để lần sau không chờ mạng; các list có ký (launcher, game, kênh, Downloader) tải chữ ký song song và chỉ kiểm chữ ký đầy đủ một lần cho mỗi bản lưu.
- Ảnh nền Bing của TV Home và biểu tượng app trong hộp "gỡ app trên nhiều TV" (app điện thoại) tải 4 ảnh một lúc thay vì lần lượt (8 ảnh: 2,0 s → 0,4 s); ảnh thư viện launcher giải mã đúng cỡ thẻ, tiết kiệm bộ nhớ.
- TV Setup và TV Home: mọi hộp thoại còn lại (thiết bị đã ghép, hủy ghép, gỡ TV Setup, quên khóa ADB, chọn nguồn vào, cập nhật TV Home) dùng chung giao diện mới: mỗi hàng một biểu tượng theo màu của app, chi tiết ở dòng thứ hai, một mẫu hỏi xác nhận với nút Hủy được chọn sẵn khi hành động không hoàn tác được.
- TV Setup: khi thiết bị muốn ghép đôi mà màn hình mã không mở được (đang ở app khác), mã vẫn hiện thành một dòng trên màn hình chính; menu Kết nối có hàng "Quên mọi khóa ADB" (hỏi lại rồi mở Tùy chọn nhà phát triển ở mục thu hồi quyền gỡ lỗi USB, vì app không tự xóa được khóa); TV Home lỗi liên tục (3 lần trong 60 giây) thì mở Cài đặt của TV để đổi app màn hình chính thay vì tự mở lại.
- Điều khiển TV bằng Telegram: bot của riêng bạn (tạo qua @BotFather, dán token trong Cài đặt của trang web TV). Ghép đôi bằng mã 6 số hiện trên TV; lệnh /status /off /on /vol /key /open /scene /timer /say /shot /remote (bàn phím bấm được). Thêm /apps /usage /now /channel /type /scenes /bedtime /limits /schedule /alerts: TV tự báo khi bật/tắt, app bị đóng, giờ ngủ, hẹn giờ tắt, thiết bị mới (tối đa 1 tin/loại/phút); chat Toàn quyền đổi giờ ngủ hoặc chặn app, có nút Hoàn tác. Thẻ Telegram trong app điện thoại và máy tính: trạng thái, QR ghép đôi (t.me/<bot>?start=mã), từng chat, lịch sử 7 ngày. Chat lạ bị bỏ qua, chat mới ghép chỉ có quyền Điều khiển. Cần TV Setup 0.21.1; hướng dẫn từng bước trong trang Hướng dẫn.
- TV Home: Tùy chỉnh có hàng Telegram: hiện mã QR để ghép bot với điện thoại (kèm mã còn hiệu lực bao lâu và nút Mã mới); chưa có bot hoặc bot đang tắt thì hướng dẫn tạo bằng @BotFather và có mã QR tới trang web của TV Setup để dán token. Chưa có TV Setup (hoặc bản cũ) thì hàng vẫn hiện, nói cần TV Setup và mã Downloader.
- Tối ưu TV: gợi ý thêm 10 app quảng cáo / theo dõi / khuyến mãi từ danh sách cleanyourtv mới (hàng "Top Picks" của Philips, app trình diễn cửa hàng, app báo cáo khóa của Zeasn, cổng quảng cáo Zeasn, app quảng cáo Haier…); và không bao giờ tắt in ấn, nhận cast / chiếu màn hình, thiết lập từ điện thoại, TalkBack, đồng bộ lịch.
- TV Channels: VTV2 → VTV10, VTV5 Tây Nam Bộ, VTV5 Tây Nguyên hết bị mờ. Nguồn mới là trình phát miễn phí của VTVgo (của chính VTV, không cần tài khoản), có 2–4 máy chủ cho mỗi kênh; máy chủ nào không trả lời thì app tự dùng máy khác. Trước đây cả 12 link VTV của iptv-org đều chết: link FPT báo hết hạn token, máy chủ còn lại không trả lời.
- TV Channels: thêm nguồn VTVgo cho QPVN, ANTV, Hà Nội 1/2 và 28 đài địa phương (Nghệ An, Thanh Hóa, Đà Nẵng, Cần Thơ, Huế…). Phần lớn là nguồn dự phòng, đứng trước nguồn VieON hoặc iptv-org của cùng kênh, nên không có thẻ trùng; Lai Châu là kênh mới. Lý do không lấy thêm từ các app xem TV khác: kênh "nhiều" của chúng là link FPT đã chết, VTVprime có DRM, bóng đá và phim phát lại không chính chủ.
- TV Channels: kênh trong Yêu thích và nhóm tự tạo giờ có thêm các nguồn mới của chính kênh đó. Trước đây kênh chỉ giữ những link có lúc bấm lưu, nên nhóm "VTV" đã lưu vẫn mờ dù danh mục VTV đã có nguồn sống.
- TV Channels (Việt Nam): thêm 11 kênh nước ngoài đang phát được: thiếu nhi (Cartoon Network, PBS Kids, Moonbug Kids, Baby Shark TV, Kartoon Channel, Lego Channel), nhạc (Movie Music by Stingray), giải trí (E!, BBC America, AsianCrush, Asian Drama). Đã thử phát từng link; kênh nào chết thì không được thêm.
- TV Home: thẻ âm lịch không còn bị cắt dòng cuối ("tới Tết") vào ngày rằm, mùng 1 và Tết. Dòng "Hôm nay rằm" giờ nằm thành cột bên cạnh số ngày, thay vì đè lên trên.
- Tối ưu TV: không còn tắt app đang mở nguồn vào (HDMI) hay Cài đặt của TV, dù app đó có trong danh sách gợi ý. Trên vài TV Sony, tắt nhầm app này làm ô nguồn vào không mở được hoặc mất lối vào Cài đặt (theo cleanyourtv).
- TV Home: TV không có trang "Thông tin app" thì menu nhấn giữ không còn hiện mục này (trước đó bấm vào chỉ báo lỗi).
- Lịch mở app: một lịch giờ có nhiều khung giờ, mỗi khung có ngày và giờ riêng (ví dụ T2–T6 16:00–18:00, T7 và CN 08:00–22:00), tối đa 8 khung; nút ＋ Thêm khung giờ và ✕ để bỏ. App mở được khi đang nằm trong một khung bất kỳ, khung qua nửa đêm vẫn tính cho ngày bắt đầu. Lịch cũ tự đọc thành một khung. Lưu nhiều khung cần TV Setup mới; một khung thì TV Setup cũ vẫn nhận.
- Tab Ứng dụng: không cho dừng, tắt hay gỡ app đang mở Cài đặt hoặc nguồn vào của TV, kể cả app Cài đặt riêng của hãng không có trong danh sách tên. Tắt nhầm app Cài đặt có thể làm TV treo ở logo khi khởi động.
- Hướng dẫn bật ADB: box nhà mạng (FPT, Viettel…) không nên bấm Bản dựng 7 lần vì có thể bị đòi mật khẩu hoặc khóa máy; cài TV Setup trước để app mở thẳng Tùy chọn nhà phát triển.
- Tối ưu TV: thêm 17 app hướng dẫn, quảng cáo bật lên và thu thập dữ liệu của TCL, Sony, Skyworth, Xiaomi, Hisense, Amazon (từ danh sách mới của cleanyourtv); không bao giờ tắt các phần lõi Android mà thiếu chúng TV có thể không khởi động được.
- Danh sách app trên app điện thoại và máy tính (tab App, chọn app cho giới hạn, khóa PIN, lịch, cảnh, mở app trên TV): có cả app cài sẵn có ô trên màn hình chính như YouTube, Netflix, CH Play, Cài đặt; trước đây chỉ có app tự cài nên tìm YouTube không thấy.
- TV Home tự cập nhật xong thì TV Setup dịch sẵn lại ngay (trước đây phải chờ tới đêm): mở nhanh hơn ~20-30% trên box yếu (FPT: 457-1332 ms → ~410 ms).
- Chế độ trẻ em (tab Tự động, cần TV Setup mới): mọi app hỏi mã trừ các app bạn cho phép; Cài đặt TV cũng bị khóa. Mở khóa bằng PIN, mã Google Authenticator (TV tự chỉnh giờ lệch, báo khi giờ TV sai) hoặc nhờ bố mẹ qua Telegram. 8 mã dự phòng khi mất điện thoại. Bàn phím số xáo mỗi lần, nhập sai 5 lần phải chờ 1/5/15/60 phút, sai 3 lần báo Telegram. Mở tạm 30 phút / 1 giờ / hết hôm nay từ web, app hoặc Telegram (/unlock, /lock). Giới hạn tổng giờ xem TV mỗi ngày (/time, /more).
- Có PIN hoặc Google Authenticator thì màn hình chính và Quản lý của TV Setup trên TV cũng hỏi mã, trẻ không tự tắt khóa được.
- Khóa app bằng PIN: nếu Cài đặt TV chưa khóa, tab Tự động gợi ý "Khóa luôn Cài đặt TV" (trẻ có thể vào đó gỡ TV Setup hoặc chỉnh giờ).
- Màn nhập mã: 6 ô cho mã Google Authenticator, nhập sai báo ngay; mã dự phòng 8 số nhập qua nút "Dùng mã dự phòng".
- TV Setup: menu Tối ưu, Kết nối, Cập nhật có icon và dòng mô tả; công tắc bật/tắt hiện dấu tick hoặc vòng tròn ở cuối dòng thay cho chữ.
- Ảnh trên trang web và trong app được nén lại, mắt thường không thấy khác (nhẹ hơn 6%; `dev/optimize_images.py`); ảnh nền và ảnh launcher được ghim bằng hash nên giữ nguyên
- Hộp thoại TV chỉ có một nút (thông báo, chi tiết): mở ra là con trỏ D-pad đã nằm trên nút, bấm OK một lần là đóng.
- TV Home: khóa app không cần TV Setup: mã PIN 4 số tạo ngay trên TV (nhập hai lần), TV Home tự khóa mở app từ lưới, dock, phím gán (chặn mở từ nơi khác thì cần TV Setup); giới hạn mỗi ngày vẫn cần TV Setup. Cài TV Setup sau thì khóa tự chuyển sang. Màn mờ phía sau menu không còn nhấp nháy khi quay về từ app khác (Thông tin app).
- TV Home, Tùy chỉnh → Widget: mỗi thẻ có nút kiểu riêng (bấm OK đổi sang kiểu kế tiếp của thẻ đó: Kính / Tông màu, đồng hồ Cổ điển / Sáng / Tối giản / La Mã), thay cho công tắc "Kiểu thẻ" chung; bỏ dòng nhắc ⌃⌄.
- Giọng nói, nói gì cũng hiểu hơn: "ra màn hình chính", "mở tivi game", "mở tivi channel", "mở vtv3", "tắt youtube" (đóng app, cần ADB; không bao giờ đóng TV Setup / TV Home), mở cài đặt, lên xuống trái phải, OK, menu; cả tiếng Anh. Các câu nói giờ là danh sách có chữ ký trên trang web (docs/voice/phrases.json), thêm câu mới không cần cập nhật app; có bản đóng gói sẵn khi không có mạng.
- TV Home, Chủ đề: chủ đề có nền video (hoặc trang web chỉ là một video) có dấu ▶ ở góc ảnh xem trước, trên TV và trên trang cài đặt.
- Cập nhật: hết lượt hỏi GitHub (lỗi "GitHub HTTP 403" khi nhà có nhiều máy cùng kiểm tra) thì app đọc bản mới thẳng từ trang release, vẫn kiểm chữ ký như cũ.

**English**
- TV Home, 3 new things: a **Market** card (SJC bar and 9999 ring gold per tael, Vietcombank's USD/EUR/JPY/KRW/CNY/GBP rates, optional Bitcoin; as a card or a scrolling ticker; read straight from BTMC (or PNJ) / Vietcombank / Binance with no server in between, refreshed about every 20 minutes, and with no internet it keeps the last numbers with their update time), a **News** card (headlines and pictures from the RSS of VnExpress, Tuoi Tre, Thanh Nien, Dan Tri, VietnamNet; BBC, NPR, the Guardian and Al Jazeera on an English TV; add up to 5 RSS links of your own from the phone; OK opens a big-text reader with the picture, summary, source, time and an open-in-browser button where the TV has one) and a **weather map** (OK on the Weather card: Windy's map full screen at your city, with layers for rain / wind / temperature / clouds / PM2.5 and the next days beside it; Back closes). Where the data comes from is in the signed list `docs/home/feeds.json`, so a source can move without a new APK. The Weather and News cards can now be reached with the arrow keys (white ring).
- TV Home, Add to home screen: pinned shortcuts (VTV1...) now show in the list with a tick, press to unpin (or pin again); "+ Add" no longer offers a shortcut already on the grid. The "Live" badge is now "Widget". Quick keys: the "Open app at power-on" switch is gone; the "At power-on" slot decides (pick an app = on, clear = off), on the web page too.
- TV Home ready-made themes: better real photo backgrounds for 8 themes (lush Rice terraces, Sunset beach, Hong Kong night, Match day, Cinema, Lunar New Year, Kids, Bedtime), replacing the dry terraces, flat drawn scenes and blurry videos. Pictures from Wikimedia Commons (author + licence in `docs/home/wallpapers.json`), hosted on the project's site and also in the wallpaper gallery.
- TV Home, Customize → Quick keys: the same keypad as "Assign remote keys" (1-9, 0, the 4 colour keys, then Power-on and the keys the remote lacks); an assigned app shows its banner / icon large, a real number or colour key on the remote picks its tile; live tiles show their own icon.
- TV Home, Widget: each card that is on has ONE ⚙ button instead of the size and look buttons; it opens that card's own settings dialog (drawn from one shared schema, `HomeConfig.options`) with a live preview and the layout strip with this card framed; each change applies to the home screen at once. The clock has size, face (classic / minimal / roman) and theme (dark / light) independently; weather, system, lunar and air have size and card look. On TV Home and the web page. Old `wstyle` settings migrate to `wopt`.
- TV Home, fixed a crash when moving a tile (FPT box: "The specified child already has a parent"): a pinned shortcut sat in two lists and was added to the grid twice.
- TV Home: pinned shortcuts (VTV1...) have Move like apps, in one shared order with them; while moving, the screen scrolls to follow the carried tile (both ways, live tiles too).
- TV Channels: a channel pinned to Home has a crisper logo (a bitmap of the size the system allows, fit-centred; white logos get a dark card).
- TV Home, the "Keep watching" live tile redesigned for 3 m: big logo and channel name, one now-playing line with a thin progress bar; long-press on a live tile adds a row for the app behind it (name + icon, press to open).
- TV Home: the "Hidden apps" tile is now a ＋ Add tile: one panel with hidden apps (OK shows them again), live tiles, shortcuts and a way to pin a channel from TV Channels; the new item goes to the end of the grid, focused so it can be moved at once.
- TV Home, Customize → Background: the "Your photo or video from a phone" button is gone; a ＋ cell is now inside the "Your photos" grid (first cell, same size as the others; with no photo yet the grid is just that cell); OK opens the same QR as before.
- TV Home, Customize → Background (the TV Home app and the web page): while it rotates, the top shows "Rotating N backgrounds · every 6 hours · showing now: name", the wall on screen gets its own "Showing now" label (the check only means in the rotation) and the page opens on it; with rotation off there is a single mark.
- Anonymous stats (new, on by default): once a day each app sends the TV's brand, model, chip and Android version, the app's version, whether ADB / picture / Optimize TV worked, and a random ID, to learn which TVs work well. No IP address, serial number, TV name, installed apps or account. Turn it off in Settings → Send anonymous stats (the page, the Computer app, the TV) or Settings → Privacy (Phone app); off sends nothing at all.
- Web page, Setup tab: a new "Remote buttons" card holds the two switches "Hold 2 s to change input / open Settings" and "Mic button opens TV Remote's voice" (they sat in Health, two cards glued together); shorter descriptions (one On line, one Off line). Any slot holding several cards now spaces them by itself; the tests catch glued cards.
- TV Home, Customize panel: Look and Layout merged into one "Look" page (two sections: Display, App grid), on the TV and on the settings page; no setting lost.
- TV Home, lighter Web page background: a page that is only one video (a direct .mp4 / .webm / .m3u8 link, TV Remote's own loop page, or a page with exactly one video tag) is now played by the TV's own player (hardware, no browser); a real page still uses the WebView and also sleeps under a screensaver. The background picker notes that a web page costs the most memory and a video is lighter.
- TV Setup, mic button on the TV's remote (new, off by default): turn it on in the Health tab or in TV Setup and the mic button opens TV Remote's voice on the TV itself (live text and the action: keys, volume, open app, channel, timer, scenes) instead of Google Assistant. No recognizer or no network: the button stays as it was. Needs a newer TV Setup (and TV Setup Keys).
- TV Games: when TV Games is killed without warning (TV Setup's time limit, a task killer) the phone's pad now shows "TV Games was closed on the TV" after about 1.2 s (it used to say only "Reconnecting…", with a hint after 15 s), keeps retrying quietly and joins back within 3 s of TV Games reopening.
- Pool (TV Games): a potted ball now shrinks into the pocket with a ring and sparks in its colour; keys held in the arcade games (Sumo, Tanks...) no longer let go midway when the remote sends down/up pairs.
- Phone app, Quick talk (new): the remote's voice button. The first time you pick "Hold to talk (fast)" or "Tap, then talk (as before)", remembered; switch with the "Old way" chip, a long-press on the button, or Settings → Voice button. Hold the big button and speak, no dialog; see the live text and, ABOVE the finger, the list of things the sentence will do (keys, volume, open an app / channel, timer, scene) updating word by word; let go to send at once, slide away and let go to cancel. Uses the offline speech pack when the phone has it, asks for the microphone the first time with a reason, falls back to the old way if denied. The web page does not have it yet.
- Pool (TV Games): when it is not your turn, the phone pad shows "<name> to play" instead of a blank screen.
- Pool (TV Games): holding OK to charge the shot no longer resets to 0 when the remote sends repeated keys or a down/up pair while held (TV Remote over ADB, some physical remotes); the shot fires when OK is released.
- TV Karaoke (new app, first version 0.1.0, not in a release yet): the TV shows a QR, phones scan it to search songs (optional YouTube API key, public results otherwise) and fill one shared queue; the TV plays each song full screen with YouTube's official embedded player, and a video that refuses embedding is skipped with a note on the phones. No microphone yet: plug a Bluetooth/USB karaoke mic into the TV or speaker.

- TV Home: locking an app no longer needs TV Setup: the 4-digit PIN is made on the TV (typed twice), TV Home itself blocks opening the app from the grid, dock and assigned keys (other ways in need TV Setup); daily limits still need TV Setup. Install TV Setup later and the locks move to it. The dim behind the menu no longer flickers on coming back from another app (App info).- Health → History: "No network" shades only the time the network was really lost (a loss with no "back" line used to paint the whole chart red); the "Apps that stopped or froze" card has the same gap as the other cards.
- TV Home: a video or web page background still loading no longer shows the WebView's grey play button; a video theme shows its small picture (blurred) until the video plays.
- TV Home: hold OK on an app opens a grouped menu: On the home screen, Start & keys (open when the TV turns on, assign a remote key), Lock & limits (lock the app, a daily limit of 15-120 min, used today; asks TV Setup's parent PIN, shared with the Apps tab), Maintenance (force stop, clear cache, info, uninstall). Each group opens in the same panel (a Back row, remote Back returns to the main menu); the key page is drawn like the remote (number pad, 4 colour keys, the app on each key) and a number or colour key pressed on the real remote assigns it at once. Badges on tiles refresh at once. An older TV Setup only hides Lock & limits.
- TV Home hold-OK menu: toggles no longer close the panel (the row is redrawn, focus kept); Clear cache runs in the background with "Clearing…" and a cancel (Android 14 does not let anyone clear an app's cache remotely: the outside cache is cleaned, then it points to App info, instead of hanging); the parent PIN uses a digit pad like TV Setup's PIN screen, asked once when entering Lock & limits, and always says wrong code (tries left) / wait / no PIN set (TV Home never creates a PIN: set it from the phone or computer app); "Used today" opens a 7-day chart with a See details button (TV Setup → Health → History).
- TV Home Themes: each preview is a miniature of the real home screen (background, clock, cards, the app grid at the bottom, live widgets; no app names or greeting); ready themes show their photo, your saved themes keep a small picture of their background taken when saved.
- Sending an APK that clashes with a TV system app: an "Install as a separate app" button rewrites the file as `<package>.copy` (label gets " (2)"), signs it with this device's own key and installs it beside the built-in app; it is started and checked after 5 s, and if it closes the page says so with a Remove button. Not for .apks / .xapk files.
- TV Home: rename an app (hold OK on it → Rename, or TV Home → Layout → App names on the phone/computer); the new name shows when the tile is focused, like every app, to tell two apps with the same name apart, like two YouTubes.
- Installing an APK whose package is a built-in system app now says it is built into the TV and cannot be replaced or removed, and that a copy with another package name can go beside it (instead of the impossible "uninstall it first"). The wrong-chip message no longer says "usually armeabi-v7a", it names the TV's chip.
- Apps tab: a search also looks in the system apps; matches sit in a folded "System apps (N)" group under the list (opened when the normal list is empty), each row still showing its package.
- TV Home: 18 ready-made themes, each for one kind of viewer (Morning news, Photo frame, Gamer, Match day, Kids, Easy to read, Lunar New Year, Bedtime, Cinema...); a theme can set live tiles (Bedtime: the sleep timer first; Gamer: Clean RAM; Match day: Continue watching), added first with the person's own pins kept, skipped when the app is missing. Three themes use a web background: a Sa Pa photo and two videos (beach, night city) through `docs/home/loop.html` (Wikimedia Commons, CC0); Cinema no longer a flat black. The signed list has a `rev`: a site not yet deployed cannot overwrite a newer list packed in the app.
- Themes page (TV and web): the hint first, then "Your themes" (no header when there are none), the "Save the current look as a theme" button, then the ready-made ones; the first focus lands on the first item.
- TV Home: the app set to open when the TV turns on carries a small green power mark on its tile, so the setting is visible on the home screen.
- Removed "One heavy app mode" (Health): measured on a 1.8 GB TV, a leftover app held only ~40 MB and closing it made the next launch 7-8x slower (cold start 1216 ms vs 159 ms); Android frees memory by itself when needed. A TV that still stores the old setting ignores it.
- VIDAA is labelled "beta, not tested on a real TV" in the found-TV lists (web page and phone app) and the README tables.
- Apps tab: "Must keep" now marks only TV Setup (and TV Setup Keys), Tailscale, and TV Home while it is the home screen; TV Channels, TV Games and the Phone app are ordinary apps (stop, turn off, remove). The RAM cleaner still never closes TV Home.
- TV Home: a big clock beside two other big cards shows the short date ("Sun 25 Oct") instead of cutting the long one; Modern's clock is the small one, its face filling the card.
- TV Home: new theme "Modern" (first in the list: dark navy background, analog clock, big weather and lunar cards, greeting). The ready-made themes now come from the site's signed list (`docs/home/themes.json`), so adding or changing one needs no new app; the app keeps the last copy and a packed one for offline. The theme detail dialog (and one-button notices) opens with focus on OK: one press closes it.
- Phone app settings: switches (TV volume keys, Vibrate, TV keyboard, Check for updates) show a ring, a filled blue disc with a check while on, instead of a bare ✓ / ✗.
- TV dialogs with a single button (a notice, details): they open with the D-pad on the button, so one OK press closes them.
- Send to TV > Play music / other file: video and songs open in TV Setup's own player (picture shape kept with black bars, loops; OK = pause, left/right = 10 s, Back closes) instead of the TV's own player, which stretched a portrait video and played it once. An older TV Setup still uses the TV's player.
- TV Home: a "Watched" live tile (TV Setup): how long the TV's screen was on in apps today, in a ring (full at 8 h, amber from 6 h, red from 10 h), "Yest. …" under it; the same count as the usage card. Needs a newer TV Setup (an older one does not list it).
- TV Home themes: a look in use that is not saved is kept in a "Previous look" slot before a theme is applied; your themes have their own section; saving asks for a name (TV keyboard); hold OK on a theme (web: the ⓘ button) to see what it sets.
- TV Home wallpaper: sections Online, Your photos, Your videos, Scenes, Colours; video settings live in the Videos section and show only when there are videos.
- TV Home: closing the Telegram or Manage from phone box no longer makes the dim flicker.
- TV Home: after applying a theme, the Widget page's list matches its preview (it still showed the old widgets as on).
- TV Home: a wide small Lunar card puts "Tết in N days" on the right instead of two crowded lines.
- TV clipboard: an empty clipboard shows an empty box instead of "the TV did not answer".
- Air mouse (phone app): a small button at the foot of the scroll strip swaps sides for left-handed use (strip on the left, close button on the right); the choice is remembered.
- TV Home: the Telegram card says which TV Setup it needs and which one the TV has (it said "the latest version").
- TV Home: a heavy video background no longer comes out broken on a weak TV. On a BRAVIA, making a 1080p60 video light wrote 27 Mbps of broken frames (a green smear). Now the TV drops to 30 fps when its chip cannot do the rate, checks the file it made (bitrate and a test decode), and makes it again at 720p30 if it is bad.
- TV Home: "tonal" cards (Google TV style) for Weather, System, Lunar and Air quality: opaque warm fill, big figure, scalloped badge; pick it in Customize > Widgets ("Card look") or on the web page. New Air quality card (AQI + PM2.5 from Open-Meteo, same place as the weather). The lunar card names the next holiday and the days left (offline, solar and lunar holidays). The glass look stays the default.
- Infrared remote (phone app): holding a key is a real hold, as on the TV's remote. Holding OK used to send it once, so the TV opened the app instead of its menu. Every key but Power now keeps sending while held (NEC: its short repeat code every 108 ms, other protocols: the same frame at their own rate).
- TV Home: themes. 6 ready-made looks (Calm, Cinema, Daylight, Nature, Tech, Minimal) and "Save this look" (up to 12, named): one press switches the background and its rotation, the veil, the cards with their sizes and looks, columns and rows, focus, motion and clock. Apps, QR cards, keys and language are left alone. Kept on the TV; in Customize on the TV, the web page (Phone app, Computer app, TV web page) and the QR page. A theme keeps its photos / videos: deleting one a theme uses is refused.
- TV Home: the video background runs lighter and measures itself on the TV: a SurfaceView instead of a TextureView (emulator: host CPU 465% -> 290%, TV Home 5% -> 0-1%, 852 -> 14 frames drawn in 28 s), and 20 s after each start TV Home counts the frames really shown against the clip's rate plus its own CPU. The Background card shows one line ("Smooth · 30 fps · CPU 6%" / "Choppy: 14/30 fps — try 720p or 24 fps"); under 60% twice in a row and TV Home falls back to the still picture on its own (pick the video again to retry).
- TV Home: a video or animated GIF as the background (MP4 / WebM / GIF, 200 MB at most, up to 12 in the library): previewed in the TV's real shape, GIFs and heavy videos are made light on the TV (H.264, hardware-decoded), frame rate and size are your choice, optional sound and volume, paused while another app is open.
- TV Setup's launcher gallery opens faster: 2.5–3.6 s → ~0.4 s (emulator). The list shows at once, pictures load four at a time and fill in; the list and pictures are kept so later openings don't wait on the network; signed lists (launchers, games, channels, Downloader) fetch their signature in parallel and run the full signature check once per kept copy.
- TV Home's Bing wallpapers and the app icons in the phone app's "remove apps from several TVs" box load four at a time instead of one by one (8 pictures: 2.0 s to 0.4 s); the launcher gallery's pictures are decoded at the card's size, saving memory.
- TV Setup and TV Home: every remaining dialog (paired devices, unpair, remove TV Setup, forget ADB keys, Input picker, TV Home's update) now uses the shared look: an icon per row in the app's accent, details on a second line, one confirm sheet with Cancel focused for destructive ones.
- TV Setup: when a device asks to pair but the code screen cannot open (another app is in front), the code still shows as a line on the main screen; the Connection menu has a "Forget all ADB keys" row (asks first, then opens Developer options at the revoke-USB-debugging row, since an app cannot delete the keys itself); TV Home that crashes over and over (3 times in 60 s) opens the TV's Settings so the home app can be changed, instead of relaunching itself.
- Control the TV from Telegram: your own bot (made with @BotFather, token pasted in Settings on the TV's web page). Pair with a 6-digit code shown on the TV; commands /status /off /on /vol /key /open /scene /timer /say /shot /remote (a tappable keypad). Also /apps /usage /now /channel /type /scenes /bedtime /limits /schedule /alerts: the TV messages you when it turns on or off, an app is closed, bedtime starts, the sleep timer fires or a new device pairs (one per kind per minute); a Full chat can change bedtime or block an app, with an Undo button. The Telegram card in the phone and computer apps: status, pairing QR (t.me/<bot>?start=code), each chat, a 7-day history. Unknown chats are ignored, a newly paired chat gets Remote rights only. Needs TV Setup 0.21.1; step-by-step in the User guide.
- TV Home: Customize has a Telegram row: it shows the QR that pairs your bot with a phone (with the code's time left and a New code button); with no bot yet or the bot off it shows how to make one with @BotFather and a QR to TV Setup's web page on the TV, where the token is pasted. Without TV Setup (or an old one) the row still shows and says TV Setup is needed, with its Downloader code.
- Optimize TV: 10 more ad / tracking / promo apps suggested from the new cleanyourtv lists (Philips "Top Picks", the store demo app, Zeasn's key tracker and ad portal, Haier's promo app...); and printing, casting / screen mirroring receivers, set-up from phone, TalkBack and calendar sync are never turned off.
- TV Channels: VTV2 → VTV10, VTV5 Tây Nam Bộ and VTV5 Tây Nguyên are no longer greyed out. The new source is VTVgo's free player (VTV's own, no account needed), with 2–4 servers per channel; when a server does not answer, the next one is used. Before this, all 12 of iptv-org's VTV links were dead: the FPT links answered with an expired token and the other server did not answer at all.
- TV Channels: VTVgo sources for QPVN, ANTV, Hà Nội 1/2 and 28 local stations (Nghệ An, Thanh Hóa, Đà Nẵng, Cần Thơ, Huế…). Most are backups placed ahead of the same channel's VieON or iptv-org stream, so no card appears twice; Lai Châu is new. Why not more from other TV apps: their "many channels" are dead FPT links, VTVprime with DRM, and unofficial football and film restreams.
- TV Channels: channels in Favourites and in your own groups now also get that channel's newer sources. They used to keep only the links they had when saved, so a saved "VTV" group stayed greyed out while the VTV category had live sources.
- TV Channels (Vietnam): 11 more foreign channels that play: kids (Cartoon Network, PBS Kids, Moonbug Kids, Baby Shark TV, Kartoon Channel, Lego Channel), music (Movie Music by Stingray), entertainment (E!, BBC America, AsianCrush, Asian Drama). Each link was played first; dead ones were left out.
- TV Home: the lunar card no longer loses its last line ("to Tết") on full-moon, new-moon and Tết days. "Full moon today" now sits in a column beside the day counts instead of above them.
- Optimize TV: never turns off the app that opens the TV's inputs (HDMI) or its Settings, even when it is on the suggested list. On some Sony TVs turning it off left the input tiles dead or Settings unreachable (from cleanyourtv).
- TV Home: on a TV with no "App info" page the long-press menu no longer shows that entry (it only failed before).
- App schedule: a schedule can hold several time windows, each with its own days and hours (for example Mon–Fri 16:00–18:00, Sat and Sun 08:00–22:00), up to 8, with ＋ Add a time window and ✕ to remove. The app may open while the time is inside any window; a window past midnight still belongs to the day it starts on. Old schedules read as one window. Saving several windows needs a newer TV Setup; one window still works on older ones.
- Apps tab: an app that opens the TV's Settings or its inputs can no longer be stopped, turned off or removed, even a brand's own Settings app missing from the name lists. Losing Settings can leave a TV stuck at its boot logo.
- Turning ADB on: the steps now warn that internet-provider boxes (FPT, Viettel…) may ask for a password or lock up after the 7 presses on Build; install TV Setup first, it opens Developer options directly.
- Optimize TV: 17 more manual, promo pop-up and data-collection apps from TCL, Sony, Skyworth, Xiaomi, Hisense and Amazon (from the newer cleanyourtv lists); Android core parts a TV may not boot without are never turned off.
- App lists on the phone and computer apps (Apps tab, choosing an app for limits, PIN lock, schedule, scenes, open on the TV): the preinstalled apps with a home-screen tile (YouTube, Netflix, Play Store, Settings) are listed too; before, only installed apps were, so YouTube could not be found.
- After TV Home updates itself, TV Setup compiles it ahead again at once (before, only at night): ~20-30% faster start on slow boxes (FPT: 457-1332 ms → ~410 ms).
- Kids mode (Automation tab, needs the new TV Setup): every app asks for the code except the ones you allow; the TV's Settings is locked too. Unlock with the PIN, a Google Authenticator code (TV Setup corrects a wrong TV clock and warns about it) or by asking a parent on Telegram. 8 backup codes for a lost phone. The number pad is shuffled each time; 5 wrong tries wait 1/5/15/60 min, 3 wrong tries alert Telegram. Open for 30 min / 1 h / the rest of today from the web, the apps or Telegram (/unlock, /lock). A total daily TV time (/time, /more).
- With a PIN or Google Authenticator set, TV Setup's own main and Manage screens on the TV ask for the code too, so a child can't turn the lock off there.
- PIN app lock: when the TV's Settings isn't locked, the Automation tab offers "Lock the TV's Settings too" (a child could uninstall TV Setup there or change the clock).
- Code screen: 6 dots for the Google Authenticator code, a wrong one says so at once; an 8-digit backup code goes through the "Use a backup code" button.
- TV Setup: the Optimize, Connection and Update menus have icons and a second line; switches show a check or an empty ring at the end instead of words.
- Site and app pictures re-compressed without a visible change (6% fewer bytes; `dev/optimize_images.py`); the wallpapers and launcher pictures are pinned by hash and stay as they were
- TV Home, Customize → Widgets: each card has its own look button (OK steps to that card's next look: Glass / Tonal, the clock Classic / Light / Minimal / Roman), replacing the one shared "Card look" switch; the ⌃⌄ hint is gone.
- Voice understands more: "go to the home screen", "open tivi game", "open tivi channel", "open vtv3", "close youtube" (closes the app, needs ADB; never TV Setup / TV Home), open settings, up / down / left / right, OK, menu; in Vietnamese and English. The phrases are now a signed list on the site (docs/voice/phrases.json), so new ones arrive without an app update; a packed copy is the offline fallback.
- TV Home, Themes: a theme with a video background (or a web page that is only a video) shows ▶ in the corner of its preview, on the TV and on the settings page.
- Updates: when GitHub's API is out of asks ("GitHub HTTP 403", several devices at home checking), the apps read the latest release from its page instead, with the same signed checksums.


## 0.21.0 - 2026-10-24

Web 0.21.0 · app điện thoại 0.21.0 · app TV 0.21.0 · TV Home 0.8.0 · TV Channels 0.5.0 · TV Games 0.5.0

**Tiếng Việt**
- Quản lý trên TV: menu "…" của mỗi dòng (Ứng dụng, Tệp…) giờ giữ phím mũi tên bên trong menu; Back chỉ đóng menu và trả tiêu điểm về nút "…" (trước đó Back nhảy lên thanh tab, phải Back thêm lần nữa mới thoát). Hộp thoại Tối ưu TV: vòng tiêu điểm của nút Chạy tối ưu / Hủy không còn bị cắt ở mép dưới, đầu hộp thoại không còn lộ dải nội dung phía trên.
- TV Setup, Quản lý trên TV: mở nhanh hơn khoảng 1 giây (trên FPT: hiện "đã kết nối" sau 3,7 s thay vì 4,7–5,3 s).
- TV Games: dòng nhỏ dưới game đang chọn (số người · thể loại · hệ máy) không còn bị cắt "W…": ô hẹp thì bỏ hệ máy.
- TV Games, thử giao diện bằng phím điều khiển: ô tìm kiếm không còn "nhảy" xuống lưới game khi bấm Phải ở cuối hàng đầu; thẻ Tạm dừng khi chơi game retro thấp lại (nút 50dp thay 56dp: thẻ cao 483 thay vì 519 trên 540dp, lề 28dp thay vì 11dp, trước đây gần chạm mép màn hình).
- Quản lý trên TV (và cả web trên máy tính, điện thoại): thanh tab dính không còn cắt mất mép dưới của thẻ tên TV (bóng nền dày 17px trong khi khoảng cách giữa hai thẻ chỉ 14px); bấm Lên từ nội dung đi vào thanh tab thay vì nhảy qua nó tới nút Cài đặt; đóng hộp Cài đặt (Back) trả focus về nút Cài đặt thay vì thanh tab; hàng "Bảo vệ màn hình" xếp thời gian hiện tại đúng thứ tự (10 phút nằm giữa Tắt và 15 phút) thay vì cuối hàng.
- TV Channels: hàng của bạn (Yêu thích, nhóm tự tạo) có biểu tượng ⭐ / 📁 trước tên, để nhóm tên "VTV" không trông như hạng mục VTV bị lặp.
- TV Home, trang Widget: khi chưa bật widget nào, khung "Kết quả" ghi rõ là trống và bật ở dưới, thay vì một tiêu đề trên khoảng trống.
- TV Home, trang cài đặt (Quản lý từ điện thoại, và trang TV Home trong app điện thoại, app máy tính, web của TV): chia 7 nhóm giống trên TV (Hình nền, Giao diện, Bố cục, Widget, Hệ thống, Phím & khởi động, Ngôn ngữ), mỗi dòng có tóm tắt cài đặt đang dùng, bấm vào mới mở trang của nhóm đó; vừa màn hình điện thoại. Bỏ mục "Ứng dụng yêu thích" (TV Home giờ là lưới, không còn dock).
- TV Channels, Việt Nam: thêm kênh nước ngoài nổi tiếng ở Việt Nam vào đúng danh mục khi iptv-org có luồng miễn phí và mở được: Thiếu nhi (Cartoon Network Asia, Cartoonito Asia, Boomerang, BabyTV, Nick Jr., Nickelodeon, Nicktoons, Disney Junior), danh mục mới **Khám phá** (National Geographic, Nat Geo Wild, Animal Planet, Discovery Channel, Discovery World, TLC, History Asia), Phim truyện (HBO, HBO Hits, Cinemax, Star Movies), Thể thao (ESPN, ESPN 2, Fox Sports 1/2), Âm nhạc (MTV, MTV Live), Tin tức và Quốc tế (BBC News, CNN, CNN International, Euronews, DW, France 24, NHK World, Arirang, Bloomberg, CNA). Lý do trước đây không thấy Cartoon Network: màn Việt Nam chỉ đọc danh sách kênh của Việt Nam, nên luật danh mục không có kênh nước ngoài nào để xếp. Giờ file danh mục có mục `also` (id kênh iptv-org của nước khác); không cần sửa app khi thêm bớt kênh. Không có luồng miễn phí mở được: Disney Channel, AXN, HBO Asia, CBeebies, BBC World News. Danh sách này cũng hiện trên trang web quản lý kênh.
- TV Channels: hết hai hàng danh mục trùng tên. App gộp các danh mục cùng id hoặc cùng tên (trong app TV lẫn trang web); hàng "VTVcab" chứa kênh ON nên đổi tên thành "VTVcab (ON)" cho khỏi tưởng là VTV thứ hai.
- TV Home: thứ tự app sửa trên một lưới giống TV: kéo thả (điện thoại: giữ một chút rồi kéo) hoặc bấm ô rồi bấm chỗ đặt; TV chỉ đổi khi bấm **Lưu thứ tự** (một lần ghi), **Huỷ** trả lại như cũ.
- TV Home: đóng màn QR "Quản lý từ điện thoại" trên TV không còn ngắt điện thoại đang cài đặt (mã QR cũ thì hết dùng được; phiên tự hết sau 10 phút không dùng).
- TV Home, hình nền là trang web: bấm ô "Trang web" mở hộp nhập địa chỉ và thử luôn: TV tự mở thử rồi báo mở được (kèm tiêu đề trang) hoặc lý do: sai địa chỉ, không có máy tên đó, máy tắt server, quá lâu, lỗi HTTPS, trang lỗi 404…, là tệp chứ không phải trang.
- TV Channels mở lần đầu hiện danh sách sau ~0,2 giây thay vì ~2,3 giây (máy ảo; TV yếu trước đây gần 5 giây): hiện ngay kênh của iptv-org, còn kênh từ nhà cung cấp (VieON, TV360), danh mục và tên nước tải song song ở phía sau rồi cập nhật tại chỗ, ô đang chọn giữ nguyên. Trong lúc tải có thanh tiến độ và dòng chữ "Đang tải danh sách kênh… 42%" (có % khi biết dung lượng), rồi "Đang đọc danh sách kênh…".
- TV Home cuộn mượt hơn khi kéo xuống các hàng app bên dưới (đồng hồ và widget trôi ra khỏi màn hình). Mỗi ô app lúc đứng yên được giữ sẵn thành ảnh, cuộn chỉ việc dán lại thay vì vẽ lại cả ô với góc bo. Trên FPT (có phủ tối 25%): GPU mỗi khung hình từ 17 ms (p90 38) còn 13 ms (p90 17), số lần bấm bị khựng từ 3–10/8 còn 1/8. TV Channels và TV Games dùng chung ô này nên cũng nhẹ hơn. Lớp phủ tối của TV Setup trên TV giờ đúng bằng màn hình (trước là 3840×3840, 59 MB).
- TV Games: phòng chờ làm lại: mã QR to bên trái (~614px ở 1080p) kèm "Quét để chơi" và địa chỉ; bên phải là tên game, thẻ người chơi gọn, nút "OK Bắt đầu" chỉ nổi khi đủ người, thiếu thì báo "Cần thêm N người". Mở phòng chờ game ROM nhẹ hơn ~15 lần CPU (máy ảo: 589 → 38 tick): game không còn vẽ mỗi khung hình khi đang chờ. Đổi số cột không dựng lại lưới (215 → ~40 tick). Nút dạng pill trên TV chỉ đổi màu khi focus, không phóng to.
- TV Channels: nước nào có danh mục dựng sẵn (hiện là Việt Nam: VTV, HTV, VTVcab, SCTV, VTC, Địa phương, Thể thao, Phim truyện, Thiếu nhi, Âm nhạc, Giải trí, Tin tức, Quốc tế) thì màn chính là các hàng kênh theo danh mục; tìm kiếm, nhóm, playlist, quốc gia nằm trong nút ⋯. Trang web trên điện thoại và máy tính cũng vậy. Danh mục là file `docs/channels/categories/<mã nước>.json`, thêm nước mới không cần bản app mới.
- Game web: Tỷ phú chuộc đất tính đúng (1400 → 770, trước là 771); bot Caro không còn đi vào ô đã có quân và luôn đi nước thắng trước khi chặn. Thêm test thử ngẫu nhiên cho 8 bộ luật.
- Trang web (TV Setup, App điện thoại, App máy tính) gửi file nén gzip: lần mở đầu sau mỗi bản cập nhật tải ~0,41 MB thay vì 1,23 MB.
- TV Games có mã Downloader riêng: **2294968** (luôn trỏ tới bản mới nhất), ghi trong README, trang giới thiệu và danh sách mã có chữ ký.
- Lịch mở app (⏰ Tự động → 📅 Lịch mở app): đặt cho từng app các ngày trong tuần và khung giờ được mở (ví dụ thứ Hai đến thứ Sáu, 16:00 đến 18:00), có thể kèm số phút tối đa trong khung giờ, hoặc chặn hẳn. Ngoài giờ app bị đóng và TV hiện thông báo; trong giờ không hỏi PIN (app đã khóa PIN vẫn hỏi). Chạy ngay trên TV; cần TV Setup bản mới.
- Google TV không cho tắt riêng màn hình Home của trình cài đặt ban đầu (setupwraith): giờ tắt cả app đó như cleanyourtv, nên đổi launcher được trên các TV trước đây luôn bị trả về. Chỉ làm khi mạng Wi-Fi đã lưu không thuộc app đó (không thì TV mất mạng); nếu thuộc, TV Setup giữ nguyên và chỉ cách: Quên mạng rồi kết nối lại. Chromecast và Google TV Streamer giữ nguyên để cast vẫn chạy.
- Remote: hàng dưới D-pad đổi thành Ứng dụng · Quay lại · Home · Cài đặt, Home và Quay lại nằm giữa, tay trái hay tay phải đều dễ bấm.
- TV Home: mở app không còn màn đen. Logo app trượt vào giữa màn hình và nhấp nháy cho tới khi app hiện. Hết lỗi app chậm mở bị "mất zoom", lộ Home một lúc rồi mới vào. TV Setup chỉ tự cập nhật TV Channels / TV Games khi TV đang tắt màn hình (standby), không còn đá bạn ra khỏi app vừa mở.
- TV Home mượt hơn trên TV yếu khi mở và thoát app: app được mở sớm hơn, logo nhấp nháy không còn làm chậm app đang mở; khi quay về, Home hiện lại bằng hiệu ứng mờ dần của hệ thống thay cho hiệu ứng thu nhỏ hay bị giật hoặc mất hẳn.
- TV Home: "Thêm vào màn hình chính" và "Phím nhanh" lướt mượt hơn. Hai màn này giờ là một trang nền đặc, ô được chọn có viền xanh thay cho tấm kính lướt, không còn làm mờ Home phía sau. Trên emulator số khung hình trễ giảm từ 14-26% xuống 6-11%.
- Sửa lỗi app điện thoại báo lỗi (NetworkOnMainThreadException) khi đóng hình TV: việc đóng kết nối ADB bảo mật giờ chạy ở luồng nền. Hướng dẫn bật ADB thêm đường cho Chromecast với Google TV (Hệ thống → Giới thiệu → Bản dựng Android TV OS → Tùy chọn nhà phát triển → Gỡ lỗi USB). Mọi chỗ hướng dẫn bật ADB trong app, trang web và README giờ ghi cả đường của Google TV (Hệ thống thay cho Tùy chọn thiết bị).
- Trò chơi web (TV Games): mọi game giờ có âm thanh riêng cho sự kiện của nó, ngắn và nhỏ: đặt quân/rút bài/đánh bài, xúc xắc, nhặt đồ, đúng/sai, đến lượt, thắng/thua... Cả bộ nằm trong một file dùng chung (`_lib/sfx.js`, tạo âm bằng WebAudio, không có file âm thanh), mỗi âm có khoảng nghỉ tối thiểu nên nhiều va chạm cùng lúc chỉ kêu một tiếng, không làm TV yếu bị giật. Thêm `?mute` vào địa chỉ để tắt.
- TV Home: bảng Tùy chỉnh mở nhanh hơn khoảng 2,5 lần trên TV yếu (FPT: từ 0,9–1,6 giây còn 0,33–0,57 giây). Mỗi trang chỉ dựng khi cần, đồng hồ kim bỏ kim giây và chỉ vẽ lại mỗi phút (trước đó vẽ lại Home 30 lần/giây). Bảng hẹp hơn (460 dp), che ít Home hơn; tên dài xuống 2 dòng thay vì bị cắt; thêm khoảng cách giữa "Ảnh của bạn từ điện thoại" và "Phủ tối hình nền".
- TV Home: bỏ dòng chú thích cuối bảng Tùy chỉnh ("Ứng dụng yêu thích, ứng dụng ẩn…: trên điện thoại hoặc máy tính"). "Quản lý từ điện thoại" ngay trên đã làm được những việc đó, nên dòng mô tả của nó giờ ghi rõ: app yêu thích, app ẩn, ảnh và mọi cài đặt.
- TV Home: bảng Tùy chỉnh được dựng sẵn khi Home rảnh, bấm là trượt vào ngay (FPT: từ ~0,47 giây còn ~0,2 giây).
- TV Home: Ngôn ngữ trong Tùy chỉnh là danh sách (Theo TV, Tiếng Việt, English), dấu ✓ ở ngôn ngữ đang dùng; đổi xong bảng mở lại đúng trang Ngôn ngữ thay vì phải vào lại từ đầu.
- TV Home: "Ảnh của bạn từ điện thoại" và "Phủ tối hình nền" lên đầu trang Hình nền.
- TV Home: màn "Trang web làm hình nền" và "Quản lý từ điện thoại" chia 2 cột, mã QR to hơn nhiều (FPT: 100 → ~250 dp), dễ quét. Nút Đóng không còn bị mất chữ trên TV màn thấp.
- TV Channels, TV Games: hộp thoại dài (danh sách nhóm, ngôn ngữ…) cuộn được, nút cuối không còn bị ép mất chữ.
- TV Home: menu Cài đặt/Nguồn ở thanh trên nằm sát thanh và làm tối Home rõ hơn. Bảng Tùy chỉnh làm tối y như vậy (mở từ menu không còn chớp sáng); các trang xem trước trên Home (Hình nền, Giao diện, Widget) bỏ tối để thấy đúng thay đổi.
- TV Home: các trang Tùy chỉnh để mỗi mục một hàng (2 cột làm tên dài xuống dòng, hai ô lệch nhau). Trang Widget đưa phần Kết quả lên đầu. Rút gọn các dòng hướng dẫn dài (đổi chỗ/cỡ thẻ, Màn hình chính, Phím nhanh, Thêm vào màn hình chính).
- TV Home: "Thêm vào màn hình chính" và "Phím nhanh" mở ra là thấy danh sách app, không focus vào ô tìm kiếm và không có bàn phím che. Ô nhập chữ ở các app TV tự đóng bàn phím khi focus rời đi.
- TV Home: "Thêm vào màn hình chính" mở nhanh hơn (FPT: 3 hàng đầu hiện sau ~0,25–0,3 giây, trước là 0,75–1 giây), có dòng "Đang tải ứng dụng…" trong lúc chờ, danh sách kéo tới đáy màn hình (trước bị hụt một khoảng). Đọc cài đặt nhanh hơn ~100 lần (FPT: ~14 ms còn ~0,1 ms mỗi lần), mọi màn đọc danh sách app đều nhẹ hơn. "Phím nhanh": hai nút ghi rõ trạng thái ("Phím nhanh: Tắt", "Mở app khi bật TV: Bật"), nút phóng to khi chọn không còn bị cắt, mở ra là ở phím 1.
- TV Home: "Thêm vào màn hình chính", "Khi bật TV" và chọn app cho phím dùng đúng số cột của Home, hàng thẳng (trước có hàng hụt một ô), tên app hiện dưới ô được chọn không bị hàng dưới che. Ẩn app hoặc bỏ ô trực tiếp khỏi lưới: focus sang ô liền kề thay vì nhảy về đầu Home. Bật/tắt "Phím nhanh", "Mở app khi bật TV" giữ focus trên nút. Ô "Hẹn giờ tắt" (cần TV Setup mới): mỗi lần bấm thêm 15 phút, tới 120 phút thì tắt; chữ nhỏ lại.
- TV Home: trong bảng Tùy chỉnh, "Thêm vào màn hình chính" và "Phím nhanh", mục được chọn chỉ sáng nền và có viền, không phóng to nữa. Trên FPT, 24 lần di chuyển tốn ~0,7–1,2 giây CPU thay vì 5,3–8,4 giây, và vẽ ~30 frame thay vì 530–610. Nhãn "Đã ẩn" mất ngay khi hiện lại app.
- TV Home: quét mã QR "Quản lý từ điện thoại" không còn ra trang chỉ có chữ "401". Ứng dụng camera hoặc trình quét QR tự mở link trước (để xem trước) nên dùng mất mã, vì trước đây mỗi mã chỉ dùng được 1 lần. Giờ mã dùng được nhiều lần trong lúc màn QR còn mở, tối đa 8 phiên. Mã đã hết hạn thì hiện trang hướng dẫn quét lại.
- TV Home: quét QR bằng camera hoặc Google Lens giờ vào được trang quản lý. Trước đây link mở từ app khác bị trình duyệt coi là từ trang ngoài, nên không gửi cookie đăng nhập (SameSite=Strict) và trang báo mã hết hạn. Giờ dùng SameSite=Lax; lệnh thay đổi vẫn cần header riêng.
- TV Home: vào Tùy chỉnh → Hình nền, focus đặt ở nút đầu trang thay vì nhảy xuống ảnh nền đang dùng. Bảng Tùy chỉnh trượt ra nhanh hơn (130 ms thay vì 260 ms, trang con 120 ms thay vì 220 ms). Bấm ô widget (như hẹn giờ tắt) không còn làm hình nền, widget và danh sách app chờ tới 14 giây.
- TV Games: chơi nhiều điện thoại mượt hơn, iPhone hết rớt kết nối.
  - Mỗi gói tin gửi đi trong 1 lần ghi thay vì 3–4 lần.
  - Mỗi điện thoại có luồng gửi riêng: một máy bị đứng không còn làm máy khác chờ.
  - TV giữ Wi-Fi luôn thức trong lúc chơi.
  - iPhone mở lại màn hình hoặc quay lại app thì giữ kết nối, không còn tự ngắt.
  - Android và iPhone dùng chung một địa chỉ IP (qua repeater hay điểm phát) không còn đá nhau ra.
- Desktop: mở trang bằng link có mã từ app khác không còn bị từ chối (cookie SameSite=Lax).
- Lõi: đóng socket bị bỏ quên khi kết nối Android TV thất bại. Trang điều khiển không vẽ lại khi tab bị ẩn.
- Game web:
  - Mọi game hành động có tiếng tích tắc đếm ngược, thẻ tên màu từng người chơi, và chữ to hơn.
  - Điện thoại rớt giữa ván thì CPU chơi thay, quay lại thì lấy lại ghế.
  - Tia lửa của balloons, moles, slice không còn đứng yên trên màn.
  - Âm thanh tạm dừng khi trang bị ẩn.
  - Bida không vẽ liên tục khi bàn đứng yên.
  - Caro, Mèo nổ: người rời ván không còn làm game đứng.
  - Quiz trộn câu hỏi đều hơn.
  - Tỷ phú: tên ô không tràn chữ, và ván kết thúc khi không còn người thật.
- TV Games, gõ vào ô tìm game: không còn giật theo từng phím. Trước đây mỗi phím dựng lại toàn bộ ô game (~2,6 ms/ô trên máy ảo, 19 ô = 50 ms, TV yếu gấp nhiều lần); nay chờ 200 ms sau phím cuối (gõ 5 phím nhanh = 1 lần dựng thay vì 5) và dùng lại ô đã dựng (19 ô: 13 ms). Menu giữ OK: ẩn gợi ý / xoá game / gỡ game không còn làm mất focus (nhảy lên đầu trang, phải bấm phím mới có focus), focus chuyển sang ô kế bên.

**English**
- Manage on the TV: the "..." menu on each row (Apps, Files...) now keeps the arrow keys inside it; Back only closes the menu and returns the focus to the "..." button (before, Back jumped up to the tabs and one more Back was needed to leave). Optimize TV dialog: the focus ring of Optimize / Cancel is no longer cut at the bottom edge, and the dialog's head no longer shows a strip of content above it.
- TV Setup, Manage on the TV: opens about 1 s sooner (on an FPT box "connected" shows after 3.7 s, was 4.7–5.3 s).
- TV Games: the line under the chosen game (players · genre · system) is no longer cut to "W…": a narrow tile drops the system.
- TV Games, D-pad pass: the search field no longer jumps down to the game grid on Right at the end of the first row; the game's Paused card is shorter (50 dp buttons instead of 56: 483 dp tall instead of 519 on a 540 dp screen, 28 dp margins instead of 11, it nearly touched the screen edge).
- Manage on the TV (and the page on computer and phone): the sticky tab bar no longer cuts the bottom edge of the TV-name card (its backing shadow reached 17px up, the gap between the two cards is 14px); Up from the content enters the tab bar instead of skipping it to the Settings button; closing Settings with Back returns the focus to the Settings button instead of the tab bar; the Screensaver row puts the current time in order (10 min between Off and 15 min) instead of last.
- TV Channels: your own rows (Favourites, your groups) carry a ⭐ / 📁 before their name, so a group named "VTV" no longer looks like the VTV category twice.
- TV Home, Widgets page: with no widget on, the "Result" frame says so and where to turn one on, instead of a title over nothing.
- TV Home's settings page (Manage from phone, and the TV Home page of the phone app, the computer app and the TV web page): seven groups as on the TV (Background, Look, Layout, Widgets, System, Keys & startup, Language), each row summing up what is set, its page opened on press; fits a phone screen. "Favourite apps" is gone (TV Home is a grid now, no dock).
- TV Channels, Vietnam: popular foreign channels now show in the matching category when iptv-org has a free stream that opens: Kids (Cartoon Network Asia, Cartoonito Asia, Boomerang, BabyTV, Nick Jr., Nickelodeon, Nicktoons, Disney Junior), a new **Documentary** category (National Geographic, Nat Geo Wild, Animal Planet, Discovery Channel, Discovery World, TLC, History Asia), Movies (HBO, HBO Hits, Cinemax, Star Movies), Sports (ESPN, ESPN 2, Fox Sports 1/2), Music (MTV, MTV Live), News and International (BBC News, CNN, CNN International, Euronews, DW, France 24, NHK World, Arirang, Bloomberg, CNA). Why Cartoon Network was missing: the Vietnam screen only read Vietnam's channel list, so the category rules had no foreign channel to place. The categories file now has an `also` entry (iptv-org ids of other countries' channels); adding or removing a channel needs no app update. No free stream that opens: Disney Channel, AXN, HBO Asia, CBeebies, BBC World News. The same channels show on the channel manager web page.
- TV Channels: two categories with one title can no longer show. The app joins categories with the same id or title (TV app and web page alike); the "VTVcab" row holds ON channels, so it is now titled "VTVcab (ON)" to not read as a second VTV.
- TV Home: the app order is edited on a grid like the TV's: drag (on a phone: hold, then drag) or press a tile and then its place; the TV changes only on **Save order** (one write), **Cancel** puts it back.
- TV Home: closing the "Manage from phone" QR screen on the TV no longer cuts off the phone that is setting it up (the old QR stops working; the session still ends after 10 idle minutes).
- TV Home, a web page as the background: the Web page tile opens a box for the address and tries it: the TV opens it itself and says it works (with the page's title) or why not: a bad address, no computer by that name, nothing answering on that port, too slow, an HTTPS error, error 404…, a file rather than a page.
- TV Channels shows its list on the first open after ~0.2 s instead of ~2.3 s (emulator; a slow TV took almost 5 s): iptv-org's channels appear at once, while the providers' channels (VieON, TV360), the categories and the country name load in parallel behind and update in place, the focused card kept. While it loads there is a progress bar and a line such as "Downloading the channel list… 42%" (a percentage when the size is known), then "Reading the channel list…".
- TV Home scrolls smoothly down to the lower rows of apps (the clock and widgets moving off screen). A tile at rest is kept as a texture, so a scroll pastes it instead of drawing it again through its rounded corners. On the FPT box (with a 25% tint): GPU per frame 17 ms (p90 38) → 13 ms (p90 17), presses with a held frame 3–10 in 8 → 1 in 8. TV Channels and TV Games share the tile and get lighter too. TV Setup's screen tint is now exactly the screen on a TV (it was 3840×3840, 59 MB).
- TV Games: a new lobby: a big QR on the left (~614 px at 1080p) with "Scan to play" and the address; on the right the game, compact player chips, and "OK Start" lit only with enough players, else "N more needed". Opening a ROM's lobby takes ~15x less CPU (emulator: 589 → 38 ticks): the game no longer draws every frame while waiting. Changing the column count no longer rebuilds the grid (215 → ~40 ticks). TV pills change colour on focus instead of growing.
- TV Channels: a country with ready-made categories (now Vietnam: VTV, HTV, VTVcab, SCTV, VTC, local, sports, movies, kids, music, entertainment, news, international) opens on rows of channels by category; search, groups, playlists and country sit behind ⋯. The phone and computer page do the same. Categories are `docs/channels/categories/<cc>.json`: a new country needs no new app.
- Web games: Ty phu redeems at the right price (1400 → 770, was 771); the Caro bot never picks a taken cell and takes its own five before blocking. Seeded fuzz tests for 8 rule engines.
- The web page (TV Setup, Phone app, Computer app) is sent gzipped: the first load after each update downloads ~0.41 MB instead of 1.23 MB.
- App schedule (⏰ Automation → 📅 App schedule): give an app the days of the week and the window of the day it may open (say Monday to Friday, 16:00 to 18:00), optionally with a cap on minutes inside the window, or block it entirely. Outside the window the app is closed and the TV says why; inside it no PIN is asked (an app that also has a PIN lock still asks). Runs on the TV itself; needs a recent TV Setup.
- TV Games now has its own Downloader code: **2294968** (always the latest release), listed in the READMEs, the tour page and the signed code list.
- Google TV won't turn off just the Home screen of its first-run setup app (setupwraith): the whole app now goes off, as cleanyourtv does, so a new launcher sticks on TVs where it was always put back. Only when no saved Wi-Fi network belongs to that app (it would take the TV offline); otherwise TV Setup changes nothing and says how: forget the network and join it again. A Chromecast or Google TV Streamer is left as is so casting keeps working.
- Remote: the row under the D-pad is now Apps · Back · Home · Settings, with Home and Back in the middle, easy to reach with either thumb.
- TV Home: no more black screen when opening an app: the app's logo glides to the middle and pulses until the app shows; a slow app no longer loses its zoom and flashes Home first. TV Setup updates TV Channels / TV Games only while the TV is in standby, so an app you just opened is no longer closed under you.
- TV Home is smoother on weak TVs when opening and leaving an app: the app starts sooner, the pulsing logo no longer slows the app it waits for, and coming back Home now uses the system's crossfade instead of a shrink that stuttered or never showed.
- TV Home: "Add to home screen" and "Quick keys" move more smoothly: they are now a solid page, the chosen tile has a blue ring instead of the gliding glass, and Home is no longer dimmed behind them. On the emulator, late frames went from 14-26% to 6-11%.
- Fixed the phone app showing an error (NetworkOnMainThreadException) when closing the TV picture: closing the secure ADB connection now runs on a background thread. The ADB how-to adds the Chromecast with Google TV path (System → About → Android TV OS build → Developer options → USB debugging). Every ADB how-to in the apps, the site and the READMEs now gives the Google TV path too (System instead of Device Preferences).
- Web games (TV Games): every game now has short, quiet sounds for its own events: placing a piece, drawing or playing a card, dice, pickups, right/wrong answers, your turn, win/lose... The whole set lives in one shared file (`_lib/sfx.js`, synthesised with WebAudio, no audio files); each sound has a minimum gap so many collisions at once make one sound and weak TVs don't stutter. Add `?mute` to the address to silence it.
- TV Home: the Customize panel opens about 2.5× faster on weak TVs (FPT box: 0.9–1.6 s down to 0.33–0.57 s). Each page is built when needed, and the analog clock drops its second hand and redraws once a minute (it redrew Home 30 times a second). The panel is narrower (460 dp) and hides less of Home; long names wrap to 2 lines instead of being cut; "Your photo from a phone" and "Dim the background" no longer touch.
- TV Home: the note at the foot of Customize ("Favourites, hidden apps and more pictures: on the phone or computer") is gone. "Manage from phone" right above already does all of that, and its line now says so: favourites, hidden apps, photos and every setting.
- TV Home: the Customize panel is built ahead while Home is idle, so it slides in right away (FPT box: ~0.47 s down to ~0.2 s).
- TV Home: Language in Customize is a list (Same as the TV, Tiếng Việt, English) with a ✓ on the one in use; after a change the panel reopens on Language instead of from the top.
- TV Home: "Your photo from a phone" and "Dim the background" moved to the top of the Background page.
- TV Home: the "Web page as the background" and "Manage from phone" screens are in two columns with a much bigger QR (FPT box: 100 → ~250 dp), easier to scan. The Close button no longer loses its word on short TVs.
- TV Channels, TV Games: long dialogs (groups, languages…) scroll; the last button is no longer squashed.
- TV Home: the Settings/Power menus of the top bar sit right under it and dim Home more. Customize dims the same (no flash of light when opened from the menu); its pages that preview on Home (Background, Look, Widgets) lift the dim so the change is seen as it is.
- TV Home: Customize pages put one item per row (two columns wrapped long names and left the pair uneven). The Widgets page shows its Result first. Long hints cut short (moving / sizing cards, Home screen, quick keys, add to home screen).
- TV Home: "Add to home screen" and "Quick keys" open on the app list instead of the search, with no keyboard over it. The TV apps' text fields close the keyboard when the focus leaves them.
- TV Home: "Add to home screen" opens faster (FPT box: the first three rows show after ~0.25–0.3 s, it was 0.75–1 s), shows "Loading apps…" while it waits, and its list reaches the bottom of the screen (it stopped short). Settings are read ~100× faster (FPT box: ~14 ms to ~0.1 ms a read), so every screen that reads the app lists is lighter. "Quick keys": the two buttons say their state ("Quick keys: Off", "Open an app when the TV turns on: On"), a focused button grows without being cut, and the screen opens on key 1.
- TV Home: "Add to home screen", "When the TV turns on" and a key's app choice use Home's own column count, rows line up (one row was a tile short), and a focused tile's name is no longer hidden under the next row. Hiding an app or taking a live tile off the grid moves focus to the tile next to it instead of the top of Home. Switching "Quick keys" or "Open an app when the TV turns on" keeps the focus on that button. The "Sleep timer" tile (needs a recent TV Setup): each press adds 15 min, past 120 min it turns off; smaller text.
- TV Home: in Customize, "Add to home screen" and "Quick keys" the focused item is a lighter background and a ring, no longer grown. On the FPT box 24 moves cost ~0.7–1.2 s of CPU instead of 5.3–8.4 s and draw ~30 frames instead of 530–610. "Hidden" goes away as soon as an app is shown again.
- TV Home: scanning the "Manage from phone" QR no longer gives a page that only says "401". The camera or QR app opened the address first (a preview) and used up the one-time key. The key now works while its QR is on screen, up to 8 sessions. An expired key shows a page saying to scan again.
- TV Home: scanning the QR with the camera or Google Lens now opens the manage page. A link opened from another app is cross-site to the browser, so it left off the SameSite=Strict login cookie and the page said the code had expired. Now SameSite=Lax; changes still need the custom header.
- TV Home: Customize → Background now focuses the first button of the page, not the background in use further down. The Customize panel slides in faster (130 ms instead of 260 ms, pages 120 ms instead of 220 ms). Pressing a live tile (such as the sleep timer) no longer holds up the wallpaper, widgets and app list for up to 14 s.
- TV Games: smoother multiplayer, and iPhones no longer drop.
  - Each frame goes out in one write instead of 3–4.
  - Each phone has its own writer, so one stuck phone no longer holds up the others.
  - The TV keeps its Wi-Fi awake while pads are served.
  - An iPhone waking its screen or coming back to the tab keeps its link instead of closing it.
  - An Android and an iPhone behind one IP address (a repeater or hotspot) no longer kick each other out.
- Desktop: a link with the key opened from another app is no longer refused (SameSite=Lax cookie).
- Core: sockets left open when an Android TV connect failed are now closed. The remote page stops redrawing while its tab is hidden.
- Web games:
  - Every action game has a countdown tick, a name tag in each player's colour, and larger text.
  - A phone that drops mid-round is played by the CPU until it comes back and takes the seat again.
  - The sparks in balloons, moles and slice no longer freeze on screen.
  - Sound pauses while the page is hidden.
  - Pool no longer redraws while the table is still.
  - Caro and Exploding Cats: a player leaving no longer stalls the game.
  - Quiz shuffles questions evenly.
  - Tycoon: square names no longer overflow, and the game ends when no real players are left.
- TV Games, typing in the search field: no longer janky per key. Each key used to rebuild every tile (~2.6 ms a tile on the emulator, 19 tiles = 50 ms, several times that on a weak TV); now it waits 200 ms after the last key (5 fast keys = 1 rebuild instead of 5) and reuses the tiles already built (19 tiles: 13 ms). Hold-OK menu: hiding a suggestion / deleting / removing a game no longer drops the focus (the page jumped to the top with nothing focused); the focus moves to the neighbouring tile.

## 0.20.0 - 2026-10-23

Web 0.20.0 · app điện thoại 0.20.0 · app TV 0.20.0 · TV Home 0.7.0 · TV Channels 0.4.0 · TV Games 0.4.0

**Tiếng Việt**
- Xiaomi (PatchWall) và Android TV đời cũ (leanback launcher): đổi sang TV Home hay launcher khác giờ tắt luôn launcher gốc, nên phím Home không còn quay về PatchWall. TV Setup vẫn canh chừng và tự bật lại nếu lỗi; Undo không bật lại PatchWall mà bạn tự tắt.
- Sony BRAVIA (Android 9): chọn TV Home (hay launcher khác) ở Thiết lập → Màn hình chính giờ tắt luôn launcher gốc (tvlauncher) như khi đổi launcher ở TV Setup. Trước đây chỉ đổi lựa chọn màn hình chính: Sony báo thành công nhưng phím Home vẫn về launcher gốc. Sau cập nhật firmware, TV Setup cũng đổi lại đủ bước nếu launcher gốc bật lại.
- TV Home: một kiểu "mở cái này" dùng chung cho phím tắt, app tự mở khi bật TV và lưới màn hình chính: một app, một lối tắt của app (shortcut trong launcher) hoặc một ô sống. Cấu hình cũ (tên gói app) vẫn chạy nguyên. Tùy chỉnh > Phím & khởi động có hai màn hình mới dựng từ bộ giao diện TV: "Thêm vào màn hình chính" (app kể cả app đã ẩn, lối tắt của từng app, ô sống, có ô tìm kiếm) và "Phím nhanh" kiểu webOS (0-9, bốn phím màu và app mở khi bật TV, mỗi ô là logo của thứ nó mở; phím remote không có thì mờ đi; viền focus theo cài đặt kính/viền). Điện thoại, máy tính và trang web của TV Home sửa đúng bố cục đó. Lối tắt/ô sống gán cho phím chỉ chạy khi đang ở TV Home (phím qua TV Setup mới mở được app thường).
- TV Channels và TV Games có lối tắt riêng để chọn ở "Thêm vào màn hình chính": Channels (kênh yêu thích, tìm kênh, kênh xem gần nhất), Games (thư viện, thử tay cầm).
- TV Setup cài được bằng Downloader trên Sony Google TV: trước đây Google Play Protect ("bảo vệ chống gian lận nâng cao") chặn hẳn vì TV Setup khai báo dịch vụ trợ năng. Giờ TV Setup không khai báo dịch vụ nào; hai dịch vụ phím (sửa phím remote chết, giữ 2 giây để đổi nguồn vào / Cài đặt, phím đầu tiên chỉ bật màn hình) nằm trong app nhỏ "TV Setup Keys" (ký cùng khóa), đóng sẵn trong tv-setup.apk. Khi một tính năng cần tới, TV Setup tự cài app này lên TV qua ADB của chính nó rồi bật dịch vụ; cập nhật TV Setup thì app này cập nhật theo. TV đang chạy bản cũ tự chuyển sang, các phím vẫn hoạt động. Bản cũ vẫn bị chặn: cài từ app điện thoại / máy tính (qua ADB) hoặc tắt quét của Play Protect một lát.
- TV Channels và TV Games: dùng chung một bộ giao diện (`app/shared/src/tvui`: hàng danh sách, hộp thoại, ô nhập, nút, panel, viên thuốc, màn trạng thái), không còn mỗi app tự dựng một bản na ná; giao diện giữ nguyên. Ô tìm kiếm và ô nhập tên của TV Channels giờ dùng ô nhập TV chung (bấm OK mới bật bàn phím, ◀ ▶ ▲ ▼ rời ô được).
- TV Home: "Quản lý từ điện thoại" (Tùy chỉnh): một mã QR duy nhất mở trang cài đặt của TV Home trên trình duyệt điện thoại, cùng giao diện với trang cài đặt của TV Setup, cài một lần đủ mọi thứ (không còn mã QR riêng cho từng tính năng). TV Home tự phục vụ trang này, không cần TV Setup hay ADB. Mã dùng một lần rồi đổi thành phiên; người khác trong Wi-Fi không có mã bị 401; máy chủ tắt sau 10 phút không dùng hoặc khi đóng màn hình; TV báo khi có điện thoại kết nối. Trang này chưa có thư viện hình nền và nút cập nhật (cần ADB); bật bảo vệ màn hình vẫn cần quyền qua ADB. Trang mở toàn màn hình (chính là trang cài đặt, không phải hộp nổi). Khi TV đã đóng màn hình mã QR, trang báo phiên đã kết thúc và cách lấy mã mới, thay vì báo lỗi.
- TV Home: ô sống trong lưới app (do TV Setup cung cấp). Ô đầu tiên "Dọn RAM": hiện % RAM đang dùng và MB còn trống, bấm để đóng app chạy nền (không đụng TV Home, TV Setup, app đang xem, launcher, bàn phím) rồi hiện số đo thật trước → sau kèm hiệu ứng thanh tụt xuống. Thêm/bỏ ở Tùy chỉnh trên TV hoặc trong màn TV Home ở điện thoại/máy tính; cần TV Setup mới.
- TV Home: hai ô sống mới. "Xem tiếp kênh" (do TV Channels cung cấp): logo và tên kênh xem gần nhất, đang chiếu gì và tiếp theo là gì khi có lịch, bấm là phát lại kênh đó (chưa xem kênh nào thì bấm để mở danh sách). "Hẹn giờ tắt" (do TV Setup cung cấp): hiện hẹn giờ tắt đang chạy, bấm để đổi 30 → 60 → 90 phút → tắt, đổi ngay. Mỗi ô có kiểu vẽ riêng (`layout`), TV Home chỉ nhận ô từ app đúng khoá ký (TV Setup, TV Channels).
- Trả phòng (nhà nghỉ, homestay, khách sạn): trong "Nhiều TV" (app điện thoại và app máy tính), chọn các TV rồi bấm một nút: mỗi TV xoá dữ liệu các app bạn chọn (YouTube, Netflix, trình duyệt... chọn một lần, nhớ cho lần sau; không bao giờ đụng app hệ thống hay app của dự án), đặt âm lượng (mặc định 25%), đăng xuất mọi trình duyệt đã ghép với trang web của TV (mã ghép mới) rồi về màn hình chính. Có hỏi xác nhận trước vì không hoàn lại được. TV Setup cũ (dưới 0.19.1) vẫn làm các bước còn lại và báo rõ bước đăng xuất chưa làm được. Câu hỏi xác nhận nói rõ TV vẫn dùng bình thường cho khách sau, chỉ điện thoại của khách cũ là không điều khiển được nữa. Kết quả: mỗi TV một thẻ, mỗi bước một dòng ✓ / ⚠ / ✗; chọn âm lượng tô sẵn mức đã dùng lần trước.
- TV Home: thẻ mã QR, đặt được mã QR bất kỳ (Wi-Fi, link, văn bản, gọi, SMS, e-mail, danh bạ), tối đa 4 thẻ, mỗi thẻ có chú thích. Soạn ở điện thoại hoặc trang web (mục "Mã QR" trong Màn hình chính). Thẻ nền trắng, mã đen, lớn để quét từ ~3 m; mật khẩu Wi-Fi chỉ hiện thành chữ nếu bật. Bộ tạo mã QR nay chứa được tới 271 byte (trước đây 106). Thẻ dùng nền kính mờ như các thẻ khác, chỉ ô ngay sau mã là trắng, không che hình nền. Mã cách viền thẻ đều 14 dp; chữ bên cạnh mã trải đúng chiều cao mã: tên ở trên, mật khẩu (hoặc dòng "Quét bằng điện thoại") ở dưới.
- TV Games: chọn ngôn ngữ ngay trên TV bằng nút 🌐 ở thanh trên (Theo TV / Tiếng Việt / English), giống TV Channels và TV Home; thông báo, hộp thoại lỗi và tên thể loại theo lựa chọn đó.
- Giữ để đổi nguồn vào / Cài đặt (tùy chọn, mặc định tắt): cho người lớn tuổi hay bấm nhầm phím Nguồn vào hoặc Cài đặt rồi tưởng TV hỏng vì HDMI trống. Bật thì bấm nhanh các phím đó trên remote TV chỉ hiện dòng "Giữ 2 giây để đổi nguồn vào", giữ 2 giây mới đổi. Bật ở TV Setup → Tối ưu TV → Giữ để đổi nguồn vào / Cài đặt, hoặc ở tab Sức khỏe của app điện thoại / máy tính / trang web TV. Phím bấm từ app điện thoại hoặc web vẫn đổi ngay (remote là lối thoát). Cần ADB trên TV; cần TV Setup mới.
- Mọi app: lỗi không ai bắt không còn làm app sập. App Android hiện hộp thoại có tên lỗi và vài dòng đầu của stack (nút Sao chép, Chia sẻ trên điện thoại, Đóng; bấm được bằng điều khiển TV), lưu lại file để lần sau báo "Lần trước app bị lỗi"; trang web hiện khung lỗi có nút Sao chép; app máy tính ghi lỗi vào log và vẫn chạy tiếp.
- App điện thoại: bấm cập nhật lần đầu, Android hỏi quyền "Cài ứng dụng không rõ nguồn"; bật quyền rồi quay lại thì app báo "Đã hủy cập nhật" dù không ai hủy, phải bấm lại lần nữa. Giờ app hỏi quyền này trước khi tải (nút Mở cài đặt), quay lại là tự cập nhật tiếp.
- App điện thoại: cập nhật không cài được thì hiện nút "Tải bằng trình duyệt" để tải file rồi tự bấm cài; máy Samsung có thêm hướng dẫn tắt Trình chặn tự động (nó chặn mọi app ngoài Play Store và Galaxy Store).
- TV Home: gõ link trang web làm hình nền ngay trên TV (ô nhập ở đầu màn Trang web; app tv-remote trên điện thoại gõ thẳng vào ô, không cần quét mã). Hai cách cập nhật trang (Trang chạy trực tiếp / Chụp ảnh trang) giờ là hai nút cạnh nhau, cách đang chọn có dấu ✓.
- Ô nhập trên TV (TV Home, trang Quản lý trên TV): bàn phím TV không tự bật khi focus vào ô (bấm OK mới bật); ◀ ▶ đi qua từng chữ, tới đầu / cuối thì sang nút bên cạnh (ví dụ Dùng); Done / Enter đóng bàn phím và đưa focus sang nút bên cạnh. Trước đây bàn phím mở giữ hết phím mũi tên nên bị kẹt trong ô.
- TV Home: giờ và ngày nằm cùng một hàng (lời chào nhỏ ở trên ngày), chừa chỗ cho thẻ và app; thẻ Lịch âm có tiêu đề như các thẻ khác nên thẳng hàng với chúng.
- Hình nền: Bing, Trang web và ảnh của bạn đứng đầu danh sách (TV Home và trang Quản lý); Bing có icon riêng, không còn giống Trang web.
- TV Home: chọn mức phủ tối hình nền từ 0 đến 100% cho ảnh, cảnh vẽ và trang web, để chữ trên Home dễ đọc khi nền nhiều màu (50% là mức cũ). Trên TV: Tùy chỉnh TV Home → Phủ tối hình nền mở một ô nhỏ, bảng tùy chỉnh ẩn đi để thấy nền đổi ngay khi bấm ◀ ▶. Trong Quản lý TV Home là một thanh kéo. Khi nền là trang web chạy thật, các thẻ widget có nền đặc để chữ vẫn đọc được.
- Chọn một ô nhập chữ trên TV (ô tìm kiếm, ô link ở TV Home), hoặc bàn phím TV bật lên, thì app điện thoại và trang web tự mở ô gõ cùng bàn phím điện thoại trong chưa tới 1 giây; rời ô đó mà chưa gõ gì thì ô gõ tự đóng. Cần ADB; tắt được ở mục "Bàn phím của TV".
- TV Channels: thêm link m3u của riêng bạn (tối đa 5) ở tab "Link của bạn" trong Quản lý kênh; TV tải về mỗi ngày và hiện thành mục "Danh sách của bạn", mỗi link một hàng.
- Xem màn hình TV: chọn "Trực tiếp" hoặc "Ảnh chụp". Ảnh chụp tự chụp lại sau mỗi phím bấm, chụp tiếp tới khi màn hình đứng yên (hết hiệu ứng, app mở xong), và mỗi 10 giây; có nút ↻ chụp ngay. Nhẹ cho Wi-Fi yếu và iPhone.
- TV Channels: lướt danh sách bên trái chỉ di chuyển focus, không còn mở từng nhóm (hết giật khi lướt nhanh); bấm OK hoặc ▶ mới mở nhóm. Nhóm đang mở có chữ màu xanh ngọc, dòng đang focus có nền sáng.

- TV Home: nút nguồn ảo cạnh nút cài đặt, cho remote hỏng nút nguồn: Tắt màn hình (vẫn có tiếng), Standby, Tắt nguồn hẳn (hỏi lại). Cần TV Setup; chưa có thì nút chỉ cách cài. Tắt được trong Tùy chỉnh → Hệ thống.
- TV Home: Tùy chỉnh mở ra là danh sách nhóm có icon (Hình nền, Giao diện, Bố cục, Widget, Hệ thống, Ngôn ngữ) kèm tóm tắt; OK mới vào chi tiết từng nhóm.
- Remote → Thêm phím → Tiện ích: "Cứu TV treo" đóng app đang đứng màn hình rồi về Home, không phải rút điện.
- Mở trên TV: dán link luồng (.m3u8, .mp4…) thì TV Channels phát luôn; link thường mở như cũ.
- TV RAM dưới 1,5 GB: xem màn hình TV tự giữ ở 720p, 20 hình/giây cho TV khỏi giật; chọn chất lượng bằng tay thì theo bạn.
- Health: "Chế độ 1 app nặng" (tắt sẵn, gợi ý khi TV ít RAM): app video bị bỏ lại 15 giây thì tự đóng để giải phóng RAM; không đụng app nhạc, app đang phát tiếng và app bạn giữ lại.
- TV Setup và TV Home được giữ chạy khi TV thiếu RAM, hẹn giờ và khóa không bị mất.
- Dọn dẹp ban đêm không còn chạy khi TV Android 10+ đang phát.
- Trang giới thiệu: trang "Các app" vẽ các app kết nối với nhau thế nào và mỗi app cài bằng đường nào.
- TV Channels bản cũ không phát được link thì báo "Cập nhật TV Channels" kèm nút, thay vì báo chưa cài. Không kiểm tra được bản mới (mất mạng) thì hiện "Thử lại" thay vì giấu nút cài.
- TV Home → Tùy chỉnh → Phím & khởi động: gán phím màu, phím remote đang chết, hoặc phím 0-9 (ở TV Home) để mở một app; phím màu và phím chết chạy cả trong app khác nhờ TV Setup.
- TV Home: tự mở một app khi bật TV (khởi động hoặc dậy từ chế độ chờ), mỗi lần bật một lần; không mở khi TV dậy vào app khác, bấm Home thì ở lại TV Home.
- Remote: Thêm phím gọn lại còn 8 ô; Quay lại · Home · Ứng dụng · Cài đặt ở một hàng. Tiện ích → Phím TV có phím màu, YouTube, Netflix, Prime Video, Tất cả ứng dụng, Menu, Thông tin, Phụ đề; phím màu chạy theo phím tắt đã gán ở TV Home. Thông báo nằm trong Tiện ích. Bấm nút app chưa cài trên TV thì có lời nhắc.
- Remote: đang mở TV Games thì có nút "🎮 Tay cầm" cạnh dòng Đang mở; các nút game trong Tiện ích đã bỏ.
- Remote hồng ngoại: thêm phím màu, Netflix, YouTube, Prime khi remote của TV có.
- Tải app: bỏ Projectivy Launcher.
- TV Setup: nhật ký có màu theo loại dòng: lỗi (✗) đỏ, cảnh báo (⚠) vàng, xong (✓) xanh lá, hướng dẫn cần làm theo xanh dương nhạt, thông tin trắng, giờ màu nhạt. Lướt qua là thấy dòng lỗi và việc cần làm.
- TV Setup: tiêu đề "Điều khiển từ điện thoại" canh giữa, thẳng hàng với mã QR và địa chỉ bên dưới.
- Trang hướng dẫn: gửi link một mục qua Messenger/Zalo thì khung xem trước hiện đúng tên mục (vd. "Bật ADB bằng tay (khi cần)") và vài dòng đầu của mục, thay vì tên chung của trang. Địa chỉ trên thanh trình duyệt giờ có thêm `?t=<mục>`; link `#mục` cũ vẫn mở đúng.
- TV Setup và trang web của TV: khi TV từ chối kết nối ADB (gặp trên TV Xiaomi bản nội địa), không còn báo nhầm "Mạng chậm" hay chỉ hiện "ADB lỗi". TV Setup ghi rõ "TV từ chối kết nối ADB: “Gỡ lỗi ADB” đang tắt" kèm đường bật trên TV Xiaomi (Cài đặt → Tài khoản & Bảo mật → ADB调试). Tab Thiết lập trên web có khung báo, nút "Cách bật ADB trên TV" và "Thử kết nối lại". Ký tự font TV không có (ô vuông) được bỏ khỏi nhật ký.
- "Cách bật ADB trên TV" (web, app điện thoại): chia thành từng bước đánh số, mỗi bước một dòng ngắn, chữ cần tìm trên TV in đậm. TV Xiaomi bản nội địa và TCL bản Trung Quốc được nhận ra từ tên và model TV: cách riêng của hãng đó hiện trước, cách chung gập lại bên dưới, các hãng khác và "Đã bật mà vẫn lỗi" nằm trong mục bấm để mở. TV Setup trên TV TCL cũng ghi cách bật riêng của TCL.
- App điện thoại: "Cách bật ADB", "Chia sẻ", "Thông báo" và "Giảm độ sáng" giờ mở đúng hộp thoại của trang web (một bản cho cả điện thoại, TV và máy tính, bỏ ~300 dòng native). Đóng hộp thoại là về thẳng remote. Trang mở được cả khi TV chưa bật ADB hay chưa cài TV Setup.
- App điện thoại: Tiện ích có thêm "Quản lý TV" ở cuối, vì nút biểu tượng góc trên phải không có chữ, dễ bị bỏ qua.
- App điện thoại: khung báo ADB trong Quản lý TV không còn nhắc "mở app TV Setup" (điện thoại nối thẳng vào TV), mà ghi cổng ADB đang đóng, kèm "Cách bật ADB trên TV" và "Thử kết nối lại".
- App điện thoại: Quản lý TV dùng lại cổng cũ mỗi lần mở app, nên trang nhớ được lựa chọn (góc và thời gian của Thông báo...).
- Trang: mở thẳng tab Thiết lập (hoặc TV Home từ Tiện ích trên điện thoại) bị báo lỗi "loadTvset is not defined"; tab đầu tiên giờ chờ đủ các script.
- TV Home: chữ cái của ô sống trong các danh sách (Phím nhanh, ô sống) là chữ trắng trên ô tối ở mọi nơi, không còn gần như trắng trên nền sáng.
- Hộp thoại Thông báo, Giảm độ sáng, Cắt ảnh nền, Lưu QR, Âm lượng nghe: hàng nút cuối canh phải như các hộp thoại khác; nút chính có icon.
- TV Setup: thẻ thông báo trên TV không cảm ứng không còn mờ 80% (Android 12+ làm mờ lớp phủ cho chạm xuyên), chữ phía sau không lẫn vào nữa.
- Màn hình chào: ảnh dọc chụp bằng iPhone (và nhiều điện thoại khác) không còn nằm ngang trên TV; ảnh được xoay theo thẻ EXIF, cả ảnh xem trước trên trang. Vẽ lên màn hình trên app điện thoại cũng vậy.
- Gửi nhật ký: app chép nhật ký vào clipboard rồi mở trang tvremote.pages.dev/log để dán vào, gửi qua GitHub issue hoặc nhắn Facebook cho tác giả (không cần tài khoản GitHub).
- Giới thiệu và các link tải trong app trỏ về trang chủ ngắn tvremote.pages.dev (tải app: tvremote.pages.dev/dl/…), không còn link GitHub dài.
- Phím Apps (tất cả app) trên TV mà không còn app nào nhận (BRAVIA Android 9 sau khi tắt tvlauncher) giờ mở TV Home thay vì không làm gì; khi launcher gốc còn bật thì phím vẫn như cũ. TV Home → Tùy chỉnh → Phím nhanh cũng cho gắn app vào phím này.
- TV Home → Tùy chỉnh → Hệ thống có mục "Màn hình chính": mở thẳng màn chọn launcher của TV Setup (chưa có TV Setup thì ghi cách cài bằng mã Downloader). Màn chọn launcher liệt kê thêm các launcher đã cài sẵn trên TV, chọn được ngay bằng remote.
- Màn chọn launcher của TV Setup hiện ngay với vòng xoay "Đang tải danh sách…" và nút Đóng, không còn đứng im vài giây trước khi mở.

**English**
- Xiaomi (PatchWall) and older Android TVs (leanback launcher): switching to TV Home or another launcher now turns the stock launcher off, so Home no longer goes back to PatchWall. TV Setup still watches and turns it back on if something breaks; Undo never turns on a PatchWall you turned off yourself.
- Sony BRAVIA (Android 9): picking TV Home (or another launcher) in Settings → Home screen now turns the stock launcher (tvlauncher) off, as the launcher swap in TV Setup does. It used to set the home choice only: the Sony said Success and Home still opened the stock launcher. After a firmware update TV Setup also swaps again in full when the stock launcher came back on.
- TV Home: one shared "open this" type for the key shortcuts, the app opened at power-on and the home grid: an app, one of an app's launcher shortcuts, or a live tile. Saved configs (plain package names) keep working. Customize > Keys & startup has two new screens built from the TV UI kit: "Add to home screen" (apps including hidden ones, each app's shortcuts, live tiles, with search) and a webOS-style "Quick keys" (0-9, the four colour keys and the power-on app, each slot the logo of what it opens; keys the remote lacks are greyed; the focus follows the glass/ring setting). The phone app, the computer app and TV Home's web page edit the same layout. A shortcut or live tile on a key runs only while on TV Home (keys through TV Setup open plain apps).
- TV Channels and TV Games declare their own shortcuts for "Add to home screen": Channels (favourites, find a channel, last watched channel), Games (library, gamepad test).
- TV Setup installs through Downloader on a Sony Google TV: Google Play Protect ("enhanced fraud protection") used to block it outright because TV Setup declared an accessibility service. Now TV Setup declares none; the two key services (dead remote button fix, hold 2 s for Input / Settings, the first key only wakes the screen) live in a small add-on, "TV Setup Keys" (same signing key), packed inside tv-setup.apk. When a feature needs it, TV Setup installs the add-on on the TV over its own ADB link and turns the service on; updating TV Setup updates it too. A TV running an older version moves over by itself and keeps its keys working. Older versions are still blocked: install from the phone / computer app (over ADB) or switch off Play Protect scanning for a minute.
- TV Channels and TV Games share one set of UI components (`app/shared/src/tvui`: list row, dialog sheet, text field, button, panel, pill, loading / error screen) instead of each app building its own look-alike; the look is unchanged. TV Channels' search and name fields now use the shared TV text field (OK raises the keyboard, the D-pad arrows can leave the field).
- TV Home: "Manage from phone" (Customize): one QR opens TV Home's settings page in the phone's browser, the same UI as TV Setup's settings page, configure everything once (no more QR per feature). TV Home serves the page itself, no TV Setup or ADB needed. The key works once and becomes a session; anyone else on the Wi-Fi gets 401; the server stops after 10 minutes without use or when the screen is closed; the TV shows when a phone connects. The page has no wallpaper gallery or update button (those need ADB); the screensaver switch still needs the ADB grant. The page fills the screen (it is the settings, not a pop-up). Once the TV closed its QR screen the page says the session ended and how to get a new QR, instead of an error.
- TV Home: live tiles in the app grid (provided by TV Setup). The first is "Free RAM": it shows RAM used and MB free; pressing it closes background apps (never TV Home, TV Setup, the app on screen, the launcher or the keyboard) and shows the measured before → after with the bar dropping. Add or remove it in Customize on the TV or in the TV Home screen of the phone / computer app; needs a newer TV Setup.
- TV Home: two new live tiles. "Keep watching" (from TV Channels): the logo and name of the last channel watched, what is on now and next when the guide knows, pressing plays that channel again (nothing watched yet: press to open the list). "Sleep timer" (from TV Setup): shows the running sleep timer, pressing steps 30 → 60 → 90 min → off, shown at once. Tiles now have a `layout`, and TV Home takes a tile only from an app signed with the right key (TV Setup, TV Channels).
- Check-out (homestays, guesthouses, hotels): in "Several TVs" (phone and computer apps), tick the TVs and press one button: each TV clears the data of the apps you chose (YouTube, Netflix, browsers... chosen once and remembered; system apps and the project's own apps are never touched), sets the volume (25% by default), signs out every browser paired with the TV's web page (a fresh pairing code) and goes Home. Asks first because it cannot be undone. A TV Setup older than 0.19.1 still gets the other steps and says that the sign-out was not done. The question says the TV works as usual for the next guest; only the last guest's phone can no longer control it. The result: a card per TV, a row per step with ✓ / ⚠ / ✗; the volume choice shows the level kept from last time.
- TV Home: QR cards: put any QR on the screen (Wi-Fi, link, text, phone call, SMS, e-mail, contact), up to 4 cards, each with a caption. Written on the phone or the web page ("QR code" under Home screen). White card with dark modules, big enough to scan from about 3 m; a Wi-Fi password shows as text only if switched on, and never goes into the log. The QR encoder now holds up to 271 bytes (was 106). The card is the same glass as the other cards; only the square behind the code is white, so it no longer hides the wallpaper. The code keeps an even 14 dp from the card's edge; the words beside it span its height: the name at the top, the password (or "Scan with your phone") at the bottom.
- TV Games: pick the language on the TV with the 🌐 button in the top bar (Follow the TV / Tiếng Việt / English), like TV Channels and TV Home; the notification, the error dialog and genre names follow the choice.
- Hold to switch input / Settings (optional, off by default): for elderly people who press Input or Settings by mistake and think the TV broke on an empty HDMI. When on, a quick press of those keys on the TV remote only shows "Hold for 2 seconds to change the input"; holding for 2 seconds does the normal thing. Turn it on in TV Setup → Optimize TV → Hold to switch input / Settings, or in the Health tab of the phone app / computer app / TV web page. Keys sent from the phone app or the web still act at once (the remote is the way round it). Needs ADB on the TV and a newer TV Setup.
- All apps: an uncaught error no longer crashes the app. Android apps show a dialog with the error and the first lines of its stack (Copy, Share on the phone, Close; usable with the TV's D-pad) and keep the trace so the next start says "The app crashed last time"; the web page shows an error box with a Copy button; the computer app logs it and keeps serving.
- Phone app: on the first update Android asks to allow "Install unknown apps"; after allowing it and coming back, the app said "Update cancelled" though nobody cancelled, and had to be tapped again. The app now asks for it before the download (Open settings), and the update goes on by itself on return.
- Phone app: when an update cannot be installed, a "Download in browser" button gets the file to install by hand; on a Samsung it also says how to turn off Auto Blocker (it refuses any app from outside the Play Store and Galaxy Store).
- TV Home: type the web page's link on the TV itself (a field at the top of the Web page screen; the phone's tv-remote app types straight into it, no QR needed). The page's two ways of updating (Live page / Snapshot) are now two buttons side by side, the chosen one with a ✓.
- Text fields on the TV (TV Home, the Manage page on the TV): the TV's keyboard no longer rises when the focus lands on one (OK raises it); left / right move through the words and, past either end, to the button beside (e.g. Use); Done / Enter closes it and moves the focus to the button beside. The keyboard kept the arrows before, so the focus was stuck in the field.
- TV Home: the clock and the day share one row (a small greeting above the day), leaving room for the cards and apps; the Lunar calendar card has a title like the others, so it lines up with them.
- Backgrounds: Bing, Web page and your photos come first in the list (TV Home and the Manage page); Bing has its own icon, no longer the same as Web page.
- TV Home: choose how much the background is dimmed, 0 to 100 %, for photos, drawn scenes and the web page, so Home's words stay readable over a busy one (50 % is the old look). On the TV, Customize TV Home → Dim the background opens a small box and hides the panel, so the background changes as ◀ ▶ are pressed. In Manage TV Home it is a slider. Over a live web page the widget cards get a solid back so their words stay readable.
- When a text field on the TV gets the focus (a search box, the link field in TV Home) or the TV's keyboard comes up, the phone app and the web page open their typing box with the phone's keyboard within a second; leaving the field before anything was typed closes it. Needs ADB; can be turned off under "TV keyboard".
- TV Channels: add your own m3u links (up to 5) in the "Your links" tab of Manage channels; the TV fetches them each day and shows them under "Your lists", a row per link.
- Seeing the TV's screen: choose "Live" or "Screenshots". Screenshots refresh after each key press, again until the screen stops changing (an animation, an app opening), and every 10 s; a ↻ button shoots now. Light on weak Wi-Fi and iPhones.
- TV Channels: moving through the side list only moves the focus, no longer opening each group on the way (no lag on a fast scroll); OK or ▶ opens one. The open group has its words in teal, the focused row a light fill.
- TV Home: a power button beside the settings button, for remotes whose own is broken: Screen off (sound stays on), Standby, Power off (asks again). Needs TV Setup; without it the button says how to install it. Can be hidden in Customize → System.
- TV Home: Customize opens on a list of groups with icons (Background, Look, Layout, Widgets, System, Language) and a summary each; OK opens a group's settings.
- Remote → More keys → Tools: "Unfreeze TV" closes the app stuck on screen and goes Home, no unplugging.
- Open on TV: a stream link (.m3u8, .mp4 …) plays in TV Channels; other links open as before.
- TVs with under 1.5 GB of RAM: seeing the TV's screen holds at 720p, 20 frames a second so the TV does not stutter; a quality you pick by hand wins.
- Health: "One heavy app" mode (off by default, suggested on low-RAM TVs): a video app left for 15 s is closed to free memory; music apps, apps playing sound and apps you keep are never touched.
- TV Setup and TV Home are kept running when the TV runs low on memory, so timers and locks hold.
- The nightly clean-up no longer runs while an Android 10+ TV is playing.
- Intro site: an "Apps" page shows how the apps fit together and how each one is installed.
- An old TV Channels that cannot play a link now says "Update TV Channels" with a button, instead of "not installed". When the latest version cannot be checked (offline), a "Try again" line shows instead of the install button vanishing.
- TV Home → Customize → Keys & startup: set a colour key, a dead remote button or 0-9 (on TV Home) to open an app; colour and dead keys work inside other apps too, through TV Setup.
- TV Home: open an app when the TV turns on (after a start or waking from standby), once each time; not when the TV wakes into another app, and Home stays on TV Home.
- Remote: More keys trimmed to 8; Back · Home · Apps · Settings share one row. Tools → TV keys holds the colour keys, YouTube, Netflix, Prime Video, All apps, Menu, Info, Subtitles; colour keys follow the shortcuts set in TV Home. Notify moved to Tools. An app button whose app is not on the TV says so.
- Remote: with TV Games open, a "🎮 Gamepad" chip sits beside Now open; the game buttons left Tools.
- Infrared remote: colour keys, Netflix, YouTube, Prime where the TV's remote has them.
- Get apps: Projectivy Launcher removed.
- TV Setup: the activity log is coloured by kind: errors (✗) red, warnings (⚠) amber, done (✓) green, steps to follow light blue, info white, the time dim. A failure and what to do stand out at a glance.
- TV Setup: the "Control from a phone" title is centred, in line with the QR code and address under it.
- Guide: a link to one topic shared in Messenger or Zalo now previews that topic's name (e.g. "Turn on ADB by hand (if needed)") and first lines instead of the whole guide's title. The address bar now carries `?t=<topic>` too; old `#topic` links still open the right topic.
- TV Setup and the TV's web page: when the TV refuses the ADB connection (seen on China-market Xiaomi TVs) they no longer say "slow network" or just "ADB error". TV Setup says "The TV refused the ADB connection: “ADB debugging” is off", with the Xiaomi path (Settings → Account & Security → ADB debugging). The web Setup tab shows a notice with "How to turn on ADB on the TV" and "Retry connection". Marks the TV's font lacks (empty boxes) are left out of the log.
- "How to turn on ADB on the TV" (web, phone app): numbered steps, one short line each, the words to look for on the TV in bold. China-market Xiaomi and TCL TVs are told from the TV's name and model: that maker's own way comes first, the usual way folded under it, other makers and "Turned on but still failing" behind a tap. TV Setup on a TCL TV also logs TCL's own way.
- Phone app: "How to turn on ADB", "Share", "Notify" and "Dim" now open the web page's own dialogs (one copy for phone, TV and computer, ~300 native lines gone). Closing one goes straight back to the remote. The page opens even while the TV has ADB off or no TV Setup.
- Phone app: Tools ends with "Manage the TV", since the top-right icon has no words and is easy to miss.
- Phone app: the ADB notice in Manage no longer says "open TV Setup" (the phone reaches the TV itself): it says the ADB port is closed, with "How to turn on ADB" and "Retry".
- Phone app: Manage keeps its port between launches, so the page remembers its choices (Notify's corner and time...).
- Page: opened straight on the Setup tab (or TV Home from the phone's Tools) it showed "loadTvset is not defined"; the first tab now waits for every script.
- TV Home: a live tile's letter in the lists (Quick keys, live tiles) is white on a dark tile everywhere, not near-white on a light one.
- Notify, Dim, photo crop, QR save and listening loudness dialogs: the closing row sits on the right like the other dialogs; the main button has an icon.
- TV Setup: on a TV with no touchscreen the notify card is no longer faded to 80% (Android 12+ fades an overlay that lets touches through), so the words behind no longer show through.
- Welcome screen: a portrait photo taken on an iPhone (and many other phones) no longer lies on its side on the TV; it is turned by its EXIF tag, the page's preview too. So is a picture drawn on the screen from the Phone app.
- Send the log: the app copies its log and opens tvremote.pages.dev/log to paste it, then send it as a GitHub issue or a Facebook message to the author (no GitHub account needed).
- About and the apps' download links point at the short home page tvremote.pages.dev (downloads: tvremote.pages.dev/dl/…), not long GitHub links.
- The Apps (all apps) key, when nothing on the TV answers it any more (a BRAVIA on Android 9 with tvlauncher off), now opens TV Home instead of doing nothing; with the stock launcher on it keeps its job. TV Home → Customize → Quick keys can also put an app on it.
- TV Home → Customize → System has a "Home screen" entry: it opens TV Setup's launcher picker directly (without TV Setup it says how to install it with its Downloader code). The picker also lists launchers already installed on the TV, picked with the remote like the others.
- TV Setup's launcher picker opens at once with a "Loading the list…" wheel and a Close button, instead of nothing happening for a few seconds.

## 0.19.0 - 2026-10-23

Web 0.19.0 · app điện thoại 0.19.0 · app TV 0.19.0 · TV Home 0.6.0 · TV Channels 0.3.1 · TV Games 0.3.0

**Tiếng Việt**
- TV Home: trên TV ít RAM (Coocaa), thoát YouTube về đôi khi hình nền bị mờ và mất hết logo app cho tới lần mở lại sau; giờ tự hiện lại đủ. Tắt chuyển động: ô app đang chọn vẫn phóng to (trước chỉ thấy tấm kính quanh logo nhỏ); TV Games cũng vậy.
- TV Home: hình nền từ ảnh trên điện thoại, không cần TV Setup hay app điện thoại. Tùy chỉnh → Hình nền → "Ảnh của bạn từ điện thoại" hiện mã QR và địa chỉ ngắn; điện thoại quét, chọn ảnh, xem trước trong khung 16:9 của TV (tự cắt giữa, kéo hoặc chụm để chỉnh), ảnh được thu về đúng cỡ TV rồi gửi, TV đổi nền ngay và báo. TV Home tự mở một máy chủ nhỏ trong mạng nhà, có mã ngẫu nhiên mỗi lần mở trong địa chỉ (thiếu mã bị từ chối 403), giới hạn 4 MB, tự tắt khi đóng màn hình hoặc sau 10 phút. Ảnh lưu như ảnh tải từ các app khác nên dùng chung được.
- Tùy chỉnh TV Home → Tải ảnh của bạn (trang web): có khung xem trước 16:9 để kéo/phóng phần hiển thị trước khi gửi (dùng chung một hàm cắt với trang trên điện thoại).
- Tùy chỉnh TV Home: tải ảnh lên làm hình nền trên app điện thoại (và trang quản lý trên TV) không có tác dụng gì với trình chọn ảnh trả kết quả kiểu nhiều ảnh (trình chọn ảnh Android 13+, thư viện ảnh của POCO/Xiaomi), giờ nhận đủ. Nút "Tải ảnh của bạn" chuyển xuống ngay trên lưới hình nền và tô nổi; mục tự đổi theo giờ đổi tên thành "Tự đổi hình nền".
- Hộp thoại: thông báo (đang gửi, xong, lỗi) trước đây bị hộp thoại che mất, giờ hiện bên trên. Tiêu đề và nút ✕ dính ở trên cùng khi cuộn, bo góc đúng, không còn khe hở (Quản lý kênh). Nút Quản lý kênh dùng icon nét như các nút khác.
- Màn hình chính (tab Thiết lập): trên Google TV, chọn TV Home hay launcher khác giờ tắt luôn launcher Google TV, nên phím Home trên remote mở đúng màn hình đã chọn (trước chỉ đổi lựa chọn mặc định, launcher Google TV vẫn bắt phím Home, gặp trên TV Coocaa). Chọn lại Google TV thì mọi thứ trở lại như cũ.
- Terminal (tab Tệp): mỗi lệnh và kết quả có nút chép riêng, thêm nút Chép tất cả và Xóa; danh sách lệnh đã chạy mở trong một popup có ô tìm, lệnh dài nằm gọn một dòng (trước là ô chọn, lệnh dài xuống dòng khó đọc).
- TV Games: remote của một số box (FPT) tự nhận là tay cầm, bấm một phím là chiếm ghế 1 nên game bài mất bài của bạn trên màn hình. Giờ chỉ tay cầm thật (có cần analog hoặc nút A/B…) mới được tính là tay cầm.
- TV Games: phòng chờ hết đứng ở "Đang tải 100%" vài giây; dòng tải ẩn đi thì tên game không bị nhảy. Game NES tải lần đầu mở thẳng vào game, danh sách không còn nhảy, nháy trước khi mở. Ảnh Mèo nổ và Đố vui chụp lúc đang chơi (trước là màn kết thúc / dấu ?); TV tải lại ảnh khi danh mục đổi ảnh.
- TV Games: vào phòng chờ bằng điện thoại thì chưa thấy bài; bài hiện khi game bắt đầu.
- TV Setup: khi Tùy chọn nhà phát triển chưa bật (TV chỉ báo “không khả dụng cho người dùng này”), mở thẳng Giới thiệu để bấm 7 lần vào “Bản dựng”; nếu TV khóa hẳn thì nói rõ là khóa.
- Sức khỏe: dòng "Luồng hình" báo "đang xem · N thiết bị" khi hình đang mở ở nơi khác (màn remote, PiP của app điện thoại, máy khác), không còn báo "đang không xem".
- TV Games, sửa lỗi ngầm: điện thoại rớt mạng hay vào lại thì phím đang giữ được nhả ra (trước nhân vật cứ chạy một hướng); trang tay cầm không mở hai kết nối cùng lúc; kết nối im lặng bị đóng (15 giây với HTTP, 75 giây với tay cầm) thay vì giữ mãi; ROM hỏng: Thử lại và Back trên màn báo lỗi bấm được bằng remote (trước OK lại vào phòng chờ); lưu nhanh và tải ROM ghi file tạm rồi mới đổi tên (mất điện giữa chừng không làm hỏng file cũ); xóa game chỉ xóa file lưu của nó; ảnh bìa không còn chồng lên nhau.
- TV Games / TV Channels: thông báo "đã cài" chỉ hiện khi phiên bản thật sự đổi; dò app trên TV lỗi thì 1 phút sau thử lại (trước nhớ lỗi 6 giờ).
- TV Games: nền thư viện đổi theo màu chủ đạo (tối) của ảnh game đang chọn, như máy console; đổi từ từ khi dừng chọn, tắt chuyển động thì đổi ngay. Game không ảnh / ảnh xám giữ nền trơn. Demo trên web cũng vậy (thay ảnh mờ), và ô Đố vui trong demo có lại ảnh.
- TV Games: tay cầm điện thoại (chế độ điều hướng) giữ OK nửa giây là mở menu của game đang chọn (yêu thích, thư mục, xoá…), như giữ OK trên remote TV; điện thoại rung để báo. Nút Back trên điện thoại giờ đóng được menu đó (trước bị chặn hẳn trong thư viện).
- Game Air Hockey: điện thoại thành bàn di (như Bắn bóng bay), rê ngón tay là kéo cây vợt; người bên trái có bàn di ở nửa trái điện thoại, người bên phải ở nửa phải. Tay cầm thật vẫn dùng cần analog / D-pad.
- Game Cờ caro: người 1 bấm phím trên điện thoại một lần mà con trỏ đi 2 ô (app gửi cả nút tay cầm lẫn một phím mũi tên giả, caro nghe cả hai); giờ đi đúng 1 ô, kể cả trên TV còn bản app cũ. Cần analog giờ cũng chạy trong caro cho cả 4 người (trước chỉ người 1, nhờ phím giả). TV Games không gửi phím giả nữa cho game tự báo đã đọc tay cầm (`tvpad.ownKeys()`).
- Air Hockey: bàn di trên điện thoại có hình gần vuông như nửa sân của mình (trước là dải chữ nhật dài khi cầm ngang).
- TV Home → Ảnh của bạn từ điện thoại: chọn ảnh nào cũng báo "TV không đọc được ảnh này" (trang trên điện thoại tải thiếu mã nên không có phần cắt ảnh); đã sửa. Ảnh điện thoại không mở được (HEIC, ảnh 50–200 MP) giờ vẫn gửi được: TV tự mở và lấy phần giữa. Màn hình mã QR chừa lề trên dưới, không còn chạm mép TV.
- TV Home: chọn số hàng ứng dụng thấy ở màn hình đầu (Tuỳ chỉnh → Số hàng ứng dụng, và trong hộp TV Home của web), cho số thập phân như 1.2 hay 3.4; nhiều quá thì dừng ở chỗ hàng chạm đồng hồ hoặc widget. Số nguyên (1, 2…) chừa nửa hàng trống phía dưới, các hàng sau ẩn đến khi bấm xuống. Khi chỉnh số hàng hay số cột trên TV, bảng Tuỳ chỉnh tạm ẩn, chỉ còn ô số ở góc để xem trước ngay, lưới trượt mượt sang chỗ mới; OK hoặc Back để quay lại bảng. Giữ OK trên ảnh đã gửi để xoá (hỏi trước). Trang trên chính TV (Thiết lập → TV Home): nút tải ảnh mở mã QR của TV Home để gửi từ điện thoại, giữ OK trên ảnh để xoá.
- TV Home: không dựng lại cả lưới mỗi khi một app bật tắt một phần của nó mà tên và biểu tượng vẫn y nguyên (trên box FPT có app làm vậy mỗi 15 giây, làm lưới nháy và tốn CPU); lưới cũng không còn giật mỗi phút khi đọc lại widget.
- TV Home mượt hơn trên TV yếu: bóng đổ của ô app hiện ngay thay vì chạy hiệu ứng, ô widget vẽ nền kính mờ theo cách nhẹ hơn cho GPU. Trên BRAVIA (Android 9): khung hình trễ khi lướt ngang giảm từ 41% xuống 13%, cú giật lớn nhất khi cuộn giảm từ 73 ms xuống 56 ms. Khung kính (kiểu focus Kính) giống kính thật hơn: viền sáng ở các góc, mờ dần ở cạnh, thêm một đường viền mảnh bên trong, bỏ quầng sáng nhiều vòng (trước thấy rõ từng vòng).
- TV Setup → Quản lý trên TV: chuột Air Mouse (hay chuột USB) bấm và cuộn được cả nửa phải màn hình. WebView của TV bỏ mọi cú bấm và lăn chuột ở bên phải mốc 1080 px (như thể màn hình đứng), nên tab Tự động, Thiết lập và các nút bên phải không ăn; giờ cú bấm đi vào như một cú chạm, còn lăn chuột thì trang tự cuộn khung dưới con trỏ.
- Air Mouse: chuột không còn mất sau khi tắt hoặc bật hình trên điện thoại. Chuột nằm trong phiên scrcpy đã tạo ra nó; phiên đổi thì chuột được tạo lại ở phiên mới.
- App điện thoại: ô nhập trong các hộp thoại (Gửi thông báo lên TV...) có nền và viền, viền xanh khi đang gõ; trước cùng màu với hộp thoại nên bị chìm.
- Tối ưu TV: không tắt sẵn `com.xiaomi.tvqs.overseas.y24` nữa (trên Xiaomi đời mới nó cũng là bảng cài đặt nhanh); thêm TCL `tclhome_passive` (đẩy nội dung quảng cáo lên màn hình chính lúc khởi động).
- TV Home: về màn hình chính thì hỏi Android có app nào đổi không (Android 8+), bắt cả thay đổi lỡ mất khi đang ẩn; thiếu RAM thì dọn ảnh xem trước của bảng tùy chỉnh, khi đang ẩn thì cả hình nền và logo, quay lại dựng lại.
- Cập nhật TV Home (nút Cập nhật, hay TV Setup tự cập nhật khi TV đang chờ): TV Home đang hiện thì sau khi cài nó hiện lại; trước đó Android mở app dùng gần nhất vào chỗ nó (một box FPT tự hiện TV Channels dù không ai bấm).
- TV Home: đổi từ ảnh sang nền màu chuyển thì viên 3 nút góc trên phải đổi theo; trước nó giữ màu của ảnh cũ.
- TV Games: nghiêng điện thoại để ngắm (Bắn bóng bay, Bida, Air Hockey, Đập chuột, Chém hoa quả) chạy được trên trình duyệt điện thoại: con quay chỉ có ở trang https, nên tay cầm có thêm cổng https riêng (chứng chỉ tự ký, QR vẫn là http). Bấm "Bật nghiêng" sẽ hiện hướng dẫn trước (trình duyệt cảnh báo, bấm Nâng cao rồi Tiếp tục; iPhone thêm bước Cho phép), rồi mới chuyển sang https. Cùng một điện thoại vào lại bằng https thì giữ nguyên ghế; kết nối treo quá 5 giây thì tự thử lại. Game web nhận thêm hướng và chuyển động 3D của điện thoại (`motion` trong WEBGAMES.md).
- TV Games: tải lại game web. Trên TV, giữ OK ở game web → "Mở bản mới nhất"; trên điện thoại, menu ⚙ → "Tải lại game" (chỉ hiện khi đang chơi game web). Trang được tải mới, bỏ qua bộ nhớ đệm của TV, các điện thoại vẫn giữ kết nối.
- Game bài trên TV (Tiến lên, Mèo nổ, Bài màu): bảng bài của người chơi bằng remote gọn hơn (còn khoảng 29% chiều cao màn hình), nền trong hơn, luôn một hàng và nằm gọn trong màn hình; bàn chơi thu nhỏ ở phía trên thay vì bị che, đúng với các cỡ TV 16:9 và 21:9.
- TV Home: dùng một trang web làm hình nền và màn chờ (vd. Immich Kiosk trong nhà, http hoặc https); trang không tải được thì TV dùng nền màu (#1). Tùy chỉnh → Hình nền → "Trang web" hiện mã QR để dán link từ điện thoại (hoặc dùng trang đã lưu). Chế độ cập nhật: trang chạy thật, hoặc chụp ảnh trang mỗi 1/5/15/30/60 phút (có thể giữ trang chạy ngầm để không mất vị trí, như Immich); trang Quản lý có đủ các lựa chọn này. Đổi hình nền hay thôi chạy trang thì WebView được giải phóng hẳn, trả lại khoảng 60–110 MB RAM (đo trên box FPT).

**English**
- TV Home: on TVs short of memory (a Coocaa), coming back from YouTube could leave the wallpaper blurred and every app logo gone until Home was left and opened again; it comes back in full now. With motion off, the chosen app tile still grows (only the glass showed, round a small logo); TV Games too.
- TV Home: set a photo from a phone as the background, with no TV Setup or phone app. Customize → Background → "Your photo from a phone" shows a QR code and a short address; the phone scans it, picks a photo and sees it in the TV's 16:9 frame (centred cover crop, drag or pinch to adjust), the photo is resized to the TV's size and sent, and the TV changes its background at once with a message. TV Home runs a tiny LAN server for this, with a random token (new each time it opens) in the address (no token: 403), a 4 MB cap, and it stops when the screen closes or after 10 minutes. The photo is saved the same way as photos uploaded from the other apps, so the two stay compatible.
- TV Home settings → Upload your photo (web page): a 16:9 preview to drag and zoom the crop before sending (one shared crop function with the phone page).
- TV Home settings: uploading a photo as the background did nothing in the phone app (and the TV's own Manage) with pickers that answer with a multiple pick (Android 13+'s photo picker, POCO / Xiaomi galleries); it is received now. "Upload your photo" sits right over the pictures, filled; the timed rotation is titled "Change automatically".
- Dialogs: messages (sending, done, errors) showed under an open dialog, unseen; they come over it now. The title and ✕ stay at the top while scrolling, with rounded corners and no gap (Manage channels). Manage channels has a line icon like the other buttons.
- Home screen (Setup tab): on Google TV, picking TV Home or another launcher now also turns the Google TV launcher off, so the remote's Home key opens the one picked (before, only the default changed and the Google TV launcher still took the Home key, seen on a Coocaa TV). Picking Google TV again puts everything back.
- Terminal (Files tab): each command and its output have their own copy button, plus Copy all and Clear; earlier commands open in a popup with a search box, a long command kept to one line (the old drop-down wrapped long ones).
- TV Games: some boxes' remotes (FPT) say they are a game pad, so one key took seat 1 and a card game lost your hand from the screen. Only a real pad (sticks, or A/B… buttons) counts as one now.
- TV Games: the lobby no longer sits on "Loading 100%" for seconds; the title stays put when the loading line goes. A NES game downloaded on first open goes straight into the game, no jump or flash of the library first. Boom Cats' and Quiz's pictures show the game being played (were the end screen / a "?"); the TV fetches a picture again when the catalog changes it.
- TV Games: a phone in the lobby no longer sees its cards; they show once the game starts.
- TV Setup: when Developer options are still off (the TV only says “not available for this user”), it opens About for the 7 presses on “Build”; when the TV locks them, it says so.
- Health: "Picture stream" says "watching · N devices" when the picture is open elsewhere (the phone app's remote screen or PiP, another device) instead of "not viewing".
- TV Games, hidden faults fixed: a phone that drops or rejoins has its held keys released (before, a character kept running one way); the pad page never opens two connections at once; a silent connection is closed (15 s for HTTP, 75 s for a pad) instead of kept forever; a broken ROM: Retry and Back on the error card work with the remote (before, OK went back to the lobby); quick save and ROM downloads write a temporary file then rename it (a power cut no longer spoils the old file); deleting a game deletes only its own saves; cover pictures no longer stack.
- TV Games / TV Channels: the "installed" message shows only when the version really changed; a failed look-up of the app on the TV is tried again after a minute (it was remembered for 6 hours).
- TV Games: the library's background takes a dark shade of the focused game's picture colour, console-style; it fades once the focus rests, instantly with motion off. No picture or a grey one: the plain background. The site demo does the same (instead of a blurred picture), and its Quiz tile has its picture again.
- TV Games: on the phone pad (navigate mode), holding OK half a second opens the focused game's menu (favourites, folder, delete…), as holding OK on the TV remote does; the phone buzzes when it takes. The phone's Back now closes that menu (it was blocked outright in the library).
- Air Hockey: the phone is a touchpad (as in Balloons): drag to move your mallet; the left player's touchpad is on the left half of the phone, the right player's on the right. A real pad still uses its stick / D-pad.
- Caro: one press on player 1's phone moved the cursor two cells (the app sent the pad button and a stand-in arrow key, and caro took both); now one, also with an older TV Games. The stick now moves the cursor in caro for all four players (before only player 1, through the stand-in keys). TV Games no longer sends the stand-in keys to a game that says it reads the pads itself (`tvpad.ownKeys()`).
- Air Hockey: the phone's touchpad is shaped like your half of the rink (near square), not a long strip on a phone held sideways.
- TV Home → Your photo from a phone: every photo said "The TV could not read that photo" (the phone's page loaded its crop code without the key and got nothing); fixed. A photo the phone's browser cannot open (HEIC, 50-200 MP) is now sent as it is: the TV opens it and keeps the middle. The QR screen keeps a margin above and below instead of touching the TV's edges.
- TV Home: choose how many rows of apps the first screen shows (Customize → App rows, and the web's TV Home box), tenths allowed such as 1.2 or 3.4; too many stops where the rows meet the clock or the cards. A whole number (1, 2…) keeps half a row clear below, the rows after it hidden until you press down. Setting rows or columns on the TV, the Customize panel steps aside for a number in the corner so the change shows at once, the grid gliding to its place; OK or Back returns to the panel. Hold OK on a photo you sent to delete it (it asks first). The page on the TV itself (Setup → TV Home): the upload button opens TV Home's QR to send from a phone, and OK held on a photo deletes it.
- TV Home: the grid is no longer rebuilt when an app turns a part of itself on or off with its name and icon unchanged (an app on the FPT box does it every 15 s: the grid flickered and spent CPU); nor does it jump each minute as the cards are read.
- TV Home runs smoother on weak TVs: an app tile's shadow appears at once instead of animating, and widget cards draw their frosted background in a way that is cheaper for the GPU. On a BRAVIA (Android 9), late frames while moving sideways dropped from 41% to 13%, and the worst stutter while scrolling dropped from 73 ms to 56 ms. The glass focus looks more like real glass: its rim is bright at the corners and fades along the sides, with a thin inner edge, instead of a glow drawn as rings you could see one by one.
- TV Setup → Manage on this TV: Air Mouse (or a USB mouse) clicks and scrolls on the right half of the screen too. The TV's WebView dropped every mouse click and wheel right of 1080 px (as if the screen stood upright), so the Automation and Setup tabs and the buttons on the right did nothing; a click now goes in as a touch, and a wheel the page did not take scrolls the box under the pointer.
- Air Mouse: the pointer no longer disappears after the picture is turned off or on in the phone app. The mouse lives in the scrcpy session that made it; when the session changes, it is made again there.
- Phone app: fields in dialogs (Notify the TV...) have a fill and an edge, blue while typing; they were the dialog's own colour and disappeared into it.
- Optimize TV: `com.xiaomi.tvqs.overseas.y24` is no longer ticked (on newer Xiaomi sets it is also the quick settings panel); TCL `tclhome_passive` added (pushes promoted content onto the home screen at boot).
- TV Home: on return it asks Android which apps changed (Android 8+), catching changes missed while hidden; low on memory it frees the customize panel's thumbnails, and while hidden the wallpaper and logos, rebuilt on return.
- Updating TV Home (the Update button, or TV Setup's own update while the TV sleeps): when TV Home was on screen it comes back after the install; Android used to bring up the last app used in its place (an FPT box showed TV Channels with nothing pressed).
- TV Home: switching from a photo to a gradient background now updates the three-button capsule at the top right; it kept the old photo's colours.
- TV Games: tilting the phone to aim (Balloons, Pool, Air Hockey, Moles, Slice) works in the phone's browser: the gyroscope is only given to https pages, so the pad has its own https port too (self-signed, the QR stays http). "Turn on tilt" first explains the steps (the browser's warning: Advanced, then Proceed; on an iPhone also Allow), then moves to https. The same phone coming back over https keeps its seat; a connection stuck over 5 s retries. Web games also get the phone's 3D attitude and motion (`motion` in WEBGAMES.md).
- TV Games: reload a web game. On the TV, hold OK on a web game → "Open the latest version"; on the phone, the ⚙ menu → "Reload the game" (only while a web game is on). The page is fetched fresh, past the TV's cache, and the phones stay connected.
- Card games on TV (Tiến lên, Mèo nổ, Bài màu): the hand panel for the player using the TV remote is now compact (about 29% of the screen height), more translucent, always a single row and fully on screen; the table shrinks above it instead of being covered, on 16:9 and 21:9 TVs.
- TV Home: use a web page as the background and screensaver (e.g. a LAN Immich Kiosk, http or https); if the page can't load the TV shows a plain gradient (#1). Customize → Background → "Web page" shows a QR to paste the link from a phone (or reuse the saved one). Update mode: the live page, or a picture of it every 1/5/15/30/60 minutes (optionally keeping the page running so it keeps its place, as Immich does); the Manage page has the same choices. Changing the background or stopping the page fully frees the WebView, giving back about 60–110 MB of RAM (measured on an FPT box).

## 0.18.1 - 2026-10-22

Web 0.18.1 · app điện thoại 0.18.1 · app TV 0.18.1 · TV Home 0.5.1 · TV Channels 0.3.1 · TV Games 0.2.1

**Tiếng Việt**
- Sửa giao diện sau một vòng rà soát:
  - Trang web: hộp tạo cảnh chọn phím / ngõ vào bằng danh sách; báo khi TV không có ngõ vào.
  - TV Setup: ô nhật ký cuộn lại được bằng D-pad; Back khi đang cài launcher thì dừng việc cài.
  - TV Channels: hết luồng thì OK thử lại; ngôn ngữ giữ như đã chọn.
  - TV Games: phím Menu trên game mở menu; ROM hỏng báo lỗi thay vì màn đen; tải core có nút Hủy.
  - Game web: thắng rồi OK không bỏ qua màn kết thúc, OK chơi lại; caro chơi được bằng remote; tên dài không tràn.
- Đố vui **chơi một mình bằng remote**: không có điện thoại thì nhấn OK, mũi tên chọn đáp án, OK trả lời (OK lúc xem đáp án là qua câu luôn). **Bảng điểm cao** (10 lượt cao nhất, lưu trên TV) hiện ở màn đầu và màn kết thúc, ghi cả điểm người chơi điện thoại; phá kỷ lục thì báo "Kỷ lục mới!".
- TV Games, game web:
  - Có màn chờ tải (vòng xoay + phần trăm); mạng chậm thì báo đang chậm. Chờ tới 20 giây mới báo lỗi (box yếu như FPT cần hơn 10 giây).
  - Bấm Thử lại sau khi lỗi mạng không còn kẹt ở phòng chờ: OK bắt đầu lại được, Back thoát được.
  - TV thiếu bộ nhớ làm game bị đóng thì hiện thẻ báo và Thử lại, không văng app.
  - Thư viện: phải ở cuối hàng thì xuống đầu hàng sau, trái ở đầu hàng thì lên cuối hàng trước (như TV Home).
  - Đập chuột chơi được bằng remote (mũi tên + OK). Hết game Kit có 2 nút Chơi lại / Về menu chọn bằng remote, không còn bảo bấm Start.
  - Bài màu, Tiến lên, Mèo nổ…: lá không đánh được tối đi chứ không trong suốt.

**English**
- UI fixes from an audit:
  - Web page: a scene's key or input is picked from a list; a TV with no inputs says so.
  - TV Setup: the log scrolls back with the D-pad; Back while installing a launcher stops it.
  - TV Channels: every stream failed, OK tries again; the language stays as chosen.
  - TV Games: Menu on a game opens its menu; a bad ROM shows an error, not black; the core download can be cancelled.
  - Web games: OK on a win no longer skips the end screen, OK plays again; caro plays with the remote; long names fit.
- Quiz **plays alone with the remote**: with no phone press OK, the arrows pick an answer, OK answers (OK on the reveal goes straight on). **High scores** (the best 10, kept on the TV) on the start and end screens, phone players' too; a record says "New record!".
- TV Games, web games:
  - A loading screen (spinner + percent), saying when the network is slow; the error waits 20 s (weak boxes like FPT need over 10 s).
  - Retry after a network error no longer leaves the lobby stuck: OK starts again, Back leaves.
  - The TV running out of memory shows a card with Retry instead of closing the app.
  - Library: Right on a row's last game goes to the next row's first, Left on the first to the row above's last (as TV Home).
  - Whack-a-Mole plays with the remote (arrows + OK). Kit games' end screen has Play again / Menu buttons for the remote, no more "press Start".
  - Color cards, Tiến lên, Exploding cats…: cards you cannot play are darker, not see-through.

## 0.18.0 - 2026-10-22

Web 0.18.0 · app điện thoại 0.18.0 · app TV 0.18.0 · TV Home 0.5.0 · TV Channels 0.3.0 · TV Games 0.2.0

**Tiếng Việt**
- TV Home, TV Channels, TV Games **tự báo khi có bản mới**: mở app (tối đa 12 giờ một lần) mà có bản mới thì hỏi **Cập nhật ngay / Để sau** (một ngày) **/ Bỏ qua bản này**. Cập nhật thì tải ngay trên TV (có %, Hủy được), file được kiểm chữ ký như mọi bản phát hành; lần đầu Android bắt bật "Cài ứng dụng không rõ nguồn" cho app: mở thẳng công tắc đó, bật xong quay lại là tự cài tiếp. Không mất gì đã lưu. Bản cài trước đó (chưa biết tự hỏi) được TV Setup cập nhật ngầm, chỉ lúc app đó không mở trên màn hình (TV Home: lúc mở app khác hoặc TV ngủ).
- TV Games: các nút trên đầu cùng một cỡ (cao bằng nhau, cách đều), thẳng lề với tên app và tiêu đề mục.
- App điện thoại, Air Mouse **không còn màn riêng**: một nút dưới phím mũi tên (có icon) chọn giữa **Phím mũi tên / Touchpad / Air Mouse**, chỗ phím mũi tên thành ô chuột (Thêm → Air Mouse bật / tắt nó, sáng lên khi đang bật; bật lên là màn tự cuộn tới ô chuột; nút ✕ mờ ở góc trên trái ô chuột để tắt khi ô che hết màn). Kéo trên ô chuột không còn cuộn cả màn. Giữ yên ngón trên ô (rung) là nhấn giữ chuột, rồi xoay điện thoại hoặc kéo ngón để bôi đen chữ hay kéo thả. Bỏ nút Click, Dừng, "Giữ để di chuyển" và giữ lâu = Back. Gyroscope chỉ chạy khi ô chuột đang hiện trên remote.
- TV Games: nút **4 / 5 / 6 cột** cạnh Làm mới để thấy nhiều game hơn trên màn; các nút trên đầu gọn lại (Làm mới chỉ còn icon, quay khi đang tải; nút lọc ghi "Thể loại" khi chưa chọn, chọn rồi chỉ ghi giá trị, không còn "…: Tất cả"); danh sách Thể loại có icon cho từng loại. Thoát game về thư viện không còn dựng lại cả màn, cuộn lên đầu rồi trượt xuống: danh sách giữ nguyên, đúng game vừa chơi. Hộp tạo / đổi tên nhóm: nút OK có icon, phím Xuống từ ô nhập đi tới OK và Đóng (trước kẹt trong ô nhập).
- Thư viện launcher: viền xanh của launcher đang dùng chạy đủ quanh thẻ (ảnh xem trước từng che mất nửa trên).
- Cập nhật TV Setup cùng lúc với cài / cập nhật TV Channels, TV Games, TV Home trên TV yếu (box FPT Play): không còn "Mất kết nối với TV giữa chừng" làm hỏng cả hai. TV bận ghi file trả lời chậm thì chỉ lệnh đó chờ, kết nối ADB giữ nguyên.
- App điện thoại: cài / cập nhật TV Channels, TV Games, TV Home cũng chạy nền với thông báo (trước chỉ chép file và TV Setup), và lần đầu hỏi cho chạy nền không giới hạn pin (MIUI / POCO cắt mạng của app khi chuyển sang app khác).
- Sức khỏe → Riêng tư: app của TV Remote (TV Setup, TV Home, Channels, Games) không còn đứng đầu "Đáng xem kỹ" mà nằm nhóm riêng, gập lại, có câu nói vì sao chúng cần các quyền đó. App có trợ năng được nút **Tắt trợ năng**; app người dùng cài được nút **Gỡ**.
- Tùy chỉnh TV Home → Hình nền: nút **Tải ảnh của bạn** lên đầu mục (trước nằm lẫn giữa các ô), ảnh đã tải đứng đầu; đang gửi ảnh thì nút quay và ghi "Đang gửi ảnh 1/3 lên TV…".
- Tối ưu TV: không bao giờ tắt launcher gốc của TV CVTE (`com.cvte.tv.launcher.*`: một TV JVC kẹt ở logo khởi động, mất ADB, cleanyourtv #741) và hai dịch vụ TCL mà phím Nguồn vào cần (`com.tcl.interactive`, `com.tcl.ttvs`). Hướng dẫn TV Home: trang Tài khoản và hồ sơ của Google TV trống khi dùng TV Home, cách đổi hồ sơ.
- TV Games: game bài và cờ nhiều người trên TV, mỗi người cầm bài trên điện thoại của mình (tay cầm có kiểu "bài": chạm hoặc vuốt để chọn lá, nút Đánh / Bỏ lượt / Gợi ý). Máy chơi thay ghế trống, điện thoại vào giữa ván thì nhận ghế đó. Có Tiến lên miền Nam, Cờ caro, Bài màu (kiểu Uno), Mèo nổ, Cờ cá ngựa, Cờ tỷ phú, Bi-da, Đặt bom. Lá bài trên điện thoại vẽ như bài thật (mặt oval, chữ ở hai góc, lá không đánh được thì mờ đi), nút có biểu tượng. Các game này phỏng theo gamehub24: góc dưới màn hình ghi nguồn, bấm ↓ trên remote hiện mã QR mở gamehub24.pages.dev trên điện thoại. Cần TV Games mới.
- TV Games: giữ OK trên một game NES / SNES / GBA… → **Xóa khỏi TV**: xóa file game, bản lưu, khỏi Yêu thích / nhóm và lối tắt (hỏi lại trước khi xóa).
- TV Games: bấm một game ở Gợi ý thì hiện **hộp đang tải** (Đóng / Back để hủy, lỗi thì có Thử lại) và **tải xong vào game luôn**, không phải bấm lần nữa. Phòng chờ: chưa ai quét QR thì nút OK ghi **"Chơi bằng remote"** và game 1 người vào ngay, không còn báo "Mới có 0/1 người chơi" (remote là người chơi 1); phòng chờ hiện đúng ảnh của game vừa tải.
- TV Games, game NES / SNES…: remote không có nút Start nên game đứng ở màn "PUSH START"; giờ **nút ⏯ là Start**, hoặc Back → **Bấm Start** (vào game chỉ bằng remote thì có dòng nhắc). Chip "📱 Quét để vào" không còn hiện mỗi lần vào game (không có QR nào để quét); chip chỉ hiện khi một điện thoại vào hay rời giữa ván.
- TV Games, game NES / SNES…: **Gán nút remote** (Back → Gán nút remote): bấm nút trên remote mình muốn làm Start, Select, B (nút màu, nút số, ⏯…), nhớ cho mọi game. App TV Remote có thêm **Game: Start / Select / B** trong Công cụ. Bảng Tạm dừng, popup và bảng gán nút cùng một kiểu (nền tối mờ, card như TV Home), có icon, mã QR to hơn.
- TV Home: giữ OK trên một app → **Di chuyển** (thay cho Sang trái / Sang phải), đi tự do qua mọi hàng (mục yêu thích chỉ là mấy ô đầu: kéo một app vào đó là nó thành yêu thích, ô cuối bị đẩy xuống; lưới có thứ tự riêng, không còn bắt buộc A-Z): app nổi lên với viền xanh, các app khác mờ đi, bấm mũi tên để đưa đi và app khác trượt vào chỗ trống, OK lưu, Back hủy (Home cũng hủy); dòng gợi ý phím hiện ở giữa phía trên, không che app. Menu giữ OK bỏ "Ghim vào / Bỏ khỏi yêu thích" (Di chuyển làm việc đó), app nào cũng Ẩn được. Không widget thì hàng hai chỉ ló lên một chút (khoảng 1/5 ô, trước là nửa ô).
- TV Games, game bài và cờ (Tiến lên, Bài màu, Mèo nổ, Cờ cá ngựa, Cờ tỷ phú): **chơi một mình bằng remote TV**, không cần điện thoại. Ghế 1 hiện bảng bài/nút ngay trên TV: mũi tên chọn, OK đánh; một điện thoại vào ghế 1 thì bảng tự ẩn. Bài trên tay xếp chồng như cầm quạt (lá đang chọn nhô lên), nút có icon và chữ ngắn (🎲 Gieo, 🛒 Mua, 🏁 Hết lượt…).
- Quản lý kênh (TV Channels): chọn quốc gia bằng **cửa sổ riêng có ô tìm** (tên hoặc mã nước) thay cho danh sách thả xuống dài; mỗi nước hiện **số kênh**, sắp xếp được theo **Tên A-Z** hoặc **Nhiều kênh nhất**.

**English**
- TV Home, TV Channels and TV Games **tell you about a new version**: opened (at most every 12 hours) with a newer one out, they ask **Update now / Later** (a day) **/ Skip this version**. Update downloads it on the TV (with %, can be cancelled), checked against the release's signature like every update; the first time Android wants "Install unknown apps" on for the app: that switch opens directly, and coming back with it on goes on with the install. Nothing saved is lost. Copies installed before this (which cannot ask yet) are updated quietly by TV Setup, only while that app is not on the screen (TV Home: while another app is open or the TV sleeps).
- TV Games: the buttons at the top are one size (same height, even gaps) and line up with the app's name and the section titles.
- TV Games, card and board games (Tiến lên, Color Cards, Boom Cats, Ludo, Tycoon): **play alone with the TV remote**, no phone. Seat 1's hand and buttons show on the TV: arrows pick, OK plays; a phone taking seat 1 hides them. The hand fans out with cards overlapping (the focused one lifts), and the buttons have an icon and a short word (🎲 Roll, 🛒 Buy, 🏁 End turn…).
- TV Games, NES / SNES… games: **Map remote keys** (Back → Map remote keys): press the remote keys you want as Start, Select, B (colour keys, numbers, ⏯…), kept for every game. The TV Remote app gains **Game: Start / Select / B** under Tools. The pause card, popups and the mapping card share one look (the screen dimmed, TV Home's card), with icons and a bigger QR.
- TV Games, NES / SNES… games: the remote has no Start key, so a game stayed on "PUSH START"; now **⏯ is Start**, or Back → **Press Start** (a line says so when the game starts with the remote only). The "📱 Scan to join" chip no longer shows at every start (there was no QR on screen); it shows only when a phone joins or leaves mid-game.
- TV Games: choosing a game in Suggestions shows a **downloading card** (Close / Back cancels, Retry on a failure) and **opens the game once it is in**, no second press. The lobby: with nobody scanned in, OK reads **"Play with the remote"** and a one-player game starts at once, no more "Only 0 of 1 players" (the remote is player 1); the lobby shows the downloaded game's picture.
- TV Games: hold OK on a NES / SNES / GBA… game → **Delete from the TV**: the file, its saves, its place in favourites / folders and its shortcut go (asked first).
- Phone app, Air Mouse **has no screen of its own**: one button under the arrows (with an icon) picks **Arrow keys / Touchpad / Air Mouse**, and the arrows turn into the mouse pad (More → Air Mouse turns it on and off, lit while on; switching it on scrolls the pad into view; a faint ✕ in the pad's top-left corner turns it off when the pad fills the screen). Dragging on the mouse pad no longer scrolls the whole screen. A finger held still on the pad (a buzz) holds the mouse button, then moving the phone or the finger selects text or drags. The Click and Pause buttons, "Hold to move" and long press = Back are gone. The gyroscope runs only while the mouse pad shows on the remote.
- TV Games: a **4 / 5 / 6 per row** button beside Refresh fits more games on the screen; the buttons on top are smaller (Refresh is an icon that turns while it asks; a filter reads "Genre" until one is chosen, then the value alone, no more "…: All"); the Genre list has an icon for each genre. Leaving a game no longer rebuilds the library, jumps to the top and slides back down: the list stays as it was, on the game just played. The new / rename folder box: OK has its icon, and Down from the field goes on to OK and Close (it used to stay stuck in the field).
- Launcher gallery: the blue edge of the launcher in use runs all around its card (the preview picture hid its top half).
- Updating TV Setup while TV Channels, TV Games or TV Home installs, on a weak TV (an FPT Play box): no more "Lost the TV midway" breaking both. A TV slow to answer while it writes a file makes only that command wait; the ADB connection stays.
- Phone app: installing or updating TV Channels, TV Games and TV Home also goes on in the background with its notification (before: only copies and TV Setup), and the first time it asks to run without battery limits (MIUI / POCO cut the app's network once you switched apps).
- Health → Privacy: TV Remote's own apps (TV Setup, TV Home, Channels, Games) no longer top "Worth a close look": they have their own folded group saying why they hold those permissions. An app with accessibility gets **Turn off accessibility**; an app the user installed gets **Remove**.
- Customize TV Home → Background: **Upload your photo** sits in the section's head (it was a tile lost among the others), uploaded photos come first; while sending, the button spins and says "Sending photo 1/3 to the TV…".
- Optimize TV: never turns off a CVTE TV's own home (`com.cvte.tv.launcher.*`: a JVC hung on its boot logo with ADB gone, cleanyourtv #741) or the two TCL services the Source key needs (`com.tcl.interactive`, `com.tcl.ttvs`). TV Home guide: Google TV's Accounts & profiles page is empty while TV Home is in use, and how to switch profile.
- TV Games: card and board games for several players on the TV, each holding their hand on their own phone (the pad's "cards" layout: tap or swipe to pick, Play / Pass / Hint). Bots fill empty seats and a phone joining mid-game takes one over. Tiến lên (Vietnamese poker), Gomoku, Color Cards (Uno-like), Boom Cats, Ludo, Tycoon, Pool and Bombers. Cards on the phone are drawn like real ones (an oval face, the mark in two corners, cards that cannot be played now dimmed), and buttons have icons. The games are ported from gamehub24: a corner of the screen says so, and Down on the remote shows a QR that opens gamehub24.pages.dev on a phone. Needs the new TV Games.
- TV Home: hold OK on an app → **Move** (replaces Move left / Move right), freely across every row (the favourites are only the first places: carry an app there and it is one, the last one steps down; the grid has its own order now, no longer fixed A-Z): the app lifts with an accent ring, the others dim, the arrows carry it while the others slide into the gap, OK saves, Back cancels (Home cancels too); the key hint sits at the top centre, over no app. The hold-OK menu drops "Pin to / Remove from favourites" (Move does it), and any app can be hidden. With no widgets the second row only peeks (about a fifth of a tile, was half).
- Manage channels (TV Channels): the country is picked in **its own window with a search** (name or code) instead of a long drop-down; each country shows **how many channels** it has, sorted by **Name A-Z** or **Most channels**.

## 0.17.0 - 2026-10-22

Web 0.17.0 · app điện thoại 0.17.0 · app TV 0.17.0 · TV Home 0.4.0 · TV Channels 0.2.0 · TV Games 0.1.0

**Tiếng Việt**
- **Kiểm tra quyền riêng tư** (Sức khỏe → Riêng tư, cả 3 app): quét nền trên TV (một luồng ADB, ưu tiên thấp, mỗi lần một app), app hiện dần: micro / camera / vị trí dùng gần đây, trợ năng, đọc thông báo, quản trị thiết bị, vẽ đè, ACR / theo dõi / quảng cáo đã biết. Chỉ nói điều đã thấy. Có **Thu hồi quyền** (cấp lại được) và **Tắt app** (hoàn tác chung với Tối ưu TV), nút Dừng.
- App điện thoại: **nút Thu nhỏ hình cạnh nút toàn màn hình thả hình TV nổi** trên mọi màn hình của app (vẫn bấm phím, mở Quản lý / Cài đặt; rộng 60% màn hình, hai ngón để phóng to / thu nhỏ (nhớ cỡ), kéo đặt ở đâu cũng được, chạm để đặt về chỗ cũ, ✕ để tắt hình). Hình đang nổi mà ra màn hình chính / app khác thì vào PiP của Android (có nút nghe / tắt tiếng và đóng; đóng thì TV ngừng gửi hình). Mở Quản lý / Cài đặt / Giới thiệu cũng giữ hình nổi thay vì ngắt.
- TV Home: **phím Input của remote chạy khi đang ở app khác** (TV Home trả lời `VIEW_INPUTS`, hiện menu đầu vào); mở một đầu vào ghim vào app TV của hệ thống thay vì để app lạ nhận. Không còn chọn nhầm màn hình test của hãng (`factorytest`) làm Home khi hoàn tác / giữ lại. Chép file sang TV ghi ra `.part`, kiểm tra kích thước (và md5) rồi mới đổi tên, và cấp quyền đọc cho file app đọc (Android 14).
- Optimize TV: **thêm 35 gói gợi ý từ 83 danh sách TV mới của cleanyourtv** (trình cài app tự động, ACR Samba / Alphonso, quảng cáo / push / demo của Skyworth, Xiaomi, Sony, Fire TV…) và giữ lại họ gói `com.tianci.*` / `com.coocaa.*` mà tắt đi là mất công tắc ADB (Skyworth 8R40); danh sách ký đọc từ site, không cần bản mới.
- TV Home: **số cột lưới app chỉnh được, 4 đến 8** (mặc định 5), trong hộp TV Home của trang web / app điện thoại và ngay trên bảng Tuỳ chỉnh của TV; chỉ hiện với TV Home có hỗ trợ.
- **TV Games cài / mở / cập nhật từ mọi app** (tab TV → thẻ Game trên TV), giống TV Channels; bản phát hành chưa có `tv-games.apk` thì thẻ báo "có trong bản phát hành tới" thay vì lỗi. Phần cài chung của TV Channels và TV Games gom về một chỗ (`OwnApp`).
- **Mã Downloader nằm trong `docs/data/downloader.json` trên site, có chữ ký** (cùng khoá với danh sách launcher): app đọc từ site, rồi GitHub, rồi bản đã lưu, rồi bản đóng sẵn; danh sách không có chữ ký bị bỏ qua. Chữ trong app nhận `{code}` thay vì chứa mã.
- TV Games: **cuộn chuột (thanh cuộn của Air Mouse) cuộn thư viện ở mọi chỗ con trỏ đứng**, trước đây chỉ cuộn khi con trỏ nằm giữa các thẻ, đứng trên thẻ là không cuộn (nên "một lúc sau thanh cuộn hết tác dụng" khi con trỏ trôi theo gyroscope). Air Mouse: vạch trên thanh cuộn thưa ra (18 dp).
- Quản lý kênh TV Channels (trang web): **sửa tại chỗ rồi Lưu một lần**. Bấm ☆ / ＋ đổi ngay trên nút (không gửi sang TV, không vẽ lại, danh sách không nhảy về đầu); thanh dưới "N thay đổi · Huỷ · Lưu" gửi cả trạng thái trong một lần, có tiến trình, lỗi thì giữ nguyên thay đổi. Đóng khi chưa lưu hỏi "Lưu thay đổi?" (Lưu / Bỏ / Ở lại). Chip nhóm viết "VTV (6)"; thể loại iptv-org dịch sang tiếng Việt (Tổng hợp, Khác, Tin tức...).
- TV Games: **4 game party mới tự làm cho nhiều người chơi** (web, 60 fps, âm thanh WebAudio, có CPU điền chỗ trống, 3 ván thắng): **Air Hockey** (1-2 người), **Đại chiến xe tăng** (2-4, đạn nảy tường), **Đua xe ánh sáng** (2-4) và **Sumo húc** (2-4, sàn thu nhỏ dần). Danh mục có thêm trường `genre` (action, sports, quiz, racing, shooter, puzzle, platformer, party, arcade, rpg) cho bộ lọc thể loại của thư viện; `dev/sign_games.py` kiểm tra giá trị.
- TV Games Gợi ý: **6 game NES tự do mới** (2 người: Concentration Room, RHDE: Furniture Fight, Coco Battle Royale II; thêm Thwaite, Runner, Ghosts and Graves), mỗi game có ảnh và thể loại; ROM nằm trong `docs/games/roms/` kèm giấy phép.
- TV Games thư viện kiểu Apple TV: thẻ game dùng đúng viền focus của TV Home (vòng xanh 3 dp + viền trắng, phóng 1,12, lò xo); dưới thẻ đang chọn hiện tên và một dòng nhỏ (số người · thể loại · máy), không còn chip ở góc. Ô **tìm theo tên** (không dấu, bàn phím TV) và nút lọc theo số người / máy / thể loại; **Yêu thích** và **nhóm** của riêng bạn (giữ OK trên game: thêm vào Yêu thích / nhóm, ghim); **ghim game hoặc nhóm ra màn hình chính TV Home** (`tvgames://play/<id>`, `folder/<id>`).
- TV Games: **ngắm bằng gyroscope của điện thoại** (Công cụ > Ngắm TV Games): app điện thoại vào cùng WebSocket như một tay cầm, gửi `m dx dy` từ gyroscope (gộp mỗi 8 ms ở luồng riêng), nút lớn = Bắn; TV Games ghi "cổng token" vào `files/pad.txt` để ADB đọc, không cần quét mã. Trình duyệt không làm được vì chặn cảm biến trên trang http (dùng touchpad)
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- TV Games: **phòng chờ mới** như game console: nền mờ theo ảnh game và màu nhấn lấy từ ảnh, ảnh game trong khung, thẻ QR, 1-4 ô người chơi (luôn vừa màn hình, 1080p và 720p), thanh phím, đếm 3-2-1; game web lấy ảnh từ danh mục như thẻ ở thư viện. Hộp "Thêm game": có nút Đóng, Back/B đóng hộp thay vì thoát thư viện.
- TV Games thư viện: tải game gợi ý **hiện tiến độ ngay trên thẻ** ("Đang tải… 42%", OK/Back để hủy, lỗi thì "OK: thử lại"), tải xong tự nhảy tới game mới kèm thông báo; game đã có (theo tên, tên file hoặc SHA-256) không còn trong Gợi ý; mỗi thẻ có số người chơi tối đa (👤 1, 👥 2, 👥 1–4).
- Air Mouse: **mượt hơn, đo được**. Lỗi gốc: mỗi báo cáo chuột là một gói ADB phải chờ TV trả lời (đo trên box FPT qua LAN: 7,5 ms/gói, tối đa 38 ms), gửi 200 gói/s thì hàng đợi dồn tới 6,7 giây trễ (qua Tailscale còn tệ hơn); giờ các di chuyển được cộng dồn và gửi tối đa mỗi 8 ms trong một gói (trễ 13 ms, p95 19 ms), cảm biến chạy 200 Hz ở luồng riêng. Thêm nút **Nhấn / Click** to (giữ = nhấn giữ để kéo thả, cả bằng gyroscope), double-tap-kéo, công tắc **Giữ để di chuyển**, đóng băng 80 ms quanh lúc click để click trúng chỗ ngắm; TV LG cũng kéo thả được.
- Air Mouse: **kéo một ngón trên ô cảm ứng để di con trỏ** như touchpad (tăng tốc theo tốc độ ngón), chạy cả trên điện thoại không có gyroscope; gyroscope tạm nghỉ khi ngón đang chạm. Giữ lâu = Back.
- Remote, **Thêm phím gọn lại**: 3 hàng × 4 nút trên cả điện thoại và web. **Air Mouse nằm ở hàng đầu** (trên web chỗ đó là TV Home); TV, Lịch phát, Chia sẻ, Dừng, TV Home và Hồng ngoại nằm trong nút **Tiện ích**. Điện thoại không có đèn hồng ngoại cũng không bị lỗ. Air Mouse: nhãn "Tạm dừng" thành "Dừng" để cả hàng nút nằm trên một dòng.
- Air Mouse: **dải cuộn bên phải ô cảm ứng**: kéo dọc một ngón trên dải (rộng 48 dp) là cuộn (con lăn chuột, kéo nhanh thì cuộn xa), không cần hai ngón; hai ngón vẫn cuộn, các chỗ khác của ô vẫn di con trỏ.
- Air Mouse: **phản hồi khi chạm**: vòng sáng mờ dưới ngón kèm vệt mờ dần, click rung chắc và gợn sóng, giữ để kéo rung nặng và ô ngả màu; dải cuộn có các gờ ngang như núm con lăn chuột, quay theo ngón (sáng hơn khi chạm), mỗi nấc cuộn một tiếng tách, mũi tên ▲▼ sáng theo hướng. Theo cài đặt rung chạm của hệ thống; bật "Xoá hiệu ứng động" thì bỏ vệt và gợn sóng, vẫn rung.
- TV Channels: **nhắc chương trình**. Trong lịch phát sóng (khi xem hoặc từ menu giữ OK), OK trên chương trình sắp chiếu thì đặt nhắc (🔔 ở dòng đó và ở dòng "Tiếp" của thanh thông tin), OK lần nữa để bỏ. Trước giờ chiếu 2 phút (còn ít hơn thì đúng giờ chiếu; phút trễ chấp nhận được nên dùng báo thức không chính xác, không cần quyền) hiện thẻ nhắc ở góc dưới phải 12 giây: OK mở kênh đó, Back bỏ qua. Đang ở TV Channels: thẻ nằm trong màn hình, không cần quyền. Đang ở app khác: thẻ là cửa sổ phủ (cần "hiển thị trên ứng dụng khác", app điện thoại / máy tính tự bật bằng appops khi dùng thẻ Kênh TV hoặc cài TV Channels), chưa có quyền thì chỉ có thông báo hệ thống (đo trên TV emulator và box FPT: Google TV / Android TV không hiện thông báo nổi cho app thường). Màn hình TV tắt: bỏ qua, không đánh thức TV, không giữ lại. Nhắc lưu theo kênh + giờ + tên, đặt lại sau khi khởi động và sau khi cập nhật app.
- TV Channels: **tìm kênh ở mọi nước**: "Tìm kênh" là dòng đầu danh sách bên trái (bỏ ô tìm góc phải); OK rồi gõ tên, kết quả nước đang chọn trước, rồi mục "Ở nước khác" kèm cờ. Danh sách chung của iptv-org (~3 MB) chỉ tải ở lần tìm đầu, đọc ngoài luồng chính, giữ trên đĩa một ngày, thả khỏi RAM khi rời tìm. Phát hoặc thêm yêu thích kênh nước khác không đổi nước đang chọn. Back: ô có chữ thì ẩn bàn phím và xuống kết quả; ở kết quả về dòng "Tìm kênh"; ô trống về danh sách.
- TV Channels: **chọn ngôn ngữ trong app** (danh sách bên trái → "Ngôn ngữ"): Theo TV / Tiếng Việt / English, áp dụng ngay cho cả danh sách, trình phát, tên quốc gia và thể loại, không cần đổi ngôn ngữ của TV.
- TV Channels: **danh sách kênh khi xem có logo từng kênh** (ô 72x40 dp bên trái tên, cùng logo cache đĩa và cùng cách chọn ô sáng / tối như lưới, chưa có logo thì hai chữ cái đầu). Chỉ tải các dòng đang hiện (RecyclerView tái dùng); khung danh sách rộng thêm để tên không bị cắt nhiều hơn.
- TV Channels: **OK khi xem: thông tin kênh, OK lần nữa mở danh sách kênh**. OK lần đầu hiện thanh thông tin (kênh, đang chiếu / tiếp theo); OK khi thanh còn hiện (hoặc vừa tự ẩn dưới 300 ms) mở danh sách kênh bên trái, tiêu điểm ở kênh đang xem; OK trong danh sách phát kênh đó. Back đóng danh sách, rồi thanh thông tin, rồi mới thoát. Các phím khác giữ nguyên (Lên / Xuống đổi kênh, Trái / Menu / Guide mở danh sách).
- TV Channels: **chọn quốc gia: Back từ ô tìm không đóng cả hộp thoại nữa**. Gõ tên rồi bấm Back (hoặc phím Tìm của bàn phím) thì bàn phím ẩn và tiêu điểm nhảy xuống kết quả (nước đang chọn nếu có trong kết quả, không thì nước đầu); Xuống từ ô tìm vào danh sách, Lên từ dòng đầu về ô tìm; Back lần nữa mới đóng. Không có kết quả: hiện "Không tìm thấy" ở giữa. Sửa luôn lỗi TV Channels văng ngay khi mở (màu ô logo dựng quá sớm)
- TV Channels: **logo trên thẻ đều nhau**. Trước đây ô logo cao thấp theo từng logo (có lúc 120 px, có lúc 270 px) vì chiều cao ô lấy từ chiều rộng lưới lúc thẻ được tạo; giờ ô luôn 16:9 theo chiều rộng của chính nó. Logo được cắt viền trong suốt / viền trắng một lần khi lưu (nền tối được giữ), rồi vẽ trong một khung chung 82% x 68%, cỡ theo diện tích nên chữ dài và biểu tượng vuông nặng ngang nhau. Bộ nhớ đệm logo trên đĩa dựng lại (v2). Đã xem trên TV emulator 1920x1080 / 1280x720 và box FPT; cuộn 12 hàng: 1.75% khung giật.
- TV Channels: **một màn hình tải căn giữa, Back về danh sách bên trái, danh sách tự mở khi di chuyển**. Lúc tải danh sách kênh lần đầu (hoặc khi offline / trống) cả màn hình chỉ hiện một vòng xoay + dòng chữ, kèm Thử lại / Quốc gia, không còn dòng chữ lệch phải cạnh ô tìm kiếm trống. Back từ lưới kênh hoặc ô tìm kiếm sẽ về nhóm đang mở ở cột trái (xóa tìm kiếm trước); Back lần nữa mới thoát. Bấm lên / xuống vào một nhóm hoặc thể loại ở cột trái thì mở sau 250 ms (tiêu điểm vẫn ở cột trái; lướt nhanh chỉ tải chỗ dừng); mục thao tác (quốc gia, tải lại, nhóm mới) chỉ mở khi bấm OK; Phải hoặc OK trên một nhóm thì vào lưới, đúng thẻ vừa xem lần trước.
- Điều khiển hồng ngoại: **Dò tự động không còn nhận nhầm** (box FPT báo "LG" ngay rồi không nút nào chạy): box giải mã mọi khung NEC và báo mã quét dù là của remote khác; giờ chỉ tính khi box có phím được gán, hoặc mã quét chứa đúng địa chỉ + lệnh vừa gửi.
- Điều khiển hồng ngoại: **Học phím từ remote của box** (Dò mã → TV nối ADB): box không có trong danh sách (vd FPT Play, Realtek, keymap nằm trong kernel nên không đọc được file) vẫn báo mã quét của từng phím qua `getevent`; bấm lần lượt 12 phím trên remote thật (bỏ qua được, từ 4 phím là đủ), app dựng bộ mã NEC, kiểm lại mã gửi ra đúng là mã quét box đã báo, lưu thành remote tên theo model box và Dò tự động thử nó trước.
- TV Games: **Đố vui có hơn 300 câu hỏi** (9 chủ đề: địa lý / lịch sử / văn hóa & ẩm thực Việt Nam, thế giới, khoa học, động vật, thể thao, phim nhạc sách, đố mẹo vui; tiếng Việt + Anh; mỗi ván 10 câu trộn chủ đề, tránh câu vừa chơi; chọn chủ đề bằng L / R trên tay cầm hoặc ◀ ▶ trên remote). Quiz nay là game web nằm trên trang (`docs/games/web/quiz/`, mục Gợi ý): thêm câu hỏi chỉ cần push, không cần phát hành app; cần mạng để mở. Quiz đóng sẵn trong APK bị bỏ.
- TV Games: **tay cầm báo khi TV Games không còn mở**: bấm Home trên TV thì trong khoảng 1 giây tay cầm điện thoại xám đi, ping thành "—" và hiện thẻ "TV Games đang không mở trên TV" (trước đây vẫn hiện "đã kết nối 20 ms" nhưng không nút nào chạy). Có quyền "Hiển thị trên ứng dụng khác" thì thẻ có nút **Mở lại TV Games** (Android 10+ chặn mọi cách mở màn hình từ nền, chỉ quyền này mở được; đo trên Android 14); chưa có thì thẻ ghi "Mở TV Games bằng remote của TV", và thư viện có nút "Cho phép điện thoại mở lại TV Games" mở thẳng trang cài đặt đó. Có điện thoại kết nối thì TV Games chạy một dịch vụ nền (thông báo nhỏ) để TV yếu RAM không giết app lúc ở Home (adj 700 → 50); sau 10 phút không quay lại (30 giây nếu không còn điện thoại nào) TV Games tự đóng và báo "TV Games đã đóng", tay cầm im lặng thử lại và vào lại khi mở TV Games. Tay cầm báo "Đang kết nối lại…" sau ~6 giây nếu TV đứng hẳn. Tin gửi cho tay cầm nay luôn đi từ luồng riêng (ghi socket trên luồng chính bị Android chặn và làm rớt kết nối).
- TV Games: **phòng chờ trước khi vào game** (game NES và game web): TV hiện ảnh + tên game, QR vào, 4 ô người chơi (tên đổi trực tiếp, màu, ping, Sẵn sàng ✓; ô trống "Đang chờ…") và "Cần 2 người chơi" / "1–2 người chơi". Bắt đầu khi bấm OK trên remote (chưa đủ người tối thiểu: lần OK đầu chỉ cảnh báo, lần hai mới vào), hoặc khi mọi điện thoại đang vào (đủ tối thiểu) bấm Sẵn sàng: đếm 3-2-1 trên TV và tay cầm, hủy nếu ai bỏ Sẵn sàng hoặc có người mới vào. Trong phòng chờ tay cầm đổi tên / bố cục, bấm thử nút (sáng trên ô của mình ở TV, không gửi vào game); game bắt đầu tay cầm tự chuyển sang bố cục chơi. Vào giữa game thì vào thẳng. Game xong, game kế lại có phòng chờ, giữ người chơi, bỏ Sẵn sàng. Mục danh mục có `players` / `min` (8-Bit Table Tennis: chỉ 2 người; Pong có chế độ gặp máy); game web tắt phòng chờ bằng `"lobby": false` (Kiểm tra tay cầm tự là phòng chờ). Xem WEBGAMES.md.
- TV Games: **ảnh cho game homebrew**: 9 game trong Gợi ý (Robo Run, Nova, Witch n' Wiz, Stallar, File Fixers, 8-Bit Table Tennis, Snake, Breakout, Pong) không có trong libretro-thumbnails nên chỉ hiện chữ cái. Nay mỗi game có màn hình tiêu đề chụp từ chính game (`docs/games/img/<id>.jpg`, 640x360, ~20 KB, nguồn + giấy phép trong `docs/games/img/README.md`), mục `img` trong `games.json`; app tải từ trang web (rồi GitHub) như chính danh sách và giữ trên TV, nên game mới có ảnh mà không cần ra bản mới. Ô Gợi ý hiện ảnh, tải về thư viện rồi vẫn giữ ảnh đó (khớp theo tên file tải về). Chưa có ảnh trên trang thì hỏi lại sau 6 giờ. ROM tự nhập vẫn lấy ảnh bìa, hoặc ảnh chụp khi chơi.
- TV Games: **thư viện cuộn cho hàng đang chọn nằm giữa màn hình** (mượt 200 ms, bấm giữ mũi tên chỉ đổi đích chứ không xếp hàng; tắt hiệu ứng thì nhảy thẳng). Hàng đầu giữ nguyên để thấy tiêu đề, hàng cuối dừng ở cuối nội dung (không thêm khoảng trống).
- TV Games: **tên người chơi, tự kết nối lại, QR trong Pad test**. Chạm chip "Người chơi N" trên tay cầm để đặt tên (tối đa 16 ký tự, có emoji): TV hiện tên ở thẻ bắt đầu / tạm dừng, chip người chơi, Pad test, quiz; game web có `tvpad.name(p)`, sự kiện `rename`. Tay cầm giữ chỗ + tên (localStorage), tự nối lại khi mất mạng hoặc TV Games khởi động lại, không cần quét lại; mã `?k=` được lưu (cổng cũng ưu tiên cổng lần trước), nên biểu tượng iPhone trên Màn hình chính dùng được lâu dài. Đổi mã: Thêm game → "Đổi mã kết nối" (điện thoại cũ báo "Quét lại mã QR trên TV"). IP của TV đổi thì phải quét lại. Pad test luôn có QR: giữa màn hình khi chưa ai vào, nhỏ ở góc khi có 1-3 người, ẩn khi đủ 4; thử tối đa 4 tay cùng lúc, tiêu đề từng ô là tên người chơi (`tvpad.joinUrl()`, `tvpad.qr(px)`).
- TV Games: **thêm 8 game NES homebrew miễn phí vào mục Gợi ý** (Nova the Squirrel GPL-3, Witch n' Wiz, Stallar, File Fixers, 8-Bit Table Tennis: MIT; Snake, Breakout, Pong: Zlib), tải thẳng từ release của tác giả, kiểm sha256; danh sách + giấy phép ở `app/games/README.md`. Sửa: chữ cái trên ô gợi ý không còn lấy từ "Tải".
- TV Games: **nút toàn màn hình trên tay cầm điện thoại** (cạnh 🎮 / ⚙): bật / tắt Fullscreen API, khóa ngang khi đang ở bố cục game. iPhone Safari không có Fullscreen API cho trang web nên nút hiện hướng dẫn Chia sẻ → Thêm vào Màn hình chính; tay cầm có manifest (`display: fullscreen`) nên mở từ biểu tượng đó là toàn màn hình. Link trong manifest giữ `?k=` nhưng mã đổi mỗi lần TV Games khởi động lại: sau đó cần thêm lại biểu tượng.
- TV Games: **chế độ điều hướng trên tay cầm điện thoại**: ngoài game, tay cầm hiện điều khiển (D-pad, OK, Quay lại, TV Games) và bấm thẳng vào TV Games: chọn game trong thư viện, mở game, Quay lại mở menu tạm dừng, Thoát về thư viện, chọn game khác, không cần remote thật. Trong game tay cầm hiện bố cục chơi, nút 🎮 / 🧭 ở trên để đổi qua lại; tự đổi khi game bắt đầu / kết thúc. Giữ mũi tên để lặp.
- TV Games: **tay cầm: mở nút điều hướng khi đang chơi ngang không còn bị xoay về dọc**. Nguyên nhân: ở chế độ điều hướng trang gọi `screen.orientation.unlock()`, Chrome trả về hướng mặc định của điện thoại (dọc khi tắt tự xoay). Nay đang ngang thì giữ ngang; bố cục điều hướng ngang vốn đã có (D-pad bên trái, OK giữa, Quay lại / TV Games bên phải, nút ≥ 76 px, không cuộn; đo ở 800x360, 915x412, 360x800).
- TV Games: **sửa tay cầm web cứ kết nối lại liên tục** (chip ping nhấp nháy "NN ms" ↔ "—"): hai tab của cùng một điện thoại dùng chung mã người chơi, TV giao ghế cho tab mới nhất nên hai tab đá nhau, mỗi nửa giây một vòng (đo: 3 tab TV Games mở trong Chrome của POCO). TV nay gửi `replaced` cho tab bị đá, tab đó dừng và hiện "Tay cầm đang mở ở tab khác — chạm để dùng ở tab này"; tab nền không tự kết nối lại; với TV cũ, 3 lần nối rồi rớt dưới 3 giây liên tiếp cũng dừng như vậy. Khi TV Games đóng, tay cầm hỏi lại thưa dần (tối đa 10 giây) và chip không nháy số dưới thẻ "đã đóng / đang ở màn khác".
- TV Games: **tay cầm: rung và ping chạy đúng khi dùng cần xoay**. Rung (đo trên POCO X7 Pro / HyperOS): Chrome vẫn trả `true` nhưng hệ thống bỏ xung rung (`ignored_for_settings`) khi **Cài đặt → Rung & phản hồi xúc giác → Phản hồi khi chạm** đang tắt; bật lên là rung (trang web không bật thay được). Xung tối thiểu 15 ms; cần xoay rung một nhịp mỗi khi sang hướng mới (8 hướng) thay vì chỉ lúc chạm; tin "rung" từ TV cũng theo công tắc Rung. iPhone không có `vibrate()`: chỉ có nhịp công tắc iOS 17.4+, và chỉ khi chạm thật. Ping đo mỗi 1 giây và thêm một lần khi cần xoay đang di chuyển mà ping đã cũ hơn 0,7 giây; chip nhấp nháy nhẹ mỗi lần có trả lời.
- TV Games: **tay cầm: hàng nút vai đúng thứ tự gương** (PS / game web): trái L2 L1, phải R1 R2 (cò ngoài cùng), khớp với TV; R1 vẫn gửi R1.
- TV Games: **đổi tên trên tay cầm có nút Lưu và ✕** (≥ 44 px, cùng một hàng với ô nhập, chữ 16 px nên không bị zoom); chạm chỗ khác cũng lưu, Escape huỷ, tối đa 16 ký tự.
- TV Games: **chế độ ngắm** cho game web: điện thoại hiện touchpad kéo để di tâm ngắm trên TV (có tăng tốc), nút Bắn, Về giữa; sự kiện `tvpad.on('pointer')` và `_lib/pointer.js`. Không dùng gyroscope vì trình duyệt chặn trên trang http thường (đã đo: `isSecureContext` = false).
- TV Games: **ping trên mỗi tay cầm**: điện thoại đo vòng đi-về WebSocket mỗi 2 giây (trung vị 5 lần), hiện nhỏ ở góc (xanh dưới 30 ms, vàng dưới 80, đỏ trên); TV hiện ping của từng người chơi cạnh chấm slot.
- TV Games: game mẫu **Kiểm tra tay cầm**: TV vẽ đúng tay cầm của từng người (D-pad / cần xoay, △ ○ ✕ □, L1 L2 R1 R2, Select / Start), nút sáng ngay khi bấm, kèm độ trễ từng lần bấm (dấu thời gian điện thoại so với đồng hồ TV, bù độ lệch đồng hồ từ lần ping), trung vị, lớn nhất và ping. `window.tvpad` thêm sự kiện `axis`, `ping`, trường `lat` trong `button` và `tvpad.ping()` (WEBGAMES.md).
- TV Games: sửa game web có link không ghi cổng (vd. `https://github.com`) làm app sập khi mở (`allowedOriginRules` nhận `:-1`).
- TV Channels: **quản lý kênh yêu thích và nhóm từ máy tính / điện thoại / trang web của TV**: tab TV → thẻ Kênh TV → *Quản lý kênh*: tìm kênh theo nước, thể loại, tên (hiện 200 kênh một lần, gõ để thu hẹp), ☆ yêu thích, ＋ cho vào nhóm, nhóm mới, đổi tên, xóa, sắp xếp ↑↓; lưu ngay, danh sách đang mở trên TV cập nhật tức thì. TV Channels có bộ nhận lệnh riêng (`ChannelsReceiver`, chỉ shell/ADB gọi được); TV Channels cũ chưa có thì trang đề nghị cập nhật (yêu thích và nhóm giữ nguyên). Cần TV Channels mới.
- TV Channels: **xuất / nhập yêu thích và nhóm** trong *Quản lý kênh*: *Xuất file* tải `tvchannels-groups-<ngày>.json` (kênh có id, tên, nước, địa chỉ), *Nhập file* hỏi **Gộp** (thêm nhóm / kênh còn thiếu, giữ cái đang có) hay **Thay thế** (có hỏi lại). TV Channels khớp theo id, không có thì theo tên + nước, rồi báo số nhóm / kênh đã nhập và tên kênh không tìm thấy. File sai bị từ chối bằng một câu rõ ràng; có giới hạn số nhóm / kênh. Dùng được trên app máy tính, trang web của TV và màn Manage của app điện thoại.
- TV Channels: **lưới kênh mượt hơn, logo hiện nhanh hơn trên TV yếu**: logo lưu cả trên đĩa (mở lại danh sách là có ngay, không tải lại), thu nhỏ đúng cỡ ô, bộ nhớ đệm theo RAM của app; ô cuộn qua thì hủy yêu cầu, ô đang hiện tải trước, nạp sẵn 2 hàng kế; luồng tải chạy ưu tiên thấp; ô chưa có logo hiện chữ cái đầu; kiểm tra luồng / lịch phát chỉ cập nhật dòng dưới tên chứ không dựng lại cả ô.
- TV Home: **thanh trên là biểu tượng**: ba nút chữ thành MỘT viên kính nhỏ góc trên phải chứa ba nút tròn (Nguồn vào, Mạng, Cài đặt); vòng sáng trượt (lò xo) theo nút đang chọn và tên hiện dưới viên kính. Menu thả giữ nguyên, căn mép phải theo viên kính.
- TV Home: **một lưới duy nhất thay cho dock + lưới**: bỏ tấm kính lớn, app yêu thích (kèm lối tắt ghim, đúng thứ tự) là các ô đầu của lưới, mọi ô cùng cỡ (5 ô/hàng), rồi các app còn lại và ô app ẩn. Có widget thì hàng đầu nằm dưới widget, bấm Xuống cuộn mượt tới phần còn lại (trước đây phần còn lại bị che). Dời trái/phải chỉ trong phần yêu thích.
- TV Home: mở app có **hiệu ứng phóng to** (tấm nền lớn dần từ ô app ra toàn màn hình, tối dần nên không nháy trắng; app khởi động ở ~60% nên không chậm hơn), quay về Home thì thu lại vào ô. Tắt hiệu ứng thì mở ngay; chế độ "êm" ngắn hơn và không thu lại. Nút Cài đặt thêm **Hình ảnh** và **Âm thanh** (chỉ hiện khi TV có màn hình đó).
- TV Home: **lưới app đều khoảng cách**: khoảng cách giữa các hàng bằng khoảng cách giữa các ô (32 dp, đủ rộng để chứa tên app); tên ô đang chọn hiện ngay dưới ô, trong khoảng trống, không đè lên logo / banner. Ô nhỏ hơn một chút. Quy tắc ~1,5 hàng tính lại theo cỡ hàng mới.
- TV Home: **không widget thì lưới app chỉ lộ ~1,5 hàng**: lưới bắt đầu thấp, hàng đầu hiện đủ, hàng hai bị mép màn hình cắt khoảng nửa, hình nền hiện phía trên (tính theo chiều cao màn hình và ô thật nên 720p / 1080p / 4K đều đúng); Xuống cuộn mượt, quay lại hàng đầu thì về vị trí nghỉ. Có widget: giữ nguyên.
- TV Home: kênh đã ghim ra dock hiện icon con mắt gạch (của ô app ẩn) khi hệ thống mất ảnh của lối tắt; nay dùng icon của app đã ghim.
- TV Games: **thư viện giống TV Home**: đầu trang có biểu tượng + tên app; ô đang chọn phóng to 1,1x, nổi lên có bóng và lớp kính, nền phía sau mờ theo ảnh game đang chọn (ảnh 24 px kéo giãn, không làm mờ thật nên máy yếu vẫn mượt). Sửa ảnh tràn ra ngoài viền trắng ở góc ô; ô *Thêm game* nay là dấu ＋ lớn căn giữa với dòng chữ nhỏ bên dưới.
- App mới **TV Games** (`tv-games.apk`): chơi game retro (NES; SNES, GBA, PS1 tải core khi cần) và game web trên TV, **điện thoại là tay cầm**: quét QR trên TV bằng trình duyệt, tối đa 4 người, không cần ADB hay TV Setup. Tay cầm đổi theo hệ máy (D-pad hoặc cần xoay, X Y A B, △ ○ ✕ □, vai L/R), nút sáng + rung khi bấm, không zoom / cuộn. Thêm game từ điện thoại (file hoặc link game web), lưu nhanh / tải lại, game đố vui mẫu, tay cầm Bluetooth. Danh sách core, game gợi ý và game homebrew miễn phí đọc từ site (có chữ ký), cập nhật không cần ra app mới.
- TV Home: thẻ **Đồng hồ kim** (mặt tròn, kim giây chạy mượt, vẽ chỉ khi đang hiện trên màn hình) với 4 kiểu mặt: Cổ điển, Sáng, Tối giản, La Mã. Mỗi thẻ có thể có nhiều kiểu: chọn bằng các nút dưới tên thẻ trong hộp TV Home (cài đặt `wstyle`).
- TV Home dùng font riêng (Inter, đủ dấu tiếng Việt): TV nào cũng hiện chữ giống nhau, không theo font của hãng. Thẻ âm lịch ghi gọn "12 tháng 9" kèm tên năm, hình trăng đêm nay, và hai cột "3 ngày tới Rằm · 108 ngày tới Tết" (trước bị xuống dòng, trống bên phải).
- TV Home: sửa âm lịch lệch một ngày ở khoảng 2% số tháng (vd. tháng 2 nhuận 2023 bắt đầu 22/3, tháng 7 năm 2026 bắt đầu 13/8): một dấu cộng/trừ sai trong công thức tính trăng non.
- App điện thoại: **Air Mouse** (More keys): cầm điện thoại như điều khiển, gyroscope di con trỏ chuột thật trên TV; chạm để click, 2 ngón kéo để cuộn, có Back / Home và Tạm dừng. TV Android dùng chuột HID ảo qua ADB (không cần hiện hình), TV LG dùng con trỏ Magic Remote.
- Sau khi TV cập nhật firmware, app TV tự tắt lại những app Tối ưu TV đã tắt mà bản cập nhật bật lại (lúc TV khởi động và mỗi ngày một lần), đặt lại TV Home làm màn hình chính nếu bị đổi, và báo một dòng trên màn hình. Chỉ đụng app trong danh sách của Tối ưu TV; app nào bị bật lại hai lần trong một ngày thì bỏ qua. Hoàn tác thì dừng hẳn.
- Tối ưu TV gặp TV Home cũ trên TV thì cập nhật lên bản mới nhất trước khi đổi màn hình chính (cập nhật lỗi thì dùng bản đang có).
- App điện thoại / máy tính cũ hơn TV Home không còn làm mất widget mới của TV Home khi bật thêm hay đổi cỡ một widget.
- TV Home: widget lịch tháng thiết kế lại, gọn kiểu Apple: chỉ dương lịch, hôm nay khoanh đỏ đúng giữa số, Chủ nhật không còn đỏ chói (ngày âm xem ở widget Lịch âm).
- Bảo trì ban đêm: mỗi đêm 2-5 giờ sáng, khi TV ở chế độ chờ và không phát gì, app TV dọn cache của mọi app, biên dịch lại vài app dùng nhiều nhất (mở nhanh hơn buổi sáng) và tắt các tiến trình nền; màn hình bật lên là dừng ngay. Tab Sức khỏe có một dòng kết quả, vd. "Đêm qua: dọn 1,2 GB, tối ưu 6 app".
- TV Games: **ô game có hình**: ảnh bìa hộp từ libretro-thumbnails (kho RetroArch dùng, theo tên file ROM), không có thì ảnh chụp màn hình lúc chơi (chụp sau vài giây và khi thoát), game web lấy og:image / icon của trang (hoặc `img` trong games.json), đố vui có ảnh riêng; chưa có gì thì ô thiết kế sẵn (màu hệ máy + chữ cái đầu). Lưu trong `files/thumbs` đã thu nhỏ đúng cỡ ô, tải nền (tối đa 3 luồng), 404 nhớ một tuần. games.json có thể thêm `thumbs` cho từng core.
- TV Games: sửa **bảng QR "Quét để thêm game" bị cắt chữ** (tiêu đề và địa chỉ chỉ còn nửa) trên TV 720p: chữ bị ép bằng bề rộng mã QR; nay hiện đủ tiêu đề và đường dẫn `http://IP:cổng`.
- Sửa: mở TV Home / Hẹn giờ / Ứng dụng… ngay sau khi app vừa mở lại (điện thoại vừa thức, VPN vừa bật) báo **"Việc này cần ADB" dù ADB đang bật**, lát sau mới tải được: lúc ADB đang nối lại vẫn bị coi là "đã đóng". Nay báo "Đang kết nối ADB…" và chờ (tối đa 8 s), chỉ báo cần ADB khi nối thật sự không được.

**English**
- **Privacy check** (Health → Privacy, all 3 apps): a quiet scan on the TV (one low-priority ADB stream, one app at a time) with apps appearing as found: mic / camera / location used recently, accessibility, notification access, device admin, overlay, known ACR / tracking / ads. It says only what was seen. **Revoke** (can be granted again) and **Disable** (undo shared with Optimize TV), plus Stop.
- Phone app: **a Picture in picture button beside full screen floats the TV picture** over every screen of the app (keep pressing keys, open Manage / Settings; 60% of the width, two fingers resize it (kept), drop it anywhere, tap to put it back, ✕ to stop it). While it floats, leaving for Home or another app goes on in Android's PiP (hear / mute and close buttons; closing it makes the TV stop sending the picture). Opening Manage / Settings / About also keeps the picture floating instead of cutting it.
- TV Home: **the remote's Input key works while another app is in front** (TV Home answers `VIEW_INPUTS` and shows its inputs menu); opening an input is pinned to the system's TV app so no stray app takes it. A maker's factory-test screen (`factorytest`) is never picked as Home when undoing / putting Home back. Files copied to the TV are written to `.part`, checked by size (and md5), then renamed, and made readable for the files apps read (Android 14).
- Optimize TV: **35 more suggested packages from cleanyourtv's 83 new TV lists** (auto app installers, Samba / Alphonso ACR, Skyworth / Xiaomi / Sony / Fire TV ads, push and demos) and a keep list for the `com.tianci.*` / `com.coocaa.*` packages whose loss removes the ADB switch (Skyworth 8R40); the signed list is read from the site, no new app needed.
- TV Home: **the app grid's columns are a setting, 4 to 8** (default 5), in the TV Home dialog of the web page / phone app and on the TV's own Customize panel; offered only to a TV Home that has it.
- **TV Games is installed / opened / updated from every client** (TV tab → TV games card), like TV Channels; a release without `tv-games.apk` makes the card say "in the next release" instead of failing. The install shared by TV Channels and TV Games is one piece of code now (`OwnApp`).
- **The Downloader codes live in `docs/data/downloader.json` on the site, signed** (same key as the launcher list): the apps read it from the site, then GitHub, then the copy kept, then the packed one; an unsigned list is ignored. The apps' words take `{code}` instead of containing it.
- TV Games: **the mouse wheel (the Air Mouse scroll strip) scrolls the library wherever the pointer rests**; before, it only scrolled with the pointer between tiles and went dead over one (so the strip "stopped after a while" as the gyroscope drifted the pointer). Air Mouse: the ridges on the scroll strip are spaced out (18 dp).
- TV Channels manager (web page): **edit locally, then Save once**. ☆ / ＋ flip in place (nothing sent to the TV, no redraw, the list keeps its scroll); a bottom bar "N changes · Discard · Save" sends the whole state in one call, with progress, and an error keeps the edits. Closing with unsaved changes asks "Save changes?" (Save / Discard / Stay). Group chips read "VTV (6)"; iptv-org categories are translated (General, Undefined, News...).
- TV Games Suggestions: **6 new free NES games** (2 players: Concentration Room, RHDE: Furniture Fight, Coco Battle Royale II; plus Thwaite, Runner, Ghosts and Graves), each with a picture and genre; ROMs are in `docs/games/roms/` with their licences.
- TV Games: **4 new party games of our own for several players** (web, 60 fps, WebAudio sound, CPU seats fill the empty ones, first to 3 rounds): **Air Hockey** (1-2 players), **Tank Arena** (2-4, shots bounce), **Light Cycles** (2-4) and **Sumo Bump** (2-4, a shrinking floor). The catalog gets a `genre` field (action, sports, quiz, racing, shooter, puzzle, platformer, party, arcade, rpg) for the library's genre filter; `dev/sign_games.py` checks it.
- TV Games library, Apple TV style: game cards use TV Home's exact focus (3 dp blue ring + white line, 1.12 scale, spring); under the focused card its name and one quiet line (players · genre · system), no corner chip. A **name search** (accent-insensitive, TV keyboard) and filter pills by players / system / genre; **Favourites** and your own **folders** (hold OK on a game: add to favourites / a folder, pin); **pin a game or a folder to the TV Home screen** (`tvgames://play/<id>`, `folder/<id>`).
- TV Games: **aim with the phone's gyroscope** (Tools > TV Games aim): the Phone app joins the same WebSocket as a pad and sends `m dx dy` from the gyroscope (summed every 8 ms on its own thread), the big button fires; TV Games writes "port token" to `files/pad.txt` for ADB to read, no code to scan. A browser cannot do it: it hides the sensor on an http page (the touchpad is used there)
- TV apps look like one family (`dev/TV_STYLE.md`): TV Channels and TV Setup get the same header (44 dp icon with 10 dp corners, 24 sp bold name), 48 / 27 dp overscan margins, the same background and card colours, and TV Home's focus ring (blue 3 dp + white 1 dp).
- TV Games: **new lobby** in a console style: a blurred backdrop and accent taken from the game's picture, the picture in a frame, a QR card, 1-4 player seats (always fit, 1080p and 720p), a key bar, a 3-2-1 count; web games take their picture from the catalog like the library tile. The "Add game" box now has a Close button, and Back/B closes the box instead of leaving the library.
- TV Games library: a suggestion's download **shows its progress on the card** ("Downloading… 42%", OK/Back cancels, a failure says "OK: try again"), then jumps to the new game with a notice; games you already have (by name, file name or SHA-256) leave Suggestions; every tile shows how many can play (👤 1, 👥 2, 👥 1–4).
- Air Mouse: **smoother, measured**. Root cause: each mouse report was its own ADB message that waits for the TV's reply (measured on the FPT box over the LAN: 7.5 ms per message, up to 38 ms); at 200 reports/s the queue grew to 6.7 s of lag (worse over Tailscale). Moves are now summed and sent at most every 8 ms in one message (13 ms latency, p95 19 ms), the sensor runs at 200 Hz on its own thread. Also a big **Click** button (hold = button down, drag by gyroscope or finger), tap-then-drag, a **Hold to move** switch, and 80 ms of stillness around a click so it lands where aimed; LG TVs drag too.
- Air Mouse: **one-finger drag on the pad moves the pointer** like a touchpad (speed-based acceleration), also on phones with no gyroscope; the gyroscope pauses while a finger is down. Long press = Back.
- Remote, **tidier More keys**: 3 rows x 4 buttons on both the phone and the web. **Air Mouse is in the first row** (on the web that slot is TV Home); TV, Guide, Share, Stop, TV Home and Infrared live under one **Tools** button. A phone with no IR LED has no gap. Air Mouse: the "Pause" label is shorter so the whole button row stays on one line.
- Air Mouse: **a scroll strip on the pad's right edge**: drag one finger up or down it (48 dp wide) to scroll (the mouse wheel; a quicker drag goes further), no second finger needed; two fingers still scroll and the rest of the pad still moves the pointer.
- Air Mouse: **touch feedback**: a soft circle under the finger with a fading trail, a firm tick and a ripple on a click, a heavier one and a tinted pad while dragging with the button held; the scroll strip has grip ridges like a mouse wheel that turn with the finger (brighter while touched), a tick per wheel step and the ▲▼ arrow lights in the scrolled direction. Follows the system's touch feedback setting; with "Remove animations" the trail and ripple go, the ticks stay.
- TV Channels: **programme reminders**. In the guide (while watching, or from the hold-OK menu) OK on a programme still to come sets a reminder (🔔 on its row and on the info bar's "Next" line), OK again removes it. Two minutes before it starts (at the start when less time is left; a minute late is fine, so an inexact alarm with no permission) a card shows bottom right for 12 s: OK opens that channel, Back dismisses it. Inside TV Channels the card is part of the screen, no permission. Over another app it is an overlay window ("display over other apps", which the phone / computer app grants with appops when you use the TV channels card or install TV Channels); without it only a system notification is posted (measured on the TV emulator and an FPT box: Google TV / Android TV show no heads-up for ordinary apps). Screen off: skipped, the TV is not woken, nothing stays pending. Reminders are kept by channel + start + title and armed again after a restart and after an app update.
- TV Channels: **search a channel in every country**: "Search channels" is the first row of the side list (the top-right field is gone); press OK and type: the chosen country's matches first, then "Other countries" with flags. iptv-org's shared list (~3 MB) is downloaded only on the first search, parsed off the main thread, kept on disk for a day and dropped from memory on leaving search. Playing or favouriting another country's channel does not change the chosen country. Back: text in the field hides the keyboard and goes to the results; from the results back to the row; an empty field goes to the list.
- TV Channels: **language choice inside the app** (side list → "Language"): Follow the TV / Tiếng Việt / English, applied at once to the list, the player, country names and categories, without changing the TV's own language.
- TV Channels: **the channel list while watching shows each channel's logo** (a 72x40 dp tile left of the name, the same disk-cached logos and light / dark tile choice as the grid, the first two letters when there is none). Only visible rows load (recycled); the drawer is wider so names are cut no more than before.
- TV Channels: **OK while watching shows the channel info, OK again opens the channel list**. The first OK shows the info bar (channel, now / next); OK while it is up (or hid less than 300 ms ago) opens the lineup on the left, focused on the channel playing; OK in the list plays that channel. Back closes the list, then the info bar, then leaves. Other keys unchanged (Up / Down change channel, Left / Menu / Guide open the list).
- TV Channels: **country picker: Back from the search field no longer closes the whole dialog**. Type a name, press Back (or the keyboard's Search key): the keyboard hides and focus drops to the results (the current country if listed, else the first); Down from the field enters the list, Up from the first row returns to it; a second Back closes. No match shows "No country found" centred. Also fixes TV Channels crashing on open (the logo tile drawables were built too early)
- TV Channels: **logos look even on the cards**. The logo box used to change height with each logo (120 px to 270 px) because its height came from the grid's width when the card was made; it is now always 16:9 from its own width. A logo's transparent / white border is cut once when it is cached (dark plates are kept), and it is drawn in one shared box (82% x 68%) sized by area, so a wide wordmark and a square icon weigh the same. The disk cache of logos is rebuilt (v2). Seen on the TV emulator at 1920x1080 / 1280x720 and an FPT box; scrolling 12 rows: 1.75% janky frames.
- TV Channels: **one centred loading screen, Back goes to the list, and the list opens as you move**. While the channel list first loads (or when it is offline / empty) the whole screen shows one spinner + message, with Try again / Country, instead of an off-centre line beside a search box with nothing to search. Back from the channels or the search moves to the open group in the side list (search is cleared first); Back again leaves. Moving up / down onto a group or category in the side list opens it after 250 ms (focus stays; fast scrolling loads only where it stops); actions (country, refresh, new group) open only on OK; Right or OK on a group goes into the grid, onto the card you last had there.
- Infrared remote: **auto scan no longer false-matches** (an FPT box said "LG" at once, then no button worked): the box decodes every NEC frame and reports a scancode even for another remote; now it counts only a mapped key, or a scancode holding the address + command just sent.
- Infrared remote: **Learn from the box's remote** (Find code → a TV with ADB): a box missing from the list (e.g. FPT Play, Realtek, its keymap is inside the kernel so no file can be read) still reports each key's scancode through `getevent`; press the 12 keys of the real remote one by one (skippable, 4 are enough), the app builds the NEC set, checks that the code it sends is the scancode the box reported, keeps it as a remote named after the box model, and auto scan tries it first.
- TV Games: **the Quiz has 300+ questions** (9 topics: Vietnam geography / history / culture & food, world, science, animals, sports, film-music-books, fun riddles; Vietnamese + English; 10 mixed-topic questions per round, avoiding recent ones; pick a topic with L / R on the pad or ◀ ▶ on the remote). The quiz is now a web game hosted on the site (`docs/games/web/quiz/`, in Suggestions): adding questions needs only a push, no app release; it needs the network to open. The quiz packed in the APK is gone.
- TV Games: **a lobby before the game starts** (NES and web games): the TV shows the game's picture + title, the join QR, 4 player seats (live names, colour, ping, Ready ✓; empty seats "Waiting…") and "Needs 2 players" / "1-2 players". It starts on OK from the TV remote (with fewer players than needed the first OK only warns, the second starts) or when every connected phone (at least the minimum) taps Ready: a 3-2-1 on the TV and pads, cancelled if someone un-readies or a new phone joins. In the lobby the pad can rename, change layout and try buttons (lit on its seat, not sent to the game); when the game starts the pad switches to the play layout by itself. Joining a running game goes straight in. After a game the next one shows the lobby again with the same players, Ready cleared. Catalog entries have `players` / `min` (8-Bit Table Tennis: 2 players only; Pong has a vs-CPU mode); a web game opts out with `"lobby": false` (Pad test is its own lobby). See WEBGAMES.md.
- TV Games: **the pad tells when TV Games is no longer open**: press Home on the TV and within about a second the phone pad greys out, its ping shows "—" and a card says "TV Games is not open on the TV" (it used to keep showing "connected, 20 ms" while no button did anything). With the "Display over other apps" permission the card has an **Open TV Games again** button (Android 10+ blocks every other way to start a screen from the background; measured on Android 14); without it the card says "Open TV Games with the TV remote", and the library has a "Let phones reopen TV Games" button that opens that settings page. While phones are connected TV Games runs a foreground service (a small notification) so a TV short of RAM does not kill it at Home (adj 700 → 50); after 10 minutes away (30 seconds with no phone left) it closes itself and tells the pads "TV Games was closed"; they retry quietly and join back when TV Games is opened. A frozen TV shows "Reconnecting…" after ~6 s. Messages to the pads now always leave from their own thread (a socket write on the main thread is refused by Android and dropped the connection).
- TV Games: **pictures for the homebrew games**: the 9 games in Suggestions (Robo Run, Nova, Witch n' Wiz, Stallar, File Fixers, 8-Bit Table Tennis, Snake, Breakout, Pong) are in no libretro-thumbnails repo, so they showed letters only. Each now has its title screen taken from the game itself (`docs/games/img/<id>.jpg`, 640x360, ~20 KB, sources and licences in `docs/games/img/README.md`), named by `img` in `games.json`; the app fetches it from the site (then GitHub) like the list itself and keeps it on the TV, so a new game gets a picture without a release. The Suggestions tile shows it and the game keeps it once downloaded into the library (matched by the downloaded file name). A picture not on the site yet is asked again after 6 hours. Imported ROMs still get box art, or a snapshot of the play.
- TV Games: **the library scrolls so the focused tile's row sits in the middle of the screen** (smooth, 200 ms; a held arrow only retargets the running animation; no animation when the system's animations are off). The first rows stay put so the header is not half-hidden, the last row stops at the content's end (no empty band added).
- TV Games: **player names, reconnect without rescanning, QR in Pad test**. Tap the "Player N" chip on the pad to set a name (max 16 characters, emoji ok): the TV shows it in the start / pause cards, the player chip, Pad test and the quiz; web games get `tvpad.name(p)` and a `rename` event. The pad keeps its slot and name (localStorage) and reconnects by itself after a Wi-Fi drop or a TV Games restart, no rescan; the `?k=` code is saved (the port prefers the last one too), so the iPhone Home Screen icon keeps working. Rotate it: Add game -> "Reset connection code" (old phones say "Scan the QR code on the TV again"). If the TV's IP changes, scan again. Pad test always has the QR: big in the centre with nobody, a small corner one with 1-3 players, hidden at 4; up to 4 pads tested at once, each panel titled with the player's name (`tvpad.joinUrl()`, `tvpad.qr(px)`).
- TV Games: **8 more free NES homebrew games in Suggestions** (Nova the Squirrel GPL-3, Witch n' Wiz, Stallar, File Fixers, 8-Bit Table Tennis: MIT; Snake, Breakout, Pong: Zlib), fetched straight from each author's release with a sha256 check; list and licences in `app/games/README.md`. Fix: the letters on a suggestion tile no longer start from "Tải" / "Get".
- TV Games: **fullscreen button on the phone pad** (next to 🎮 / ⚙): toggles the Fullscreen API and locks landscape while the game layout shows. iPhone Safari has no page Fullscreen API, so the button shows the Share → Add to Home Screen steps; the pad has a manifest (`display: fullscreen`) so the Home Screen icon opens fullscreen. The manifest link keeps `?k=`, but the token changes each time TV Games restarts: add the icon again after that.
- TV Games: **navigate mode on the phone pad**: outside a game the pad shows a remote (D-pad, OK, Back, TV Games) that drives TV Games itself: move through the library, open a game, Back opens the pause menu, Quit to the library, pick another game, no physical remote needed. In a game the pad shows the play layout with a 🎮 / 🧭 button on top to flip; it switches by itself when a game starts or ends. Hold an arrow to repeat.
- TV Games: **pad: opening the navigation buttons while playing in landscape no longer turns the phone upright**. Cause: in navigation mode the page called `screen.orientation.unlock()`, and Chrome fell back to the phone's default (portrait with auto-rotate off). In landscape it now stays landscape; the landscape navigation layout was already there (D-pad on the left, OK in the centre, Back / TV Games on the right, buttons 76 px or more, no scroll; measured at 800x360, 915x412, 360x800).
- TV Games: **fix: the web pad reconnecting in a loop** (the ping chip flipping "NN ms" ↔ "—"): two tabs of one phone share the player id and the TV gives the seat to the newest, so the tabs kicked each other, one round every half second (measured: 3 TV Games tabs open in a POCO's Chrome). The TV now sends `replaced` to the tab it drops; that tab stops and shows "The pad is open in another tab — tap to use it here"; a background tab does not reconnect by itself; against an older TV, 3 links in a row that die within 3 seconds stop the same way. While TV Games is closed the pad asks less and less often (10 s at most) and the chip no longer flashes a number under the "closed / on another screen" card.
- TV Games: **pad: haptics and ping now work while using the stick**. Haptics (measured on a POCO X7 Pro / HyperOS): Chrome returns `true` but the system drops the pulse (`ignored_for_settings`) while **Settings → Vibration & haptics → Touch feedback** is off; turn it on and it buzzes (a web page cannot switch it on). Pulses are at least 15 ms; the stick ticks once when it enters a new direction (8 ways) instead of only on touch; the TV's "vibrate" message follows the Haptics switch too. iPhone has no `vibrate()`: only the iOS 17.4+ switch tick, and only on a real tap. Ping runs every 1 second, plus one whenever the stick moves and the last ping is older than 0.7 s; the chip blinks softly on each answer.
- TV Games: **pad: shoulder buttons in mirrored order** (PS / web games): left L2 L1, right R1 R2 (trigger outermost), as on the TV; R1 still sends R1.
- TV Games: **the pad's name editor has Save and ✕ buttons** (44 px or more, on one line with the field, 16 px text so no zoom); tapping elsewhere also saves, Escape cancels, 16 characters at most.
- TV Games: **aiming mode** for web games: the phone shows a touchpad that moves a crosshair on the TV (with acceleration), a Fire button and Recenter; `tvpad.on('pointer')` events and `_lib/pointer.js`. No gyroscope: browsers hide it on a plain-http page (measured: `isSecureContext` is false).
- TV Games: **ping on every pad**: the phone measures the WebSocket round trip every 2 s (median of 5) and shows it small in the corner (green under 30 ms, amber under 80, red above); the TV shows each player's ping next to their slot dot.
- TV Games: a built-in **Pad test** game: the TV draws each player's own pad (D-pad / stick, △ ○ ✕ □, L1 L2 R1 R2, Select / Start), a press lights the button at once and shows the delay of every press (the phone's time stamp against the TV's clock, corrected by the offset measured in the ping), the median, the max and the ping. `window.tvpad` gets `axis` and `ping` events, `lat` in `button` and `tvpad.ping()` (WEBGAMES.md).
- TV Games: fixed a web game link without a port (e.g. `https://github.com`) crashing the app on open (`allowedOriginRules` got `:-1`).
- TV Channels: **manage favourites and groups from the computer / phone / the TV's web page**: TV tab → TV channels card → *Manage channels*: find channels by country, category or name (200 shown at a time, type to narrow), ☆ favourite, ＋ put in a group, new group, rename, delete, reorder with ↑↓; saved at once, a list open on the TV updates right away. TV Channels has its own receiver (`ChannelsReceiver`, only the shell / ADB can call it); an older TV Channels without it gets an Update offer (favourites and groups stay). Needs a newer TV Channels.
- TV Channels: **export / import favourites and groups** in *Manage channels*: *Export* downloads `tvchannels-groups-<date>.json` (each channel with id, name, country, address), *Import* asks **Merge** (add the missing groups / channels, keep what is there) or **Replace** (asks again). TV Channels matches by id, else by name + country, then says how many groups / channels came in and lists the names it did not find. A wrong file is refused with one clear line; groups and channels are capped. Works in the computer app, the TV web page and the phone app's Manage screen.
- TV Channels: **a smoother grid and faster logos on weak TVs**: logos are kept on disk too (a list opened again shows them at once, no refetch), scaled to the card, with a memory cache sized by the app's heap; a card scrolled away cancels its request, the ones on screen go first, the next 2 rows are prefetched, workers run at low priority; a card without its logo shows the channel's initials; stream checks and the guide update only the line under the name instead of rebinding the whole card.
- TV Home: **evenly spaced app grid**: the gap between rows equals the gap between tiles (32 dp, wide enough to hold the app name); the focused tile's name shows just under the tile, inside the gap, never over its logo / banner. Tiles are slightly smaller. The ~1.5 rows rule is recomputed for the new row size.
- TV Home: **with no widgets the app grid shows only ~1.5 rows**: the grid starts low, the first row whole and the second cut about halfway by the screen's edge, the wallpaper above (from the real screen and tile heights, so 720p / 1080p / 4K all fit); Down scrolls smoothly, back on row 1 the page returns to rest. With widgets: unchanged.
- TV Home: **the top bar is icons**: the three text pills became ONE small glass capsule at the top right with three round buttons (inputs, network, settings); a bright disc springs to the focused one and its name shows under the capsule. The drop menus are unchanged, right-aligned to the capsule.
- TV Home: **one grid instead of dock + grid**: the big glass panel is gone, the favourites (pinned shortcuts too, in order) are the first tiles of the grid, all the same size (5 a row), then the other apps and the hidden-apps tile. With widgets on, the first row sits under them and Down scrolls smoothly to the rest (it was hidden before). Move left / right stays within the favourites.
- TV Home: opening an app **zooms**: a plate grows from the tile to the full screen (darkening, no white flash), the app starts at ~60% of it so a slow app is not delayed, and Home shrinks it back into the tile on return. Animations off: instant; calm motion: shorter, no shrink-back. The Settings menu gains **Picture** and **Sound** (only where the TV has those screens).
- TV Home: a channel pinned to the dock showed the eye-slash icon (the hidden apps' tile) when the system lost the shortcut's picture; it now shows the pinning app's icon.
- TV Games: **the library feels like TV Home**: the app's icon + name at the top; the focused tile grows 1.1x, lifts with a shadow and a glass sheen, and a soft backdrop follows the focused game's picture (a 24 px copy stretched, no real blur, so a weak box stays smooth). Fixed the picture showing outside the white border at the tile corners; *Add game* is now a big centred ＋ with a small label under it.
- New app **TV Games** (`tv-games.apk`): retro games (NES; SNES, GBA, PS1 cores fetched when needed) and web games on the TV, with **phones as pads**: scan the TV's QR in a browser, up to 4 players, no ADB or TV Setup needed. The pad follows the system (D-pad or stick, X Y A B, △ ○ ✕ □, L/R shoulders), buttons light up and buzz, nothing zooms or scrolls. Add games from the phone (files or a web game's link), quick save / load, a sample quiz, Bluetooth pads. The cores, suggested games and free homebrew come from a signed list on the site, updated without a new app.
- TV Home: an **Analog clock** card (a round face, a smooth second hand, drawn only while on screen) with four looks: Classic, Light, Minimal, Roman. Cards can have several looks: pick one with the chips under the card's name in the TV Home dialog (setting `wstyle`).
- TV Home has its own font (Inter, full Vietnamese): the same letters on every TV, not the brand's font. The lunar card reads short ("Lunar 12/9") with the year's name, tonight's moon, and two columns "3 days to full moon · 108 days to Tết" (the line wrapped and left the right empty).
- TV Home: lunar dates were a day off in about 2% of months (e.g. the leap 2nd month of 2023 starts 22/3, the 7th month of 2026 on 13/8): a flipped sign in the new moon formula.
- Phone app: **Air Mouse** (More keys): hold the phone like a remote and its gyroscope moves a real mouse pointer on the TV; tap = click, two-finger drag = scroll, with Back / Home and Pause. Android TVs get a virtual HID mouse over ADB (no picture needed), LG TVs the Magic Remote pointer.
- After a TV firmware update, TV Setup turns the apps Optimize TV had turned off, and the update turned back on, off again (at boot and once a day), puts TV Home back as the home screen if it was changed, and says so with a card on screen. It only touches apps on Optimize TV's own list; one that comes back twice in a day is given up on. Undo stops it.
- Optimize TV updates an older TV Home on the TV to the latest before making it the home screen (a failed update keeps the one there).
- A phone / computer app older than TV Home no longer drops TV Home's newer widgets when turning one on or resizing one.
- TV Home: the month calendar widget redesigned, cleaner, Apple-like: solar days only, today circled in red right on the number, Sundays no longer bright red (the lunar date is the Lunar date widget's).
- Night maintenance: every night between 02:00 and 05:00, with the TV in standby and nothing playing, TV Setup trims every app's cache, recompiles the few most-used apps (faster to open in the morning) and kills background processes; switching the screen on stops it at once. The Health tab shows one line with the result, e.g. "Last night: freed 1.2 GB, optimised 6 apps".
- TV Games: **game tiles have a picture**: box art from libretro-thumbnails (the repos RetroArch uses, by the ROM's file name), else a snapshot of the screen taken while playing (a few seconds in, and on leaving), web games use the page's og:image / icon (or `img` in games.json), the quiz has its own; with nothing yet, a designed tile (the system's colour + the game's initials). Kept scaled to the tile in `files/thumbs`, fetched in the background (3 at most), a 404 is remembered a week. games.json may add `thumbs` per core.
- TV Games: fixed the **"Scan to add games" QR panel clipping its words** (the title and the address cut in half) on a 720p TV: the text was squeezed to the QR's width; now the full title and `http://IP:port` show.
- Fixed: opening TV Home / the sleep timer / apps… right after the app came back (the phone woke, a VPN came up) said **"This needs ADB" while ADB was on**, then loaded a moment later: a redial in progress read as "closed". It now says "Connecting ADB…" and waits (8 s at most), and says ADB is needed only when it really cannot connect.

## 0.16.0 - 2026-10-21

Web 0.16.0 · app điện thoại 0.16.0 · app TV 0.16.0 · TV Home 0.3.0 · TV Channels 0.1.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- Tối ưu TV dùng TV Home làm màn hình chính thay cho FLauncher: 0,2 MB thay vì 10 MB, lấy từ release của dự án (ký và kiểm SHA-256), chỉnh được từ điện thoại / máy tính.
- Tối ưu TV đọc thêm danh sách app gợi ý tắt / phải giữ từ trang web của dự án (`docs/optimize/bloat.json`, có chữ ký): TV mới được thêm vào mà không cần ra bản app mới. Danh sách này chỉ thêm được app phải giữ, không bớt được.
- TV Channels (app mới): xem kênh truyền hình miễn phí từ danh sách công khai của iptv-org, theo quốc gia và thể loại, có yêu thích, tìm kiếm, đổi kênh bằng ▲▼ / số; kênh không phản hồi được làm mờ.
- TV Channels: tự gom kênh thành nhóm (Yêu thích cũng là một nhóm); ghim một kênh hay cả nhóm ra màn hình chính, bấm vào là mở đúng nhóm đó.
- TV Home: app khác có thể ghim lối tắt vào Yêu thích (vd. một kênh của TV Channels); nhấn giữ để bỏ ghim.
- TV Channels: thêm các kênh miễn phí của VieON (VTV, HTV, HTVC, đài tỉnh, radio VOH): VTV1 xem được cả khi nguồn iptv-org bị chặn; nguồn kênh nằm trong một danh sách ký trên web nên sửa / tắt được mà không cần bản mới.
- Gỡ app an toàn hơn: không tắt / xoá dữ liệu / gỡ app đang giữ mạng Wi-Fi đã lưu (mất app là TV quên mạng, mất cả ADB); không mở app kiểm tra của nhà máy (một TV Haier mở một lần là kẹt chế độ nhà máy, mất nút Input). TV Setup xin thêm quyền tự chạy trên TCL để sửa nút remote chạy được.
- TV Channels: kênh VieON trong Yêu thích / nhóm không còn mất khi mở lại app; lịch phát sóng không làm chậm lúc chuyển kênh; bấm Home lúc đang mở kênh không còn phát tiếng ngầm.
- TV Channels: lịch phát sóng kênh VN (từ TV360 và VieON): thẻ kênh hiện chương trình đang chiếu; khi xem, ▶ hiện chương trình đang chiếu / tiếp theo, ▶ lần nữa mở lịch cả ngày; giữ OK trên kênh → Lịch phát sóng.
- Tab TV có thẻ 📺 Kênh TV: cài / cập nhật TV Channels lên TV, gõ tên kênh để mở; nói "mở kênh VTV1" cũng được.
- TV Home: thẻ widget có nền mờ của ảnh nền (như dải Yêu thích), chữ dễ đọc trên ảnh nhiều màu; ảnh mờ mịn hơn. Mức chuyển động (Tự động / Nhẹ / Đầy đủ; TV ít RAM tự dùng Nhẹ). Banner app nét hơn. Lên / xuống quay về đúng ô Yêu thích vừa rời; về Home thì đứng lại ở app vừa mở. Dải Yêu thích cân trên dưới (tên app chỉ hiện khi chọn).

**English**
- Optimize TV makes TV Home the home screen instead of FLauncher: 0.2 MB instead of 10 MB, from the project's release (signed, SHA-256 checked), set up from the phone / computer.
- Optimize TV also reads which apps to suggest / always keep from the project's site (`docs/optimize/bloat.json`, signed): a new TV's apps are added without a new app. That list can only add apps to keep, never remove them.
- Safer app removal: an app that owns a saved Wi-Fi network is never turned off, cleared or removed (the TV would forget the network, and ADB with it); factory test apps are never opened (one Haier went into factory mode, Input key dead). TV Setup asks TCLs to let it auto-start, so the remote key fix runs there.
- TV Channels: VieON channels stay in favourites and groups after a restart; the programme guide no longer slows channel changes; Home while a channel loads no longer leaves sound playing.
- TV Channels: programme guide for Vietnamese channels (from TV360 and VieON): cards show what is on; while watching, ▶ shows now / next and ▶ again the day's guide; hold OK on a channel → Programme guide.
- TV Channels: VieON's free channels added (VTV, HTV, HTVC, provinces, VOH radio): VTV1 plays even where iptv-org's source is blocked; the sources come from a signed list on the site, so they can be fixed or turned off without a new release.
- TV Channels (new app): free TV channels from iptv-org's public lists, by country and category, with favourites, search, ▲▼ / number keys; channels that do not answer are dimmed.
- TV Channels: your own groups of channels (Favourites is one of them); pin a channel or a whole group to the home screen, which opens that group.
- TV Home: other apps can pin shortcuts to the favourites (e.g. a TV Channels channel); long-press to unpin.
- TV tab: a 📺 TV channels card to install / update TV Channels and open a channel by its name; say "open channel BBC News" too.
- TV Home: widget cards get the wallpaper's blurred copy behind them (as the favourites band does), readable over a busy photo; a smoother blur. Motion level (Auto / Calm / Full; Calm on low-RAM TVs). Sharper app banners. Up / Down return to the favourite you left; back home, the app you opened keeps the focus. The favourites band has even space above and below (the name shows only on focus).

## 0.15.1 - 2026-10-21

Web 0.15.1 · app điện thoại 0.15.1 · app TV 0.15.1 · TV Home 0.2.1

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Sửa: thẻ Hệ thống của TV Home không còn ghi "0.00 GHz" khi TV báo sai tốc độ CPU (máy ảo báo 2 kHz)
- Hướng dẫn: rà lại 36 mục theo bản 0.15.0, thêm ảnh TV Home và bảng Tùy chỉnh trên TV
- Tối ưu TV: thêm 29 gói quảng cáo / theo dõi / tự cài app (Hisense, Sharp, Vestel, CVTE, XGIMI, Fire TV…); giữ lại hơn 40 gói đã có người báo hỏng khi tắt (nút Nguồn vào, phím remote, cập nhật); Xiaomi TV Manager không còn bị đề xuất tắt (XiaoAI cần nó)
- An toàn hơn: không tắt app nào giữ cổng HDMI / AV / tuner của TV (tắt rồi có TV báo "Không có tín hiệu" luôn); đổi launcher thì bấm thử Home xem thật sự mở gì; không đổi launcher trên TV Kalley / MOKA (kẹt logo khi khởi động lại); TV Home mở được ngay từ lúc TV khởi động
- TV Home mượt hơn trên TV yếu: hình nền vẽ thẳng vào màn hình, TV không phải ghép 2 lớp mỗi khung hình (BRAVIA: lướt app từ 45 ms còn ~10 ms một khung)
- TV Home: nút Nguồn vào xổ danh sách cổng (tên đặt trên TV, thiết bị đang cắm qua HDMI-CEC, chấm xanh "Đã kết nối"); Cài đặt và Tùy chỉnh gộp thành một nút có menu; các nút trên đầu và menu kiểu kính như các thẻ; phím Lên từ hàng app tới được các nút trên đầu (TV Android 9)
- Trang TV Home: tên widget không còn bị các nút ép hẹp ở màn hình nhỏ
- TV Home: ô đang chọn thành một tấm kính lướt giữa các app (như Apple TV), không phủ lên ảnh app; muốn viền xanh như cũ thì chọn ở Tùy chỉnh → Ô đang chọn

**English**

- TV Home smoother on weak TVs: the wallpaper is drawn into the window, so the TV no longer blends two full-screen layers every frame (a BRAVIA: moving between apps from 45 ms to ~10 ms a frame)
- TV Home: Inputs drops a list of ports (the names set on the TV, the HDMI-CEC device plugged in, a green "Connected" dot); Settings and Customize are one button with a menu; the buttons on top and their menus are glass like the cards; Up from the apps reaches the buttons on top (Android 9 TVs)
- TV Home page: widget names no longer squeezed by their buttons on a narrow screen
- TV Home: the focus is a pane of glass gliding from app to app (as on Apple TV), over the edge only, so banners keep their colours; the old blue ring is in Customize → Focus
- Fix: TV Home's System card no longer says "0.00 GHz" when the TV reports a bogus CPU speed (the emulator says 2 kHz)
- Guide: 36 topics checked against 0.15.0, with pictures of TV Home and its Customize panel on the TV
- Optimize TV: 29 more ad / tracking / auto-install packages (Hisense, Sharp, Vestel, CVTE, XGIMI, Fire TV…); 40+ packages kept that owners lost something without (the Input button, remote keys, updates); Xiaomi TV Manager no longer suggested (XiaoAI needs it)
- Safer: no app that holds the TV's HDMI / AV / tuner is turned off (one TV showed "No Signal" for good); a launcher swap presses Home to see what really opens; no swap on Kalley / MOKA TVs (they looped at the logo after a restart); TV Home starts from the moment the TV boots

## 0.15.0 - 2026-10-21

Web 0.15.0 · app điện thoại 0.15.0 · app TV 0.15.0 · TV Home 0.2.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- TV Home: **hình nền xoay vòng**. 10 hình nền vẽ sẵn (bình minh, núi xa, đồi cát, sóng, kẹo, đào, đồng cỏ, sương mù, lấp lánh, hẻm đá: vẽ bằng code, không sọc màu, xem trước trên điện thoại / máy tính giống hệt trên TV), ảnh Bing mỗi ngày (không cần khóa, lưu trong máy, mất mạng thì dùng ảnh cũ) và tới 10 ảnh của bạn. Chọn nhiều hình nền rồi đặt đổi sau 30 phút / 1 giờ / 6 giờ / mỗi ngày / mỗi lần mở Home; chỉ đổi khi Home đang hiện, không chạy ngầm. Hộp thoại và bảng Tùy chỉnh trên TV có cùng lựa chọn. TV Home cũ vẫn dùng một hình nền
- TV Home: chọn ngôn ngữ riêng (Theo TV / Tiếng Việt / English) trên TV và trên app; thẻ thời tiết gọn hơn (trời, cao/thấp nằm cạnh nhiệt độ)
- Sửa: viền focus của TV Home không còn mép đen, banner nền trắng không lòi ra ngoài góc viền
- TV Home: thẻ **Hệ thống** to làm lại thành lưới số liệu: mỗi ô có icon, con số lớn, tên nhỏ, thanh mảnh cho CPU / RAM / bộ nhớ. Thêm tên máy, Android, tốc độ CPU, thời gian đã bật, tốc độ Wi-Fi (Mbps), DNS riêng (AdGuard, NextDNS… màu xanh) và cổng ADB (màu vàng khi bật). Thẻ rộng 4 cột, hẹp hơn 3 hoặc 2, số dài tự thu nhỏ, không bị cắt
- TV Home: ảnh Bing giữ **8 ngày gần nhất**, xoay vòng hết 8 ảnh (mới nhất trước) rồi mới sang hình nền kế tiếp; chỉ chọn mỗi Ảnh Bing cũng xoay được. Bấm lại ô Ảnh Bing (khi đang dùng nó) là đổi sang ảnh ngày trước. Ảnh mới của ngày hiện lên trong vòng 3 giờ kể cả khi Home vẫn để nguyên trên màn hình
- TV Home: bảng Tùy chỉnh trên TV mượt hơn trên box yếu (đo trên FPT Play: mở bảng ~65 → ~40 ms/khung, di chuyển giữa các ô ~55 → ~27 ms/khung). Ảnh thu nhỏ của hình nền làm sẵn đúng cỡ và được giữ lại cho lần mở sau
- TV Home: chuyển động mượt kiểu Apple TV: focus nảy lên như lò xo, ánh sáng phủ lên thẻ, thẻ rung nhẹ khi bấm vào cạnh. Hình nền vẽ một lần trên lớp riêng: box yếu chạy 60 khung/giây thay vì ~40, gradient và ảnh nền hết bị sọc màu
- Sửa: Tối ưu TV không còn làm hiệu ứng trong app nhanh gấp đôi (animator 0.5), vốn làm cuộn và focus của TV Home bị giật. Giờ chỉ tắt hiệu ứng chuyển cảnh giữa các màn hình; TV đã tối ưu trước đây chạy lại Tối ưu TV là về bình thường
- Widget của TV Home: **mỗi thẻ chọn To hoặc Nhỏ** thay cho các cách xếp có sẵn. Thẻ to có một cột riêng, hai thẻ nhỏ liền nhau chung một cột, thẻ nhỏ đứng một mình là cột hẹp; thẻ nào hết chỗ thì chờ (hộp thoại ghi "Chưa hiện"), hàng app yêu thích luôn còn trên màn hình. Mỗi thẻ có dạng nhỏ riêng (thời tiết: nhiệt độ và cao / thấp, hệ thống: các vòng, lịch: ngày hôm nay và ngày âm, app dùng nhiều: 2 app đầu). Hộp thoại trên điện thoại / máy tính có nút To / Nhỏ bên cạnh ↑ ↓ ✕ và hình thu nhỏ kết quả; trên TV bấm nút To / Nhỏ ở mỗi thẻ. Thứ tự đổi được bằng ↑ ↓. Cách xếp cũ tự đổi thành các cỡ cho ra cùng hình. TV Home cũ vẫn thấy các nút cách xếp cũ
- TV Home hiện tên Wi-Fi đang kết nối trên nút mạng (quyền vị trí Android đòi được cấp qua ADB khi cài hoặc chỉnh TV Home, TV không hỏi gì)
- TV Home có widget **Thời tiết** (Open-Meteo, không cần tài khoản): nhiệt độ lúc này, cao / thấp trong ngày và 3 ngày tới, icon trời. Nơi ở tự tìm: thành phố gõ ở hộp thoại TV Home trên điện thoại / máy tính, không thì vị trí của TV, không có nữa thì lấy theo địa chỉ mạng (box FPT Play không có định vị nên dùng cách này). Lấy lại mỗi 45 phút khi đang ở màn hình chính, mất mạng thì giữ số cũ. TV Home được thêm quyền INTERNET
- TV Home có widget (bật trong Tùy chỉnh TV Home, trên TV hoặc điện thoại / máy tính): **Hệ thống** (vòng RAM, CPU, bộ nhớ, sóng Wi-Fi, biểu đồ mạng trực tiếp, IP, ADB) và **App dùng nhiều** (cột 7 ngày, top app có icon, thời gian còn lại của giới hạn app, lấy từ TV Setup), **Lịch tháng** (dương lịch và âm lịch trong từng ô ngày, hôm nay tô màu, Chủ nhật màu hồng, mùng 1 ghi cả tháng âm), **Lịch âm** (ngày âm, can chi, còn mấy ngày tới rằm / mùng 1 / Tết, không cần mạng), **Hẹn giờ** (giờ TV tắt, giờ ngủ) và **Ghi chú** gõ từ điện thoại, ghim lên màn hình chính tới khi gỡ. Nhẹ cho TV yếu: chỉ cập nhật khi đang ở màn hình chính
- Bảng Tùy chỉnh TV Home trên TV làm lại: ô bật / tắt có icon, hình nền dạng lưới, trượt vào từ bên phải
- TV Home có bản mới cũng được nhắc như TV Setup, chung một thanh gọn (một nút Cập nhật cho cả hai). **Để sau** hỏi khi nào nhắc lại: sau 1, 7, 30 ngày, hoặc bỏ qua bản này
- Thẻ 📺 TV (tab Thiết lập) có hàng **Màn hình**: Tắt / bật màn hình và Giảm độ sáng, không cần mở remote
- Remote hồng ngoại: chọn hãng không còn là danh sách số model. Model dùng chung một mã gộp làm một; hãng có nhiều kiểu thì hiện **Kiểu 1 (phổ biến nhất)**, **Kiểu 2**... kèm vài model và số phím. Nút hãng không còn xuống dòng
- Remote hồng ngoại lưu được nhiều remote có tên (TV phòng khách, box nhà mạng...): mở Remote hồng ngoại là thấy danh sách, bấm là dùng, không phải dò lại. **Thêm remote** để chọn hãng hoặc dò mã rồi đặt tên; đổi tên, xóa ngay trong danh sách; **Xuất file** / **Nhập file** để chuyển sang điện thoại khác (nhập chỉ thêm remote chưa có)
- Nút **TV Home** trong menu Thêm của remote: mở Tùy chỉnh TV Home (chưa cài thì dẫn tới thẻ Màn hình chính)
- Launcher không đang làm màn hình chính (FLauncher...) không còn bị coi là "Cần giữ": gỡ, tắt được; launcher đang dùng vẫn được giữ
- TV Home không hiện các app hệ thống chỉ dành cho điện thoại mà hãng để lại (thông báo hệ thống, phóng to màn hình, app mẫu SystemUpdaterSample...)
- Tối ưu TV biết thêm 48 gói rác của nhiều hãng (Hisense, Philips, Sony, Fire TV, NVIDIA, Panasonic, Xiaomi...) và giữ nguyên thêm khoảng 150 gói mà chủ TV báo là tắt thì hỏng (nguồn vào, bộ dò kênh, phím Input, ghép remote)
- App TV: **tự bật lại nút remote bị chết** khi launcher gốc (Google TV) bị tắt hoặc đổi: Nguồn vào, YouTube, Netflix, Prime Video, PatchWall (Xiaomi), Cài đặt, Tất cả app. Chỉ nhận nút mà hệ thống gửi cho một app không còn nữa; nút còn chạy thì không đụng tới. Tự bật khi cần, tắt / bật ở **Tối ưu TV → Nút điều khiển** trên màn hình TV Setup
- Màn hình TV Setup gọn lại còn 4 ô: **Quản lý trên TV**, **Tối ưu TV**, **Kết nối**, **Cập nhật**; ô gom việc mở một menu ngắn. Một hàng trên TV, 2x2 trên điện thoại
- Sửa: tab Ứng dụng: gỡ / tắt một app không còn tải lại cả danh sách
- Sửa: app điện thoại: bấm Quay lại từ menu con thì tiêu đề menu trước bị sai
- Sửa: TV Home: app có "banner" vuông (Media Center của Rockchip) hiện icon và tên thay vì một ô mờ; nút Input của remote mở danh sách nguồn vào khi TV đưa phím đó cho màn hình chính
- Sửa: TV đã lưu: trong thẻ hẹp (nửa trang trên máy tính) các nút xuống dòng dưới tên TV, không ép chữ
- TV Home: **Màn chờ TV Home**: công tắc trong Tùy chỉnh (trên TV và ở hộp thoại TV Home của app) đặt đồng hồ lớn, ngày dương / âm và hình nền làm màn hình chờ của TV, tự dời chỗ mỗi phút; tắt thì màn chờ cũ được trả lại
- TV Home: ô app có ổ khóa khi bị khóa PIN, hết giờ giới hạn hoặc đang giờ ngủ, và ⏳ kèm số phút còn lại khi có giới hạn (cần TV Setup mới; TV Setup cũ thì không có huy hiệu, mọi thứ khác như cũ)
- TV Home nhẹ hơn trên TV yếu (box 2 GB): ảnh nền tối đa 1920x1080 và 2 byte mỗi điểm ảnh; ảnh nền và banner được nhả khi màn hình ẩn mà máy thiếu RAM, nạp lại khi quay về; cài / gỡ / cập nhật một app chỉ đổi ô của app đó
- Sửa: TV Home: bấm Home khi đang ở màn hình chính làm cả màn hình nháy (trừ widget); giờ không đổi gì, chỉ đóng bảng đang mở hoặc đưa focus về app đầu
- Sửa: TV Home: bấm xuống từ hàng đầy sang hàng cuối ngắn không đi đâu; giờ nhảy tới ô gần nhất, nhớ cột khi lên xuống, giữa hàng yêu thích và lưới nhảy tới ô đối diện
- Sửa: TV Home: viền focus giờ xanh có viền tối, thấy rõ trên banner trắng (YouTube, Play Store), kể cả khi tắt hiệu ứng

**English**

- TV Home: **rotating backgrounds**. 10 drawn backgrounds (dawn, peaks, dunes, waves, candy, peach, meadow, mist, bokeh, canyon: painted by code, no banding, the preview on the phone / computer matches the TV), Bing's picture of the day (no key, cached on the TV, the last one when offline) and up to 10 of your own photos. Pick several and set the change to 30 min / 1 hour / 6 hours / daily / each time Home opens; it changes only while Home is on screen, nothing runs in between. The dialog and the TV's Customize panel have the same choices. An older TV Home keeps its one background
- TV Home: a language of its own (Same as the TV / Tiếng Việt / English), on the TV and in the app; a tighter weather card (sky and high / low beside the temperature)
- Fix: TV Home's focus ring has no dark edge any more, and a white banner no longer shows past its corners
- TV Home: the big **System** card redone as a grid of figures: an icon, the figure large and its name small, a thin bar for CPU / RAM / storage. It adds the model, Android, the CPU's speed, uptime, the Wi-Fi link speed (Mbps), Private DNS (AdGuard, NextDNS… in green) and the ADB port (amber when on). 4 columns when wide, 3 or 2 when narrower; long figures shrink instead of being cut
- TV Home: Bing keeps the **last 8 days' pictures** and the rotation turns through all of them (newest first) before the next background; Bing alone rotates too. Pressing the Bing tile again (while it is on) shows the day before. A new day's picture shows within 3 hours, even with Home left on screen
- TV Home: the Customize panel on the TV is smoother on weak boxes (measured on an FPT Play box: opening ~65 → ~40 ms a frame, moving between tiles ~55 → ~27 ms). The backgrounds' small pictures are made at their size and kept for the next opening
- TV Home: smoother, Apple TV-like motion: focus rises on a spring, light settles on the card, a card nudges at an edge. The wallpaper is painted once on its own layer: on a weak box focus moves at 60 frames a second instead of ~40, and gradients and photos no longer show bands
- Fix: Optimize TV no longer halves the apps' own animations (animator scale 0.5): TV Home's scroll and focus ran twice as fast and looked jerky. It now turns off only the screen-to-screen transitions; running Optimize TV again puts a TV optimized before back to normal
- TV Home's widgets: **each card is Big or Small** instead of preset layouts. A big card gets a column, two small cards in a row share one, a small card on its own is a narrow column; a card with no room waits (the dialog says "Not shown yet"), and the favourite apps always stay on screen. Each card has its own small form (weather: temperature and high / low, system: the rings, calendar: today's date and lunar date, most used apps: the top 2). The dialog on the phone / computer has Big / Small buttons beside ↑ ↓ ✕ and a tiny picture of the result; on the TV press the Big / Small button on a card. The order changes with ↑ ↓. An old layout turns into the sizes that gave the same picture. An older TV Home still sees the old layout buttons
- TV Home shows the Wi-Fi's name on its network button (the location permission Android asks for is granted over ADB when TV Home is installed or set up, nothing asked on the TV)
- TV Home has a **Weather** widget (Open-Meteo, no account): the temperature now, today's high / low and the next 3 days, a sky icon. The place is found by itself: a city typed in the TV Home dialog on the phone / computer, else the TV's own location, else the internet address's (the FPT Play box has no location provider, so it uses this). Asked again every 45 minutes while the home screen is shown, the last answer kept when offline. TV Home gets the INTERNET permission
- TV Home has widgets (turned on in Customize TV Home, on the TV or from the phone / computer): **System** (rings for memory, CPU, storage and Wi-Fi signal, a live network graph, IP, ADB) and **Most used apps** (7 days as columns, top apps with icons, time left on app limits, from TV Setup), **Month calendar** (the solar and the lunar day in every cell, today filled, Sundays rose, a lunar 1st shows its month), **Lunar calendar** (the lunar date, the year's name, days to the full moon / new moon / Tết, offline), **Timer** (when the TV turns off, bedtime) and a **Note** typed on the phone, pinned on the home screen until cleared. Light on weak TVs: they update only while the home screen is shown
- The Customize TV Home panel on the TV redone: toggle tiles with icons, backgrounds in a grid, slides in from the right
- New TV Home versions are offered like TV Setup's, in the same one-line bar (one Update for both). **Later** asks when: in 1, 7 or 30 days, or skip this version
- The 📺 TV card (Setup tab) has a **Screen** row: Screen off / on and Dim the screen, without opening the remote
- Infrared remote: picking a brand is no longer a list of model numbers. Models that share one code are one; a brand with several shows **Type 1 (most common)**, **Type 2**... with a few models and the number of keys. The brand button stays on one line
- Infrared remote keeps several remotes by name (living room TV, the operator's box...): Infrared remote opens on that list, one tap to use one, no finding again. **Add a remote** picks a brand or finds the code, then names it; rename and delete in the list; **Export** / **Import** to move them to another phone (import adds only the ones not there)
- A **TV Home** button in the remote's More menu: opens Customize TV Home (or, when it is not installed, the Home screen card)
- A launcher that is not the home screen now (FLauncher...) is no longer "Must keep": it can be removed or turned off; the one in use is still kept
- TV Home leaves out the phone-only system apps a maker left behind (system notification, screen zoom, the SystemUpdaterSample demo...)
- Optimize TV knows 48 more packages from many brands (Hisense, Philips, Sony, Fire TV, NVIDIA, Panasonic, Xiaomi...) and leaves about 150 more that owners found break the TV when off (inputs, tuner, the Input key, remote pairing)
- TV app: **dead remote buttons come back** when the stock (Google TV) launcher is turned off or swapped: Input, YouTube, Netflix, Prime Video, PatchWall (Xiaomi), Settings, All apps. It only takes a key the system sends to an app that is gone; a button that still works is left alone. On only when needed; switch it in **Optimize TV → Remote buttons** on the TV Setup screen
- The TV Setup screen down to 4 tiles: **Manage on this TV**, **Optimize TV**, **Connection**, **Update**; a grouped tile opens a short menu. One row on a TV, 2x2 on a phone
- Fix: Apps tab: removing or turning off an app no longer reads the whole list again
- Fix: phone app: Back from a sub-menu showed the wrong title on the menu before
- Fix: TV Home: an app with a square "banner" (Rockchip's Media Center) shows its icon and name instead of a blur; the remote's Input key opens the inputs where the TV hands that key to the home screen
- Fix: saved TVs: in a narrow card (half the page on a computer) the buttons go under the TV's name instead of squeezing it
- TV Home: **TV Home screensaver**: a switch in Customize (on the TV and in the app's TV Home dialog) makes the big clock, the solar / lunar date and the wallpaper the TV's screensaver, moving every minute; switched off, the previous screensaver comes back
- TV Home: a tile has a padlock when the app is PIN-locked, its time limit is used up or it is bedtime, and ⏳ with the minutes left when it has a limit (needs a newer TV Setup; an older one shows no badges, everything else as before)
- TV Home is lighter on weak TVs (2 GB boxes): the wallpaper is at most 1920x1080 at 2 bytes a pixel; the wallpaper and banners are let go while the screen is hidden and memory is short, and come back on return; installing / removing / updating an app changes only that app's tile
- Fix: TV Home: pressing Home on the home screen made the whole screen flicker (all but the widgets); now nothing changes, it only closes an open panel or moves focus to the first app
- Fix: TV Home: pressing Down from a full row to a short last row went nowhere; it now goes to the nearest tile, remembers the column on Up / Down, and hands over between the favourites and the grid
- Fix: TV Home: the focus ring is blue with a dark edge, clear on white banners (YouTube, Play Store), with motion off too

## 0.14.0 - 2026-10-20

Web 0.14.0 · app điện thoại 0.14.0 · app TV 0.14.0 · TV Home 0.1.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Sửa: Ứng dụng → Đang mở: app đã đóng vẫn hiện lại sau vài giây trên Android 9 (BRAVIA); danh sách không còn nháy mỗi lần làm mới (biểu tượng giữ nguyên, mục Hệ thống Android không tự gập)
- Ứng dụng → Đang mở: “Đóng tất cả” thành nút **Đóng hàng loạt** nổi bật, có biểu tượng; bấm vào hiện danh sách app sẽ đóng để tích / bỏ tích, app TV cần giữ hiện mờ, không chọn được
- Menu mở từ menu khác (chọn hãng → chọn mã ở remote hồng ngoại, Mở trên TV → Tải app...) có nút **Quay lại**; nút back của điện thoại và Esc cũng về menu trước, không phải đóng rồi mở lại. App điện thoại: nút Đóng của hộp thoại thành ✕ ở góc trên, như trên web
- Sửa: Dò mã (remote hồng ngoại): nút “Tắt tiếng” xuống hai dòng và bị lệch khỏi hàng
- Sửa: vài màu quá nhạt (nút Xóa đỏ khi rê chuột, chữ xám ở giao diện tối, chip khởi động), vài chỗ bấm quá nhỏ trên điện thoại (chip trên cùng, tiêu đề thẻ gập, ô tích, màu vẽ), nút chỉ có biểu tượng (xóa, sửa) không có tên cho trình đọc màn hình
- Remote hồng ngoại: **Dò mã tự động** trên Android TV đã kết nối. Hướng đèn vào TV, điện thoại thử từng mã, TV (qua ADB) báo khi nhận được: không phải ngồi xem và bấm. TV khác, hoặc box cắm vào TV thường, vẫn dò tay. Mở từ remote của TV (Thêm → Hồng ngoại): mỗi TV nhớ mã riêng

**English**

- Fix: Apps → Open: a closed app came back after a few seconds on Android 9 (BRAVIA); the list no longer flickers on each refresh (icons kept, Android system stays open)
- Apps → Open now: “Close all” is now a clear **Close in bulk** button with an icon; it lists the apps it will close to tick or untick, apps the TV needs shown greyed and not selectable
- A menu opened from another (brand → remote in the infrared remote, Open on TV → Get apps...) has a **Back** button; the phone's back key and Esc go back too, no closing and opening again. Phone app: a dialog's Close is now ✕ at the top corner, as on the page
- Fix: Find code (infrared remote): the “Mute” chip went to two lines and dropped out of its row
- Fix: a few colours too faint (red Delete when hovered, grey text in dark mode, the boot chip), small things to press on a phone (top chips, folded cards' titles, ticks, the drawing colour), icon-only delete / edit buttons with no name for screen readers
- Infrared remote: **automatic Find code** on a connected Android TV. Point the LED at the TV; the phone tries each code and the TV (over ADB) says when one arrives: no watching and tapping. Other TVs, or a box plugged into a plain TV, still find it by hand. Open it from a TV's remote (More → Infrared): each TV keeps its own code

## 0.13.0 - 2026-10-20

Web 0.13.0 · app điện thoại 0.13.0 · app TV 0.13.0 · TV Home 0.1.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Sửa: Quay lại sau khi cài một launcher mới có thể về nhầm launcher khác (box FPT, Android 14): Android trả lời sai launcher đang dùng ngay sau khi có launcher mới; giờ đọc lựa chọn Home thật (role HOME); Android 9 (BRAVIA) quên hẳn launcher đang dùng khi cài launcher mới, nên giờ ghi lại nó trước khi cài, và không bao giờ ở lại launcher vừa thử
- TV Home: sửa viền app / nút to lên khi chọn bị cắt ở mép (nút Nguồn vào / Mạng / Cài đặt trên cùng); Phải ở app cuối hàng sang app đầu hàng sau (không còn nhảy lên nút Cài đặt), Trái ngược lại, hai đầu lưới và hàng yêu thích thì đứng yên
- TV Home có màn hình **Tùy chỉnh TV Home** ngay trên TV, dùng phím mũi tên: hình nền (16 màu + ảnh nếu có), đồng hồ 24 giờ, lời chào, hiệu ứng chuyển động. Mở bằng nút thanh trượt cạnh Cài đặt, phím Menu, hoặc mục đầu menu giữ OK; đổi xong áp dụng ngay và trang web đọc cùng một cấu hình
- Thư viện launcher: launcher không có ngôn ngữ của TV có nhãn ngôn ngữ nó sẽ hiện, và câu hỏi trước khi cài nói rõ; trên Android 13 trở lên nó được đặt hiện tiếng Anh, chỉ riêng nó: LTV trên TV tiếng Việt từng hiện tiếng Ả Rập từ phải sang trái, UnitedU hiện tiếng Trung; ngôn ngữ của mỗi launcher đọc từ chính APK khi ký danh sách
- Sửa: đổi launcher không còn tắt cả app cài đặt ban đầu của Google (setupwraith), chỉ tắt màn hình Home của nó và chỉ khi nó nhận nút Home. Tắt cả app làm Android xoá Wi-Fi đã lưu: một FPT Play Box mất mạng và mất ADB. Lần đổi bị treo lâu cũng không còn để lại app bị tắt
- Thư viện launcher: thêm UnitedU, Dizzify, AndSmartTV, TIVI; câu hỏi trước khi cài rõ hơn (Giữ / Quay lại, tự về sau 30 giây); tiến trình tải / cài hiện ở thẻ ⏳ Tiến trình chung của trang, có Dừng, Giữ, Quay lại; trả lời Giữ / Quay lại trên điện thoại hay máy tính thì câu hỏi trên TV cũng đóng; thẻ Tiến trình nằm trên màn hình TV thu nhỏ, không bị che
- 📡 Remote hồng ngoại (chỉ app điện thoại, máy có đèn IR): không cần mạng, không cần chọn TV. Mã Samsung, LG, Sony, TCL, Philips, Sharp, Toshiba, Hisense, Android TV box, Mi Box... (Flipper-IRDB, CC0), **Dò mã** cho thiết bị không có trong danh sách (vd FPT Play Box).
- TV Home mượt và đẹp hơn, kiểu Apple TV: app được chọn nhô lên (lò xo, bóng mềm, ánh sáng lướt qua), hàng cuộn êm, lưới app sáng dần khi bấm xuống, đồng hồ và hàng yêu thích hiện dần; hàng yêu thích mờ như kính (ảnh nền làm nền ảnh mờ). Vẫn nhẹ: View thường, không thư viện, APK chỉ nặng thêm ~3 KB. Công tắc **Hiệu ứng chuyển động** trong hộp thoại TV Home (và trong menu giữ OK trên TV); tắt thì đổi tức thì, còn viền sáng. Cũng tắt khi Android đặt "ảnh động" về 0
- 🖼 **Hình nền đẹp** cho TV Home: thêm mười bộ màu (chuyển sắc và màu đơn, vẽ không cần ảnh nên không tốn thêm RAM) và 12 ảnh (ảnh công khai của NASA và hai ảnh dựng sẵn) trong hộp thoại TV Home, có ghi nguồn; chỉ ảnh được chọn mới tải về, đúng 1920×1080 (~200–450 KB), kiểm SHA-256 theo danh sách có chữ ký rồi gửi lên TV
- 🔒 Khóa app bằng mã PIN (tab Tự động): mở app đã khóa thì TV hỏi PIN (phím số của remote hoặc bàn phím trên màn hình); dùng tới khi sang app khác hoặc TV tắt. Sai 5 lần chờ 1 phút. PIN chỉ lưu trên TV, dạng băm. Cần TV Setup mới
- Tắt / bật màn hình: bấm lại để bật màn hình từ app. Remote thật của TV cũng bật lại, còn phím gửi từ app thì không (trước đây phím nào cũng bật)
- 🔅 Giảm độ sáng (Thêm phím → Hẹn giờ tắt): phủ màu lên mọi app (Tối, Lọc xanh, Vàng, Nâu cổ, Đỏ đêm, Xanh), độ mạnh 5 đến 90%, đổi ngay khi kéo. Giữ cả khi TV Setup khởi động lại. Cần TV Setup mới
- ⚡ Đo tốc độ mạng của chính TV (Sức khỏe → 📶 Mạng): độ trễ, tải xuống, tải lên, đủ cho 4K / Full HD / HD; có nút Dừng, mở lại trang vẫn thấy lần đo trước
- Chọn app bằng ô có biểu tượng và ô tìm (không cần gõ dấu) thay cho danh sách thả xuống: khóa app, giới hạn app, bước "Mở app" của Cảnh.
- Tab Ứng dụng ghi phiên bản của từng app (cả TV Setup) cạnh tên gói.
- Thư viện launcher: thẻ có ảnh màn hình chính thật cỡ lớn, nút ⋯ (Chi tiết, Mã nguồn / CH Play, Tải APK); sửa lỗi các launcher từ thứ hai trở đi không có nút Cài.
- Sức khỏe: Lỗi app nằm trong Lịch sử; nút Giải phóng RAM lên góc thẻ Tải hệ thống. Tất cả cài đặt: mỗi nhóm là một khối riêng, dễ nhìn.
- App có nhãn 🔒 Cần giữ không còn nút Dừng / Xóa dữ liệu / Tắt / Gỡ (cả khi làm hàng loạt); nhãn này giờ gồm cả app riêng của hãng TV mà TV cần (remote, nguồn vào…). Chi tiết app: nút Cho phép / Không của quyền không còn bị cắt trên Mac; quyền trùng tên (Vị trí, Thiết bị ở gần) ghi thêm tên gốc.
- 🏠 TV Home: launcher riêng của dự án, đứng đầu Thư viện launcher (cài và dùng một chạm, lỗi thì TV tự quay về bản cũ). Đồng hồ, lời chào, nút Nguồn vào / Mạng / Cài đặt, hàng app yêu thích và lưới app; giữ OK trên app để ghim, dời, ẩn. Không quảng cáo. Chỉnh từ điện thoại hoặc máy tính (tab TV → 🏠 → Tùy chỉnh TV Home): app yêu thích, app ẩn, hình nền (có sẵn hoặc ảnh của bạn), đồng hồ 12/24 giờ; TV đổi ngay. Có nút Cập nhật TV Home khi có bản mới
- Launcher cài từ thư viện được biên dịch sẵn ngay khi cài: mở lần đầu nhanh hơn trên TV yếu
- APK app điện thoại nhỏ hơn khoảng 1 MB (bỏ bản cho chip x86 32-bit)
- Menu Mở trên TV gọn hơn: Mở app đã cài (ô chọn app có tìm kiếm, thay cho danh sách mọi app), Tải app (CH Play và các app gợi ý), Mở link, Gửi lên TV (ảnh, video, nhạc, clipboard)
- Giới hạn app mỗi ngày: nút ngắn gọn (+30p), dòng đã dùng ngắn hơn (25p / 3g30 (+2g30)), nút Đặt lại để bỏ thời gian đã cho thêm hôm nay (cần TV Setup mới)
- Menu Hẹn giờ tắt gọn hơn: 30 phút, 1 giờ, 2 giờ; Thời gian khác (15p, 45p, 1g30, tự chọn); Màn hình TV (tắt màn hình vẫn nghe, giảm độ sáng); Giờ đi ngủ
- Tắt màn hình, vẫn nghe: phím đầu tiên trên remote của TV chỉ bật lại màn hình, không mở app đang chọn (cần TV Setup mới)
- Đi từ menu sang tab khác (Giờ đi ngủ, Sửa cảnh) thì cuộn tới đúng thẻ và làm nó sáng lên

**English**

- Fix: Go back after installing a new launcher could land on a different one (FPT box, Android 14): Android misreported the home in use right after a new launcher appeared; the real Home choice (the HOME role) is read now; Android 9 (BRAVIA) forgets the home in use when a new launcher is installed, so it is noted before installing, and Go back never stays on the launcher tried
- TV Home: fixed the focus ring / enlarged buttons being cut off at the edge (the Inputs / Wi-Fi / Settings buttons on top); Right on a row's last app goes to the next row's first (no more jump up to Settings), Left the other way, and at the ends of the grid and the favourites row focus stays
- TV Home has a **Customize TV Home** screen on the TV itself, with the D-pad: background (16 colours + the photo when there is one), 24-hour clock, greeting, motion effects. Open it with the sliders button beside Settings, the Menu key, or the first entry of the hold-OK menu; changes apply at once and the web page reads the same config
- Launcher gallery: a launcher without the TV's language is tagged with the one it will show, and the question before installing says so; on Android 13 and later it is set to show English, that launcher only: LTV on a Vietnamese TV showed Arabic right to left, UnitedU Chinese; each launcher's languages are read from its APK when the list is signed
- Fix: changing the launcher no longer turns off Google's setup app (setupwraith) as a whole, only its Home screen and only where it answers Home. Turning the whole app off made Android delete the Wi-Fi it had saved: an FPT Play Box lost its network and its ADB. A swap that hung for long no longer leaves an app turned off either
- Launcher gallery: UnitedU, Dizzify, AndSmartTV, TIVI added; a clearer question before installing (Keep / Go back, back on its own after 30 seconds); the download / install shows in the page's ⏳ Progress card, with Stop, Keep, Go back; answering Keep / Go back on the phone or computer closes the question on the TV too; the Progress card sits above the small TV picture instead of under it
- 📡 Infrared remote (Phone app only, phones with an IR blaster): no network, no TV picked. Codes for Samsung, LG, Sony, TCL, Philips, Sharp, Toshiba, Hisense, Android TV boxes, Mi Box... (Flipper-IRDB, CC0), and **Find code** for a device in no list (e.g. FPT Play Box).
- TV Home is smoother and prettier, Apple TV style: the focused app lifts (spring, soft shadow, a shine passing over), rows scroll gently, the app grid lights up as you go down, the clock and favourites fade in; the favourites band is frosted (over a photo, a blurred copy of it). Still light: plain Views, no library, the APK grows by only ~3 KB. A **Motion effects** switch in the TV Home dialog (and in hold OK on the TV); off means instant changes with a bright ring. Also off when Android's animation scale is 0
- 🖼 **Wallpapers** for TV Home: ten more colour sets (gradients and solids, drawn without a bitmap, so no extra memory), and 12 pictures (public NASA images and two renders) in the TV Home dialog, credited; only the chosen one is downloaded, at 1920×1080 (~200–450 KB), checked by SHA-256 against a signed list, then sent to the TV
- 🔒 Lock apps with a PIN (Automation tab): opening a locked app asks for the PIN on the TV (the remote's number keys or the keypad on screen); it stays open until another app comes up or the TV turns off. 5 wrong PINs: a minute's wait. The PIN is kept only on the TV, hashed. Needs the new TV Setup
- Screen off / on: tap it again to turn the screen back on from the app. The TV's own remote turns it on too; keys sent from the app no longer do
- 🔅 Dim the screen (More keys → Sleep timer): a tint over every app (Dark, Blue filter, Yellow, Sepia, Night red, Blue) at 5 to 90%, applied as you drag. Kept when TV Setup restarts. Needs the new TV Setup
- ⚡ The TV's own internet speed (Health → 📶 Network): ping, download, upload, and whether that is enough for 4K / Full HD / HD; Stop button, and the last result shows when the page is opened again
- Apps are picked from their icons, with a search (accents not needed), instead of a drop-down list: app locks, app limits, a scene's "Open an app" step.
- The Apps tab shows each app's version (TV Setup's too) beside its package name.
- Launcher gallery: cards with a large picture of the real home screen, and ⋯ (Details, Source / Play page, Download the APK); fixed the launchers after the first having no Install button.
- Health: App errors are under History; Free up RAM sits at the top of System load. All settings: each group is a box of its own.
- Apps marked 🔒 Must keep no longer offer Stop / Clear data / Turn off / Remove (in bulk too), and the mark now covers the brands' own apps the TV needs (remote, inputs…). App details: a permission's Allow / No is no longer cut off on a Mac; permissions sharing a name (Location, Nearby devices) show their own name under it.
- 🏠 TV Home: this project's own launcher, first in the Launcher gallery (one tap to install and use; if it fails the TV goes back on its own). A clock, a greeting, Inputs / Network / Settings buttons, a row of favourite apps and the app grid; hold OK on an app to pin, move or hide it. No ads. Set up from the phone or computer (TV tab → 🏠 → Customize TV Home): favourites, hidden apps, the background (built-in or your own photo), a 12/24-hour clock; the TV changes at once. An Update TV Home button shows when there is a new one
- A launcher installed from the gallery is compiled at install: it opens faster the first time on a slow TV
- The phone app's APK is about 1 MB smaller (no build for 32-bit x86 chips)
- A shorter Open on the TV menu: Open an installed app (an app picker with a search, instead of every app listed), Get apps (Play Store and suggested apps), Open a link, Send to the TV (photos, videos, music, clipboard)
- Daily app limits: a short button (+30 min), a shorter used line (25m / 3h30 (+2h30)), and Reset to take back today's extra time (needs the new TV Setup)
- A shorter Sleep timer menu: 30 minutes, 1 hour, 2 hours; Other times (15 min, 45 min, 1h30, custom); TV screen (screen off with sound, dim); Bedtime
- Screen off, keep listening: the first key on the TV's remote only turns the screen back on; it no longer also opens the app in focus (needs the new TV Setup)
- A menu entry that leads to another tab (Bedtime, Edit scenes) scrolls to its card and lights it up

## 0.12.0 - 2026-10-19

Web 0.12.0 · app điện thoại 0.12.0 · app TV 0.12.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Tab Sức khỏe nhanh hơn: mỗi lần làm mới ~0.4 giây thay vì hơn 1 giây (CPU đo từ lần đọc trước, không ngồi chờ); mục Ngủ và thức đọc nhanh gấp ~3 lần
- Nút Hỏi AI: chỉ một vòng xoay (trước bị hai), và lấy danh sách nhanh hơn nhiều (RAM đọc bằng `meminfo --oom`)
- Tab Ứng dụng có chip **Đang mở**: các app đã mở trên TV (như màn đa nhiệm của Android), mới nhất trước, kèm RAM; ▶ quay lại app, ✕ đóng hẳn (khỏi danh sách và dừng), Đóng tất cả; app TV cần giữ (launcher, bàn phím, TV Setup, Tailscale, app hệ thống) có nhãn Cần giữ cạnh tên, không có ✕. App chạy nền nằm bên dưới; mục "App đang chạy" ở tab Sức khỏe chuyển về đây. Đọc RAM nhanh hơn ~3 lần
- Chọn DNS riêng: danh sách dễ đọc (tên đậm, nhãn Chặn quảng cáo / Gia đình, tên máy chủ và IP dòng dưới) thay cho danh sách hệ thống dồn mọi thứ một dòng; chạm là điền
- TV đã lưu trên màn hẹp: chữ chiếm hết bề ngang, các nút xuống một hàng bên dưới (Mở rộng ra, có chữ)
- Nút "Xem màn hình" ở danh sách TV chỉ còn icon 👁 (bật thì nền xanh), lời giải thích nằm trong tooltip; trên app điện thoại lẫn trang web
- App máy tính: "Nhiều TV cùng lúc" thành thẻ riêng; các thao tác (Cài APK, Gỡ app, Màn hình chính, Màn hình chào, Khởi động lại) là nút hiện sẵn, không giấu sau ⋯; TV chọn có nền xanh nhạt, "Đã chọn 2/3 TV", Chọn tất cả / Bỏ chọn
- Nhiều TV → Màn hình chính: chọn launcher bằng thẻ như Thư viện launcher (ảnh, mô tả, ghi chú, link Mã nguồn / Trang CH Play mở được), trên trang web lẫn app điện thoại
- Nút đang làm việc (Quét Wi-Fi, Kết nối lại, lấy danh sách app...) hiện vòng xoay thay cho icon, trên cả app điện thoại lẫn trang web
- Màn điều khiển: phần bàn phím không còn tự hiện khi vừa vào (app điện thoại) và không tự mở lại lần sau; chỉ mở khi bấm ⌨️
- Gỡ app trên nhiều TV: mỗi app một dòng có hình, tên và "trên 3/5 TV", chạm là chọn (nền xanh nhạt), ô tìm khi danh sách dài, Chọn tất cả / Bỏ chọn, nút "Gỡ (n)"; mỗi TV báo "đã gỡ n app". Trang web, app máy tính và app điện thoại giống nhau.
- Danh sách TV thấy tình trạng từng TV ngay, không cần kết nối: bật / chờ / không thấy, kiểu máy và Android, app đang mở (TV cần ADB còn có thời gian chạy và RAM trống); TV chỉ có điều khiển hoặc LG / Samsung / Roku thì chỉ hiện điều giao thức cho biết, không báo lỗi. Làm mới nền mỗi 10 giây, dừng khi không xem. Nút "Xem màn hình" (mặc định tắt) hiện ảnh nhỏ của từng TV đang bật mỗi 5 giây; bấm vào TV để mở như cũ. App máy tính và app điện thoại.
- TV Android 11+ chỉ có Gỡ lỗi không dây (không có cổng 5555): app điện thoại và máy tính tìm thấy TV qua mDNS thay vì báo "không thấy TV", chẩn đoán nói rõ "TV này chỉ có Gỡ lỗi không dây" và mở thẳng màn ghép nối bằng mã 6 số; cổng đổi mỗi lần bật thì tìm lại.
- TCL (bản Trung Quốc) không có Tùy chọn nhà phát triển: hướng dẫn bật ADB và chẩn đoán thêm cách mở công tắc ẩn (Cài đặt → Giới thiệu, bấm Lên, Xuống, Trái, Phải, phải làm lại mỗi lần).
- Firmware chặn `pm install` ("install apk has be disabled from pm"): cài TV Setup và cập nhật thử lại bằng phiên PackageInstaller (install-create, install-write, install-commit); chỉ báo lỗi khi cả hai cách đều hỏng.
- README: bảng TV đã thử (theo chủ TV báo qua cleanyourtv, và TV ta tự thử).
- Mở màn Quản lý nhanh hơn: không còn chờ 3–4 giây ở "Đang kết nối ADB…" (trang hỏi lại ngay khi ADB vừa kết nối, thay vì đợi lượt 4 giây); app điện thoại còn kết nối ADB sẵn cho Quản lý ngay khi remote đã chạy. App máy tính: "· cần ADB" ẩn khi đã có ADB.
- App điện thoại: sang app khác rồi quay lại trong 15 giây thì hình hiện lại ngay, không đen 1–2 giây (như trang web); dòng "Đang mở …" không còn tạm mất lúc vừa quay lại.
- Hình mượt hơn ở chế độ Tự động: 20 hình/giây ở 720p và 960p (trước là 10), 15 ở 480p trở xuống (trước là 8). TV dùng bộ mã hóa phần mềm thì vẫn 10 để TV không bị nặng.
- App điện thoại: lúc xem hình, phím đi chung phiên của hình; sau 1 phút phiên riêng của phím nghỉ, TV đỡ khoảng 47 MB RAM. Tắt hình là phiên phím chạy lại ngay (dưới nửa giây).
- Tối ưu TV đổi được màn hình chính trên Google TV (trước chỉ Android TV): tắt trình cài đặt ban đầu trước (để nút Home không rơi vào nó, làm TV khởi động lại liên tục), rồi kiểm tra nút Home; TV không cho đổi thì bật lại màn hình chính cũ. Hoàn tác không còn bật lại app vốn tắt sẵn từ nhà máy. Không bao giờ tắt màn hình chính hay bàn phím đang dùng; bàn phím đang chọn không có trên TV thì chuyển sang Gboard.
- Tối ưu TV gợi ý thêm app thu thập dữ liệu, quảng cáo, demo và tự cài app của Xiaomi, TCL, Hisense, Sony, Fire TV (theo báo cáo của người dùng cleanyourtv), và không bao giờ tắt những app mà các TV đó cần (remote, nguồn vào HDMI, Wi-Fi, kho app).
- Ảnh chụp màn hình không còn hỏng trên một số TV Xiaomi (chip MediaTek in thêm một dòng chữ trước ảnh).
- Màn hình chào: TV hiện video hoặc ảnh chào khách mỗi lần bật (hoặc chỉ sau khi khởi động lại), bấm phím bất kỳ để tắt, hết thì về màn hình chính; không hiện lại trong 2 phút. Đặt ở tab Tự động (tải lên có tiến độ, xem thử, giây hiện ảnh, Xóa), và cho nhiều TV cùng lúc ở "Nhiều TV cùng lúc → ⋯ → Đặt màn hình chào" (web và app điện thoại: tải tệp một lần, đẩy sang từng TV, mỗi TV một dòng kết quả; TV lỗi không chặn TV khác). Cần TV Setup 0.12.0 trở lên
- Thư viện màn hình chính (launcher): danh sách ký số nằm trên GitHub, mỗi mục có tên, mô tả, ảnh, mã nguồn, TV hợp. Chọn một cái, app tải về (kiểm SHA-256), cài, đặt làm màn hình chính, rồi hỏi "Giữ không?" 30 giây: không trả lời thì TV tự về launcher cũ. TV Setup trông chừng sau đó: launcher lỗi hai lần trong 5 phút hoặc nút Home không mở được thì tự trả về. Có ở app điện thoại, app máy tính, trang web của TV và màn hình TV Setup; cài một lúc nhiều TV ở "Nhiều TV cùng lúc" (mỗi TV tự kiểm tra và tự trả về).
- Thư viện màn hình chính: thêm launcher của CH Play, mỗi cái có ảnh lấy từ trang CH Play của nhà phát triển: AT4K Launcher, Monet Launcher, dream Launcher, ATV Launcher Pro (cùng Projectivy). Thẻ có nhãn CH Play và nút **Mở trong CH Play** (mở CH Play ngay trên TV); cài xong thì nút thành **Dùng**, đi qua cùng cách đổi an toàn (hỏi Giữ, TV tự quay lại). Nhiều TV cùng lúc: launcher CH Play dùng được trên TV đã cài sẵn, TV chưa cài sẽ báo lỗi bảo cài từ CH Play.

**English**

- The Health tab is faster: each refresh ~0.4 s instead of over 1 s (CPU counted from the reading before, no wait); Sleep and wake reads ~3 times faster
- Ask AI: one spinner (there were two), and the list comes much faster (memory read with `meminfo --oom`)
- The Apps tab has an **Open now** chip: the apps opened on the TV (like Android's recents screen), newest first, with their memory; ▶ goes back to one, ✕ closes it for good (off the list and stopped), Close all; what the TV needs (home screen, keyboard, TV Setup, Tailscale, system apps) has Must keep beside its name, no ✕. Background apps are under them; Health's "Running apps" moved here. Memory is read ~3 times faster
- Choosing your own DNS: a readable list (name in bold, an Ad blocking / Family tag, the server name and IP under it) instead of the system list with everything on one line; tap to fill
- Saved TVs on a narrow screen: the words take the whole width, the buttons go to a row under them (Open wider, with its word)
- The "Show screens" button on the TV list is only its 👁 (blue tint while on), the explanation in its tooltip; in the Phone app and on the page
- Computer app: "Several TVs at once" is a card of its own; its acts (Install APK, Remove apps, Home screen, Welcome screen, Restart) are buttons in sight, not behind ⋯; picked TVs get the light blue tint, "2/3 TVs picked", Select all / Clear
- Several TVs → Home screen: the launcher is chosen from cards as in the launcher gallery (picture, words, notes, a Source / Play page link that opens), on the page and in the Phone app
- A button at work (Scan the Wi-Fi, Retry the connection, getting the app list...) shows a turning ring in its icon's place, in the Phone app and on the page
- Remote screen: the keyboard part no longer shows on its own when the screen opens (Phone app) or reopens next time; only ⌨️ opens it
- Removing apps on several TVs: one row per app with its picture, name and "on 3/5 TVs", tap to pick (light blue tint), a search when the list is long, Select all / Clear, a "Remove (n)" button; each TV reports "removed n apps". The same on the web page, the Computer app and the Phone app.
- The TV list shows each TV's state without connecting: on / standby / no answer, model and Android, the app open (a TV with ADB also its uptime and free memory); keys-only, LG, Samsung and Roku TVs show only what their protocol tells, never an error. Refreshed in the background every 10 s, paused when not looked at. A "Show screens" button (off by default) shows a small picture of each TV that is on every 5 s; tap a TV to open it as before. Computer app and phone app.
- Android 11+ TVs with only Wireless debugging (no port 5555): the phone and computer apps find the TV by mDNS instead of saying "no TV found", the self-check says "This TV only has Wireless debugging" and opens the 6-digit pairing screen; the port changes on every switch-on, so it is looked up again.
- TCL (China) with no Developer options: the ADB steps and the self-check now say how to open the hidden switch (Settings → About, press Up, Down, Left, Right, needed again each time).
- Firmware that blocks `pm install` ("install apk has be disabled from pm"): installing and updating TV Setup retries through a PackageInstaller session (install-create, install-write, install-commit); an error only when both ways fail.
- README: a Tested TVs table (reported by owners through cleanyourtv, and the TVs we tried ourselves).
- Manage opens faster: no more 3–4 s on "Connecting ADB…" (the page asks again as soon as ADB is up instead of at the next 4 s tick), and the phone app dials Manage's ADB ahead once the remote runs. Computer app: "· needs ADB" is hidden once ADB is there.
- Phone app: back from another app within 15 s, the picture is there at once instead of black for 1–2 s (as on the web page); the "Now open …" line no longer goes missing for a moment on return.
- Smoother picture on Auto: 20 frames a second at 720p and 960p (was 10), 15 at 480p and below (was 8). A TV on its software encoder stays at 10, so it is not slowed down.
- Phone app: while the picture shows, keys ride on the picture's session, and after a minute the keys' own one rests, sparing the TV about 47 MB of memory. Hide the picture and the keys' session is back at once (under half a second).
- Optimize TV swaps the home screen on Google TV too (Android TV only before): the setup wizard goes off first (Home landing on it made the TV restart over and over), then Home is checked, and the old home screen comes back on if the TV will not allow it. Undo no longer turns on apps that were off from the factory. The home screen and keyboard in use are never turned off; a chosen keyboard missing from the TV is replaced by Gboard.
- Optimize TV suggests more apps to turn off: data collection, ads, demos and auto-installers of Xiaomi, TCL, Hisense, Sony and Fire TV (from what cleanyourtv's users reported), and never turns off what those TVs need (the remote, HDMI inputs, Wi-Fi, the app store).
- Screenshots no longer come out broken on some Xiaomi TVs (MediaTek sets print a line before the picture).
- Welcome screen: the TV shows a greeting video or picture each time it is turned on (or only after a restart); any key closes it, and when it ends the TV goes to its home screen; not shown again within 2 minutes. Set it in the Automation tab (upload with progress, preview, picture seconds, Remove), and for several TVs at once under "Several TVs at once → ⋯ → Set welcome screen" (web page and phone app: the file is uploaded once and pushed to each TV, one result line per TV; a TV that fails does not stop the others). Needs TV Setup 0.12.0 or later
- Launcher gallery: a signed list on GitHub, each entry with name, description, picture, source and the TVs it fits. Pick one: the app downloads it (SHA-256 checked), installs it, makes it the home and asks "Keep it?" for 30 seconds: no answer and the TV goes back to its old launcher. TV Setup then watches it: two crashes in 5 minutes, or a Home button that cannot open it, and it is put back. In the Phone app, the Computer app, the TV web page and TV Setup's own screen; on several TVs at once under "Several TVs" (each TV checks and rolls back on its own).
- Launcher gallery: more Google Play launchers, each with a picture taken from the developer's own Play listing: AT4K Launcher, Monet Launcher, dream Launcher, ATV Launcher Pro (beside Projectivy). The card has a Google Play tag and an **Open in Google Play** button (opens Play on the TV itself); once installed the button becomes **Use**, through the same safe swap (Keep question, the TV goes back by itself). Several TVs at once: a Play launcher is used on the TVs that already have it; a TV without it reports an error telling to install it from Google Play.

## 0.11.0 - 2026-10-19

Web 0.11.0 · app điện thoại 0.11.0 · app TV 0.11.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Nhiều máy cùng xem / nghe một TV: góc hình hiện **👁 2** (và 🎧) khi có máy khác cũng đang xem, trên web và app điện thoại. Các trình duyệt mở cùng app máy tính hoặc cùng trang web của TV giờ dùng chung một luồng hình và một luồng tiếng (một scrcpy-server trên TV thay vì mỗi máy một cái, đỡ ~50 MB RAM TV mỗi máy). Trước đây trình duyệt thứ hai giành mất hình của trình duyệt đầu, trình duyệt đầu báo "Không lấy được hình từ TV".
- TV chỉ gửi được một luồng hình mà máy khác đang xem: báo "TV đang gửi hình cho máy khác" thay vì "TV không gửi hình".
- Nghe 🎧 trên trang web của TV: khi TV im (menu, phim tạm dừng) không gửi gì nữa, thay vì 47 KB/s (192 KB/s với HQ) toàn tiếng im; có tiếng lại thì nghe ngay, không thêm độ trễ. Đỡ hẳn khi nghe qua Tailscale hay 4G.
- Trang web của TV: lúc đang xem hình, phím đi qua luồng hình, nên TV bớt một tiến trình (~50 MB RAM) trong lúc xem. Phím không chậm hơn (đo trên emulator).

**English**

- Several devices on one TV: the picture shows **👁 2** (and 🎧) when another device watches too, on the web and in the phone app. Browsers on the same computer app or the same TV web page now share one picture stream and one sound stream (one scrcpy-server on the TV instead of one each, ~50 MB of the TV's memory saved per device). Before, a second browser took the picture from the first, which then said it could not get the picture.
- A TV that can send only one picture, already watched by another device, now says "The TV is sending its picture to another device" instead of "no picture".
- 🎧 on the TV's web page: nothing is sent while the TV is silent (a menu, a paused film) instead of 47 KB/s (192 KB/s with HQ) of silence; sound comes back at once, with no added delay. Much lighter over Tailscale or 4G.
- The TV's web page: while the picture is on, keys go through the picture's session, so the TV runs one process less (~50 MB of memory) meanwhile. Keys are no slower (measured on the emulator).

## 0.10.0 - 2026-10-19

Web 0.10.0 · app điện thoại 0.10.0 · app TV 0.10.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- App máy tính: nút **Nói** dùng được micro của máy. Trên Mac, máy đổi lời nói thành chữ (Mac hỏi quyền micro một lần). Trên Windows, Linux, giọng bạn đi thẳng tới Trợ lý của TV như micro của remote thật (TV Android, qua giao thức remote, không cần ADB). Tự dừng khi bạn nói xong.
- Phím ⌨️ Bàn phím: hàng trên cùng của remote web (chỗ nút Đánh thức cũ) mở ô gõ chữ và ô "Hỏi TV" ngay bên dưới, như "Thêm" (mỗi lúc chỉ mở một trong hai); trên app điện thoại nó ở trong "Thêm". Bỏ thẻ Cảnh dưới remote: cảnh chạy từ "Thêm" → Cảnh. "Thêm" xếp lại theo mức dùng: Mở trên TV, Ngõ vào, Phụ đề, Hẹn giờ tắt lên đầu. Đánh thức (app máy tính) chuyển ra danh sách TV đã lưu: TV ngủ sâu thì không mở được remote, nên đánh thức ở đó rồi mở luôn. Ô "Hỏi TV" dùng được cả khi chưa có ADB (app máy tính tìm YouTube qua giao thức remote); bỏ nút 🎤 trùng với nút Nói.
- App điện thoại giống web: hàng trên Nguồn · Nói · Bàn phím · Thêm; Bàn phím mở ô gõ chữ và ô "Hỏi TV" ngay bên dưới (mỗi lúc một panel); Nói đi thẳng vào nhận giọng nói (không còn hộp "Nói hoặc gõ"); nút Quản lý lên thanh trên cùng, cạnh nút xem.
- Sửa: giới hạn âm lượng làm TV câm khi đang nghe 🎧 trên TV Android 12 trở xuống (loa TV tắt, phím âm lượng chỉnh luồng nghe nên bị chặn). Giới hạn giờ chỉ áp cho loa TV.
- Nói trên web: một hộp "Đang nghe" hiện chữ nghe được và thanh âm lượng nhảy theo micro (biết ngay micro có thu không), nút Xong để gửi ngay, Hủy (hoặc Esc) để bỏ.
- Nói trên app máy tính (Mac): nếu macOS từ chối nhận dạng giọng nói ("service-not-allowed"), giọng nói được gửi thẳng tới Trợ lý của TV thay vì báo lỗi.
- Tên app trong "Đang mở" (và tên bài, tên cảnh) không còn chạy chữ khi đã đủ chỗ: chỉ chạy khi chữ bị cắt thật.
- Giới thiệu (web và app điện thoại) có link tới trang hướng dẫn tvremote.pages.dev.
- Chia sẻ TV: đổi "Người quét được làm gì" giờ nhanh hơn (một lệnh tới TV thay vì ba), mã QR cũ mờ đi trong lúc chờ mã mới.
- Nút **Chụp màn hình** (trong Thêm) quay vòng tới khi ảnh đã lưu, không còn trông như bấm không ăn.
- Chữ của trang giờ nằm theo mã trong `i18n/vi.json`, `i18n/en.json` (mỗi ngôn ngữ một file), để sau này thêm được ngôn ngữ mới. Gần như mọi chữ đã chuyển, cả chữ do script viết, và các app (điện thoại, TV Setup, máy tính) đọc cùng các file đó; báo lỗi từ server theo ngôn ngữ trang đang dùng. Các phím của remote cũng theo mã; bảng dịch cũ (dịch câu tiếng Việt trên trang đã hiện) đã bỏ hẳn, sửa luôn “· 1 TVs”.
- Thanh chờ (cài app, gửi file) chạy mượt hơn trên TV yếu: không bắt trang tính lại bố cục mỗi khung hình.
- App máy tính trên Mac: chữ chạy (tên bài, app đang mở, tên cảnh) lại chạy khi quay về tab Remote, không cần rê chuột.
- Nút đang bật / đang chọn (tab, Nghe, HQ, lựa chọn trong Thiết lập) giờ là nền nhạt viền xanh; màu xanh đặc chỉ còn cho nút bấm để làm (OK, Đặt, Cài, Thêm), nên một màn hình không còn đầy nút xanh khó phân biệt. Trên web và app điện thoại.
- App điện thoại: dòng trên cùng của remote hiện lại tên TV (chỉ còn "đang tắt hình", "chạm hình để bấm"...).
- Tất cả cài đặt: Gỡ lỗi ADB và Gỡ lỗi không dây bật lên được, có hỏi lại trước (không tắt được, để không mất kết nối); TV tự tắt lại (Gỡ lỗi không dây cần Wi‑Fi) thì app nói rõ. Độ sáng là thanh kéo. Âm lượng phim, nhạc và âm lượng hệ thống hiện mức thật của TV và mức tối đa (ví dụ 9 / 15), gõ số hoặc bấm − / +, đổi qua lệnh âm lượng thật (TV không nhận lệnh thì bấm phím âm lượng). Thêm tên và nhóm mới “HDMI & loa ngoài” (HDMI‑CEC, eARC), bấm giữ, tốc độ con trỏ, thông báo nổi, VPN luôn bật; cờ nhà máy và công tắc riêng của TCL chỉ xem.
- TCL (Android 11): TV Setup bị tắt rồi sập mỗi lần app điện thoại / máy tính mở lại nó (TCL chặn chạy nền dạng foreground, Android giết app sau 10 giây). Giờ app mở TV Setup bằng đường thường và đưa nó vào danh sách không bị tiết kiệm pin, nên không sập và ít bị TV tắt hơn.
- Màn remote: “Thêm phím” và bàn số mở / đóng trượt mượt, phần bên dưới trượt theo thay vì nhảy (web và app điện thoại). TV Setup: mỗi dòng trong ô Hoạt động có giờ.
- 🎧 Nút 🔊 cạnh HQ: thanh kéo ×0.5 … ×10 cho tiếng TV to hơn trên điện thoại / máy tính, có bộ giới hạn để không rè.
- Nhẹ cho TV hơn:
  - App điện thoại: Quản lý, Cài đặt hay Giới thiệu che remote thì TV ngừng mã hóa hình, ngừng hỏi app đang mở / đang phát. Đóng Quản lý thì trang của nó cũng ngừng hỏi TV (Sức khỏe hỏi mỗi 5 giây kể cả khi đã đóng).
  - Trang web: Sức khỏe 10 giây/lần, chế độ Ảnh chụp 1 ảnh mỗi ~2 giây, "Cho phép gỡ lỗi USB?" 20 giây/lần, đang phát 3 giây/lần khi không phát gì; app máy tính không đọc app đang mở qua ADB khi TV đã tự báo.
  - TV Setup: ADB lỗi thì thử lại giãn dần tới 5 phút một lần, thay vì mở phiên mới mỗi 5 giây mãi; có người bấm thì thử ngay.
- Chữ chạy (đang phát, tên app…) hết khựng, nhất là trên app máy tính cho Mac.
- Nút Nói trên app máy tính và trang web của TV làm như app điện thoại: nói (trình duyệt tự nhận giọng) hoặc gõ vào ô Hỏi TV; giữ nút để mở Trợ lý của TV.
- Chọn bộ mã hóa Phần cứng / Phần mềm mà 10 giây chưa thấy hình: app hỏi có chuyển về Tự chọn không.
- 🎧 Nghe tiếng TV hết bị nhanh và giật trên TV gửi tiếng từng đợt (TCL): app không bỏ lẻ từng mẩu tiếng suốt vài giây nữa mà nhảy về gần hiện tại một lần; sau mỗi lần đứt tiếng thì giữ sẵn nhiều tiếng hơn (cả trên trang web).
- Chữ một dòng không đủ chỗ (tên bài và kênh đang phát, giá trị cài đặt, tên gói app, tên cảnh; trên app điện thoại: tên TV, tên bài và kênh, tên app đang mở) tự chạy qua lại thay vì bị “…”. Máy bật giảm chuyển động thì vẫn là “…”.
- Hàng tab và hàng tab con (Sức khỏe: Hiện tại … Khả năng) không còn đẩy chữ ra ngoài khi màn hình hẹp hoặc chữ to: hàng cuộn ngang, cạnh còn nội dung có lớp mờ, tab đang chọn tự cuộn vào giữa. Tab “Tệp · Cài” đổi tên thành “Tệp”.
- Sang app khác rồi quay lại không còn mất hình: chỉ dừng sau 15 giây bị che, và tự xem lại khi quay về. Trình giải mã không ra hình sau 4 giây thì tự chuyển cách khác, có ghi vào nhật ký.
- 🎧 Nút **Đều**: tiếng trễ khoảng nửa giây nhưng không giật. Không bật thì app vẫn tự học: nhớ mức đệm của từng TV, lần sau mở là êm ngay, không phải giật vài lần mới học lại.
- Chữ chạy (tên bài, tên gói, giá trị cài đặt) giờ chạy vòng một chiều như app điện thoại, mượt hơn, và trên app Mac hết bị cắt, đứng hình hay mất chữ (tên một Cảnh dài làm trang tự vẽ lại 20 lần mỗi giây).

**English**

- Computer app: the **Speak** key uses the computer's microphone. On a Mac the computer turns speech into words (the Mac asks for the microphone once). On Windows and Linux your voice goes straight to the TV's Assistant, like a real remote's microphone (Android TVs, over the remote protocol, no ADB needed). It stops when you finish speaking.
- A ⌨️ Keyboard key: on the web remote's top row (where Wake was) it opens the typing box and the "Ask the TV" box right below, like More (one of the two open at a time); on the phone app it is in More keys. The Scenes card under the remote is gone: scenes run from More → Scenes. More keys sorted by use: Open on the TV, Input, Subtitles, Sleep timer first. Wake (computer app) moved to the saved TVs list: a TV in deep standby cannot open its remote, so it is woken there and then opened. The "Ask the TV" box works without ADB too (the computer app searches YouTube through the remote protocol); the 🎤 that repeated Speak is gone.
- The phone app matches the web: top row Power · Speak · Keyboard · More; Keyboard opens the typing box and the "Ask the TV" box right below (one panel at a time); Speak goes straight to speech (no "Speak or type" box); Manage moves to the top bar, beside the picture key.
- Fix: a volume limit left the TV silent while 🎧 listening on Android 12 or older (the speakers are off then and the volume keys move the listening stream, which the limit held down). The limit now applies to the TV's speakers only.
- Speak on the web: a "Listening" box shows the words heard and bars that move with the microphone (a dead mic shows at once), Done to send now, Cancel (or Esc) to drop it.
- Speak in the computer app (Mac): when macOS refuses speech recognition ("service-not-allowed"), the voice goes to the TV's Assistant instead of an error.
- The app's name in "Now open" (and song and scene names) no longer slides when it fits: only when the words are really cut.
- About (the page and the phone app) links to the guide at tvremote.pages.dev.
- Share the TV: changing "What the scanner may do" is faster (one call to the TV instead of three), and the old QR fades while the new one comes.
- The **Screenshot** key (under More) spins until the picture is saved, so the tap no longer looks lost.
- The page's words now live by id in `i18n/vi.json`, `i18n/en.json` (one file per language), so new languages can be added later. Nearly every word has moved, the scripts' too, and the apps (phone, TV Setup, computer) read the same files; the server's messages follow the page's language. The remote's keys go by id too; the old table (translating Vietnamese sentences on the drawn page) is gone, which also fixes “· 1 TVs”.
- The waiting bar (installing, sending files) runs smoother on slow TVs: it no longer makes the page lay itself out each frame.
- Computer app on Mac: running lines (song, open app, scene names) move again after coming back to the Remote tab, without moving the mouse.
- A button that is on or chosen (a tab, Listen, HQ, a choice in Setup) is now a light tint with a blue edge; the solid blue is kept for buttons that do something (OK, Set, Install, Add), so a screen is no longer full of look-alike blue buttons. On the web and in the phone app.
- Phone app: the remote's top line shows the TV's name again (it showed only "picture off", "touch the picture to tap"...).
- All settings: ADB and Wireless debugging can be turned on after a question (never off, so the remotes are not cut off); when the TV turns it straight back off (Wireless debugging needs Wi‑Fi) the app says so. Brightness is a slider. Media and system volume show the TV's live level and its top (such as 9 / 15), typed or with − / +, set through the real volume command (the volume keys where the TV ignores it). New names and a new group “HDMI & audio out” (HDMI‑CEC, eARC), long‑press delay, pointer speed, pop‑up notifications, always‑on VPN; factory flags and TCL's own switches are view only.
- TCL (Android 11): TV Setup was stopped, then crashed each time the phone or computer app started it again (TCL refuses a foreground service, Android kills the app 10 s later). The apps now start it the plain way and put it on the battery allow list: no crash, and the TV stops it less.
- Remote: “More keys” and the number pad slide open and shut, what is below follows instead of jumping (web and phone app). TV Setup: each line in Activity has its time.
- 🎧 A 🔊 button next to HQ: a ×0.5 … ×10 slider for the TV's sound on the phone / computer, with a limiter so it does not crack.
- Lighter on the TV:
  - Phone app: with Manage, Settings or About over the remote, the TV stops encoding the picture and is no longer asked what is open / playing. Closing Manage also stops its page asking the TV (Health asked every 5 s even when closed).
  - Web page: Health every 10 s, Screenshots one about every 2 s, "Allow USB debugging?" every 20 s, now playing every 3 s when nothing plays; the computer app no longer reads the open app over ADB when the TV already says it.
  - TV Setup: with ADB failing it retries less and less often, up to every 5 min, instead of a new session every 5 s forever; a key press tries at once.
- Running lines of text (now playing, app names…) no longer hitch, above all in the Mac computer app.
- The Speak button on the computer app and the TV's web page works as on the phone app: speak (the browser hears it) or type in the Ask the TV box; hold it to open the TV's Assistant.
- With the Hardware / Software encoder picked by hand and no picture after 10 seconds, the app offers to go back to Auto.
- 🎧 Listening no longer sounds fast and stuttering on a TV that sends its sound in bursts (a TCL): instead of dropping a scrap every half second for seconds, it skips back near live once; after each break it keeps more sound queued (the web page too).
- A line of text with no room (now playing title and channel, setting values, package names, scene names; in the phone app: the TV name, the title and channel, the open app) slides to its end and back instead of ending in “…”; with reduced motion it stays “…”.
- The tab bar and the sub‑tabs (Health: Now … Capabilities) no longer push words out on a narrow screen or with large text: the row scrolls sideways, a fade shows the side with more, the selected tab scrolls into the middle. The “Files · Install” tab is now “Files”.
- Switching to another app and back no longer loses the picture: it stops only after 15 s out of sight and starts again on return. A decoder that gives no frame in 4 s is swapped for the other one, and logged.
- 🎧 **Even** button: the sound plays about half a second late, never stutters. Without it the app still learns: it remembers how much to keep queued for each TV, so the next time is smooth from the start instead of stuttering a few times first.
- Running lines (song titles, package names, setting values) now loop one way as in the phone app, smoother, and on the Mac app no longer cut off, frozen or blank (a long Scene name made the page redraw itself 20 times a second).

## 0.9.0 - 2026-10-18

Web 0.9.0 · app điện thoại 0.9.0 · app TV 0.9.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Xem màn hình TV: sau khi trang tự hạ cỡ hình vì mạng chậm, mạng ổn lại khoảng 30 giây thì cỡ hình tự tăng lại từng bậc, không vượt cỡ người dùng đã chọn. Vừa tăng mà lại chậm thì lần chờ sau lâu gấp đôi (không nhấp nhô).
- Home Assistant và Phím tắt (Siri) điều khiển TV trong mạng nhà: 🛠️ Cài đặt → “Home Assistant · Phím tắt” (web của TV và app máy tính). Đường dẫn `/api/hook?k=<mã>&key=HOME` (cũng `scene=`, `app=`, `text=`, `volume=`, `power=`) và `/api/hook/state`. Mã riêng, không phải mã ghép, tắt sẵn, đổi mã mới được, sai 5 lần bị chặn 1 phút. App máy tính chỉ mở cổng thêm (cổng app + 1) khi đang bật.
- Tay cầm chơi game (Bluetooth / USB) nối vào máy tính, điện thoại hay trình duyệt điều khiển được TV, không cần cài đặt: D-pad / cần trái = mũi tên (giữ thì lặp), A = OK, B = Quay lại, Start = Home, Select = Menu, X = Phát / Tạm dừng, Y = Tắt tiếng, LB / RB = âm lượng, LT / RT = kênh. Đang xem hình TV thì các nút gửi đi là nút tay cầm thật (BUTTON_A…), game trên TV nhận như tay cầm. Đang gõ chữ hay mở hộp thoại thì tay cầm không can thiệp. App điện thoại: màn điều khiển cũng nhận tay cầm.
- Không kết nối được TV: app tự kiểm tra nhanh (dưới 4 giây) rồi đưa ra MỘT kết luận kèm cách sửa, thay vì báo lỗi thô. Kiểm tra: máy này có Wi-Fi và cùng mạng với TV không, TV trả lời ở cổng nào, VPN, ADB đang chờ “Cho phép”, ngày giờ TV sai. Các kết luận: TV tắt hoặc ngủ, TV đã đổi địa chỉ (tìm lại theo tên, bấm một nút để dùng địa chỉ mới), “Gỡ lỗi ADB” đang tắt (phím vẫn bấm được), VPN chặn đường, TV đang chờ bạn bấm Cho phép. Có ở App máy tính, màn Quản lý trên điện thoại và màn chọn TV của app điện thoại.
- Hình TV trên app điện thoại ít trễ hơn: bộ giải mã chạy chế độ độ trễ thấp (ưu tiên thời gian thực), vẽ khung ngay khi giải xong và bỏ qua khung cũ khi đã có khung mới ngay sau. Máy chậm quá 0,6 giây thì tạo lại bộ giải mã, bỏ đến khung chính kế tiếp và xin TV gửi ngay một khung (như trên trình duyệt). Đo: `adb shell setprop log.tag.TvrPic DEBUG`, xem logcat thẻ `TvrPic`.
- Mở hình và tiếng TV nhanh hơn: các lệnh khởi động (tên máy, bản Android, địa chỉ mạng, kiểm tra file scrcpy-server) gộp thành một lượt hỏi TV, chờ cổng scrcpy mở thì hỏi dày hơn (25 ms thay vì 100 ms). File scrcpy-server trên TV được so bằng MD5 (trước chỉ so dung lượng, file đổi mà cùng dung lượng thì không được chép lại).
- Sức khỏe → Lịch sử trên TV không cho ADB đọc thư mục của app (như TCL Android 11): trước luôn báo “Chưa có dữ liệu”, giờ TV Setup tự đưa số liệu ra (cần TV Setup mới; TV Setup cũ thì hiện nút Cập nhật). Cơ chế chung cho mọi file TV Setup ghi.
- Đang phát: tên bài dài thì chữ tự chạy; không còn ghi mã app dưới tên kênh. App điện thoại: ra nền rồi mở lại, “Đang phát” và “Đang mở” hiện ngay thay vì biến mất vài giây.

**English**

- Watching the TV screen: after the page lowered the picture size on a slow network, it now steps back up one size at a time once the network has been fine for about 30 s, never above the size the person picked. If it falls behind again soon after a step up, the next wait is doubled (no flapping).
- Home Assistant and Shortcuts (Siri) can control the TV on the home network: 🛠️ Settings → “Home Assistant · Shortcuts” (TV web page and Computer app). `/api/hook?k=<token>&key=HOME` (also `scene=`, `app=`, `text=`, `volume=`, `power=`) and `/api/hook/state`. Its own token, not the pairing code; off by default; a new token can be made; five wrong tries block an address for a minute. The Computer app opens one extra port (the app's port + 1) only while it is on.
- A game controller (Bluetooth / USB) connected to the computer, phone or browser now drives the TV, with nothing to set up: D-pad / left stick = arrows (repeating when held), A = OK, B = Back, Start = Home, Select = Menu, X = Play / Pause, Y = Mute, LB / RB = volume, LT / RT = channel. While the TV picture is open the buttons go as real gamepad buttons (BUTTON_A...), so games on the TV see a gamepad. It stays out of the way while you type or a dialog is open. Phone app: the remote screen takes the controller too.
- When the TV cannot be reached, the app runs a quick self-check (under 4 seconds) and gives ONE conclusion with the fix instead of a raw error. It looks at: whether this device is on Wi-Fi and on the TV's network, which of the TV's ports answer, a VPN, ADB waiting for “Allow”, a wrong date on the TV. Conclusions: the TV is off or asleep, the TV has a new address (found again by name, one button to use it), “ADB debugging” is off (keys still work), a VPN is in the way, the TV is waiting for you to press Allow. In the Computer app, the phone's Manage screen and the phone app's TV list.
- The TV picture in the phone app lags less: the decoder runs in low-latency, real-time priority mode, draws a frame as soon as it is decoded and skips an old one when a newer one is right behind it. If the phone falls 0.6 s behind, the decoder is made again, frames are skipped up to the next key frame and the TV is asked for one (as for the browser). To measure: `adb shell setprop log.tag.TvrPic DEBUG`, then logcat tag `TvrPic`.
- Picture and sound open faster: the start-up commands (model, Android version, network address, the scrcpy-server check) are one round trip to the TV, and the wait for scrcpy's socket polls every 25 ms instead of 100 ms. The scrcpy-server on the TV is compared by MD5 (it was size only, so a changed file of the same size was never copied).
- Health → History on TVs that do not let ADB read an app's folder (a TCL on Android 11): it always said “No data yet”; now TV Setup hands the data over (needs the new TV Setup; an older one gets an Update button). One way for every file TV Setup keeps.
- Now playing: a long title slides; no package name under the channel. Phone app: back from the background, “Now playing” and “Now open” are there at once instead of vanishing for a few seconds.

## 0.8.0 - 2026-10-18

Web 0.8.0 · app điện thoại 0.8.0 · app TV 0.8.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Xem màn hình TV qua mạng chậm (Wi-Fi yếu, Tailscale qua relay): hình không còn trễ dần cả chục giây rồi tắt. Khi trình duyệt không nhận kịp, các khung cũ bị bỏ, TV gửi ngay một khung mới, hình nhảy về lúc hiện tại. Bị chậm nhiều lần thì trang tự hạ cỡ hình một bậc (cả ba nơi).
- App máy tính hiện hình TV bằng WebCodecs: trễ ít hơn, luôn vẽ khung mới nhất.
- Chất lượng hình có thêm “Nhịp hình”: “Đều hơn” giữ mỗi khung 33 ms rồi hiện cách đều, ít giật hơn khi Wi-Fi chập chờn (mặc định “Nhanh nhất”; trên trình duyệt có WebCodecs: app máy tính, Chrome / Safari mới).
- Kết nối ADB đang chờ không còn bị tính là quá hạn vì máy tính hay điện thoại vừa ngủ dậy.
- App điện thoại: bật VPN vẫn điều khiển được TV ở nhà, app tự đi qua Wi-Fi tới địa chỉ trong nhà (Tailscale vẫn đi qua VPN). Nếu vẫn không tới được, app nhắc cho phép mạng nội bộ trong app VPN.
- Web của TV: lúc TV Setup chờ người bấm “Cho phép gỡ lỗi USB?” trên TV, trang vẫn trả lời (cả ghép mã); phần cần ADB báo ngay “nhìn lên TV, chọn Luôn cho phép” thay vì treo tới khi trang không mở được nữa. Tên app hiện đúng thay cho tên gói.
- Máy tính vừa ngủ dậy (gập máy) hay điện thoại vừa mở khóa: hình và tiếng TV đang xem tự mở lại thay vì báo “TV đã dừng gửi hình”; một lần hỏi TV không được ngay lúc thức dậy không còn hiện “Mất kết nối”. TV giữ phiên xem 60 giây (trước là 25) khi điện thoại bị treo ở nền (cả ba nơi).
- Điện thoại hay TV đời cũ chưa cập nhật “Android System WebView” (và trình duyệt quá cũ): màn Quản lý báo cần cập nhật, có nút mở Play Store, thay vì hiện các tab trống.

**English**

- Watching the TV's screen over a slow network (weak Wi-Fi, Tailscale through a relay): the picture no longer drifts tens of seconds behind and then stops. When the browser can't keep up, old frames are dropped, the TV sends a fresh one at once and the picture jumps to now; after several such jumps the page steps the picture size down one level (all three).
- The computer app shows the TV's picture through WebCodecs: less delay, always the newest frame.
- Picture quality has a new “Frame pace”: “Even” holds each frame 33 ms and shows them evenly spaced, stuttering less on a patchy Wi-Fi (default “Fastest”; in browsers with WebCodecs: the computer app, recent Chrome / Safari).
- An ADB connection being set up no longer times out because the computer or phone just woke from sleep.
- Phone app: with a VPN on, the TV at home is still reachable; the app goes over the Wi-Fi to home addresses (Tailscale still goes through the VPN). If it still can't reach the TV, it asks to allow the local network in the VPN app.
- TV web page: while TV Setup waits for someone to answer “Allow USB debugging?” on the TV, the page keeps answering (pairing too); the parts that need ADB say at once “look at the TV, choose Always allow” instead of hanging until the page no longer opens. App names show instead of package names.
- A computer that just woke (lid opened) or a phone just unlocked: the TV picture and sound being watched start again by themselves instead of “The TV stopped sending the picture”; one failed check right on waking no longer shows “Connection lost”. The TV keeps a viewing session 60 s (was 25) while the phone is frozen in the background (all three).
- Older phones and TVs whose “Android System WebView” was never updated (and browsers that are too old): the Manage screen says to update it, with a button to the Play Store, instead of showing empty tabs.

## 0.7.1 - 2026-10-17

Web 0.7.1 · app điện thoại 0.7.1 · app TV 0.7.1

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Lúc app tự làm nhiều bước trên TV: cài TV Setup bằng nút remote ghi “Bước 1/3…” và nhắc đừng bấm remote của TV; ai lỡ bấm làm TV rời khỏi bước đang làm thì app dừng lại, báo và cho thử lại, không bấm tiếp vào chỗ sai (app máy tính, app điện thoại). Bật Tailscale qua ADB hiện thẻ “TV Remote đang làm việc trên TV” ở góc màn hình TV cho tới khi xong (cả ba nơi).
- App điện thoại: các hộp thoại là của app, cùng màu và kiểu nút với app (không còn hộp thoại của Android).
- Chất lượng hình gom vào một hộp: cỡ hình, khung/giây, bitrate, bộ mã hóa (cả ba nơi).
- Logo của app “Đang mở” giữ đúng hình, logo chữ nhật không còn bị cắt vuông.
- Thanh đang phát: video YouTube mới mở không còn nhảy lên khoảng 2:15 (YouTube trên Google TV gửi vị trí kèm giờ cũ). App điện thoại giữ dòng “Đang mở” cạnh thanh đang phát, như trên web.
- Tab Sức khỏe có mục “Giấc ngủ”: TV tắt / bật lúc nào và vì sao, tự tắt sau bao lâu, Tailscale và TV Setup còn chạy không và bị TV tắt lúc nào, lịch sử bật / tắt từng ngày (xem được các ngày cũ hơn); chi tiết kỹ thuật (thời gian chip ngủ sâu, số lần ngủ sâu của TV TCL…) gập lại bên dưới (cả ba nơi).
- TV Setup tự bật lại Tailscale khi TV tắt nó để lấy bộ nhớ (TV TCL tắt Tailscale cùng nhiều app khác khi thiếu RAM, trước đây phải về nhà mở lại). Tailscale người dùng tự tắt thì để yên.
- Tùy chọn “Giữ kết nối khi tắt TV” (TV Setup 0.7.1): giữ chip thức khi tắt màn hình. Không có trên TV TCL, vì TV này vẫn tự ngủ sâu dù app giữ.
- Tab Tệp · Cài và mục Giấc ngủ chia cột trên màn hình rộng như các tab khác; trên Mac (Safari) thẻ đầu mỗi cột không còn thấp hơn các cột bên. Tab Sức khỏe lúc đang đọc chỉ hiện dòng “Đang đọc từ TV...” ở giữa. Trên TV, nút Trái / Phải sang được cột bên cạnh, Lên / Xuống đi trong cùng cột.
- Xem màn hình TV: chọn bộ mã hóa “Phần cứng” trên TV TCL không còn ra hình sọc ngang kéo xéo ở cỡ 720p và 240p (bộ mã hóa của TV cần chiều ngang chia hết cho 32). Cả ba nơi.
- Web của TV: bấm “Hiện mã trên TV” không còn báo “Không gọi được server” dù TV đã hiện mã (máy chủ đóng kết nối trước khi đọc hết yêu cầu, làm mất câu trả lời). Thẻ ghép mã nằm giữa trang.
- Sửa nhiều lỗi ngầm: app máy tính không gửi được ảnh vẽ lên TV hay đoạn chữ dán dài (quá 64 KB); TV web page bỏ qua đoạn chữ dán dài; tải về một thư mục hoặc file không đọc được ra file hỏng; mở file có “#”, “%”, “?” trong tên; link http chuyển sang https không tải được trên app máy tính; báo lỗi của tải lên file lớn bị mất; “TV đang hỏi cho phép” không tắt sau khi câu hỏi đã đi; cập nhật app máy tính tải hai lần và “Kiểm tra bản mới” bị treo khi đang tải; chọn “Phần mềm” một lần làm chế độ Tự chọn dùng phần mềm mãi; tên và hình app không hiện lại sau một lần hỏi lỗi; lỗi vẽ và lỗi ảnh chụp hiện chữ kỹ thuật; trình duyệt không phát được luồng trực tiếp thì tự chuyển sang ảnh chụp; con lăn chuột trên hình ở Web của TV.
- Các hàng lựa chọn (Tự tắt, Lọc DNS, bộ lọc ứng dụng...) luôn nằm một dòng: dài hơn chỗ thì vuốt hoặc lăn chuột sang ngang, lựa chọn đang bật tự hiện ra; dòng dưới tên TV không còn ngắt giữa chữ.

**English**

- While the app works through several steps on the TV: installing TV Setup with the remote keys says “Step 1/3…” and asks to leave the TV's remote alone; when someone's key press takes the TV away from the step, the app stops, says so and offers to try again, instead of pressing on in the wrong place (computer app, phone app). Turning Tailscale on over ADB shows a “TV Remote is working on the TV” card in a corner of the TV until it is done (all three).
- Phone app: its dialogs are the app's own, in its colours and buttons (no more Android system dialogs).
- Picture quality in one dialog: size, frames per second, bit rate, encoder (all three).
- The “Now open” app's logo keeps its shape: a wide logo is no longer cut to a square.
- Now playing bar: a YouTube video just opened no longer jumps to about 2:15 (YouTube on Google TV stamps its position with an old time). The phone app keeps the “Now open” line beside the now playing bar, as the page does.
- Health tab, “Sleep” view: when the TV went off and on and why, when it turns itself off, whether Tailscale and TV Setup are running and when the TV stopped them, and an on / off history day by day (older days on request); the technical details (time the chip spent in deep sleep, a TCL TV's count of deep sleeps…) folded below (all three).
- TV Setup turns Tailscale back on when the TV stopped it to free memory (TCL TVs stop it with many other apps when short of RAM; it used to stay off until someone at home opened it). A Tailscale switched off by its user is left off.
- “Stay reachable when the TV is off” (TV Setup 0.7.1): keeps the chip awake with the screen off. Not offered on TCL TVs, which sleep deeply whatever an app holds.
- The Files · Install tab and the Sleep view are laid out in columns on wide screens, like the other tabs; on a Mac (Safari) a column's first card no longer sits lower than its neighbours. The Health tab shows only a centred “Reading from the TV...” while it reads. On the TV itself, Left / Right reach the next column and Up / Down stay in the same one.
- Watching the TV: the “Hardware” encoder on TCL TVs no longer gives a picture sheared into streaks at 720p and 240p (the TV's encoder needs a width that is a multiple of 32). All three.
- TV web page: “Show the code on the TV” no longer says “Cannot reach the server” while the TV shows the code (the server closed the connection before reading the whole request, which lost the reply). The pairing card is centred.
- Hidden faults fixed: the computer app could not send a drawing's picture or a long pasted text to the TV (over 64 KB); the TV web page dropped a long pasted text; downloading a folder or an unreadable file gave a broken file; opening a file with “#”, “%” or “?” in its name; an http link that redirects to https did not download on the computer app; the error of a big upload was lost; “The TV is asking for permission” stayed after the question had gone; the computer app's update downloaded twice and “Check for a new version” hung while it downloaded; picking “Software” once made Auto use software for good; app names and pictures did not come back after one failed read; drawing and screenshot errors in technical words; a browser that cannot play the live picture now gets snapshots; the mouse wheel on the picture on the TV web page.
- Rows of choices (Turn off when idle, DNS filter, the app filter...) stay on one line: longer than the room, they scroll sideways (swipe or mouse wheel) with the chosen one in view; the line under the TV's name no longer breaks inside a word.

## 0.7.0 - 2026-10-17

Web 0.7.0 · app điện thoại 0.7.0 · app TV 0.7.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- TV TCL: TV Setup không còn sập khi tự khởi động lại sau cập nhật hoặc bật TV (TV chặn dịch vụ nền chạy nổi, trước đây tiến trình chết sau 10 giây). Kiểm tra bản mới cũng không còn tưởng bản mới bị lỗi vì chuyện này rồi quay về bản cũ.
- Hình nâng cao: chọn khung/giây (15, 30, 60) và bitrate (1–8 Mbit/s) cho hình TV, ở mục ⚙️ Nâng cao trong ô chất lượng hình. Có trên app máy tính, Web của TV và app điện thoại.
- TV Hisense / Toshiba chạy VIDAA (thử nghiệm): bấm phím, gõ chữ, mở app, đổi nguồn vào, chỉnh âm lượng, tìm thấy khi quét. Ghép bằng mã 4 số hiện trên TV. TV đời mới cần chứng chỉ của Hisense: app tự tải về lần đầu (không kèm trong app); không tải được thì app điện thoại lấy từ app “VIDAA Smart TV” nếu đã cài, app máy tính cho chọn file .apk / .p12. Có trên app máy tính và app điện thoại.
- Danh sách TV: nút chọn TV ngắn lại, “Mở”.
- Xem hình TV: TV có bộ mã hóa hình phần cứng không chạy (như TCL Android 11, nhất là khi đang mở YouTube) không còn đứng mãi ở “Đang lấy hình”: sau 8 giây không có hình, app tự chuyển sang bộ mã hóa phần mềm của TV và nhớ cho lần sau.
- App máy tính trên Mac (và Safari): hình không còn nháy khi màn hình TV đứng yên.
- Màn remote có dòng “Đang mở” với tên và icon của app trên màn hình TV: lấy từ kết nối remote của TV, không có thì qua ADB; TV không cho biết thì ẩn. Có trên app máy tính, Web của TV và app điện thoại.
- Đổi TV: cảnh báo “TV Setup … chạy lỗi” của TV trước không còn hiện nhầm trên TV vừa chọn.
- Khung hình TV: bỏ nút vẽ (đã có trong Thêm nút); nút toàn màn hình chỉ hiện khi đang xem; ô chất lượng hình gọn lại.
- Hình nâng cao có thêm “Bộ mã hóa”: Tự chọn (mặc định), Phần cứng hoặc Phần mềm. Có trên app máy tính, Web của TV và app điện thoại.
- Nút chỉ có icon (bàn phím, micro, tìm...) giờ đặt icon chính giữa.
- Gửi nhật ký: nhật ký dài thì trang báo lỗi ghi rõ chỉ có đoạn cuối, bản đầy đủ đã được chép để dán vào.
- Roku: nút nguồn giữ lâu vẫn chỉ bật/tắt một lần; đầu Roku (không phải TV) không còn hiện phím âm lượng, kênh; Wake-on-LAN dùng đúng MAC của mạng đang dùng.
- TV Roku và đầu Roku (thử nghiệm): bấm phím, gõ chữ, mở app, đổi nguồn vào, tìm thấy khi quét. Roku đời mới chặn điều khiển từ điện thoại thì app chỉ cách bật lại. Có trên app máy tính và app điện thoại.
- Trang web: hàng nút trên cùng của remote (Nguồn, Trợ lý, Đánh thức, Thêm phím) có chữ dưới icon như app điện thoại.

**English**

- TCL TVs: TV Setup no longer crashes when it restarts itself after an update or boot (the TV blocks a background foreground-service start, which used to kill the process after 10 s). The update check no longer takes that for a broken new version and rolls back.
- Advanced picture: pick the frames per second (15, 30, 60) and bit rate (1–8 Mbit/s) of the TV's picture, under ⚙️ Advanced in the quality picker. On the computer app, the TV web page and the phone app.
- Hisense / Toshiba TVs on VIDAA (beta): keys, typing, apps, inputs, volume, found by the scan. Paired with a 4-digit code the TV shows. Newer TVs want Hisense's certificate: the app downloads it the first time (it is not shipped with the app); when that fails, the phone app takes it from the “VIDAA Smart TV” app if installed, and the computer app lets you pick its .apk or a .p12. On the computer app and the phone app.
- TV list: the buttons that pick a TV are shorter, “Connect”.
- TV picture: a TV whose hardware video encoder does not work (such as a TCL on Android 11, above all while YouTube is open) no longer sits at “Getting the picture” forever: after 8 s with no picture the app switches to the TV's software encoder and keeps it for next time.
- The computer app on a Mac (and Safari): the picture no longer flickers while the TV's screen stays still.
- The remote screen has a “Now open” line with the name and picture of the app on the TV's screen: from the TV's remote link, else over ADB; hidden when the TV does not say. On the computer app, the TV web page and the phone app.
- English: the picture button reads “Watch”, as its hint says.
- Switching TVs: the previous TV's “TV Setup … did not work” notice no longer shows on the one just picked.
- The TV picture card: the draw button is gone (it is under More keys); Full screen shows only while watching; the quality list is narrower.
- Advanced picture has an “Encoder” choice: Auto (the default), Hardware or Software. On the computer app, the TV web page and the phone app.
- Icon-only buttons (keyboard, microphone, search...) have their icon centred.
- Send the log: when the log is long, the report page says only its end is there and the whole log was copied to paste in.
- Roku: holding the power key turns it on or off once; Roku players (not TVs) no longer show volume and channel keys; Wake-on-LAN uses the MAC of the network in use.
- Roku TVs and players (beta): keys, typing, apps, inputs, found by the scan. When a newer Roku blocks control from phones, the app says how to allow it. On the computer app and the phone app.
- Web page: the remote's top row (Power, Assistant, Wake, More keys) has words under its icons, as in the phone app.

## 0.6.0 - 2026-10-17

Web 0.6.0 · app điện thoại 0.6.0 · app TV 0.6.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).

- Cài TV Setup lên TV chưa bật ADB: luôn đi qua Downloader. Trước đây trình duyệt có sẵn của TV (như TCL) nhận đường dẫn APK, tải về rồi đứng ở trang trắng, không mở được trình cài. Cách gửi link thẳng vẫn còn, ở cuối danh sách “Bật ADB”, ghi rõ là dự phòng; sau một phút chưa thấy báo cài xong thì app gợi ý cài qua Downloader.
- Bật ADB lần đầu: TV chỉ hỏi “Cho phép gỡ lỗi USB?” một lần. Trước đây mỗi phần của app (hình, quản lý, nhạc...) hỏi riêng, và TV Setup hỏi thêm cho chính nó; giờ các phần chờ chung một câu trả lời, và điện thoại / máy tính vừa được cho phép tự trả lời giúp câu hỏi của TV Setup.
- Rung nhẹ khi bấm nút remote trên điện thoại (app điện thoại, và trang web mở bằng Chrome trên Android). Tắt được trong Cài đặt → Khi bấm nút.
- Nghe tiếng TV trên điện thoại (🎧) không còn nhanh và giật: một số điện thoại (như Xiaomi) báo vị trí phát theo từng nấc lớn, app tưởng bị trễ nên bỏ gần 1/3 số gói âm thanh. Giờ đo vị trí phát chính xác và chỉ bỏ gói khi thật sự trễ.
- TV Setup tự lo câu hỏi “Cho phép gỡ lỗi USB?” mà không cần điện thoại: câu hỏi bị màn TV Setup che thì TV Setup tự lùi xuống cho thấy, xong tự quay lại; câu hỏi cũ kẹt lại thì hỏi lại; nếu TV vẫn không hiện câu hỏi thì chỉ cách tắt/bật Gỡ lỗi USB. Sửa lỗi TV Setup mới cài tạo nhiều khóa cùng lúc, làm TV hỏi liên tục cho những khóa lạ.
- App điện thoại: hình TV chạy một kết nối riêng, như app máy tính. Bật/tắt hình, đổi chất lượng hay ra ngoài app chỉ mở/đóng phần hình; phím, thanh đang phát và tiếng vẫn chạy liền, không phải kết nối lại.
- TV Android 12 trở xuống: sau khi bấm Cho phép, các câu hỏi “Cho phép gỡ lỗi USB?” giống hệt còn xếp hàng phía sau được app tự đóng, không phải bấm lại nhiều lần.
- Điện thoại Android 8 trở xuống: mở remote không còn bị cuộn xuống ô gõ chữ, che mất các phím mũi tên.

**English**

- Installing TV Setup on a TV without ADB always goes through Downloader. The TV's own browser (TCL's, for one) used to take the APK link, download it and then sit on a white page, unable to open the installer. Sending the link straight to the TV is still there, last in “Turn on ADB”, marked as a fallback; after a minute with no word that it installed, the app offers Downloader.
- Turning ADB on the first time: the TV asks “Allow USB debugging?” once. Each part of the app (picture, Manage, now playing...) used to ask on its own, and TV Setup asked for itself too; now they wait for one answer, and the phone or computer just allowed answers TV Setup's question for it.
- A light tap under the finger when pressing a remote key on a phone (the phone app, and the page in Chrome on Android). Off in Settings → When pressing a key.
- Listening to the TV on the phone (🎧) no longer plays fast and choppy: some phones (Xiaomi, for one) report the playback position in big steps, so the app thought it was behind and dropped about a third of the sound. It now reads the position exactly and drops only when really behind.
- TV Setup handles “Allow USB debugging?” on its own, no phone needed: a question hidden behind its screen makes it step aside and come back after; a stuck question is asked again; and if the TV still shows none it says how to switch USB debugging off and on. A newly installed TV Setup no longer makes several keys at once, which had the TV asking again and again for strange keys.
- Phone app: the TV picture has a connection of its own, as in the computer app. Turning it on or off, changing its quality or leaving the app opens or closes only the picture; keys, the now playing bar and the sound go on without reconnecting.
- TVs on Android 12 and older: once Allow is chosen, the copies of the same “Allow USB debugging?” question still queued behind it are closed by the app, instead of having to be answered again and again.
- Phones on Android 8 and older: the remote no longer opens scrolled down to the text box, with the arrow keys out of sight.

## 0.5.0 - 2026-10-17

Web 0.5.0 · app điện thoại 0.5.0 · app TV 0.5.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- 🔔 Gửi thông báo lên TV (Thêm phím → Gửi thông báo lên TV): gõ tiêu đề (không bắt buộc) và vài chữ, TV hiện thành thẻ nhỏ đè lên mọi app, không giành phím remote và tự biến mất. Chọn góc (trên trái / trên phải / dưới trái / dưới phải, mặc định trên phải) và thời gian hiện (3 / 5 / 10 / 30 giây, mặc định 5); lần sau nhớ lựa chọn. Có trong app điện thoại, app máy tính và trang web của TV (khách “Chỉ remote” cũng gửi được). Cảnh có thêm bước “🔔 Gửi thông báo”, nên hẹn giờ và cảnh gửi được. Cần TV Setup 0.4.2 trở lên.
- Các tab xếp thẻ kiểu gallery: thẻ nào nằm ngay dưới thẻ trên cột của nó, không còn khoảng trống; màn rộng có tới 3 cột (Sức khỏe, Tự động) và trang rộng hơn. Đổi ngôn ngữ không còn nháy màn Remote trước khi về lại tab đang xem.
- 📱 Sức khỏe → App đang chạy: xem app nào đang chạy, chạy ngầm, tốn bao nhiêu RAM, và bấm Dừng từng app. Chỉ dừng được app người dùng cài hoặc app có trên màn hình chính; màn hình chính, bàn phím, Android, TV Remote, TV Setup và Tailscale bị khóa (🔒 Cần giữ) để không dừng nhầm.
- 🧹 Báo khi RAM đầy (tab Tự động, mặc định tắt): RAM của TV dùng quá mức đã chọn (80–95%) thì TV Setup hiện một bảng đè lên mọi app, bấm Dọn RAM, Xem app (mở Quản lý trên TV ở tab Sức khỏe) hoặc Bỏ qua; báo lại sau ít nhất 30 phút. Cần TV Setup mới.
- 📺 TV Setup → Quản lý trên TV: mở luôn giao diện quản lý (Ứng dụng, Tệp, Sức khỏe, Tự động, Thiết lập) trên màn hình TV, điều khiển bằng remote của TV, không cần điện thoại hay máy tính. Chạy được cả khi đã tắt remote qua web.
- 📲 Chia sẻ (Thêm phím → Chia sẻ): mã QR cho điện thoại khác quét là vào thẳng remote của TV, không cần gõ mã (dùng 1 lần, trong 10 phút), kèm mã QR tải app điện thoại. Đang nối TV qua Tailscale thì có cảnh báo; TV chưa có TV Setup thì chỉ hiện mã tải app. Cần TV Setup mới.
- ▶️ Đang phát: bấm tạm dừng / chạy tiếp / qua bài thì nút quay chờ tới khi TV làm xong; bấm liên tục không còn làm nút và TV lệch nhau.
- Tự động: lúc TV Setup đang cập nhật, trang không còn báo nhầm "TV Setup là bản cũ" kèm nút Cập nhật; nó chờ TV Setup chạy lại rồi tự hiện.
- Cập nhật: số phiên bản nằm trong danh sách có chữ ký; app từ chối bản có số phiên bản không khớp với danh sách (chống cài lại bản cũ).
- 📱 App điện thoại: chia sẻ từ app khác chỉ nhận tệp dạng content:// của app đó và liên kết http/https.
- App máy tính: tệp cập nhật tạm nằm trong thư mục riêng của người dùng.
- Giới hạn giờ dùng app: app đang mở từ trước nửa đêm hoặc từ lúc TV bật lại (không có sự kiện mới) giờ cũng được tính giờ, hết giờ vẫn bị đóng.
- Hẹn giờ, giờ đi ngủ, giới hạn app: hai lần kiểm tra không còn chạy chồng nhau (tránh hiện cảnh báo hai lần).
- Bấm “Thử lại” khi TV đang hỏi “Cho phép gỡ lỗi USB?” kết nối lại ngay, không còn đứng yên khoảng 10 giây.
- Sức khỏe nhẹ cho TV hơn: thông tin ít đổi (model, màn hình, Wi-Fi, IP) chỉ hỏi TV mỗi phút một lần; thẻ Mạng và Phần cứng không vẽ lại khi không đổi nên chọn và chép IP, SSID được. Tab Thiết lập trên máy tính hỏi TV ít hơn và không vẽ lại các bước khi không đổi. Tab Ứng dụng bớt một lần hỏi TV. Xem hình TV mượt hơn, tốn ít bộ nhớ hơn.
- Hộp thoại đang mở thì phím mũi tên, Esc, Backspace trên máy tính không còn gửi sang TV.
- Gửi tệp / cài APK có nút ■ Dừng; lỗi khi gửi hiện bằng lời dễ hiểu (và hỏi cài / cập nhật TV Setup nếu thiếu).
- Thông báo nhỏ ở góc hiện lâu hơn khi dài. Nút hủy hẹn giờ và hỏi xóa cảnh (tên có · hoặc →) có tiếng Anh.
- Thanh tab dùng được bằng phím ← → cho người dùng bàn phím và trình đọc màn hình. Cài TV Setup báo lỗi khi mất kết nối thay vì chờ mãi.

- 🔐 Chia sẻ có quyền: chọn **Toàn quyền**, **Chỉ remote** (phím, gõ chữ, hình, mở app, hẹn giờ tắt, chạy cảnh có sẵn) hoặc **Chỉ xem** (hình TV và đang phát). Chủ TV (app điện thoại, app máy tính, ai nhập mã 6 số trên TV) đổi quyền từng thiết bị trong Thiết lập → Thiết bị đã ghép; khách chỉ thấy và gỡ được chính mình. Cần TV Setup mới.
- Ghép bằng mã không còn bị một trình duyệt chậm chặn lại.
- 💻 App máy tính: mỗi lần mở có một khóa mới, cửa sổ app và trình duyệt tự mang theo (không phải gõ gì); chương trình khác trên máy không điều khiển TV được nữa.
- 📱 App điện thoại: hỏi “Gửi lên TV?” trước khi gửi tệp hay đường link mà app khác chia sẻ sang.
- Giờ đi ngủ, giới hạn app, giới hạn âm lượng: nút ＋ Thêm mở một hộp nhỏ để chọn giờ và mức, không còn bày sẵn cả form trên thẻ.
- 📲 Chia sẻ có hai tab, Chia sẻ TV (chọn quyền, nút quyền có icon) và Chia sẻ app, trên cả app điện thoại và trang web.
- App đang chạy: chip 🔒 Cần giữ không còn rớt xuống dòng; các nút chú thích của biểu đồ CPU / RAM / bộ nhớ nhỏ lại như cũ.
- 📱 App điện thoại: phím media và hàng Quay lại / Home / Menu trải hết chiều ngang; hình TV cao tối đa nửa màn hình.
- 📺 Màn TV Setup gọn hơn: ô thao tác, thẻ ADB và cột Điều khiển từ điện thoại nhỏ lại, phần Hoạt động rộng hơn.
- 📺 Quản lý trên TV: không còn thoáng hiện tab Remote khi mở; ← → trên thanh tab chỉ dời ô sáng từng tab một, bấm OK mới mở tab (không phải tải các tab đi ngang qua); chọn quyền trong Thiết bị đã ghép (hay danh sách nào vẽ lại) thì ô sáng vẫn ở đó, mũi tên xuống đi tiếp từng thiết bị thay vì nhảy lên đầu trang. Cuộn lên trong một danh sách không còn nhảy lên thanh tab giữa chừng (vào thanh tab là về tab đang mở), và chọn được nút Khôi phục (các nút chọn tệp).
- 💻 App máy tính: mở app thêm lần nữa lúc nó đang chạy không còn làm hỏng khóa của cửa sổ đang mở.
- Chạy cảnh có bước hẹn giờ khi TV chưa có TV Setup (hoặc là bản cũ): app điện thoại và máy tính giờ hỏi "Cài / Cập nhật TV Setup?" như các tính năng khác, thay vì chỉ ghi "bước 1 lỗi". Ba app dùng chung một đoạn chạy cảnh.
- 📺 App TV: mở sẵn tab Web của TV (hoặc để trang poll trạng thái) không còn giữ tiến trình scrcpy-server (~70 MB) chạy mãi: chỉ phím, gõ, chạm, hình/ảnh chụp mới tính là đang dùng, 3 phút không dùng thì nghỉ. Chạm vào remote trên trang là đánh thức lại trước phím đầu tiên; mỗi lần đánh thức bớt một lệnh ADB và dò scrcpy-server nhanh hơn.
- 🔒 App TV: màn hình mã ghép không bật lại chồng lên màn hình đang hiện; hỏi mã liên tục mà không ai nhập thì phải đợi 30 giây, rồi lâu dần (tối đa 5 phút). Màn hình mã và màn cảnh báo hẹn giờ chỉ app TV và ADB shell mới mở được, app khác trên TV thì không.
- Gửi tệp / cài APK có nút **■ Dừng** thật: dừng cả phía máy chủ (ngắt việc chép, ngắt `pm install`, ngắt tải về), xóa phần tệp gửi dở trên TV và tệp tạm; trang ghi "Đã dừng" chứ không báo lỗi. Cũng có ở "Nhiều TV cùng lúc" (máy tính và điện thoại) và khi 📱 phát tệp từ điện thoại lên TV.
- Trước khi nhận tệp, TV được hỏi còn trống bao nhiêu; không đủ thì từ chối ngay, chưa gửi byte nào: "TV chỉ còn trống 1.2 GB, không đủ chép tệp 3.4 GB... Xóa bớt app hoặc tệp rồi thử lại." APK cần chỗ cho cả bản chép lẫn app sau khi cài (gấp đôi) và một phần dự phòng.
- Ngõ vào thật: nút “Ngõ vào” giờ liệt kê các ngõ của TV theo tên TV đặt (vd “HDMI 1 · PlayStation 5”, AV) và chạm là chuyển. Android TV / Google TV đọc qua ADB (HDMI-CEC cho tên thiết bị), LG qua kết nối remote; chuyển bằng đường dẫn của Live TV, không được thì dùng phím HDMI. TV không có ngõ nào để chọn (box, máy ảo) hoặc Samsung: hiện một dòng và mở bảng chọn của TV như trước. Có ở app điện thoại, app máy tính và Web của TV; thêm bước “Chuyển ngõ vào” cho Cảnh.
- 📡 Ghép bằng Gỡ lỗi không dây (Android 11 trở lên): với TV không có “Gỡ lỗi USB” qua cổng 5555, vào Bật ADB giúp tôi → Ghép bằng Gỡ lỗi không dây, nhập IP:cổng và mã 6 số TV hiện ra (IP:cổng điền sẵn nếu tìm thấy trên mạng). App tự tìm cổng kết nối, nhớ cổng cho từng TV, và không còn hỏi “Cho phép gỡ lỗi USB?”. Có trên app điện thoại và app máy tính (app TV và trang web của TV không cần).
- Gửi tệp lớn (khoảng 70 MB trở lên) lên TV Android mới không còn đứng giữa chừng rồi báo “TV ngừng nhận dữ liệu”: app chờ TV ghi kịp rồi mới gửi tiếp. Bấm Dừng lúc đang cài APK thì trang ghi “Đã dừng” thay vì báo lỗi. Ghép bằng Gỡ lỗi không dây: bước nhập cổng kết nối chỉ cần cổng, không hỏi lại mã đã dùng. 📱 App điện thoại: nút có icon giữ icon sát bên chữ ở giữa nút.
- Tab Sức khỏe: nhiệt độ của TV (mức nhiệt và từng cảm biến), tải GPU (khi TV cho đọc), lưu lượng mạng đang tải xuống / lên, và Bluetooth: bật hay tắt, thiết bị đã ghép, cái nào đang kết nối (remote, tay cầm).

**English**
- 🔔 Notify the TV (More keys → Notify the TV): type a title (optional) and a few words and the TV shows them as a small card over any app, which takes no remote keys and goes away by itself. Pick the corner (top left / top right / bottom left / bottom right, default top right) and how long it stays (3 / 5 / 10 / 30 s, default 5); the page remembers your choice. In the Phone app, the Computer app and the TV web page (a “Remote only” guest can send one too). Scenes have a new step, “🔔 Send a notification”, so timers and scenes can send one. Needs TV Setup 0.4.2 or newer.
- The tabs lay their cards out like a gallery: each card sits right under the one above it in its column, no holes; up to 3 columns on wide screens (Health, Automation), and a wider page. Switching language no longer flashes the Remote tab before going back to the tab on screen.
- 📱 Health → Running apps: which apps run, in the background too, how much memory each takes, and a Stop button for each. Only apps the user installed or with a tile on the home screen can be stopped; the home screen, keyboard, Android, TV Remote, TV Setup and Tailscale are locked (🔒 Must keep), so nothing vital is stopped by mistake.
- 🧹 Full memory notice (Automation tab, off by default): when the TV uses more memory than the level picked (80–95%), TV Setup shows a notice over any app: Free RAM, See the apps (Manage on this TV, Health tab) or Skip; again 30 minutes later at the soonest. Needs the new TV Setup.
- 📺 TV Setup → Manage on this TV: the manage screens (Apps, Files, Health, Automation, Setup) right on the TV, driven with the TV's remote, no phone or computer needed. Works with the web remote turned off too.
- 📲 Share (More keys → Share): a QR code another phone scans to open the TV's remote straight away, no code to type (once, within 10 minutes), with a QR code for the phone app. A warning when this device reaches the TV through Tailscale; without TV Setup only the app's code shows. Needs the new TV Setup.
- ▶️ Now playing: pause / play / next show a spinner until the TV has done it; pressing fast no longer leaves the button and the TV out of step.
- Automation: while TV Setup is being updated, the page no longer says "TV Setup is too old" with an Update button; it waits for TV Setup to start again and shows itself.
- Updates: the version number is inside the signed list; the app refuses a release whose number does not match it (no replaying an old release).
- 📱 Phone app: sharing from another app takes only that app's content:// files and http/https links.
- Computer app: the update's temporary script goes in a private folder.
- App limits: an app already open since before midnight or since the TV woke (no new usage event) is now counted, so it is still closed when its time is up.
- Sleep timer, bedtime, app limits: two checks no longer run at once (no double warning).
- "Try again" while the TV is asking "Allow USB debugging?" reconnects at once instead of sitting idle for about 10 seconds.
- Lighter Health for the TV: facts that rarely change (model, screen, Wi-Fi, IPs) are asked once a minute; the Network and Hardware cards are not redrawn when nothing changed, so an IP or SSID can be selected and copied. The Setup tab on the computer asks the TV less and does not redraw its steps when unchanged. The Apps tab makes one request less. Watching the TV picture is smoother and uses less memory.
- With a dialog open, the computer's arrow keys, Esc and Backspace no longer go to the TV.
- Sending a file / installing an APK has a ■ Stop button; send errors are shown in plain words (and ask to install / update TV Setup when it is missing).
- Toasts stay longer when long. The cancel-timer button and the delete-scene question (names with · or →) are translated.
- The tab bar works with ← → for keyboard and screen-reader users. Install TV Setup says so when the connection is lost instead of waiting for ever.

- 🔐 Share with access levels: pick **Full access**, **Remote only** (keys, typing, the picture, opening apps, the sleep timer, running saved scenes) or **View only** (the TV's picture and what is playing). The TV's owner (the phone app, the computer app, whoever typed the 6-digit code from the TV) changes each device's access in Setup → Paired devices; a guest sees and unpairs only itself. Needs the new TV Setup.
- Pairing by code is no longer held up by a slow browser.
- 💻 Computer app: a new key at each start, carried by its window and the browser it opens (nothing to type); other programs on the computer can no longer drive the TV.
- 📱 Phone app: asks “Send to the TV?” before sending a file or link another app shared.
- Bedtime, app limits, volume limits: ＋ Add opens a small dialog to pick the times and levels, instead of the whole form laid out on the card.
- 📲 Share has two tabs, Share the TV (pick the access, the access buttons with icons) and Share the app, on the phone app and the page.
- Running apps: the 🔒 Keep chip no longer drops to a new line; the CPU / RAM / storage chart's legend keys are small again.
- 📱 Phone app: the media keys and the Back / Home / Menu row use the full width; the TV picture is at most half the screen high.
- 📺 TV Setup's screen is more compact: smaller action tiles, ADB card and Control from a phone column, more room for Activity.
- 📺 Manage on this TV: the Remote tab no longer flashes on opening; ← → on the tabs moves the focus one tab at a time and OK opens it (the tabs passed on the way are not loaded); picking an access level in Paired devices (or any list drawn again) keeps the focus there, so the down arrow goes on to the next device instead of jumping to the top. Moving up a list no longer jumps to the tabs halfway (reaching the tabs lands on the open one), and Restore (the file picker buttons) can be reached.
- 💻 Computer app: opening the app again while it runs no longer breaks the key of the window already open.
- Running a scene with a timer step on a TV that has no TV Setup (or an old one): the phone and computer apps now ask "Install / Update TV Setup?" like other features, instead of only noting "step 1 failed". The three apps share one scene runner.
- 📺 TV app: an open TV web page (or one polling the state) no longer keeps the scrcpy-server process (~70 MB) running forever: only keys, typing, touch, the picture and screenshots count as use, and after 3 minutes without it the session rests. A touch on the page's remote wakes it before the first key; waking now skips one ADB command and finds scrcpy-server sooner.
- 🔒 TV app: the pairing code screen is not started again over itself; asking for codes nobody types makes the TV wait 30 seconds, then longer (up to 5 minutes). Only the TV app and the ADB shell can open the code screen and the timer warning; other apps on the TV cannot.
- Sending a file or installing an APK has a real **■ Stop**: it stops the server side too (the copy, `pm install`, the download), deletes the half-sent file on the TV and the temp files, and the page says "Stopped" rather than showing an error. Also in "Several TVs at once" (computer and phone) and when the phone app plays a file on the TV.
- Before a file is accepted the TV is asked how much room it has; if it is not enough the file is refused before a byte is sent: "The TV has only 1.2 GB free, not enough for this 3.4 GB file... Remove some apps or files, then try again." An APK needs room for the copy and the installed app (twice its size) plus a reserve.
- Real input switching: the “Input” button now lists the TV’s inputs under the names the TV gives them (e.g. “HDMI 1 · PlayStation 5”, AV) and a tap switches. Android TV / Google TV read them over ADB (HDMI-CEC for the device names), LG through its remote link; the switch is Live TV’s own link, falling back to the HDMI key codes. A TV with no inputs to choose (a box, an emulator) or a Samsung shows one line and opens the TV’s own picker as before. In the Phone app, the Computer app and the TV web page; Scenes get a “Switch input” step.
- 📡 Pair with Wireless debugging (Android 11+): for a TV with no “USB debugging” on port 5555, open Turn on ADB for me → Pair with Wireless debugging, then type the IP:port and the 6-digit code the TV shows (the IP:port is prefilled when found on the network). The app finds the connect port by itself, remembers it per TV, and never asks “Allow USB debugging?”. In the Phone app and the Computer app (the TV app and the TV web page do not need it).
- Sending a big file (about 70 MB and up) to a recent Android TV no longer stalls halfway with “the TV stopped taking data”: the app waits for the TV to write what it has before sending more. Stop during an APK install now reads “Stopped” instead of an error. Wireless debugging pairing: the connect-port step asks only for the port, not the used code again. 📱 Phone app: a button's icon sits beside its centred words.
- Health tab: the TV's temperature (heat level and each sensor), GPU load (where the TV exposes it), the network traffic right now (down / up), and Bluetooth: on or off, paired devices, which are connected (remotes, gamepads).

## 0.4.1 - 2026-10-16

Web 0.4.1 · app điện thoại 0.4.1 · app TV 0.4.1

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- Cài đặt: các phần thẳng một lề trái; nút Theo máy / Sáng / Tối có icon. 📱 App điện thoại: icon nét thay emoji trong Cài đặt, Giới thiệu và các nút; icon trên nền xanh luôn trắng (nút ẩn hình, 🎧, Thêm phím). Chữ xám, xanh, xanh lá đậm hơn trên giao diện sáng cho dễ đọc.
- 📱 App điện thoại: chép tệp, cài app, cập nhật TV Setup giờ hiện trên thanh thông báo kèm phần trăm (trước đó Android 13+ ẩn đi vì app chưa xin quyền thông báo; giờ xin ngay lúc việc bắt đầu).
- Sức khỏe → Lịch sử: chú thích dưới biểu đồ gọn lại như trước. TV có đồng hồ từng nhảy sai (vd box FPT Play) giờ vẫn ghi được app đang mở; khoảng đã ghi trước đó thì không có tên app.
- Tab Tệp: đổi tên, xóa, tải về nằm trong nút ⋯ (mỗi tệp một dòng trên điện thoại); các thư mục nhanh nằm một dòng vuốt ngang, đường dẫn gọn.
- Sức khỏe → Lịch sử: bảng dưới biểu đồ hiện sẵn số liệu mới nhất, chạm vào biểu đồ để xem lúc khác.
- 📱 🎧 Nghe tiếng TV chạy trên kết nối riêng: đưa app xuống nền, mở lại, đổi chất lượng hình không còn làm tiếng ngắt vài giây; hình không còn làm nghẽn tiếng khi mạng chậm (4G, Tailscale). Qua Tailscale tiếng giữ sẵn 0,4 giây ngay từ đầu (trễ hơn hình một chút, đổi lại bớt giật). Khi mạng khựng, app chờ gom đủ tiếng rồi mới phát tiếp: một khoảng ngắt gọn thay vì tiếng lụp bụp.
- Thiết lập → Lọc DNS → Tự nhập: gõ IP quen thuộc (8.8.8.8, 1.1.1.1, 9.9.9.9, AdGuard) cũng được, app đổi sang tên máy chủ tương ứng, vì Android chỉ nhận tên.

- 🌙 Giờ đi ngủ có nhiều khoảng giờ (vd 22:00–06:30 và 13:00–14:00 giờ ngủ trưa): thêm, xóa từng khoảng. Cần TV Setup mới.
- Lọc DNS → Tự nhập: chọn sẵn từ danh sách DNS nổi tiếng (Google, Cloudflare, Quad9, AdGuard, Mullvad, Control D, NextDNS), có ghi rõ nhà cung cấp, tên máy chủ và IP. Rê chuột lên “Chặn quảng cáo” / “Gia đình” để xem dùng DNS của ai.
- Các tab (trừ Remote) chung một khuôn: thẻ nào cũng mở bằng tiêu đề, khoảng cách, cỡ nút và dòng chú thích giống nhau. Hộp Tối ưu TV không còn hiện chữ “null”.
- Tiêu đề, các tab và nút dùng icon nét thay cho emoji (mỗi tab một màu riêng), trông giống nhau trên mọi máy, kể cả TV cũ thiếu emoji.
- Cập nhật an toàn hơn: mọi bản cập nhật (app điện thoại, TV Setup, app máy tính) và lần cài TV Setup đầu tiên đều được kiểm SHA-256 theo danh sách có chữ ký của dự án; file không khớp bị xóa, không cài.
- Chữ dễ đọc hơn: nút và tab đang chọn màu xanh đậm hơn với chữ trắng, chữ xanh / xanh lá / cam / đỏ trên nền sáng đậm hơn.
- 🔒 Remote qua web của TV có HTTPS (cổng 8766, chứng chỉ tự ký): màn hình TV và mã QR hiện địa chỉ https cùng dấu vân tay ngắn để so với trình duyệt; cookie ghép nối ở đó có `Secure` và không dùng được qua HTTP. App điện thoại / máy tính nhận dấu vân tay qua ADB và chỉ nói chuyện với đúng chứng chỉ đó (sai thì từ chối, không lùi về HTTP). Cổng 8765 (HTTP) vẫn chạy cho máy cũ.
- 📱 Thiết bị đã ghép có hạn dùng: trình duyệt giữ 30 ngày kể từ lần dùng cuối (dùng thì tự gia hạn), TV chỉ lưu mã băm; Thiết lập → “Thiết bị đã ghép” liệt kê từng máy (tên, IP, lần cuối) để quên từng máy hoặc gỡ tất cả. Cần TV Setup mới.
- 🛠️ Nút Cài đặt trên đầu trang (app máy tính, web của TV) gộp Ngôn ngữ, Giới thiệu và ⏻ Tắt; thêm Giao diện: Theo máy / Sáng / Tối. App điện thoại có Giao diện Tự động / Sáng / Tối trong Cài đặt (màn remote cũng có giao diện sáng).
- TV Setup: “Thiết bị đã ghép (n)” mở danh sách từng máy, có giờ ghép, lần dùng cuối và nút Hủy ghép riêng; giờ đi ngủ / hẹn giờ nằm trong thẻ trạng thái; các ô Thao tác nhỏ gọn hơn. Pass của app điện thoại / máy tính mới chỉ dùng được qua HTTPS.

**English**
- Settings: every part on one left edge; System / Light / Dark have icons. 📱 Phone app: line icons instead of emoji in Settings, About and buttons; an icon on blue is always white (hide picture, 🎧, More keys). Grey, blue and green words darker on the light theme, easier to read.
- 📱 Phone app: copying a file, installing an app or updating TV Setup now shows in the notification shade with its percentage (Android 13+ hid it before, the app never having asked for notifications; it asks as the work starts).
- Health → History: the legend under the chart is compact again. A TV whose clock once jumped (the FPT Play box, say) records the open app again; what was recorded before has no app names.
- Files tab: rename, delete and download sit behind ⋯ (one line per file on a phone); the quick folders on one row you swipe, a tighter path.
- Health → History: the table under the chart shows the latest figures; touch the chart for another moment.
- 📱 🎧 Listening to the TV runs on a connection of its own: putting the app in the background, opening it again or changing the picture quality no longer cuts the sound for seconds, and the picture no longer holds up the sound on a slow network (4G, Tailscale). Through Tailscale 0.4 s of sound is kept queued from the start (a little behind the picture, much less stutter). When the network stalls, the app waits until enough sound is in before playing on: one clean gap instead of crackling.
- Setup → DNS filter → Type one: well-known IPs (8.8.8.8, 1.1.1.1, 9.9.9.9, AdGuard) work too, turned into their server names, as Android takes names only.
- 🌙 Bedtime takes several time ranges (e.g. 22:00–06:30 and a 13:00–14:00 nap): add or remove each. Needs the new TV Setup.
- DNS filter → Type one: pick from a list of well-known DNS (Google, Cloudflare, Quad9, AdGuard, Mullvad, Control D, NextDNS) showing the provider, server name and IP. Hover “Block ads” / “Family” to see whose DNS they use.
- The tabs (all but Remote) share one pattern: every card opens with its title, with the same spacing, button sizes and notes. The Optimize TV box no longer shows “null”.
- Titles, tabs and buttons use line icons instead of emoji (each tab its own colour), the same on every device, old TVs missing emoji included.
- Safer updates: every update (phone app, TV Setup, computer app) and the first install of TV Setup is checked against the project's signed list of SHA-256 checksums; a file that does not match is deleted, not installed.
- Easier to read: buttons and the selected tab are a deeper blue with white text; blue, green, orange and red words on the light theme are darker.
- 🔒 The TV's web remote has HTTPS (port 8766, self-signed certificate): the TV screen and QR show the https address with a short fingerprint to compare with the browser's; the pairing cookie there is `Secure` and does not work over HTTP. The phone / computer app learns the fingerprint over ADB and only talks to that exact certificate (a mismatch is refused, no fallback to HTTP). Port 8765 (HTTP) still runs for older devices.
- 📱 Paired devices expire: a browser lasts 30 days from its last use (renewed while used), and the TV keeps only a hash of each pass; Setup → “Paired devices” lists each one (name, IP, last seen) to forget one or remove all. Needs the new TV Setup.
- 🛠️ A Settings button at the top of the page (computer app, the TV's web page) holds Language, About and ⏻ Quit, plus a Theme: System / Light / Dark. The phone app has Appearance Auto / Light / Dark in Settings (the remote screen has a light theme too).
- TV Setup: “Paired devices (n)” opens a list of each device with when it was paired, when last used and its own Unpair; the bedtime / sleep timer sit in the status card; smaller action tiles. A pass of the new phone / computer app works over HTTPS only.

## 0.3.0 - 2026-10-16

Web 0.3.0 · app điện thoại 0.3.0 · app TV 0.3.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- 📱 App điện thoại: Quét Wi-Fi đi thẳng ra Wi-Fi khi Tailscale (hay VPN khác) đang bật, để vẫn tìm được TV trong nhà. Chỉ có 4G thì báo chưa nối Wi-Fi, không quét nhầm mạng của nhà mạng.
- Mất kết nối với TV giữa chừng (vd lúc cập nhật TV Setup) giờ báo bằng lời dễ hiểu thay vì “stream closed”.
- 📱 App điện thoại: chép tệp, cài app, cập nhật TV Setup vẫn chạy khi chuyển sang app khác (có thông báo); rời TV giữa chừng thì hỏi trước.
- Sức khỏe → Lịch sử: dải màu dưới biểu đồ RAM/CPU cho biết app nào đang mở, có vạch ở mỗi lần chuyển app, rê chuột hay chạm thì làm nổi khoảng app đó; lúc TV ngủ tô xám. Sóng Wi-Fi và các lần mất mạng (vạch đỏ) nằm chung biểu đồ đó; bấm vào chú thích để ẩn/hiện từng đường; số liệu tại điểm đang chỉ hiện thành bảng.
- Mất ADB giữa chừng (vd khi đưa app xuống nền): tab đang xem giữ nguyên dữ liệu và chỗ đang cuộn, chỉ phủ một lớp “Đang kết nối ADB…”; không nối lại được thì báo lỗi ngay trên lớp đó, kèm nút Thử lại.
- Các tab Ứng dụng, Tệp, Sức khỏe, Tự động, Thiết lập dùng chung một cỡ cho nút, ô nhập và lựa chọn; trên điện thoại ô lọc tệp có dòng riêng.
- Đang phát: app không gửi tên phim (vd FPT Play) giờ hiện tên app thay vì “null”, và tạm dừng không làm mất thanh nữa. Đang tạm dừng mà chuyển sang app khác thì thanh tự ẩn.
- Xem hình TV: video không chiếu lên được (chip của TV, vd box FPT Play, hay phim có bản quyền) thì báo ngay trên khung hình, thay vì để màn hình đen như bị lỗi.
- 📱 🎧 Nghe tiếng TV: hiện trong điều khiển media của điện thoại (thanh thông báo, màn hình khóa) với tên phim TV đang phát, ⏮ ⏯ ⏭ cho TV và ✕ để thôi nghe; app xin quyền thông báo lần đầu. Mạng chập chờn (4G, Tailscale) thì tự giữ nhiều tiếng hơn để bớt giật.

**English**
- 📱 Phone app: Scan the Wi-Fi goes straight onto the Wi-Fi while Tailscale (or another VPN) is on, so TVs at home are still found. On mobile data only, it says the phone is not on Wi-Fi instead of scanning the carrier's network.
- Losing the TV halfway (while updating TV Setup, say) is said in plain words instead of “stream closed”.
- 📱 Phone app: copying a file, installing an app or updating TV Setup goes on while you use another app (with a notification); leaving the TV halfway asks first.
- Health → History: a coloured strip under the RAM/CPU chart shows which app was open, with a line at each switch, and hovering or touching lights up that app's stretch; the TV's sleep is greyed out. The Wi-Fi signal and each network loss (a red band) are drawn on the same chart; press a legend entry to hide or show its line; the figures at the cursor show as a table.
- ADB dropping halfway (putting the app in the background, say): the open tab keeps its data and scroll position under a “Connecting ADB…” layer; if it cannot reconnect, the error and a Retry button show on that layer.
- The Apps, Files, Health, Automation and Setup tabs share one size for buttons, fields and choices; on a phone the file filter gets its own line.
- Now playing: an app that sends no title (FPT Play, say) shows its name instead of “null”, and pausing no longer hides the bar; a paused app left for another hides it.
- Watching the TV: when its video cannot be shown (the TV's chip, as on the FPT Play box, or a copy-protected film), the picture says so instead of staying black like a fault.
- 📱 🎧 Listening to the TV: shown in the phone's media controls (notification shade, lock screen) with what the TV plays, ⏮ ⏯ ⏭ for the TV and ✕ to stop listening; the app asks for notifications the first time. On a shaky network (4G, Tailscale) it keeps more sound queued so it stutters less.

## 0.2.1 - 2026-10-16

Web 0.2.1 · app điện thoại 0.2.0 · app TV 0.2.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- 💻 App máy tính: sửa lỗi không mở được khi chưa lưu TV nào (máy mới cài).

**English**
- 💻 Computer app: fixed it not starting when no TV was saved yet (a fresh install).

## 0.2.0 - 2026-10-16

Web 0.2.0 · app điện thoại 0.2.0 · app TV 0.2.0

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- 🧪 Thử nghiệm: điều khiển được TV LG (webOS) và Samsung (Tizen, từ 2016) bằng app điện thoại và app máy tính: phím, gõ chữ, mở app, Wake-on-LAN, cảnh; LG thêm chỉnh âm lượng theo số và tắt màn hình (nút hẹn giờ). Việc chỉ Android TV làm được thì làm mờ, bấm vào để xem giới thiệu. Đã đối chiếu với thư viện Home Assistant dùng (aiowebostv, samsungtvws) nhưng chưa thử trên TV thật.
- 📋 Gửi nhật ký (Giới thiệu, trong cả ba app và web của TV): app làm sai thì gửi các lệnh đã gửi tới TV, câu TV trả lời, kết nối ADB / remote / xem hình và các lỗi đã hiện; app máy tính và web của TV mở sẵn trang báo lỗi. Không có mã ghép đôi, địa chỉ MAC hay chữ đã gõ.
- Tab Remote: khi không xem hình, cột bên trái gọn lại cạnh remote thay vì kéo hết màn hình.

**English**
- 🧪 Beta: LG (webOS) and Samsung (Tizen, 2016 on) TVs work in the phone app and the computer app: keys, typing, opening apps, Wake-on-LAN, scenes; on LG also the volume as a number and the screen off (the sleep timer button). What only Android TV can do is greyed out; press it to see what it is. Checked against the libraries Home Assistant uses (aiowebostv, samsungtvws), not yet on a real TV.
- 📋 Send the log (About, in every app and the TV web page): when something goes wrong, send what was sent to the TV, what it answered, the ADB / remote / picture connections and the errors shown; the computer app and the TV web page open a bug report for you. No pairing keys, MAC addresses or typed text.
- Remote tab: with no picture showing, the left column keeps a sensible width beside the remote instead of filling the screen.

## 0.1.0 - 2026-10-16

Web 0.1.0 · app điện thoại 0.1.0 · app TV 0.1.0

Bản thử nghiệm đầu tiên. Máy đã cài bản 2.x trước đây: cài đè app mới một lần (Downloader `2973135` cho điện thoại, `2397346` cho TV), sau đó các app tự cập nhật.

**Tiếng Việt**
- Các app TV giống một họ (`dev/TV_STYLE.md`): TV Channels và TV Setup có cùng phần đầu (icon 44 dp bo 10 dp, tên 24 sp đậm), lề 48 / 27 dp, cùng màu nền và thẻ, và viền focus của TV Home (xanh 3 dp + trắng 1 dp).
- 📱 App điện thoại (Android), 💻 app máy tính (Mac, Windows, Linux) và 🌐 web của TV (mở bằng mọi trình duyệt, cả iPhone, sau mã 6 số), nói chuyện thẳng với TV, không qua máy chủ nào.
- Remote đầy đủ: D-pad, âm lượng, kênh, phím số, phím media, Thêm phím; gửi phím được cả khi TV chưa cho phép ADB.
- Xem và chạm màn hình TV (scrcpy), chọn chất lượng; 🎧 nghe tiếng TV trên máy mình, cả khi tắt màn hình điện thoại.
- ✏️ Vẽ lên TV, 🖼️ đưa ảnh và 💬 tin nhắn lên TV; tắt màn hình TV mà vẫn phát tiếng.
- ▶️ Đang phát: tên bài/phim, tua, tạm dừng, qua bài; 📋 clipboard của TV.
- Gõ chữ từ điện thoại/máy tính; 🎤 lệnh bằng giọng nói.
- Mở ứng dụng trên TV bằng logo; Cảnh: một nút làm nhiều việc (widget, ô Cài đặt nhanh, lối tắt trên điện thoại).
- Tự động trên TV (chạy cả khi mọi máy khác tắt): hẹn giờ tắt, giờ đi ngủ, giới hạn app, 🔊 giới hạn âm lượng theo giờ.
- Quản lý: Ứng dụng (cài, gỡ, tắt), Tệp và cài APK, Sức khỏe (bộ nhớ, RAM, thống kê dùng app), Cài đặt TV.
- ⚡ Tối ưu TV (chọn việc cần làm, có Hoàn tác); TV Setup trên TV tự bật lại ADB, tắt DNS lọc làm TV mất mạng.
- Nhiều TV: tìm TV trong mạng, lưu nhiều TV, làm cùng lúc trên nhiều TV; bật TV đã tắt hẳn bằng Wake-on-LAN.
- Dùng khi ở ngoài nhà qua Tailscale (cài và đăng nhập trên TV bằng một nút, mã QR).
- "Cho phép gỡ lỗi USB?" được tự trả lời chỉ cho đúng máy của mình, không cần ai ngồi ở TV.
- Tiếng Việt và tiếng Anh; các app tự cập nhật từ GitHub.

**English**
- 📱 Phone app (Android), 💻 computer app (Mac, Windows, Linux) and 🌐 the TV web page (any browser, iPhone included, after a 6-digit code), talking straight to the TV with no server in between.
- A full remote: D-pad, volume, channels, number keys, media keys, More keys; keys work even before the TV allows ADB.
- See and touch the TV's screen (scrcpy), with a quality choice; 🎧 listen to the TV on your device, with the phone's screen off too.
- ✏️ Draw on the TV, 🖼️ put a picture or 💬 a message on it; turn the TV's screen off while the sound plays on.
- ▶️ Now playing: title, seek, pause, next; 📋 the TV's clipboard.
- Type from the phone or computer; 🎤 spoken commands.
- Open apps on the TV by their logos; Scenes: one button, several things (widget, Quick Settings tiles, shortcuts on the phone).
- Automation on the TV itself (works with every other device off): sleep timer, bedtime, app limits, 🔊 volume limits by time of day.
- Manage: Apps (install, uninstall, turn off), Files and APK installs, Health (storage, RAM, app usage), TV settings.
- ⚡ Optimize TV (pick what to do, with Undo); TV Setup on the TV turns ADB back on and turns off a DNS filter that cut the TV off.
- Several TVs: find TVs on the network, save several, act on many at once; wake a fully-off TV with Wake-on-LAN.
- Away from home over Tailscale (installed and signed in on the TV with one button and a QR code).
- "Allow USB debugging?" is answered automatically, only for your own device's key, with nobody at the TV.
- Vietnamese and English; the apps update themselves from GitHub.
