package dev.tvremote.core;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import java.lang.reflect.Method;

/**
 * Where the TV's sound goes, run as the shell with app_process (tvr-helper.jar). `list` prints "can 1" (this TV lets the shell switch, [can]) or "can 0", then one line per output the
 * TV reports: "id TAB type TAB name TAB 1 if it is the one in use (preferred) else 0". `set ID` sends the sound there for media
 * (AudioManager.setPreferredDeviceForStrategy, see [can]); `set 0` goes back to the TV's own choice.
 * It prints "ok" or "error ..." as the last line. Reflection for the calls newer than the SDK the jar is built with.
 */
public final class AudioOut {
    private AudioOut() { }

    public static void main(String[] args) throws Exception {
        try { run(args); } catch (Throwable e) {
            Throwable c = e.getCause() != null ? e.getCause() : e;
            System.out.println("error " + c.getClass().getSimpleName() + ": " + c.getMessage());
        }
        System.exit(0);
    }

    @SuppressWarnings("deprecation")
    private static void run(String[] args) throws Exception {
        Looper.prepareMainLooper();
        Class<?> at = Class.forName("android.app.ActivityThread");
        Context ctx = (Context) at.getMethod("getSystemContext").invoke(at.getMethod("systemMain").invoke(null));
        AudioManager am = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
        int api = Build.VERSION.SDK_INT;
        AudioDeviceInfo[] outs = api >= 23 ? am.getDevices(AudioManager.GET_DEVICES_OUTPUTS) : new AudioDeviceInfo[0];
        if (args.length >= 2 && args[0].equals("set")) {
            if (!can(ctx)) { System.out.println("error old"); return; }
            int id = Integer.parseInt(args[1]);
            AudioDeviceInfo pick = null;
            for (AudioDeviceInfo d : outs) if (d.getId() == id) pick = d;
            if (pick == null && id != 0) { System.out.println("error gone"); return; }
            Object strategy = media();
            Class<?> as = Class.forName("android.media.audiopolicy.AudioProductStrategy");
            Class<?> ada = Class.forName("android.media.AudioDeviceAttributes");
            Method set = AudioManager.class.getMethod("setPreferredDeviceForStrategy", as, ada);
            Method clear = AudioManager.class.getMethod("removePreferredDeviceForStrategy", as);
            boolean ok = pick == null ? (Boolean) clear.invoke(am, strategy) : (Boolean) set.invoke(am, strategy, attrs(pick));
            System.out.println(ok ? "ok" : "error refused");
            return;
        }
        boolean can = can(ctx);
        System.out.println("can " + (can ? 1 : 0));
        Object pref = can ? preferred(am) : null;
        boolean marked = false;                                        // outputs of one type and address (a TV's built-in ones) look alike: the first only is "in use"
        for (AudioDeviceInfo d : outs) {
            String type = kind(d.getType());
            if (type == null) continue;                                // a telephony or a virtual output: not a place for the TV's sound
            boolean on = !marked && same(pref, d);
            if (on) marked = true;
            System.out.println(d.getId() + "\t" + type + "\t" + String.valueOf(d.getProductName()).replace('\t', ' ').replace('\n', ' ') + "\t" + (on ? 1 : 0));
        }
        System.out.println("ok");
    }

    /** Whether the shell may switch here: Android 10 has the strategies but no AudioDeviceAttributes (support 00995678), and stock Android 11's
     *  shell has no MODIFY_AUDIO_ROUTING (measured on the emulator), so the TV is asked instead of trusting its version. */
    private static boolean can(Context ctx) {
        return Build.VERSION.SDK_INT >= 30 && ctx.checkPermission("android.permission.MODIFY_AUDIO_ROUTING", android.os.Process.myPid(),
            android.os.Process.myUid()) == android.content.pm.PackageManager.PERMISSION_GRANTED;
    }

    /** The strategy that carries media (AudioProductStrategy with USAGE_MEDIA), found by reflection: it is a hidden class. */
    private static Object media() throws Exception {
        Class<?> as = Class.forName("android.media.audiopolicy.AudioProductStrategy");
        java.util.List<?> all = (java.util.List<?>) as.getMethod("getAudioProductStrategies").invoke(null);
        Class<?> aa = Class.forName("android.media.AudioAttributes");
        Object media = new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_MEDIA).build();
        Method supports = as.getMethod("supportsAudioAttributes", aa);
        for (Object s : all) if ((Boolean) supports.invoke(s, media)) return s;
        throw new IllegalStateException("no media strategy");
    }

    /** The hidden AudioDeviceAttributes of an output: its own constructor from the device (API 31+), else role OUTPUT + type + address. */
    @android.annotation.TargetApi(30)                                 // only on "set", refused unless [can]
    private static Object attrs(AudioDeviceInfo d) throws Exception {
        Class<?> ada = Class.forName("android.media.AudioDeviceAttributes");
        try { return ada.getConstructor(AudioDeviceInfo.class).newInstance(d); } catch (NoSuchMethodException old) {
            return ada.getConstructor(int.class, int.class, String.class).newInstance(2, d.getType(), d.getAddress());
        }
    }

    @android.annotation.TargetApi(30)                                 // a pinned output (pref) is read only when [can]
    private static boolean same(Object a, AudioDeviceInfo d) {
        if (a == null) return false;
        try {
            Class<?> c = a.getClass();
            return (Integer) c.getMethod("getType").invoke(a) == d.getType() && String.valueOf(c.getMethod("getAddress").invoke(a)).equals(d.getAddress());
        } catch (Throwable e) { return false; }
    }

    /** The device the media strategy is pinned to (an AudioDeviceAttributes), null when the TV picks. */
    private static Object preferred(AudioManager am) {
        try {
            Class<?> as = Class.forName("android.media.audiopolicy.AudioProductStrategy");
            try { return AudioManager.class.getMethod("getPreferredDeviceForStrategy", as).invoke(am, media()); }
            catch (NoSuchMethodException old) {                       // Android 12 and older keep a list
                java.util.List<?> l = (java.util.List<?>) AudioManager.class.getMethod("getPreferredDevicesForStrategy", as).invoke(am, media());
                return l.isEmpty() ? null : l.get(0);
            }
        } catch (Throwable e) { return null; }
    }

    /** Our words for the types that can carry the TV's sound; null for the rest. */
    private static String kind(int t) {
        switch (t) {
            case AudioDeviceInfo.TYPE_BUILTIN_SPEAKER: return "speaker";
            case AudioDeviceInfo.TYPE_HDMI: return "hdmi";
            case AudioDeviceInfo.TYPE_HDMI_ARC: return "arc";
            case 29: return "earc";                                    // TYPE_HDMI_EARC (API 31)
            case AudioDeviceInfo.TYPE_LINE_DIGITAL: return "optical";
            case AudioDeviceInfo.TYPE_LINE_ANALOG: return "line";
            case AudioDeviceInfo.TYPE_WIRED_HEADPHONES: case AudioDeviceInfo.TYPE_WIRED_HEADSET: return "headphones";
            case AudioDeviceInfo.TYPE_BLUETOOTH_A2DP: return "bluetooth";
            case 26: return "ble";                                     // TYPE_BLE_HEADSET (API 31)
            case AudioDeviceInfo.TYPE_USB_DEVICE: case AudioDeviceInfo.TYPE_USB_HEADSET: case AudioDeviceInfo.TYPE_USB_ACCESSORY: return "usb";
            default: return null;
        }
    }
}
