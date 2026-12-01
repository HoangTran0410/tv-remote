package dev.tvremote.core

import dev.tvremote.core.remote.Atv
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The TV's text field over the Android TV Remote protocol (Atv.ime / type): messages are fed in as the TV would send them and what
 * would go on the wire is read back. Field numbers: tronikos/androidtvremote2's remotemessage.proto.
 */
class AtvFieldTest {
    private val sent = ArrayList<ByteArray>()
    private var now = 1_000_000L
    private val atv = Atv(java.nio.file.Files.createTempDirectory("atv").toFile(), "10.0.0.2").also { a ->
        a.tap = { sent.add(it) }
        a.clock = { now }
        a.later = { _, what -> held.add(what) }
    }
    private val held = ArrayList<() -> Unit>()

    private fun feed(b: ByteArray) = atv.ime(Atv.Pb.read(b))
    private fun status(counter: Long, text: String, label: String = "") =
        Atv.Pb().int(1, counter).str(2, text).int(3, text.length.toLong()).int(4, text.length.toLong()).str(6, label).bytes()
    private fun show(counter: Long, text: String, label: String = "") = feed(Atv.Pb().msg(22, Atv.Pb().msg(2, status(counter, text, label)).bytes()).bytes())
    private fun inject(pkg: String, ime: Long, st: ByteArray? = null) =
        feed(Atv.Pb().msg(20, Atv.Pb().msg(1, Atv.Pb().int(1, ime).str(12, pkg).bytes()).also { if (st != null) it.msg(2, st) }.bytes()).bytes())
    private fun batch(ime: Long, field: Long) = feed(Atv.Pb().msg(21, Atv.Pb().int(1, ime).int(2, field).bytes()).bytes())

    /** (ime counter, field counter, value, caret) of a text message that was sent, or null for anything else. */
    private fun edit(b: ByteArray): List<Any>? {
        val m = Atv.Pb.read(b)
        val e = m[21]?.firstOrNull() as? ByteArray ?: return null
        val p = Atv.Pb.read(e)
        val first = Atv.Pb.read(p[3]?.firstOrNull() as? ByteArray ?: return null)
        val info = Atv.Pb.read(first[2]?.firstOrNull() as? ByteArray ?: return null)   // an in-place edit has no value here
        return listOf(p[1]?.firstOrNull() ?: 0L, p[2]?.firstOrNull() ?: 0L, ((info[3]?.firstOrNull() as? ByteArray) ?: ByteArray(0)).toString(Charsets.UTF_8), info[1]?.firstOrNull() ?: 0L)
    }
    private fun keyOf(b: ByteArray): Long? = (Atv.Pb.read(b)[10]?.firstOrNull() as? ByteArray)?.let { Atv.Pb.read(it)[1]?.firstOrNull() as? Long }
    private fun texts() = sent.mapNotNull { edit(it) }.map { it[2] as String }
    private fun keys() = sent.mapNotNull { keyOf(it) }

    @Test fun aFieldShownWithItsTextAndLabel() {
        assertFalse(atv.hasField)
        show(7, "hello", "Search")
        assertTrue(atv.hasField)
        assertEquals("hello", atv.currentField!!.text)
        assertEquals("Search", atv.currentField!!.label)
    }

    @Test fun anEditIsBackspacesThenAnInsertWithTheTvsCounters() {
        inject("com.app", 5, status(9, "ab"))
        show(9, "ab")
        atv.type(1, "xyz", false)                                   // "ab" minus one, plus "xyz"
        val e = sent.mapNotNull { edit(it) }.single()
        assertEquals(listOf<Any>(5L, 9L, "xyz", 3L), e)             // the TV inserts at its caret (a BRAVIA, measured)
        assertEquals(listOf(67L), keys())
        assertTrue(sent.indexOfFirst { keyOf(it) != null } < sent.indexOfFirst { edit(it) != null })
        assertEquals("axyz", atv.currentField!!.text)
    }

    @Test fun accentsAndLettersGoTheSameWay() {
        show(1, "")
        atv.type(0, "phở", false)
        atv.type(0, " bò", false)
        assertEquals(listOf("phở", " bò"), texts())
        assertEquals("phở bò", atv.currentField!!.text)
        assertTrue(keys().isEmpty())
    }

