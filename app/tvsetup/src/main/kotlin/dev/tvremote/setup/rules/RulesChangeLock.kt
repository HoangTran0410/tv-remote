package dev.tvremote.setup.rules

import org.json.JSONArray
import org.json.JSONObject

/** The actions on the lock: PIN, locked apps, kids mode, unlock grants, the Authenticator and recovery codes. False: not one of them. */
internal object RulesChangeLock {
    private fun lockOf(o: JSONObject): JSONObject = o.optJSONObject("lock") ?: JSONObject().put("apps", JSONArray()).also { o.put("lock", it) }

    fun apply(a: RuleAction): Boolean {
        val o = a.o; val d = a.d
        when (a.act) {
            "pin" -> {
                val pin = d.optString("pin")
                if (!RulesInput.PIN.matches(pin)) throw IllegalArgumentException("bad PIN")
                val salt = java.util.UUID.randomUUID().toString()
                o.put("lock", (o.optJSONObject("lock") ?: JSONObject().put("apps", JSONArray())).put("salt", salt).put("hash", RulesLock.hash(salt, pin)).put("len", pin.length))
            }
            "lock" -> {
                val pkg = d.optString("pkg")
                if (d.optBoolean("on")) a.ruled(pkg) else RulesInput.named(pkg)
                val lock = o.optJSONObject("lock")
                if (lock?.has("hash") != true) throw IllegalArgumentException("set a PIN first")
                val apps = RulesLock.locked(o).toMutableList().apply { remove(pkg); if (d.optBoolean("on")) add(pkg) }
                lock.put("apps", JSONArray(apps))
            }
            "kids" -> kids(o, d)
            "unlock" -> unlock(a)
            "totp" -> {
                val lock = lockOf(o)
                if (d.optBoolean("off")) { lock.remove("totp"); lock.remove("recovery") } else {
                    val secret = d.optString("secret").uppercase().filter { it != ' ' && it != '-' }
                    if (!Totp.validSecret(secret)) throw IllegalArgumentException("bad secret")
                    val client = d.optLong("client_now")
                    val drift = if (client > 0) a.now - client else a.driftMs                 // the phone makes the codes, so its clock is the one to match
                    if (!Totp.verify(secret, d.optString("code").trim(), a.now - drift)) throw CodeWrong(if (client > 0) (a.now - client) / 1000 else null)
                    lock.put("totp", secret)
                    d.put("recovery_out", RulesLock.newRecovery(lock))                        // shown once, in the answer
                }
            }
            "recovery_new" -> {
                val lock = o.optJSONObject("lock") ?: throw IllegalArgumentException("set a PIN first")
                d.put("recovery_out", RulesLock.newRecovery(lock))
            }
            else -> return false
        }
        return true
    }

    private fun kids(o: JSONObject, d: JSONObject) {
        val lock = lockOf(o)
        d.optString("mode").takeIf { it.isNotEmpty() }?.let { m ->
            if (m != "list" && m != "kids") throw IllegalArgumentException("bad mode")
            if (m == "kids" && !lock.has("hash") && !lock.has("totp")) throw IllegalArgumentException("set a PIN first")
            lock.put("mode", m)
        }
        d.optJSONArray("allow")?.let { a ->
            val list = (0 until minOf(a.length(), RulesInput.ALLOW_MAX)).map { a.optString(it) }.onEach { if (!RulesInput.PKG.matches(it)) throw IllegalArgumentException("bad package name") }.distinct()
            lock.put("allow", JSONArray(list))
        }
        d.optJSONObject("methods")?.let { m ->
            val have = lock.optJSONObject("methods") ?: JSONObject()
            if (m.has("ask")) have.put("ask", m.optBoolean("ask"))
            if (m.has("totp") && !m.optBoolean("totp")) { lock.remove("totp"); lock.remove("recovery") }   // off here, on only by a right code
            if (m.has("pin")) have.put("pin", m.optBoolean("pin"))
            // The PIN may be off (the parent's choice: a child who learns it must not beat the Authenticator), but only with a way
            // back that does not need the phone: the Authenticator on and recovery codes made (else "need_recovery"). Turning the
            // Authenticator off while the PIN is off puts the PIN back: there is never no way in.
            if (!have.optBoolean("pin", true) && !(m.has("totp") && !m.optBoolean("totp"))) {
                if (!RulesLock.totpOn(o) || RulesLock.recoveryLeft(o) == 0) throw IllegalArgumentException("need_recovery")
            } else if (m.has("totp") && !m.optBoolean("totp")) have.put("pin", true)
            lock.put("methods", have)
        }
    }

    private fun unlock(a: RuleAction) {
        val o = a.o; val now = a.now
        val pkg = a.d.optString("pkg")
        val until = if (a.d.optBoolean("today")) RulesTime.endOfDay(now) else if (a.minutes > 0) now + a.minutes * 60_000L else 0L
        if (pkg.isNotEmpty()) {
            if (!RulesInput.PKG.matches(pkg)) throw IllegalArgumentException("bad package name")
            val apps = JSONObject()
            o.optJSONObject("unlock_apps")?.let { old -> for (k in old.keys()) if (old.optLong(k) > now && k != pkg) apps.put(k, old.optLong(k)) }
            if (until > 0) apps.put(pkg, until)
            o.put("unlock_apps", apps)
        } else {
            o.put("unlock_until", until)
            if (until == 0L) o.put("unlock_apps", JSONObject())                       // "Lock now" takes every grant back
        }
    }
}
