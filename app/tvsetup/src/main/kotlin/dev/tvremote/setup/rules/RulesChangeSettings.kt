package dev.tvremote.setup.rules

import dev.tvremote.setup.home.HomeKey
import dev.tvremote.setup.voice.VoiceProtocol

/** The actions that only keep a setting: the key filter's, the mic and voice, Home, awake, Family mode's record. False: not one of them. */
internal object RulesChangeSettings {
    fun apply(a: RuleAction): Boolean {
        val o = a.o; val d = a.d
        val pkg = RulesInput.PKG
        when (a.act) {
            "holdkeys" -> o.put("holdkeys", d.optBoolean("on"))             // HoldKeys: a short press of Input / Settings does nothing, 2 s does
            "homekey" -> o.put("homekey", d.optString("pkg").takeIf { HomeKey.PKG.matches(it) } ?: "")   // HomeKey: Home opens this launcher ("" stops)
            "mic" -> o.put("mic", d.optBoolean("on"))                       // MicVoice: the remote's mic button opens TV Remote's voice, not the Assistant
            "mic_offline" -> o.put("mic_offline", d.optBoolean("on"))       // TV Setup Voice on the TV: speech heard without Google (MicVoice.syncOffline)
            "mic_engine" -> o.put("mic_engine", if (d.optString("engine") == "tv") "tv" else "auto")   // who listens first: "tv" = TV Setup Voice over Google's (MicVoice.engineTv)
            "mic_freespeech" -> o.put("mic_freespeech", d.optBoolean("on"))   // TV Setup Voice also decodes free speech (MicVoice.freeSpeech); off = nothing of it runs
            "mic_free" -> {}                                                // nothing kept: the answer to mic_block (MicVoice.free), run below
            "mic_tv_lang" -> o.put("mic_tv_lang", RulesInput.tvLang(d.optString("lang")))   // the language the TV's own recognizer listens in (MicActivity); not the add-on's "mic_lang"
            "mic_lang_remove" -> {}                                         // nothing kept: MicVoice.removeLang uninstalls and moves "mic_lang"
            "mic_lang" -> d.optString("lang").takeIf { it in VoiceProtocol.LANGS }?.let { o.put("mic_lang", it) }   // the language TV Setup Voice listens in (MicVoice.lang); a new one is added, not swapped
            "voice_search" -> o.put("voice_search", d.optString("pkg").takeIf { pkg.matches(it) } ?: "")    // the app a bare "tìm X" searches in ("" = the TV's own search, today); Voice.Prefs
            "voice_youtube" -> o.put("voice_youtube", d.optString("pkg").takeIf { pkg.matches(it) } ?: "")  // the app the word "YouTube" means ("" = YouTube, today)
            "awake" -> o.put("awake", d.optBoolean("on"))                  // KeepAwake: the chip kept up while the TV is "off"
            "family" -> {                                              // Family mode's record of what it set (js/family.js): kept here so every phone sees the same; no rec = off
                val rec = d.optJSONObject("rec")
                if (rec != null && rec.toString().length <= RulesInput.FAMILY_MAX) o.put("family", rec) else o.remove("family")
            }
            else -> return false
        }
        return true
    }
}