    @Test fun deletingIsBackspaceKeys() {
        show(1, "a")
        atv.type(1, "", false)
        assertTrue(texts().isEmpty())
        assertEquals(listOf(67L), keys())
        assertEquals("", atv.currentField!!.text)
    }

    @Test fun deletingMoreThanThereIsStopsAtEmpty() {
        show(1, "ab")
        atv.type(9, "", false)
        assertEquals(2, keys().size)                                // the TV said it holds two: two are enough
        assertEquals("", atv.currentField!!.text)
    }

    @Test fun anEmojiIsOneCharacterToDelete() {
        show(1, "a😀")
        atv.type(1, "", false)
        assertEquals(listOf(67L), keys())
        assertEquals("a", atv.currentField!!.text)
    }

    @Test fun enterSubmitsAndTheFieldIsForgotten() {
        show(1, "tv")
        atv.type(0, "", true)
        assertEquals(listOf(66L), keys())
        assertTrue(texts().isEmpty())                               // nothing typed: nothing inserted
        assertFalse(atv.hasField)
    }

    @Test fun typingThenEnterReplacesFirst() {
        show(1, "")
        atv.type(0, "abc", true)
        assertEquals(listOf("abc"), texts())
        assertEquals(listOf(66L), keys())
        assertTrue(sent.indexOfFirst { edit(it) != null } < sent.indexOfFirst { keyOf(it) != null })
    }

    @Test fun noFieldFallsBackToKeys() {
        atv.type(2, "ab", true)
        assertEquals(listOf(67L, 67L, 29L, 30L, 66L), keys())
        assertTrue(texts().isEmpty())
    }

    @Test fun noFieldAccentsStillGoThroughTheKeyboardService() {
        atv.type(0, "ở", false)
        assertEquals(listOf("ở"), texts())
    }

    @Test fun anAppChangeForgetsTheField() {
        inject("com.a", 1)
        show(1, "x")
        assertTrue(atv.hasField)
        inject("com.a", 1)                                          // the same app again: nothing changes
        assertTrue(atv.hasField)
        inject("com.b", 2)
        assertFalse(atv.hasField)
    }

    @Test fun backAndHomeForgetTheField() {
        show(1, "x"); atv.key(4, Atv.SHORT); assertFalse(atv.hasField)
        show(1, "x"); atv.key(3, Atv.SHORT); assertFalse(atv.hasField)
        show(1, "x"); atv.key(19, Atv.SHORT); assertTrue(atv.hasField)   // an arrow does not
    }

    @Test fun theTvsEchoOfOurEditDoesNotUndoNewerTyping() {
        show(1, "")
        atv.type(0, "a", false)
        atv.type(0, "b", false)                                     // "ab"
        show(1, "a")                                                // the echo of the first edit, late
        assertEquals("ab", atv.currentField!!.text)
        now += 5000
        show(1, "ab!")                                              // the person typed on the TV itself, later
        assertEquals("ab!", atv.currentField!!.text)
    }

    @Test fun theTvChangingItsTextTellsTheScreen() {
        var calls = 0
        atv.onField = { calls++ }
        show(1, "a")
        show(1, "a")                                                // the same: no new call
        now += 5000
        show(1, "b")
        assertEquals(2, calls)
        assertEquals("b", atv.currentField!!.text)
    }

    @Test fun aTvThatOnlySendsBatchEditHasAFieldWithNoText() {
        batch(3, 4)
        assertTrue(atv.hasField)
        assertEquals("", atv.currentField!!.text)
        atv.type(0, "hi", false)
        assertEquals(listOf<Any>(3L, 4L, "hi", 2L), sent.mapNotNull { edit(it) }.single())
    }

    @Test fun aFieldsTextSaidBeforeItsFocusIsKept() {                 // on connecting, a field already filled (#31)
        inject("com.app", 5, status(9, "already", "Search"))
        assertFalse(atv.hasField)
        batch(5, 9)
        assertEquals("already", atv.currentField!!.text)
        assertEquals("Search", atv.currentField!!.label)
    }

    @Test fun aTextFromAnEarlierFieldIsNotCarriedOver() {
        show(9, "old")
        batch(0, 0)                                                 // the focus left
        batch(5, 10)
        assertEquals("", atv.currentField!!.text)
    }

