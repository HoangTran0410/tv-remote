package dev.tvremote.phone.manage

import dev.tvremote.core.remote.Remote
import dev.tvremote.core.scenes.Scenes
import org.json.JSONArray
import org.json.JSONObject

// What the Manage screen does for each kind of TV (Remote.Kind): plain functions, tested without a phone (ManageKindTest).

/** [make] only for a TV that has ADB; LG, Samsung, Roku, VIDAA get no ADB link, so nothing dials or retries them. */
internal fun <T> overAdb(kind: String, make: () -> T): T? = if ("adb" in Remote.Kind.caps(kind)) make() else null

/** The tab and the script the page opens with: without ADB only Automation's Scenes card works, so every way in lands there. */
internal fun managePage(kind: String, tab: String?, then: String?): Pair<String?, String?> =
    if ("adb" in Remote.Kind.caps(kind)) tab to then else "auto" to "goTo('auto','scenecard')"

/** /api/state and /api/about for a TV without ADB, in the computer app's shape (Session.state): the page hides by it. */
internal fun nativeState(kind: String, host: String, name: String, connected: Boolean, isOn: Boolean?, keys: Set<Int>?): JSONObject {
    val o = JSONObject().put("core", "phone").put("host", host).put("name", name).put("connected", connected).put("paired", true)
        .put("is_on", isOn ?: JSONObject.NULL).put("adb", JSONObject().put("state", "none"))
    val k = Remote.Kind.json(kind)
    for (n in k.keys()) o.put(n, k.get(n))
    if (keys != null) o.put("keys", JSONArray(Scenes.KEYS.filter { it.value in keys }.keys.sorted()))   // this one TV's (a Roku player has no volume)
    return o
}
