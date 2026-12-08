# Turn on ADB by hand (if needed)

Optional, and usually not needed: TV Setup opens the switch itself. Without ADB the phone and computer apps still send keys. ADB adds the TV picture, apps, files and timers.

1. **Automatic (easiest):** [install TV Setup](install-tv.md) and open it. It opens Developer options directly, even when the TV hides Settings. Turn on **ADB debugging**, come back, choose **Connection → Reconnect**.
2. **No Developer options?** Page says “not available”? By hand: **Settings → Device Preferences (Google TV: System) → About**, press OK 7 times on **Build**, then turn on **ADB debugging**.
3. **Chromecast with Google TV / Google TV Streamer:** **System → About**, press OK 7 times on **Android TV OS build**; then **System → Developer options → USB debugging**.
4. **Internet-provider boxes (FPT, Viettel…):** don’t press 7 times, the box may ask for a password or lock up. Install TV Setup first: it opens Developer options directly.
5. **TCL (China) with no Developer options?** Go to **Settings → About**, press **Up, Down, Left, Right** round after round until “ADB: address:port” shows. Repeat it each time.
6. **Build asks for a password** (FPT Play boxes…)? Install TV Setup, it opens the switch. Still stuck: **🧭 Turn ADB on for me**, or skip it, [keys still work](nokeys.md).

> 📡 A TV with **Wireless debugging** only (Android 11+)? No ADB debugging switch needed: open the TV's web page, press **📡 Pair with Wireless debugging**, follow [the steps](wireless.md).

> 🛡 **NVIDIA SHIELD:** in Developer options also turn on **Network debugging**, then choose **Reconnect**.

> 🔥 **Fire TV:** ADB is on but TV Setup still cannot connect? Amazon blocks an app on the TV from using its own ADB; use the phone or computer app.

> 🔐 TV Setup says “The TV is asking Allow USB debugging?”: ADB is already on, just tick **Always allow** on the TV, then choose OK.

> 📡 Also worth turning on: **Network & Internet → Remote start**, so the TV can be woken from afar.

> 💡 The TV’s address: TV Setup shows it. By hand: **Settings → Network & Internet** → the Wi-Fi name, like `192.168.1.20`. Menu names vary a little by brand.

| China-market TV | Turn on ADB (menus change with firmware) |
| --- | --- |
| Xiaomi / Redmi MFTP0, MFTR0 | **Settings → About**, press OK 7 times on **产品型号** (product model). Then **账号与安全** (Account & Security) → **ADB 调试** → **允许** (allow). The TV asks **允许USB调试** on first connect. |
| Xiaomi MFFU0, ASTP0, MTEQ0 | Network ADB **closes on every reboot** (standby is fine). Switch it on again after each power cycle. |
| TCL / FFalcon 雷鸟 R34A0, Q10G Pro | **Settings → System → 本机信息** (device info), press **Up Down Left Right** 2–3 rounds until an ADB switch shows at the bottom. It stays on across reboots. |
| FFalcon R34A0, 65S585C Pro, TCL Q10G Pro | The firmware **blocks installing apps over ADB** even with ADB on. |
| TCL MT9655 TQ, Android 14 | No Developer options or Wireless debugging. The only recorded way in: a USB cable to a computer. |
| TCL 50DP660 | Factory menu: **Picture → Advanced Settings → Brightness**, highlight **Contrast**, type **1 9 5 0**, then **Other → ADB**. Also turn on USB debugging. Change nothing else there. |
| Coocaa 酷开 K3 Pro | Developer options are hidden: switch ADB on in Coocaa's factory menu. It **resets on every reboot**. |
| Skyworth 创维 8R40 (K5C) | The only ADB switch: **设置 → 基本设置 → 设备信息 → 更多信息** (Settings → Basic → Device info → More). **Never disable** `com.tianci.de` or `com.skyworthdigital.stb.dataprovider`: that page crashes and only a factory reset fixes it. |
| Hisense 65D62QH, Vidda MT9653, Skyworth 65A3F | 🔓 The TV **never asks “Allow USB debugging?”**: any device on your network can connect while ADB is on. Turn ADB off when done, or rely on TV Setup's own protection. |

> 💡 The app's **Steps to turn on ADB** button gives steps by brand. China-market steps are from [GenTV](https://github.com/Elaine-Lynn/GenTV) (MIT).

> 💡 In **🧭 Turn ADB on for me**, the **Open Settings through another home screen** list has **TV Home** first. “Not available” on a provider box: the provider locked it, ask them.