    @Test fun theKeyInjectCounterBeatsTheBatchEditOne() {
        inject("com.a", 8)
        batch(3, 4)
        atv.type(0, "x", false)
        assertEquals(listOf<Any>(8L, 4L, "x", 1L), sent.mapNotNull { edit(it) }.single())
    }

    @Test fun aBatchEditsZeroFieldCounterDoesNotBeatTheStatusOne() {
        inject("com.android.vending", 1, status(55, "", "Search"))   // a BRAVIA, measured: then {1:1, 2:0}
        batch(1, 0)
        atv.type(0, "kodi", false)
        assertEquals(listOf<Any>(1L, 55L, "kodi", 4L), sent.mapNotNull { edit(it) }.single())
    }

    @Test fun theFocusLeavingTheFieldForgetsIt() {
        inject("com.android.vending", 1, status(58, "", "Search"))
        batch(1, 0)
        assertTrue(atv.hasField)
        batch(0, 0)                                                 // a BRAVIA, measured, as the Play Store moved to its result
        assertFalse(atv.hasField)
        batch(0, 0)
        assertFalse(atv.hasField)
    }

    @Test fun noEnterOnceTheFocusLeft() {
        show(1, "")
        atv.tap = { b -> if (keyOf(b) == null) { sent.add(b); batch(0, 0) } else sent.add(b) }   // the app leaves the field on the text
        atv.type(0, "vlc", true)
        assertEquals(listOf("vlc"), texts())
        assertTrue(keys().isEmpty())                                // "Install" would have taken it
        assertFalse(atv.hasField)
    }

    @Test fun replaceIsBackspacesForAllThenTheText() {
        show(1, "ab😀")
        atv.replace("x")
        assertEquals(listOf(67L, 67L, 67L), keys())
        assertEquals(listOf("x"), texts())
        assertEquals("x", atv.currentField!!.text)
    }

    @Test fun aMissingFieldCounterIsKeptNotZeroed() {
        show(6, "a")
        show(0, "b")                                                // counter 0 = not said
        now += 5000
        atv.type(0, "c", false)
        assertEquals(6L, sent.mapNotNull { edit(it) }.single()[1])
    }

    @Test fun nothingTypedNothingSent() {
        show(1, "a")
        atv.type(0, "", false)
        atv.text("")
        assertTrue(sent.isEmpty())
        assertNull(atv.currentField?.takeIf { it.text != "a" })
    }

    @Test fun aBackspaceTakesAWholeEmoji() {
        fun from(t: String) = Atv.backspaceFrom(t, t.length)
        assertEquals(1, from("a👍🏽"))                                // skin tone
        assertEquals(1, from("a👨‍👩‍👧"))                                // a ZWJ family
        assertEquals(1, from("a🇻🇳"))                                  // a flag
        assertEquals(5, from("a🇻🇳🇫🇷"))                                // the second flag only
        assertEquals(1, from("a1️⃣"))                                  // a keycap
        assertEquals(1, from("a❤️"))                                   // a variation selector
        assertEquals(2, from("ae\u0301"))                             // a combining accent goes alone
        assertEquals(0, from(""))
    }

    @Test fun deletingAnEmojiWithItsSkinToneIsOneBackspace() {
        show(1, "hi👍🏽")
        atv.type(2, "", false)                                      // the clients count code points
        assertEquals(listOf(67L), keys())
        assertEquals("hi", atv.currentField!!.text)
    }

    @Test fun deletingOnlyTheSkinToneTypesTheEmojiBack() {
        show(1, "hi👍🏽")
        atv.type(1, "", false)
        assertEquals(listOf(67L), keys())
        assertEquals(listOf("👍"), texts())
        assertEquals("hi👍", atv.currentField!!.text)
    }

    @Test fun aLateReportOfTheSubmittedTextDoesNotBringTheFieldBack() {
        show(1, "")
        atv.type(0, "kodi", false)
        atv.type(0, "", true)
        assertFalse(atv.hasField)
        show(2, "kodi")                                             // the TV's report of the insert, after Enter
        assertFalse(atv.hasField)
        now += 5000
        show(3, "kodi")                                             // the keyboard really back on that field, later
        assertTrue(atv.hasField)
    }

