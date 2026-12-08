package dev.tvremote.setup.rules

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Per-profile rules: the overlay, the write-back split, pruning (the parts that need no Context). */
class RulesProfileTest {
    private val now = 1_800_000_000_000L
    private fun d(s: String) = JSONObject(s)
    private val app = "com.netflix.ninja"

    /** What RulesChange.run does around Rules.apply, without the Context. */
    private fun change(raw: JSONObject, pid: String, action: String): JSONObject {
        val o = RulesProfile.effective(raw, pid)
        Rules.apply(o, d(action), now)
        return RulesProfile.merge(raw, pid, o)
    }

    @Test fun oldDataIsMainsAndNothingChanges() {
        val raw = d("""{"limits":{"$app":30},"sleep_at":5,"lock":{"apps":["a.b"],"hash":"x","salt":"s"}}""")
        val e = RulesProfile.effective(raw, RulesProfile.MAIN)
        assertEquals(raw.toString(), e.toString())
        assertEquals(30, e.getJSONObject("limits").getInt(app))
    }

    @Test fun mainChangeKeepsOtherProfiles() {
        val raw = d("""{"profiles":{"p2":{"limits":{"$app":10}}}}""")
        val out = change(raw, "p1", """{"do":"limit","pkg":"$app","minutes":60}""")
        assertEquals(60, out.getJSONObject("limits").getInt(app))
        assertEquals(10, out.getJSONObject("profiles").getJSONObject("p2").getJSONObject("limits").getInt(app))
    }

    @Test fun anotherProfilesChangeKeepsMainsOwnRules() {
        val raw = d("""{"limits":{"$app":30},"bedtime":{"on":true,"ranges":[{"from":"22:00","to":"06:00"}]},"sleep_at":7}""")
        val out = change(raw, "p2", """{"do":"limit","pkg":"x.y","minutes":25}""")
        assertEquals(30, out.getJSONObject("limits").getInt(app))                              // main's limit and bedtime are still main's
        assertTrue(RulesTime.bedtime(out).optBoolean("on"))
        assertEquals(25, out.getJSONObject("profiles").getJSONObject("p2").getJSONObject("limits").getInt("x.y"))
        assertEquals(7L, out.getLong("sleep_at"))
    }

    @Test fun anotherProfileHasOnlyItsOwnScopedRulesAndNothingIsInherited() {
        val raw = d("""{"limits":{"$app":30},"bedtime":{"on":true,"ranges":[{"from":"22:00","to":"06:00"}]},"sleep_at":7,"mic":true,
            "profiles":{"p2":{"limits":{"x.y":5}}}}""")
        val kid = RulesProfile.effective(raw, "p2")
        assertEquals(setOf("x.y"), kid.getJSONObject("limits").keys().asSequence().toSet())   // not main's 30-minute limit
        assertFalse(RulesTime.bedtime(kid).optBoolean("on"))                                   // main's bedtime is not inherited
        assertEquals(7L, kid.getLong("sleep_at"))                                              // shared
        assertTrue(kid.getBoolean("mic"))
        assertFalse(kid.has("profiles"))
        val adult = RulesProfile.effective(raw, "p1")
        assertTrue(RulesTime.bedtime(adult).optBoolean("on"))
    }

    @Test fun aProfileWithoutRulesIsNotLimited() {
        val raw = d("""{"limits":{"$app":30},"profiles":{"p3":{}}}""")
        assertTrue(RulesProfile.limited(RulesProfile.effective(raw, "p1")))
        assertFalse(RulesProfile.limited(RulesProfile.effective(raw, "p3")))
        assertFalse(RulesProfile.limited(RulesProfile.effective(raw, "nobody")))
    }

    @Test fun lockedAppsAreScopedButThePinIsShared() {
        var raw = change(JSONObject(), "p1", """{"do":"pin","pin":"2580"}""")
        raw = change(raw, "p2", """{"do":"lock","pkg":"$app","on":true}""")        // needs the shared PIN: the profile sees it
        assertEquals(listOf(app), Rules.locked(RulesProfile.effective(raw, "p2")))
        assertEquals(emptyList<String>(), Rules.locked(RulesProfile.effective(raw, "p1")))
        assertTrue(Rules.pinOk(RulesProfile.effective(raw, "p2"), "2580"))
        assertEquals(listOf(app), raw.getJSONObject("profiles").getJSONObject("p2").getJSONObject("lock").getJSONArray("apps").let { a -> listOf(a.getString(0)) })
        assertFalse(raw.getJSONObject("profiles").getJSONObject("p2").getJSONObject("lock").has("hash"))   // never copied into a profile
        raw = change(raw, "p2", """{"do":"pin","pin":"1357"}""")                      // a new PIN is the TV's: main sees it too
        assertTrue(Rules.pinOk(RulesProfile.effective(raw, "p1"), "1357"))
        assertEquals(listOf(app), Rules.locked(RulesProfile.effective(raw, "p2")))
    }

    @Test fun kidsModeAndItsAllowListBelongToTheProfile() {
        var raw = change(JSONObject(), "p1", """{"do":"pin","pin":"2580"}""")
        raw = change(raw, "p2", """{"do":"kids","mode":"kids","allow":["a.b"]}""")
        assertTrue(Rules.kidsMode(RulesProfile.effective(raw, "p2")))
        assertFalse(Rules.kidsMode(RulesProfile.effective(raw, "p1")))
        assertEquals(listOf("a.b"), Rules.allow(RulesProfile.effective(raw, "p2")))
        assertTrue(RulesProfile.limited(RulesProfile.effective(raw, "p2")))
    }

    @Test fun sharedKeysWrittenFromAProfileLandOnTop() {
        val raw = change(JSONObject(), "p2", """{"do":"sleep","minutes":10}""")
        assertTrue(raw.getLong("sleep_at") > 0)
        assertFalse(raw.has("profiles"))                                               // nothing scoped: no empty profile left
        val b = change(raw, "p2", """{"do":"bedtime","on":true,"from":"22:00","to":"06:00"}""")
        assertFalse(b.has("bedtime"))                                                  // main's bedtime untouched
        assertTrue(b.getJSONObject("profiles").getJSONObject("p2").has("bedtime"))
    }

    @Test fun takingTheLastRuleOutLeavesNoProfile() {
        var raw = change(JSONObject(), "p2", """{"do":"limit","pkg":"$app","minutes":20}""")
        assertTrue(raw.has("profiles"))
        raw = change(raw, "p2", """{"do":"limit","pkg":"$app","minutes":0}""")
        assertFalse(RulesProfile.limited(RulesProfile.effective(raw, "p2")))
    }

    @Test fun deletedProfilesLoseTheirRules() {
        val raw = d("""{"limits":{"$app":1},"profiles":{"p2":{"limits":{"a.b":1}},"p3":{"limits":{"c.d":1}}}}""")
        assertTrue(RulesProfile.prune(raw, setOf("p1", "p2")))
        assertEquals(setOf("p2"), raw.getJSONObject("profiles").keys().asSequence().toSet())
        assertTrue(RulesProfile.prune(raw, setOf("p1")))
        assertFalse(raw.has("profiles"))
        assertEquals(1, raw.getJSONObject("limits").getInt(app))                       // main is never pruned
        assertFalse(RulesProfile.prune(raw, setOf("p1")))
    }
}
