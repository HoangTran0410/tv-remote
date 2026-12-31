package dev.tvremote.core

import java.net.ServerSocket
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

/** The reply thread of the support worker: asked with the newest code and key, a 403 forgets them, an unreachable worker is just null. */
class SupportThreadTest {
    private val mem = HashMap<String, String>()
    private var status = 200
    private var reply = """{"now":1,"msgs":[{"id":3,"who":"us","text":"try <b>this</b>","at":2}]}"""
    private val bodies = ArrayList<String>()
    private lateinit var server: ServerSocket
    private var oldUrl = ""

    private val store = object : Census.Store {
        override fun get(key: String) = mem[key]
        override fun put(key: String, value: String) { mem[key] = value }
    }
    private fun relay() = SupportRelay("setup", "1", "m", store, { "" }, { 200 to "" })

    @Before fun setUp() {
        server = ServerSocket(0, 5, java.net.InetAddress.getByName("127.0.0.1"))
        val srv = server
        Thread {                                                      // a tiny HTTP/1.0 answer: read the head and the body, reply, close
            try { while (true) srv.accept().use { s ->
                val inp = s.getInputStream().buffered(); var len = 0; var line: String
                while (true) { line = readLine(inp); if (line.isEmpty()) break; if (line.lowercase().startsWith("content-length:")) len = line.substringAfter(':').trim().toInt() }
                bodies.add(String(inp.readNBytes(len), Charsets.UTF_8))
                val b = if (status == 200) reply.toByteArray() else ByteArray(0)
                s.getOutputStream().write(("HTTP/1.0 $status X\r\nContent-Length: ${b.size}\r\nConnection: close\r\n\r\n").toByteArray() + b)
            } } catch (e: Exception) { }
        }.apply { isDaemon = true }.start()
        oldUrl = Census.url
        Census.url = "http://127.0.0.1:${server.localPort}"
    }

    private fun readLine(i: java.io.InputStream): String {
        val sb = StringBuilder(); while (true) { val c = i.read(); if (c < 0 || c == '\n'.code) break; if (c != '\r'.code) sb.append(c.toChar()) }; return sb.toString()
    }

    @After fun tearDown() { server.close(); Census.url = oldUrl }

    @Test fun noCodeAsksNothing() {
        assertNull(relay().thread(0)); assertNull(relay().pageUrl()); assertEquals(0, bodies.size)
    }

    @Test fun asksWithNewestCodeAndAfter() {
        mem["code"] = "12345678"; mem["key"] = "abc"
        val r = relay().thread(2)!!
        assertEquals("us", r.getJSONArray("msgs").getJSONObject(0).getString("who"))
        val sent = org.json.JSONObject(bodies[0])
        assertEquals("12345678", sent.getString("code")); assertEquals("abc", sent.getString("key")); assertEquals(2, sent.getInt("after"))
        assertEquals("https://tvremote.pages.dev/support#12345678.abc", relay().pageUrl())
    }

    @Test fun forbiddenForgetsCodeAndKey() {
        mem["code"] = "12345678"; mem["key"] = "abc"; status = 403
        assertEquals(403, relay().thread(0)!!.optInt("error"))
        assertEquals("", mem["code"]); assertEquals("", mem["key"])
        assertNull(relay().pageUrl()); assertNull(relay().thread(0))
    }

    @Test fun serverErrorKeepsTheCode() {
        mem["code"] = "12345678"; mem["key"] = "abc"; status = 500
        assertNull(relay().thread(0)); assertEquals("12345678", mem["code"])
    }

    @Test fun unreachableIsNull() {
        mem["code"] = "12345678"; mem["key"] = "abc"; server.close()
        assertNull(relay().thread(0)); assertEquals("12345678", mem["code"])
    }

    // ---- the inbox over it, the same in the three apps ----

    private fun inbox() = SupportInbox(relay(), store)

    @Test fun inboxAsksNothingWithoutACode() { assertEquals(false, inbox().check()); assertEquals(0, bodies.size) }

    @Test fun aReplyIsToldOnceAndUnreadUntilRead() {
        mem["code"] = "12345678"; mem["key"] = "abc"
        assertEquals(true, inbox().check())
        assertEquals("try <b>this</b>", inbox().unread()!!.getString("text"))   // text stays text
        assertEquals(3, inbox().news()!!.getInt("id")); assertNull(inbox().news())   // a new instance = a restart: not told twice
        inbox().markRead(); assertNull(inbox().unread())
        inbox().check(); assertEquals(3, org.json.JSONObject(bodies.last()).getInt("after")); assertEquals(1, inbox().msgs().length())
    }

    @Test fun aReplyReadOnTheScreenIsNoNews() {
        mem["code"] = "12345678"; mem["key"] = "abc"
        inbox().check(); inbox().markRead(3); assertNull(inbox().news())
        inbox().markRead(1); assertNull(inbox().unread())             // an older page's "read" never goes back
    }

    @Test fun aReplyThatCameWhileWritingStaysUnread() {
        mem["code"] = "12345678"; mem["key"] = "abc"
        inbox().check(); inbox().markRead()
        reply = """{"now":1,"id":5,"msgs":[{"id":4,"who":"us","text":"also","at":3},{"id":5,"who":"tv","text":"ok","at":4}]}"""
        assertEquals("", inbox().say("  ok "))
        assertEquals("ok", org.json.JSONObject(bodies[1]).getString("text"))
        assertEquals(4, inbox().unread()!!.getInt("id")); assertEquals(3, inbox().msgs().length())
    }

    @Test fun sayingSaysWhyItFailed() {
        mem["code"] = "12345678"; mem["key"] = "abc"
        status = 429; assertEquals("refused", inbox().say("x"))
        server.close(); assertEquals("no_net", inbox().say("x")); assertEquals("12345678", mem["code"])
    }

    @Test fun aThreadThatIsGoneEndsTheAsking() {
        mem["code"] = "12345678"; mem["key"] = "abc"; inbox().check(); status = 403
        assertEquals(false, inbox().check()); assertEquals(0, inbox().msgs().length()); assertEquals(false, inbox().on())
    }

    @Test fun mergeKeepsOldAndAddsOnlyHigherIds() {
        fun m(id: Int, who: String, text: String = "t") = org.json.JSONObject().put("id", id).put("who", who).put("text", text).put("at", 1L)
        val got = SupportInbox.merge(org.json.JSONArray().put(m(1, "tv")).put(m(2, "us")), org.json.JSONArray().put(m(2, "us", "again")).put(m(3, "us")))
        assertEquals(3, got.length()); assertEquals("t", got.getJSONObject(1).getString("text"))
        assertEquals(3, SupportInbox.lastUs(got, 2)!!.getInt("id")); assertNull(SupportInbox.lastUs(got, 3))
    }
}