    @Test fun anInsertTheTvDroppedIsSentAgainNotTakenFromIt() {
        show(1, "a")
        atv.type(0, "b", false)                                     // we expect "ab"
        show(2, "a")                                                // the TV dropped the insert, and says nothing more
        assertEquals("ab", atv.currentField!!.text)                 // held back as our echo for now
        now += 2000
        held.toList().forEach { it() }
        assertEquals("ab", atv.currentField!!.text)                 // the box is what the person typed: the TV is brought to it
        assertEquals(listOf("b", "b"), texts())
    }

    @Test fun aNewerEditCancelsTheLookAgain() {
        show(1, "a")
        atv.type(0, "b", false)
        show(2, "a")
        now += 500
        atv.type(0, "c", false)                                     // typed since: that report is old news
        now += 2000
        held.toList().forEach { it() }
        assertEquals("abc", atv.currentField!!.text)
    }

    /** A TV on the wire: applies Backspaces and inserts (at its end) to its field and says what it reads after each; [drop] says which to lose. */
    private fun fakeTv(start: String, drop: (n: Int, what: String) -> Boolean = { _, _ -> false }) {
        var text = start
        var counter = 100L
        var n = 0
        show(counter, text)
        atv.tap = { b ->
            sent.add(b)
            val k = keyOf(b)
            val e = edit(b)
            if (k == 67L || e != null) {
                val what = if (k == 67L) "⌫" else e!![2] as String
                if (!drop(n++, what)) {
                    text = if (k == 67L) text.dropLast(1) else text + what
                    show(++counter, text)
                }
            }
        }
    }

    @Test fun aLongTextEditedAtItsStartReadsTheSameOnTheTv() {
        fakeTv("https://m3upt.com/iptv/list.m3u?k=1")
        atv.type(35, "Https://m3upt.com/iptv/list.m3u?k=1", false)  // the first letter changed: the rest goes again (the caret is at the end)
        assertEquals("Https://m3upt.com/iptv/list.m3u?k=1", atv.currentField!!.text)
        assertEquals(35, keys().size)
        assertEquals(listOf("Https://m3upt.com/iptv/list.m3u?k=1"), texts())
    }

    @Test fun whatTheTvDroppedIsSentAgainFromWhatItSays() {
        var lost = 0
        fakeTv("https://m3u") { _, what -> what == "⌫" && lost++ in listOf(3, 7) }   // two Backspaces lost on the way (#31)
        atv.type(11, "Https://m3u", false)
        assertEquals("Https://m3u", atv.currentField!!.text)
        assertEquals(listOf("Https://m3u"), texts())                 // inserted once, when the field was empty
        assertEquals(13, keys().size)
    }

    @Test fun aDroppedInsertIsSentAgain() {
        var first = true
        fakeTv("ab") { _, what -> what != "⌫" && first.also { first = false } }   // lost without a word
        atv.type(0, "c", false)
        assertEquals(listOf("c"), texts())
        now += 2000
        held.toList().forEach { it() }                               // a moment later: the TV still says "ab"
        assertEquals(listOf("c", "c"), texts())
        assertEquals("abc", atv.currentField!!.text)
    }

    @Test fun aTvThatKeepsItsOwnTextHasItsWay() {
        fakeTv("ab") { _, _ -> false }
        atv.tap = { b -> sent.add(b); if (edit(b) != null) show(200L + sent.size, "ab") }   // says "ab" whatever comes
        atv.type(0, "c", false)
        assertEquals(3, texts().size)                                // tried three times, never forever
        assertEquals("ab", atv.currentField!!.text)
    }

    /**
     * "Edit text in place" off: what goes on the wire is byte for byte what it was before the option existed (recorded on
     * 9e7a9dbd's Atv.kt): a mid-text edit, live letters, a paste, accents, a replace, Enter, then no field at all.
     */
    @Test fun withInPlaceOffTheWireIsAsBefore() {
        assertFalse(atv.inPlace)
        inject("com.app", 7, status(40, "", "Search"))
        fakeTv("https://m3u.com")
        atv.type(14, "Https://m3u.com", false)                      // a mid-text edit: the tail typed again
        atv.type(0, "x", false)                                     // a live letter
        atv.type(0, "pasted text", false)                           // a pasted selection
        atv.type(0, "phở", false)
        atv.replace("kodi")
        atv.type(0, "", true)
        atv.tap = { sent.add(it) }
        atv.type(2, "ab", true)                                     // no field: keys
        atv.type(0, "ở", false)
        assertEquals(OFF_WIRE, sent.joinToString("") { b -> b.joinToString("") { "%02x".format(it) } + "|" })
    }

