package dev.tvremote.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.json.JSONObject

class ProfileLimitsTest {
    @Test fun answerReadsLimitedAndOnly() {
        val a = ProfileLimits.parse("""{"limited":{"p1":false,"p2":true},"only":{"p2":["a.b","c.d"],"p1":null}}""")!!
        assertEquals(setOf("p2"), a.limited)
        assertEquals(setOf("a.b", "c.d"), a.only["p2"]); assertNull(a.only["p1"])        // null = no list: its own grid
    }

    @Test fun noAnswerIsNothingLimited() {
        assertNull(ProfileLimits.parse(null)); assertNull(ProfileLimits.parse("not json"))
        val e = ProfileLimits.parse("{}")!!
        assertTrue(e.limited.isEmpty()); assertTrue(e.only.isEmpty())
        assertFalse(ProfileLimits.parse("""{"limited":{"p1":"x"}}""")!!.limited.contains("p1"))
    }

    @Test fun bodyNamesTheProfileOnAndTheList() {
        val c = JSONObject("""{"profile":"p2","profiles":[{"id":"p1","name":"Adults","conf":{}},{"id":"p2","name":"Kids","conf":{}}]}""")
        val o = JSONObject(ProfileLimits.body(c))
        assertEquals("p2", o.getString("active")); assertEquals(2, o.getJSONArray("list").length())
        assertEquals("Kids", o.getJSONArray("list").getJSONObject(1).getString("name"))
    }
}
