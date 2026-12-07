package dev.tvremote.setup.rules

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** The lock: PIN, Authenticator, recovery codes, kids mode and its allowed apps, a parent's grants ("more time"), and when an app asks for a code. */
internal object RulesLock {
    const val RECOVERY_N = 8
    const val MAX_GRANT_MS = 25 * 3_600_000L

    fun hash(salt: String, pin: String): String =
        java.security.MessageDigest.getInstance("SHA-256").digest((salt + pin).toByteArray()).joinToString("") { "%02x".format(it) }

    /** The apps a PIN is asked for. */
    fun locked(o: JSONObject): List<String> = o.optJSONObject("lock")?.optJSONArray("apps")?.let { a -> (0 until a.length()).map { a.optString(it) } } ?: emptyList()

    /** Whether [pin] is the one set (and the PIN is still a way in: the parent may keep only the Authenticator). */
    fun pinOk(o: JSONObject, pin: String): Boolean {
        val lock = o.optJSONObject("lock") ?: return false
        return lock.has("hash") && lock.optJSONObject("methods")?.optBoolean("pin", true) != false && hash(lock.optString("salt"), pin) == lock.optString("hash")
    }

    /** The Authenticator is on: a code was proved right when it was set up. */
    fun totpOn(o: JSONObject): Boolean = o.optJSONObject("lock")?.optString("totp")?.isNotEmpty() == true

    /** [code] is the Authenticator's now; [driftMs] the TV clock's offset ([Clock.driftMs]). */
    fun totpOk(o: JSONObject, code: String, now: Long, driftMs: Long): Boolean =
        totpOn(o) && Totp.verify(o.getJSONObject("lock").optString("totp"), code, now - driftMs)

    /** Why the way in, by method: {pin, totp, ask}. The PIN is on unless turned off; the Authenticator once set; asking a parent when asked for. */
    fun methods(o: JSONObject): JSONObject {
        val m = o.optJSONObject("lock")?.optJSONObject("methods")
        return JSONObject().put("pin", o.optJSONObject("lock")?.has("hash") == true && m?.optBoolean("pin", true) != false).put("totp", totpOn(o)).put("ask", m?.optBoolean("ask") == true)
    }

    /** A PIN or an Authenticator is set: TV Setup's own rule screens then ask it too ([Guard.RULE_SCREENS]). */
    fun hasCode(o: JSONObject): Boolean = methods(o).let { it.optBoolean("pin") || it.optBoolean("totp") }

    /** Something protects the rules: a PIN or the Authenticator. Without one, "unlock" on a notice needs no code (nothing to prove). */
    fun hasLock(o: JSONObject): Boolean = o.optJSONObject("lock")?.has("hash") == true || totpOn(o)

    fun kidsMode(o: JSONObject): Boolean = o.optJSONObject("lock")?.optString("mode") == "kids"

    /** In kids mode, the apps a child may open without a code. */
    fun allow(o: JSONObject): List<String> = o.optJSONObject("lock")?.optJSONArray("allow")?.let { a -> (0 until a.length()).map { a.optString(it) } } ?: emptyList()

    /** Everything is open until then (0 when not). */
    fun unlockUntil(o: JSONObject, now: Long): Long = grantEnd(o.optLong("unlock_until"), now)

    /**
     * [pkg] open until then through a parent's "more time" ("unlock" with pkg: 15 min ... today), 0 when not. Honoured by the app's PIN,
     * its daily limit and its schedule alike; it ends by itself. A grant is never longer than [MAX_GRANT_MS]: a box that booted in the
     * wrong year and then found the real time would otherwise keep one for months, so a stamp further off than that is spent.
     */
    fun appGrant(o: JSONObject, pkg: String, now: Long): Long = grantEnd(o.optJSONObject("unlock_apps")?.optLong(pkg) ?: 0L, now)

    /** The TV unlocked as a whole, or [pkg] granted: the app's block (PIN, limit, schedule) does not apply. */
    fun appOpen(o: JSONObject, pkg: String, now: Long): Boolean = unlockUntil(o, now) > 0 || appGrant(o, pkg, now) > 0

    fun grantEnd(until: Long, now: Long): Long = if (until > now && until - now <= MAX_GRANT_MS) until else 0L

    /**
     * Whether [pkg] on screen must be covered by [PinActivity] now. [free]: the apps never asked ([Kids.free]). Open: the whole TV
     * unlocked for a while, or this app granted by a parent. Else the locked apps always ask, and in kids mode every app but the allowed and the free ones.
     */
    fun needsPin(o: JSONObject, pkg: String, now: Long, free: Set<String>): Boolean {
        if (pkg.isEmpty() || pkg == RulesInput.SELF) return false
        if (appOpen(o, pkg, now)) return false
        return pkg in locked(o) || (kidsMode(o) && pkg !in free && pkg !in allow(o))
    }

    /** A fresh set of [RECOVERY_N] one-time codes of 8 digits for when the phone is lost: only salted hashes are kept, the codes are returned (once). The old ones are void. */
    fun newRecovery(lock: JSONObject, random: java.util.Random = java.security.SecureRandom()): JSONArray {
        val codes = JSONArray(); val kept = JSONArray()
        repeat(RECOVERY_N) {
            val code = "%08d".format(random.nextInt(100_000_000))
            val salt = java.util.UUID.randomUUID().toString().take(8)
            codes.put(code); kept.put(salt + ":" + hash(salt, code))
        }
        lock.put("recovery", kept)
        return codes
    }

    fun recoveryLeft(o: JSONObject): Int = o.optJSONObject("lock")?.optJSONArray("recovery")?.length() ?: 0

    /** [code] is an unspent recovery code: it is spent (removed) in [o]; the caller saves. */
    fun spendRecovery(o: JSONObject, code: String): Boolean {
        val lock = o.optJSONObject("lock") ?: return false
        val a = lock.optJSONArray("recovery") ?: return false
        if (code.length != 8 || !code.all { it in '0'..'9' }) return false
        val rest = JSONArray(); var hit = false
        for (i in 0 until a.length()) {
            val e = a.optString(i); val salt = e.substringBefore(':')
            if (!hit && java.security.MessageDigest.isEqual(e.substringAfter(':').toByteArray(), hash(salt, code).toByteArray())) hit = true else rest.put(e)
        }
        if (hit) lock.put("recovery", rest)
        return hit
    }

    /** [spendRecovery] on the stored rules (called under [Rules]'s lock). */
    fun useRecovery(c: Context, code: String): Boolean {
        val o = RulesStore.load(c)
        if (!spendRecovery(o, code)) return false
        RulesStore.save(c, o); return true
    }
}