    // ---------------------------------------------------------------- "Edit text in place" on (#31)

    /** (field id, counter, select start, select end, replace start, end, text) of an in-place edit, or null. */
    private fun inPlaceOf(b: ByteArray): List<Any>? {
        val e = Atv.Pb.read(b)[21]?.firstOrNull() as? ByteArray ?: return null
        val p = Atv.Pb.read(e)
        val edits = p[3]?.map { Atv.Pb.read(it as ByteArray) } ?: return null
        val sel = edits.firstOrNull()?.get(1)?.firstOrNull() as? ByteArray ?: return null
        val rep = edits.getOrNull(1)?.get(2)?.firstOrNull() as? ByteArray ?: return null
        val s = Atv.Pb.read(sel); val r = Atv.Pb.read(rep)
        fun n(m: Map<Int, List<Any>>, f: Int) = m[f]?.firstOrNull() as? Long ?: 0L
        return listOf(n(p, 1), n(p, 2), n(s, 2), n(s, 3), n(r, 1), n(r, 2), ((r[3]?.firstOrNull() as? ByteArray) ?: ByteArray(0)).toString(Charsets.UTF_8))
    }
    private fun inPlaces() = sent.mapNotNull { inPlaceOf(it) }

    /**
     * A TV that applies edits in place ([appends] false: the reporter's Android 14 box) or appends whatever comes (true: a
     * BRAVIA), dropping an edit with an old counter; it says its text and a new counter after each, as msg 22 does.
     */
    private fun placeTv(start: String, appends: Boolean = false, field: Long = 7) {
        var text = start
        var counter = 40L
        atv.inPlace = true
        inject("com.app", field, status(counter, text, "Search"))
        show(counter, text, "Search")
        atv.tap = { b ->
            sent.add(b)
            val k = keyOf(b)
            val p = inPlaceOf(b)
            val e = if (p == null) edit(b) else null
            when {
                k == 67L -> { text = text.dropLast(1); show(++counter, text) }
                p != null && p[1] == counter -> {
                    val (s, end) = (p[4] as Long).toInt() to (p[5] as Long).toInt()
                    text = if (appends) text + p[6] else text.substring(0, s) + p[6] + text.substring(end)
                    show(++counter, text)
                }
                e != null && e[1] == counter -> { text += e[2]; show(++counter, text) }
            }
        }
    }

    @Test fun theSpanIsWhatChangedBetweenTheCommonStartAndEnd() {
        assertEquals(Atv.Span(0, 1, "H"), Atv.span("https://m3u", "Https://m3u"))
        assertEquals(Atv.Span(2, 2, "X"), Atv.span("abc", "abXc"))
        assertEquals(Atv.Span(1, 2, ""), Atv.span("abc", "ac"))
        assertEquals(Atv.Span(2, 2, "a"), Atv.span("aa", "aaa"))       // start and end never overlap
        assertEquals(Atv.Span(1, 3, "😁"), Atv.span("a😀b", "a😁b"))    // never half an emoji
        assertEquals(Atv.Span(0, 0, "pasted "), Atv.span("text", "pasted text"))
    }

    @Test fun anInPlaceEditIsSelectThenReplaceWithTheFieldIdAndCounter() {
        val hex = Atv.inPlaceEdit(7, 41, Atv.Span(0, 1, "H")).joinToString("") { "%02x".format(it) }
        assertEquals("aa0117" + "0807" + "1029" + "1a06" + "0a0410001801" + "1a09" + "120708001001" + "1a0148", hex)
    }

