package dev.tvremote.core.ontv
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import dev.tvremote.core.adb.Adb

/**
 * Where the TV's sound goes: the outputs it reports (speakers, HDMI ARC / eARC, optical, headphones, Bluetooth) and a switch to one,
 * both done by tvr-helper's `AudioOut` on the TV ([list], [choose]); [settings] opens the TV's own sound screen, for a TV where
 * switching does not work (the popup always offers it). A TV whose shell may not switch (Android 10 and older, stock Android 11) can only be listed: `can` false says so.
 */
object AudioOut {
    private const val MAIN = "dev.tvremote.core.AudioOut"

    /** The TV's sound screens, the first that this TV has: the standard action, the AOSP one some builds only name, the Google TV / Android TV
     *  "Display & sound" screen by name (found in the API 34 Google TV image), at last the whole of Settings. */
    val SETTINGS = listOf(
        "-a android.settings.SOUND_SETTINGS",
        "-a com.android.settings.SOUND_SETTINGS",
        "-n com.android.tv.settings/.device.displaysound.DisplaySoundActivity",
        "-a android.settings.SETTINGS")                                // the whole of Settings: better than nothing

    private fun run(a: Adb, helper: ByteArray, args: String): List<String> {
        val jar = RemoteLabels.install(a, helper)
        return a.shell("CLASSPATH=$jar app_process / $MAIN $args 2>&1", 20000).replace("\r", "").trim().lines()
    }

    /** {can, outputs: [{id, type, name, on}]}: [type] is speaker, hdmi, arc, earc, optical, line, headphones, bluetooth, ble or usb. */
    @Throws(IOException::class)
    fun list(a: Adb, helper: ByteArray): JSONObject {
        val lines = run(a, helper, "list")
        val last = lines.lastOrNull().orEmpty()
        if (last != "ok") throw IOException("audio:" + last.removePrefix("error ").ifEmpty { "refused" })
        val o = JSONArray()
        var can = false
        for (l in lines) {
            if (l.startsWith("can ")) { can = l.substring(4).trim() == "1"; continue }
            val p = l.split('\t')
            if (p.size == 4 && p[0].toIntOrNull() != null) o.put(JSONObject().put("id", p[0].toInt()).put("type", p[1]).put("name", p[2]).put("on", p[3] == "1"))
        }
        return JSONObject().put("can", can).put("outputs", o)
    }

    /** Sends the sound to output [id] (0: back to the TV's own choice). IOException "audio:old" when this TV does not let the shell switch, "audio:gone" when it left, "audio:refused" when the TV said no. */
    @Throws(IOException::class)
    fun choose(a: Adb, helper: ByteArray, id: Int) {
        val last = run(a, helper, "set $id").lastOrNull().orEmpty()
        if (last != "ok") throw IOException("audio:" + last.removePrefix("error ").substringBefore(':').trim().ifEmpty { "refused" })
    }

    /** Opens the TV's sound settings; the first of [SETTINGS] the TV takes. False when none did. */
    fun settings(sh: (String) -> String): Boolean = SETTINGS.any { !Regex("Error|does not exist|unable to resolve", RegexOption.IGNORE_CASE).containsMatchIn(sh("am start $it 2>&1")) }
}
