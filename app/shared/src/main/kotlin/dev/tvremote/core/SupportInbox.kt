package dev.tvremote.core

import org.json.JSONArray
import org.json.JSONObject

/**
 * What support wrote back to an app that sent a code (the worker's thread, [SupportRelay.thread]) and what the person wrote,
 * the same for TV Setup, the Phone app and the Computer app (2026-12-31: a phone's and a computer's code could not be answered).
 * No code stored = nothing is asked. Kept in the app's support store (`thread`, `carded`, `read`), so a restart neither forgets
 * it nor tells of the same reply twice. When to ask, and how a reply is shown, is each app's own.
 */
class SupportInbox(private val relay: SupportRelay, private val store: Census.Store) {
    /** A code is stored: there is something to ask about. */
    fun on() = !store.get("code").isNullOrEmpty()

    /** Asks the worker for what is new. False when asking is over (no code, or the worker forgot it: 14 days after the last word); offline is true. Blocks. */
    @Synchronized fun check(): Boolean {
        if (!on()) return false
        val r = relay.thread(msgs().let { if (it.length() == 0) 0 else it.getJSONObject(it.length() - 1).optInt("id") }) ?: return true
        if (r.optInt("error") == 403) { forget(); return false }
        if ((r.optJSONArray("msgs")?.length() ?: 0) > 0) store.put("thread", merge(msgs(), r.optJSONArray("msgs")).toString())
        return true
    }

    /** The messages kept, oldest first; each `{id, who: "us"|"tv", text, at}`, the text plain (never read as HTML). */
    fun msgs(): JSONArray = try { JSONArray(store.get("thread").orEmpty().ifEmpty { "[]" }) } catch (e: Exception) { JSONArray() }

    /** The newest reply not read yet, or null. */
    fun unread(): JSONObject? = lastUs(msgs(), num("read"))

    /** The newest reply nobody was told of yet, once: a card on the TV, a notification on the phone. */
    @Synchronized fun news(): JSONObject? = lastUs(msgs(), maxOf(num("carded"), num("read")))?.also { store.put("carded", it.optInt("id").toString()) }

    /** Everything up to [id] was on the screen (by default the newest reply kept). */
    @Synchronized fun markRead(id: Int = lastUs(msgs(), 0)?.optInt("id") ?: 0) { if (id > num("read")) store.put("read", id.toString()) }

    /** Writes back; "" when it is sent (and kept here), "no_net", or "refused" (20 a day, or the thread is gone). Blocks. */
    fun say(text: String): String {
        val r = relay.say(text) ?: return "no_net"
        if (r.has("error")) return "refused"
        check()
        return ""
    }

    /** What the page shows: `{on, unread, msgs}`. */
    fun state(): JSONObject = JSONObject().put("on", on()).put("unread", unread() != null).put("msgs", msgs())

    private fun num(key: String) = store.get(key)?.toIntOrNull() ?: 0
    private fun forget() { for (k in listOf("thread", "carded", "read")) store.put(k, "") }

    companion object {
        private const val KEEP = 60                                   // messages kept on the device

        /** The newest "us" message with an id above [above], or null. */
        fun lastUs(m: JSONArray, above: Int): JSONObject? =
            (0 until m.length()).map { m.getJSONObject(it) }.filter { it.optString("who") == "us" && it.optInt("id") > above }.maxByOrNull { it.optInt("id") }

        /** [old] plus the ones of [new] with a higher id, the last [KEEP]. */
        fun merge(old: JSONArray, new: JSONArray?): JSONArray {
            val list = ArrayList<JSONObject>()
            for (i in 0 until old.length()) list.add(old.getJSONObject(i))
            var top = list.maxOfOrNull { it.optInt("id") } ?: 0
            for (i in 0 until (new?.length() ?: 0)) {
                val m = new!!.getJSONObject(i)
                if (m.optInt("id") <= top) continue
                top = m.optInt("id")
                list.add(JSONObject().put("id", top).put("who", if (m.optString("who") == "us") "us" else "tv").put("text", m.optString("text").take(4000)).put("at", m.optLong("at")))
            }
            return JSONArray(list.takeLast(KEEP))
        }
    }
}