    @Test fun inPlaceALongTextEditedAtItsStartIsOneEdit() {
        placeTv("https://m3upt.com/iptv/list.m3u?k=1")
        atv.type(35, "Https://m3upt.com/iptv/list.m3u?k=1", false)  // what the clients send: the tail from the first change
        assertEquals(listOf<Any>(7L, 40L, 0L, 1L, 0L, 1L, "H"), inPlaces().single())
        assertTrue(keys().isEmpty())
        assertTrue(texts().isEmpty())
        assertEquals("Https://m3upt.com/iptv/list.m3u?k=1", atv.currentField!!.text)
    }

    @Test fun inPlaceAPastedSelectionIsOneReplaceEdit() {
        placeTv("hello world")
        atv.type(5, "big world", false)                             // "big " pasted before "world": the tail, as the clients send it
        assertEquals(listOf<Any>(7L, 40L, 6L, 6L, 6L, 6L, "big "), inPlaces().single())
        assertTrue(keys().isEmpty())
        assertEquals("hello big world", atv.currentField!!.text)
    }

    @Test fun inPlaceTheCounterFollowsEveryReportOursToo() {
        placeTv("ab")
        atv.type(0, "c", false)
        atv.type(0, "d", false)
        assertEquals(listOf(40L, 41L), inPlaces().map { it[1] })     // the TV's echo of the first gave the second its counter
        show(0, "abcd")                                             // a counter of 0 (left out on the wire) is taken too
        now += 5000
        atv.type(0, "e", false)
        assertEquals(0L, inPlaces().last()[1])
    }

    @Test fun inPlaceNotConfirmedFallsBackToBackspacesForThatField() {
        placeTv("https://m3u", appends = true)                      // a BRAVIA: the replace lands at the end
        atv.type(11, "Https://m3u", false)
        assertEquals(1, inPlaces().size)
        assertEquals("Https://m3u", atv.currentField!!.text)
        assertTrue(keys().isNotEmpty())                             // Backspaces took the stray "H" and the rest, typed again
        val before = inPlaces().size
        atv.type(0, "x", false)
        assertEquals(before, inPlaces().size)                       // the same field: no second try
        assertEquals(listOf("x"), texts().takeLast(1))
        atv.key(4, Atv.SHORT)                                       // the field goes; the next one gets its own try
        show(90, "q")
        atv.tap = { sent.add(it) }
        atv.type(0, "r", false)
        assertEquals(before + 1, inPlaces().size)
    }

    @Test fun inPlaceWithNoFieldIsKeysAsToday() {
        atv.inPlace = true
        atv.type(2, "ab", true)
        assertEquals(listOf(67L, 67L, 29L, 30L, 66L), keys())
        assertTrue(inPlaces().isEmpty())
    }

    @Test fun inPlaceWithoutTheFieldsIdIsTodaysInsert() {
        atv.inPlace = true
        show(5, "ab")                                               // msg 22 only: no EditorInfo, no field id
        atv.type(0, "c", false)
        assertTrue(inPlaces().isEmpty())
        assertEquals(listOf("c"), texts())
    }

    @Test fun enterGoesOnceTheFieldReadsRight() {
        fakeTv("ab")
        atv.type(0, "c", true)
        val enter = sent.indexOfFirst { keyOf(it) == 66L }
        assertTrue(enter > sent.indexOfFirst { edit(it) != null })
        assertNull(atv.currentField)
    }

    private companion object {
        /** Each message, in hex, and how many times in a row (520408431003 = Backspace, aa01... = an insert). */
        val OFF_WIRE = listOf(
            "520408431003" to 14,
            "aa011f080710721a1908011215080f100f1a0f48747470733a2f2f6d33752e636f6d" to 1,
            "aa0111080710731a0b08011207080110011a0178" to 1,
            "aa011b080710741a1508011211080b100b1a0b7061737465642074657874" to 1,
            "aa0115080710751a0f0801120b080310031a057068e1bb9f" to 1,
            "520408431003" to 31,
            "aa011508071095011a0e0801120a080410041a046b6f6469" to 1,
            "520408421003" to 1,
            "520408431003" to 2,
            "5204081d1003" to 1,
            "5204081e1003" to 1,
            "520408421003" to 1,
            "aa011408071096011a0d08011209080110011a03e1bb9f" to 1,
        ).joinToString("") { (m, n) -> "$m|".repeat(n) }
    }
}
