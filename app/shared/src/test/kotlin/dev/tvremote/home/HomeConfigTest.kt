package dev.tvremote.home

import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** What the phone or computer sends TV Home is cleaned the same way on both sides: nothing out of range is ever kept. */
class HomeConfigTest {
    init {   // the ready-made themes are the site's list (TV Home sets them at start): the shipped file, as the apply tests below need them
        HomeConfig.ready = HomeConfig.parseReady(generateSequence(java.io.File("").absoluteFile) { it.parentFile }.map { java.io.File(it, "docs/home/themes.json") }.first { it.isFile }.readText(), "99.0.0")
    }
    private fun dock(c: JSONObject) = c.getJSONArray("dock").let { a -> List(a.length()) { a.getString(it) } }
    private fun hidden(c: JSONObject) = c.getJSONArray("hidden").let { a -> List(a.length()) { a.getString(it) } }

    @Test fun screensaverPhotosDefaultOffAndOnlyKnownModes() {
        assertEquals("", HomeConfig.clean(JSONObject()).getString("dphoto"))
        assertEquals(true, HomeConfig.clean(JSONObject()).getBoolean("dpclock"))
        assertEquals("usb", HomeConfig.clean(JSONObject().put("dphoto", "usb")).getString("dphoto"))
        assertEquals("", HomeConfig.clean(JSONObject().put("dphoto", "/etc")).getString("dphoto"))
    }

    @Test fun darkHoursWrapMidnightAndDefaultOff() {
        fun cl(v: String) = HomeConfig.clean(JSONObject().put("ddark", v)).getString("ddark")
        assertEquals("", HomeConfig.clean(JSONObject()).getString("ddark"))
        assertEquals("", cl("5-9x")); assertEquals("", cl("junk")); assertEquals("", cl("24:00-06:00")); assertEquals("", cl("22:15-06:00"))
        assertEquals("", cl("22:00-22:00")); assertEquals("", cl("6-6"))                  // start == end = off
        assertEquals("22:00-06:00", cl("22-6")); assertEquals("23:00-06:00", cl("23-6")) // the older hours format
        assertEquals("23:30-05:30", cl("23:30-05:30")); assertEquals("13:00-15:00", cl("13:00-15:00"))
        fun at(v: String, h: Int, m: Int) = HomeConfig.darkAt(v, h * 60 + m)
        assertEquals(false, at("", 3, 0)); assertEquals(false, at("junk", 3, 0)); assertEquals(false, at("22:00-22:00", 22, 0))
        assertEquals(true, at("22:00-06:00", 22, 0)); assertEquals(false, at("22:00-06:00", 21, 59))   // wraps midnight, start in
        assertEquals(true, at("22:00-06:00", 23, 59)); assertEquals(true, at("22:00-06:00", 0, 0))
        assertEquals(true, at("22:00-06:00", 5, 59)); assertEquals(false, at("22:00-06:00", 6, 0))       // end out
        assertEquals(true, at("22-6", 3, 0)); assertEquals(false, at("22-6", 12, 0))                      // the older format
        assertEquals(false, at("13:00-15:00", 12, 59)); assertEquals(true, at("13:00-15:00", 13, 0))     // same-day range
        assertEquals(true, at("13:00-15:00", 14, 59)); assertEquals(false, at("13:00-15:00", 15, 0))
        assertEquals(true, at("23:30-00:30", 0, 29)); assertEquals(false, at("23:30-00:30", 23, 29)); assertEquals(false, at("23:30-00:30", 0, 30))
    }

    @Test fun centerDefaultsOffAndIsALook() {
        assertEquals(false, HomeConfig.clean(JSONObject()).getBoolean("center"))
        assertEquals(true, HomeConfig.clean(JSONObject().put("center", true)).getBoolean("center"))
        assertEquals(true, "center" in HomeConfig.THEME_KEYS)
        assertEquals("top", HomeConfig.clean(JSONObject()).getString("wplace"))                       // missing = today's row
        for (p in listOf("top", "left", "right")) assertEquals(p, HomeConfig.clean(JSONObject().put("wplace", p)).getString("wplace"))
        assertEquals("top", HomeConfig.clean(JSONObject().put("wplace", "middle")).getString("wplace"))
        assertEquals(true, "wplace" in HomeConfig.THEME_KEYS)
        // widget height and tile spacing (issue #45): missing / unknown = today's layout
        assertEquals("normal", HomeConfig.clean(JSONObject()).getString("wheight"))
        assertEquals("normal", HomeConfig.clean(JSONObject()).getString("tgap"))
        for (p in listOf("compact", "tall")) assertEquals(p, HomeConfig.clean(JSONObject().put("wheight", p)).getString("wheight"))
        for (p in listOf("tight", "wide")) assertEquals(p, HomeConfig.clean(JSONObject().put("tgap", p)).getString("tgap"))
        assertEquals("normal", HomeConfig.clean(JSONObject().put("wheight", "huge")).getString("wheight"))
        assertEquals("normal", HomeConfig.clean(JSONObject().put("tgap", 7)).getString("tgap"))
        assertEquals(1f, HomeConfig.wheightScale(null)); assertEquals(32, HomeConfig.tgapDp(null))
        assertEquals("grid", HomeConfig.clean(JSONObject()).getString("layout"))
        for (p in HomeConfig.LAYOUTS) assertEquals(p, HomeConfig.clean(JSONObject().put("layout", p)).getString("layout"))
        assertEquals("grid", HomeConfig.clean(JSONObject().put("layout", "circle")).getString("layout"))
        assertEquals(listOf(2, 2, 3, 3, 4), (4..8).map { HomeConfig.blockCols(it) })
    }

    @Test fun sideColumnPacking() {
        val big = setOf("weather", "calendar")
        val keys = listOf("clock", "weather", "calendar", "system", "lunar")
        val p = HomeConfig.packColumn(keys, big, false, 380)                                          // 1080p: two blocks of 180 under the top bar
        assertEquals(listOf(listOf("clock"), listOf("weather")), p.cols.map { it.keys }.take(2))
        assertEquals(HomeConfig.H_HALF, p.cols[0].weight)
        assertEquals(true, p.waiting.isNotEmpty())
        assertEquals(1, HomeConfig.packColumn(listOf("weather", "calendar"), big, false, 100).cols.size)   // a short screen still shows the first
        assertEquals(emptyList<String>(), HomeConfig.packColumn(keys, big, false, 2000).waiting)
        assertEquals("note", HomeConfig.packColumn(keys, big, true, 380).cols.last().keys.last())        // the pinned note keeps its place
    }

    @Test fun tileStyleAndAccentDefaultToTodayAndRejectUnknown() {
        val d = HomeConfig.clean(JSONObject())
        assertEquals("banner", d.getString("tstyle")); assertEquals("", d.getString("accent"))
        for (s in HomeConfig.TSTYLES) assertEquals(s, HomeConfig.clean(JSONObject().put("tstyle", s)).getString("tstyle"))
        for ((n, hex) in HomeConfig.ACCENTS) { assertEquals(n, HomeConfig.clean(JSONObject().put("accent", n)).getString("accent")); assertTrue(Regex("#[0-9A-F]{6}").matches(hex)) }
        val bad = HomeConfig.clean(JSONObject().put("tstyle", "neon").put("accent", "#ff0000"))
        assertEquals("banner", bad.getString("tstyle")); assertEquals("", bad.getString("accent"))
        assertEquals("banner", HomeConfig.TSTYLES[0])
        assertTrue("tstyle" in HomeConfig.THEME_KEYS && "accent" in HomeConfig.THEME_KEYS)
        val t = HomeConfig.pickTheme(HomeConfig.clean(JSONObject().put("tstyle", "glass").put("accent", "teal")))
        assertEquals("glass", t.getString("tstyle")); assertEquals("teal", t.getString("accent"))
    }

    @Test fun colsDefaultToFiveAndStayInRange() {
        assertEquals(5, HomeConfig.clean(JSONObject()).getInt("cols"))
        assertEquals(4, HomeConfig.clean(JSONObject().put("cols", 2)).getInt("cols"))
        assertEquals(8, HomeConfig.clean(JSONObject().put("cols", 99)).getInt("cols"))
        assertEquals(6, HomeConfig.clean(JSONObject().put("cols", "6")).getInt("cols"))
        assertEquals(7, HomeConfig.merge(JSONObject(), JSONObject().put("cols", 7)).getInt("cols"))
        assertEquals(7, HomeConfig.clean(HomeConfig.clean(JSONObject().put("cols", 7))).getInt("cols"))
    }

    @Test fun hiddenKeepsAppsOnly() {                                // a live widget or shortcut hidden showed nowhere: it comes back
        val c = HomeConfig.clean(JSONObject().put("hidden", org.json.JSONArray(listOf("com.a.b", "tile:dev.tvremote.setup/clock", "pin:com.a.b/x"))))
        assertEquals("[\"com.a.b\"]", c.getJSONArray("hidden").toString())
    }

    @Test fun hiddenDropsFolderMembers() {                            // unticked in Choose apps while in a folder: it stays in the folder, where it shows
        val c = HomeConfig.clean(JSONObject().put("hidden", JSONArray(listOf("com.a.b", "com.c.d"))).put("tiles", JSONArray(listOf("folder:f1")))
            .put("order", JSONArray(listOf("folder:f1"))).put("folders", JSONObject().put("f1", JSONObject().put("name", "F").put("apps", JSONArray(listOf("com.c.d"))))))
        assertEquals("[\"com.a.b\"]", c.getJSONArray("hidden").toString())
    }

    @Test fun emptyGivesTheDefaults() {
        val c = HomeConfig.clean(JSONObject())
        assertEquals(emptyList<String>(), dock(c))
        assertEquals("night", c.getString("wall"))
        assertEquals(true, c.getBoolean("clock24"))
        assertEquals(true, c.getBoolean("greet"))
        assertEquals(true, c.getBoolean("anim"))
    }

    @Test fun theGreetingSaysTheTimeTheNameOrTheOwnWords() {
        fun g(o: JSONObject) = HomeConfig.greeting(HomeConfig.clean(o), "Good evening")
        assertEquals("Good evening", g(JSONObject()))
        assertEquals("Good evening, Hoang", g(JSONObject().put("gstyle", "name").put("gname", "  Hoang \n")))
        assertEquals("Good evening", g(JSONObject().put("gstyle", "name")))             // no name yet: the time alone, not "Good evening, "
        assertEquals("Hi family", g(JSONObject().put("gstyle", "own").put("gtext", "Hi   family")))
        assertEquals("Good evening", g(JSONObject().put("gstyle", "own")))
        assertEquals("Good evening", g(JSONObject().put("gstyle", "shout").put("gname", "x")))
        assertEquals(HomeConfig.GTEXT_MAX, HomeConfig.clean(JSONObject().put("gtext", "a".repeat(500))).getString("gtext").length)
    }

    @Test fun theOwnWallIsOneToFourColoursAndADirection() {
        val d = HomeConfig.clean(JSONObject())
        assertEquals(HomeConfig.WCOL_DEFAULT, d.getString("wcol")); assertEquals("tl_br", d.getString("wdir"))
        val o = HomeConfig.clean(JSONObject().put("wall", "own").put("wcol", "#FF0000, 00ff00,zzz,0000ff,111111,222222").put("wdir", "radial"))
        assertEquals("own", o.getString("wall"))
        assertEquals("ff0000,00ff00,0000ff,111111", o.getString("wcol"))           // bad parts dropped, at most four
        assertEquals("radial", o.getString("wdir"))
        assertEquals(0xFFFF0000.toInt(), HomeConfig.ownColors(o)[0])
        assertEquals("tl_br", HomeConfig.clean(JSONObject().put("wdir", "up")).getString("wdir"))
        assertEquals(HomeConfig.WCOL_DEFAULT, HomeConfig.clean(JSONObject().put("wcol", "red")).getString("wcol"))
    }

    @Test fun theHeadersTwoLinesAreTemplatesOrOwnWordsWithTheirOwnType() {
        val t = mapOf("greet" to "Good evening", "date" to "Monday, 26 October", "weekday" to "Monday", "day" to "26", "month" to "10", "lunar" to "17/9", "canchi" to "Bính Ngọ", "lunarLine" to "Lunar 17/9 · Bính Ngọ")
        fun d(o: JSONObject) = HomeConfig.headLine(HomeConfig.clean(o), "d", t)
        fun g(o: JSONObject) = HomeConfig.headLine(HomeConfig.clean(o), "g", t)
        assertEquals("Monday, 26 October", d(JSONObject()))                               // as before the two lines could change
        assertEquals("Good evening", g(JSONObject()))
        assertEquals("Lunar 17/9 · Bính Ngọ", d(JSONObject().put("dstyle", "lunar")))
        assertEquals("Monday, 26 October", g(JSONObject().put("gstyle", "date")))
        assertEquals("26/10 · 17/9 · {nope}", d(JSONObject().put("dstyle", "own").put("dtext", "{day}/{month} · {lunar} · {nope}")))   // an unknown word stays as typed
        assertEquals("Monday, 26 October", d(JSONObject().put("dstyle", "own")))          // nothing typed yet: the date, not an empty line
        assertEquals("date", HomeConfig.clean(JSONObject().put("dstyle", "name")).getString("dstyle"))   // a name is the greeting's
        val c = HomeConfig.clean(JSONObject().put("gsize", "huge").put("dcolor", "red").put("dcaps", true))
        assertEquals("s", c.getString("gsize")); assertEquals("red", c.getString("dcolor")); assertTrue(c.getBoolean("dcaps")); assertFalse(c.getBoolean("gbold"))
    }

    @Test fun theDockKeepsRealPackagesOnceAndAtMostSix() {
        val c = HomeConfig.clean(JSONObject().put("dock", JSONArray(listOf("a.b", "a.b", "; rm -rf /", "x", "c.d", "e.f", "g.h", "i.j", "k.l", "m.n"))))
        assertEquals(listOf("a.b", "c.d", "e.f", "g.h", "i.j", "k.l"), dock(c))
    }

    @Test fun sizesAreKnownOnesAndDefaultToTheCardsKind() {
        val none = HomeConfig.clean(JSONObject())
        assertEquals(0, none.getJSONObject("wsize").length())                    // nothing chosen: the defaults apply
        assertFalse(none.has("wlayout"))
        assertEquals(setOf("system", "usage", "calendar", "weather", "air", "market", "news", "prayer", "frame") + HomeQr.KEYS, HomeConfig.bigs(none))   // QR cards are big by default
        val c = HomeConfig.clean(JSONObject().put("wsize", JSONObject().put("system", "small").put("lunar", "big").put("timer", "huge").put("bogus", "big")))
        assertEquals("small", c.getJSONObject("wsize").getString("system"))
        assertEquals("big", c.getJSONObject("wsize").getString("lunar"))
        assertFalse(c.getJSONObject("wsize").has("timer"))                       // an unknown size: dropped
        assertFalse(c.getJSONObject("wsize").has("bogus"))
        assertEquals(setOf("usage", "calendar", "weather", "air", "market", "news", "lunar", "prayer", "frame") + HomeQr.KEYS, HomeConfig.bigs(c))
        val m = HomeConfig.merge(JSONObject().put("widgets", JSONArray(listOf("weather", "calendar"))), JSONObject().put("wsize", JSONObject().put("weather", "small")))
        assertEquals("small", m.getJSONObject("wsize").getString("weather"))
        assertEquals("weather", m.getJSONArray("widgets").getString(0))          // moving never sorts them back
    }

    @Test fun frameWidgetPhotosAndInterval() {
        assertEquals(listOf("size", "every", "open"), HomeConfig.options("frame").map { it.id })
        assertEquals("s30", HomeConfig.optValue(JSONObject(), "frame", "every"))                  // 30 s until chosen
        assertEquals("big", HomeConfig.defaultSize("frame"))
        assertTrue("frame" in HomeConfig.WIDGETS && "frame" in HomeConfig.schema().keys().asSequence().toList())
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONArray("frame").length())            // off by default: no photos
        val ids = JSONArray(listOf("0a1b2c3d", "0a1b2c3d", "../etc/x", "ZZZZZZZZ", 5, "11112222"))
        assertEquals(listOf("0a1b2c3d", "11112222"), HomeConfig.frame(HomeConfig.clean(JSONObject().put("frame", ids)).getJSONArray("frame")))
        val many = JSONArray((0 until 30).map { String.format("%08x", it) })
        assertEquals(HomeConfig.FRAME_MAX, HomeConfig.clean(JSONObject().put("frame", many)).getJSONArray("frame").length())
        assertEquals("m5", HomeConfig.optValue(HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("frame", JSONObject().put("every", "m5")))), "frame", "every"))
        assertEquals("s30", HomeConfig.optValue(HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("frame", JSONObject().put("every", "s1")))), "frame", "every"))
        assertEquals(HomeConfig.FRAME_EVERY.keys.toList(), HomeConfig.options("frame")[1].values)
    }

    @Test fun optionsAreKnownOnesOfKnownCards() {
        val none = HomeConfig.clean(JSONObject())
        assertEquals(0, none.getJSONObject("wopt").length())                                       // nothing chosen: the defaults apply
        assertFalse(none.has("wstyle"))
        val c = HomeConfig.clean(JSONObject().put("wopt", JSONObject()
            .put("clock", JSONObject().put("face", "minimal").put("theme", "light").put("zzz", "x")).put("lunar", JSONObject().put("face", "roman")).put("bogus", JSONObject().put("look", "tonal"))
            .put("weather", JSONObject().put("look", "tonal")).put("system", JSONObject().put("look", "wood"))))
        assertEquals("minimal", c.getJSONObject("wopt").getJSONObject("clock").getString("face"))     // independent axes: minimal AND light
        assertEquals("light", c.getJSONObject("wopt").getJSONObject("clock").getString("theme"))
        assertEquals(2, c.getJSONObject("wopt").getJSONObject("clock").length())                  // an unknown option: dropped
        assertFalse(c.getJSONObject("wopt").has("lunar"))                                          // an option the card does not have
        assertFalse(c.getJSONObject("wopt").has("bogus")); assertFalse(c.getJSONObject("wopt").has("system"))
        assertEquals("tonal", HomeConfig.optValue(c, "weather", "look"))
        assertEquals("glass", HomeConfig.optValue(c, "air", "look"))                              // missing: the default
        assertEquals("roman", HomeConfig.optValue(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "roman"))), "clock", "face"))
        assertEquals("glass", HomeConfig.optValue(c, "clock", "look"))                             // the clock's look: glass / solid / none
        val bare = HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("look", "tonal"))
            .put("lunar", JSONObject().put("look", "none")).put("system", JSONObject().put("look", "solid"))))
        assertFalse(bare.getJSONObject("wopt").has("clock"))                                     // no tonal clock
        assertEquals("none", HomeConfig.optValue(bare, "lunar", "look")); assertEquals("solid", HomeConfig.optValue(bare, "system", "look"))
        assertEquals("glass", HomeConfig.optValue(c, "calendar", "look")); assertEquals("glass", HomeConfig.optValue(c, "qr1", "look"))   // every other card has it
        assertFalse(HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "classic")))).getJSONObject("wopt").has("clock"))   // a default is not kept
        assertEquals("big", HomeConfig.optValue(c, "weather", "size")); assertEquals("small", HomeConfig.optValue(c, "clock", "size"))   // the size is read from "wsize"
    }

    @Test fun oldStylesBecomeOptions() {
        val c = HomeConfig.clean(JSONObject().put("wstyle", JSONObject().put("clock", "light").put("weather", "tonal").put("lunar", "light").put("zzz", "x")))
        assertFalse(c.has("wstyle"))
        assertEquals("classic", HomeConfig.optValue(c, "clock", "face")); assertEquals("light", HomeConfig.optValue(c, "clock", "theme"))   // "light" was a light classic
        assertEquals("tonal", HomeConfig.optValue(c, "weather", "look"))
        assertEquals(2, c.getJSONObject("wopt").length())
        val mn = HomeConfig.clean(JSONObject().put("wstyle", JSONObject().put("clock", "minimal")))
        assertEquals("minimal", HomeConfig.optValue(mn, "clock", "face")); assertEquals("dark", HomeConfig.optValue(mn, "clock", "theme"))   // "minimal" was forced dark
        // wopt wins over a leftover wstyle for a card that has an entry
        val both = HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "roman"))).put("wstyle", JSONObject().put("clock", "light")))
        assertEquals("roman", HomeConfig.optValue(both, "clock", "face")); assertEquals("dark", HomeConfig.optValue(both, "clock", "theme"))
        // an older client's write: its "wstyle" turns into options, and replaces the card's whole face
        val base = JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "roman").put("theme", "light")))
        val m = HomeConfig.merge(base, JSONObject().put("wstyle", JSONObject().put("clock", "minimal")))
        assertEquals("minimal", HomeConfig.optValue(m, "clock", "face")); assertEquals("dark", HomeConfig.optValue(m, "clock", "theme"))
    }

    @Test fun optionDeltasMergePerCardAndOption() {
        val base = JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "minimal")))
        val m = HomeConfig.merge(base, JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("theme", "light")).put("weather", JSONObject().put("look", "tonal"))))
        assertEquals("minimal", HomeConfig.optValue(m, "clock", "face")); assertEquals("light", HomeConfig.optValue(m, "clock", "theme")); assertEquals("tonal", HomeConfig.optValue(m, "weather", "look"))
        val back = HomeConfig.merge(m, JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("theme", "dark"))))      // set back to the default
        assertEquals("dark", HomeConfig.optValue(back, "clock", "theme")); assertEquals("minimal", HomeConfig.optValue(back, "clock", "face"))
        val f = HomeConfig.forward(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("theme", "dark").put("face", "neon")).put("future", JSONObject().put("tone", "bold")).put("Bad Key", JSONObject().put("a", "b"))))
        assertEquals("dark", f.getJSONObject("wopt").getJSONObject("clock").getString("theme"))     // a default reaches the TV: it is a change
        assertFalse(f.getJSONObject("wopt").getJSONObject("clock").has("face"))
        assertEquals("bold", f.getJSONObject("wopt").getJSONObject("future").getString("tone"))     // a newer TV Home's card keeps its option
        assertFalse(f.getJSONObject("wopt").has("Bad Key"))
    }

    @Test fun schemaListsWhatEachCardOffers() {
        val s = HomeConfig.schema()
        for (k in HomeConfig.WIDGETS) assertEquals("size", s.getJSONArray(k).getJSONObject(0).getString("id"))   // every card has a size, in "wsize"
        assertEquals("wsize", s.getJSONArray("clock").getJSONObject(0).getString("store"))
        val clock = s.getJSONArray("clock")
        assertEquals(listOf("size", "zone", "face", "theme", "look", "open"), List(clock.length()) { clock.getJSONObject(it).getString("id") })
        val face = clock.getJSONObject(2)
        assertEquals("classic", face.getString("default")); assertEquals("home.o_face", face.getString("label"))
        assertEquals(listOf("classic", "minimal", "roman", "modern", "digital"), List(5) { face.getJSONArray("values").getJSONObject(it).getString("id") })
        assertEquals("home.ov_minimal", face.getJSONArray("values").getJSONObject(1).getString("w"))
        assertEquals(4, s.getJSONArray("calendar").length())                                  // size + look + layout (month / date) + OK opens
        for (k in HomeConfig.WIDGETS - "frame") assertEquals(k != "clock", HomeConfig.options(k).first { it.id == "look" }.values.contains("tonal"))   // every card has a look, all but the clock a tonal one
        assertTrue(HomeConfig.options("frame").none { it.id == "look" })                     // the photo frame is the photo: no glass or tonal look
        assertEquals("look", s.getJSONArray("weather").getJSONObject(1).getString("id"))
        for (k in HomeConfig.WIDGETS) for (o in HomeConfig.options(k)) assertTrue(o.default in (if (o.type == "toggle") listOf("off", "on") else o.values))
    }

    /** "OK opens" (issue #44): a chosen app while it is installed, else the widget's own OK; kept out of themes. */
    @Test fun olderPagesGetNoAppOptions() {                          // a page before "OK opens" drew "home.o_open" as it is
        fun ids(full: Boolean) = HomeConfig.schema(full = full).getJSONArray("weather").let { a -> (0 until a.length()).map { a.getJSONObject(it).getString("id") } }
        assertTrue("open" in ids(true)); assertFalse("open" in ids(false)); assertTrue("unit" in ids(false))
    }
    @Test fun widgetOkOpensTheChosenApp() {
        val there = setOf("com.weather.app")
        fun conf(v: Any) = HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("weather", JSONObject().put("open", v))))
        assertEquals("", HomeConfig.openApp(HomeConfig.clean(JSONObject()), "weather") { it in there })   // nothing chosen: today's OK
        assertEquals("com.weather.app", HomeConfig.openApp(conf("com.weather.app"), "weather") { it in there })
        assertEquals("", HomeConfig.openApp(conf("com.gone.app"), "weather") { it in there })              // uninstalled since: the widget's own OK
        assertEquals("com.gone.app", HomeConfig.optValue(conf("com.gone.app"), "weather", "open"))          // kept: it works again once reinstalled
        assertEquals("", HomeConfig.optValue(conf("not a package"), "weather", "open"))
        assertEquals("", HomeConfig.optValue(conf("pin:com.a.b/x"), "weather", "open"))                    // an app only, no shortcut
        val s = HomeConfig.schema().getJSONArray("weather").let { a -> (0 until a.length()).map { a.getJSONObject(it) } }.first { it.getString("id") == "open" }
        assertEquals("app", s.getString("type")); assertEquals("", s.getString("default"))
        assertEquals("home.ov_default", s.getJSONArray("values").getJSONObject(0).getString("w"))           // an older client: one "Default" chip
        // a client sets it, then back to the default ("" reaches the TV and is dropped)
        val set = HomeConfig.merge(JSONObject(), JSONObject().put("wopt", JSONObject().put("news", JSONObject().put("open", "com.news.app"))))
        assertEquals("com.news.app", HomeConfig.optValue(set, "news", "open"))
        val back = HomeConfig.merge(set, JSONObject().put("wopt", JSONObject().put("news", JSONObject().put("open", ""))))
        assertEquals("", HomeConfig.optValue(back, "news", "open"))
        // themes: not saved in one, and applying one keeps this TV's choice
        val mine = HomeConfig.merge(conf("com.weather.app").put("wopt", JSONObject().put("weather", JSONObject().put("open", "com.weather.app").put("look", "tonal"))), JSONObject().put("theme", JSONObject().put("save", "x")))
        val saved = mine.getJSONArray("themes").getJSONObject(0)
        assertFalse(saved.getJSONObject("conf").getJSONObject("wopt").getJSONObject("weather").has("open"))
        assertEquals("tonal", saved.getJSONObject("conf").getJSONObject("wopt").getJSONObject("weather").getString("look"))
        val other = HomeConfig.merge(mine.put("themes", JSONArray().put(saved).put(JSONObject().put("id", "t9").put("name", "Other").put("conf", JSONObject().put("wopt", JSONObject().put("weather", JSONObject().put("open", "com.evil.app")))))),
            JSONObject().put("theme", JSONObject().put("apply", "t9")))
        assertEquals("com.weather.app", HomeConfig.optValue(other, "weather", "open"))
        assertEquals("glass", HomeConfig.optValue(other, "weather", "look"))                               // the look is the theme's
    }

    @Test fun themesKeepTheirLooksAsOptions() {
        val old = HomeConfig.pickTheme(JSONObject().put("widgets", JSONArray(listOf("clock"))).put("wstyle", JSONObject().put("clock", "light")))   // a theme saved before the options
        assertEquals("light", old.getJSONObject("wopt").getJSONObject("clock").getString("theme"))
        val n = HomeConfig.merge(JSONObject().put("wopt", JSONObject().put("clock", JSONObject().put("face", "roman"))),
            JSONObject().put("theme", JSONObject().put("save", "x")))
        val id = n.getJSONArray("themes").getJSONObject(0).getString("id")
        val m = HomeConfig.merge(JSONObject().put("themes", JSONArray().put(JSONObject().put("id", "t9").put("name", "Old").put("conf", JSONObject().put("wstyle", JSONObject().put("weather", "tonal"))))),
            JSONObject().put("theme", JSONObject().put("apply", "t9")))
        assertEquals("tonal", HomeConfig.optValue(m, "weather", "look")); assertEquals("classic", HomeConfig.optValue(m, "clock", "face"))   // a theme replaces the looks
        assertTrue(id.isNotEmpty())
    }

    @Test fun anOldLayoutBecomesTheSizesThatGaveTheSamePicture() {
        val names = listOf("system", "usage", "calendar", "lunar")
        fun sizes(layout: String): List<String> {
            val c = HomeConfig.clean(JSONObject().put("wlayout", layout).put("widgets", JSONArray(names)))
            return names.map { c.getJSONObject("wsize").optString(it, "?") }
        }
        assertEquals(listOf("?", "?", "?", "?"), sizes("row"))
        assertEquals(listOf("big", "small", "small", "small"), sizes("big"))
        assertEquals(listOf("big", "big", "small", "small"), sizes("big2"))
        assertEquals(listOf("small", "small", "big", "small"), sizes("flip"))
        assertEquals(listOf("small", "small", "small", "small"), sizes("quad"))
        // sizes already chosen win over a layout left in an old copy
        val both = HomeConfig.clean(JSONObject().put("wlayout", "quad").put("wsize", JSONObject()).put("widgets", JSONArray(listOf("system"))))
        assertEquals(0, both.getJSONObject("wsize").length())
    }

    /** "Select all" of a group of backgrounds, as tests/walls_all_cases.json says (the page's homeWallsAll reads it too). */
    @Test fun selectAllWallsFollowsTheSharedCases() {
        val cases = JSONObject(java.io.File("tests/walls_all_cases.json").readText()).getJSONArray("cases")
        fun list(a: JSONArray) = (0 until a.length()).map { a.getString(it) }
        for (i in 0 until cases.length()) {
            val c = cases.getJSONObject(i)
            val (walls, full) = HomeConfig.wallsAll(list(c.getJSONArray("set")), list(c.getJSONArray("group")))
            assertEquals(c.getString("name"), list(c.getJSONArray("walls")), walls)
            assertEquals(c.getString("name"), c.getBoolean("full"), full)
        }
    }

    /** The packing gives what tests/home_pack_cases.json says (the page's homePack reads the same table). */
    @Test fun packingFollowsTheSharedCases() {
        val cases = JSONObject(java.io.File("tests/home_pack_cases.json").readText()).getJSONArray("cases")
        fun list(a: JSONArray) = (0 until a.length()).map { a.getString(it) }
        for (i in 0 until cases.length()) {
            val c = cases.getJSONObject(i)
            val p = HomeConfig.pack(list(c.getJSONArray("keys")), list(c.getJSONArray("big")).toSet(), c.optBoolean("note"))
            val cols = c.getJSONArray("cols")
            assertEquals(c.getString("name"), (0 until cols.length()).map { list(cols.getJSONArray(it)) }, p.cols.map { it.keys })
            assertEquals(c.getString("name"), list(c.getJSONArray("waiting")), p.waiting)
            assertEquals(c.getString("name"), true, p.cols.sumOf { it.weight } <= HomeConfig.BUDGET)
        }
    }

    /** "top2": the rows [HomeConfig.packRows] makes, as the same file's "rows" table says (the page's homePackRows reads it too). */
    @Test fun twoRowsFollowTheSharedCases() {
        val cases = JSONObject(java.io.File("tests/home_pack_cases.json").readText()).getJSONArray("rows")
        fun list(a: JSONArray) = (0 until a.length()).map { a.getString(it) }
        for (i in 0 until cases.length()) {
            val c = cases.getJSONObject(i)
            val p = HomeConfig.packRows(list(c.getJSONArray("keys")), list(c.getJSONArray("big")).toSet(), c.optBoolean("note"), c.getInt("rows"))
            val lines = c.getJSONArray("lines")
            assertEquals(c.getString("name"), (0 until lines.length()).map { l -> lines.getJSONArray(l).let { a -> (0 until a.length()).map { list(a.getJSONArray(it)) } } }, p.map { r -> r.cols.map { it.keys } })
            assertEquals(c.getString("name"), list(c.getJSONArray("waiting")), p.last().waiting)
        }
    }

    @Test fun widgetsAreKnownOnesOnceInTheirOrderAsSent() {
        val c = HomeConfig.clean(JSONObject().put("widgets", JSONArray(listOf("usage", "bogus", "usage", "system"))))
        val w = c.getJSONArray("widgets").let { a -> (0 until a.length()).map { a.getString(it) } }
        assertEquals(listOf("usage", "system"), w)
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONArray("widgets").length())   // none until asked for
    }

    @Test fun theWeatherCardAndItsPlace() {
        val c = HomeConfig.clean(JSONObject().put("widgets", JSONArray(listOf("weather"))).put("place", "  Đà   Nẵng " + "x".repeat(100)))
        assertEquals("weather", c.getJSONArray("widgets").getString(0))
        assertEquals(HomeConfig.PLACE_MAX, c.getString("place").length)
        assertEquals("Đà Nẵng x", c.getString("place").take(9))
        assertEquals("", HomeConfig.clean(JSONObject()).getString("place"))      // automatic until a city is typed
    }

    @Test fun anAppInTheDockIsNeverHidden() {
        val c = HomeConfig.clean(JSONObject().put("dock", JSONArray(listOf("a.b"))).put("hidden", JSONArray(listOf("a.b", "c.d"))))
        assertEquals(listOf("c.d"), hidden(c))
    }

    @Test fun theGridOrderIsKeptWithoutRepeatsOrJunk() {
        val c = HomeConfig.clean(JSONObject().put("order", JSONArray(listOf("a.b", "../x", "c.d", "a.b"))))
        assertEquals(listOf("a.b", "c.d"), List(c.getJSONArray("order").length()) { c.getJSONArray("order").getString(it) })
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONArray("order").length())
    }

    @Test fun anUnknownWallOrFieldIsDropped() {
        val c = HomeConfig.clean(JSONObject().put("wall", "../../etc").put("evil", 1).put("photo", -5))
        assertEquals("night", c.getString("wall"))
        assertFalse(c.has("evil"))
        assertEquals(0L, c.getLong("photo"))
    }

    @Test fun playNextPlacementIsOneOfTheFourAndDefaultsToTheBottom() {
        assertEquals("bottom", HomeConfig.clean(JSONObject()).getString("watchAt"))
        for (k in listOf("top", "under1", "bottom", "tiles")) assertEquals(k, HomeConfig.clean(JSONObject().put("watchAt", k)).getString("watchAt"))
        assertEquals("bottom", HomeConfig.clean(JSONObject().put("watchAt", "middle")).getString("watchAt"))   // unknown: the default
        assertEquals("tiles", HomeConfig.merge(HomeConfig.clean(JSONObject()), JSONObject().put("watchAt", "tiles")).getString("watchAt"))
        assertFalse(HomeConfig.pickTheme(HomeConfig.clean(JSONObject().put("watchAt", "top"))).has("watchAt"))   // where things sit is not a look
    }

    @Test fun mergeChangesOnlyWhatIsSent() {
        val old = HomeConfig.clean(JSONObject().put("dock", JSONArray(listOf("a.b"))).put("wall", "ocean"))
        val n = HomeConfig.merge(old, JSONObject().put("clock24", false))
        assertEquals(listOf("a.b"), dock(n))
        assertEquals("ocean", n.getString("wall"))
        assertFalse(n.getBoolean("clock24"))
    }

    @Test fun theLayoutLockIsOffUntilTurnedOn() {
        val c = HomeConfig.clean(JSONObject())
        assertFalse(c.getBoolean("lockLayout"))
        assertTrue(HomeConfig.merge(c, JSONObject().put("lockLayout", true)).getBoolean("lockLayout"))
        assertFalse(HomeConfig.clean(JSONObject().put("lockLayout", "junk")).getBoolean("lockLayout"))
    }

    @Test fun everythingOnTheFirstScreenIsOnUntilTurnedOff() {
        val c = HomeConfig.clean(JSONObject())
        for (k in HomeConfig.SHOWS) assertTrue(k, c.getBoolean(k))
        val n = HomeConfig.merge(c, JSONObject().put("showSuggest", false).put("showWatch", false))
        assertFalse(n.getBoolean("showSuggest")); assertFalse(n.getBoolean("showWatch"))
        assertTrue(n.getBoolean("showAdd") && n.getBoolean("showGear"))
        assertTrue(HomeConfig.clean(JSONObject().put("showAdd", "junk")).getBoolean("showAdd"))   // not a boolean: the default
        assertFalse(HomeConfig.pickTheme(n).has("showWatch"))     // a look does not hide the way to the settings
    }

    @Test fun theRetiredPowerOptionIsDroppedFromOldSettings() {      // the bar has no power button any more: its actions are in the Control Center
        assertFalse(HomeConfig.clean(JSONObject().put("power", false)).has("power"))
        assertFalse(HomeConfig.merge(HomeConfig.clean(JSONObject()), JSONObject().put("power", false)).has("power"))
    }

    @Test fun animIsABooleanAndMerges() {
        assertFalse(HomeConfig.clean(JSONObject().put("anim", false)).getBoolean("anim"))
        assertEquals(true, HomeConfig.clean(JSONObject().put("anim", "no")).getBoolean("anim"))   // not a boolean: the default
        val n = HomeConfig.merge(HomeConfig.clean(JSONObject()), JSONObject().put("anim", false))
        assertFalse(n.getBoolean("anim"))
    }

    @Test fun everyBuiltInWallIsAccepted() {
        for (w in HomeConfig.WALLS - HomeConfig.WEB) assertEquals(w, HomeConfig.clean(JSONObject().put("wall", w)).getString("wall"))
        assertEquals(true, HomeConfig.WALLS.size >= 16)
    }

    private fun walls(c: JSONObject) = c.getJSONArray("walls").let { a -> List(a.length()) { a.getString(it) } }

    @Test fun aSiteSuggestionIsAStopOfTheSet() {
        val c = HomeConfig.clean(JSONObject().put("wall", "sug:vn").put("wevery", "1h")
            .put("walls", JSONArray(listOf("sug:vn", "photo", "sug:aurora-harbor", "sug:", "sug:Bad", "sug:a b", "sug:../x", "web", "sug:" + "x".repeat(41)))))
        assertEquals(listOf("sug:vn", "photo", "sug:aurora-harbor"), walls(c))   // bad ids and the page itself go
        assertEquals("sug:vn", c.getString("wall"))
        assertEquals("sug:fireplace", HomeConfig.clean(JSONObject().put("wall", "sug:fireplace")).getString("wall"))   // one choice, no address needed
        assertEquals(listOf("sug:vn", "dawn"), HomeConfig.wallsAll(listOf("sug:vn"), listOf("dawn")).first)
        assertEquals("night", HomeConfig.clean(JSONObject().put("wall", "sug:")).getString("wall"))
    }

    @Test fun theSetIsNeverEmptyAndAlwaysHoldsTheWallOnShow() {
        val none = HomeConfig.clean(JSONObject())
        assertEquals(listOf("night"), walls(none))
        assertEquals("off", none.getString("wevery"))
        val c = HomeConfig.clean(JSONObject().put("wall", "dawn").put("walls", JSONArray(listOf("peaks", "bogus", "peaks", "bing", "photo3", "; rm", "dunes"))))
        assertEquals(listOf("peaks", "bing", "photo3", "dunes"), walls(c))     // unknown ids and repeats go
        assertEquals("peaks", c.getString("wall"))                              // what shows is one of the set
        assertEquals(HomeConfig.WALLS.size - 1, walls(HomeConfig.clean(JSONObject().put("walls", JSONArray(HomeConfig.WALLS + HomeConfig.WALLS)))).size)   // twice the list: each once, the web page never in a set
        assertEquals("off", HomeConfig.clean(JSONObject().put("wevery", "every second")).getString("wevery"))
        for (e in HomeConfig.EVERY) assertEquals(e, HomeConfig.clean(JSONObject().put("wevery", e)).getString("wevery"))
    }

    @Test fun aClientThatPicksOneWallMakesTheSetThatOne() {
        val old = HomeConfig.clean(JSONObject().put("walls", JSONArray(listOf("dawn", "peaks"))).put("wevery", "1h"))
        val one = HomeConfig.merge(old, JSONObject().put("wall", "waves"))
        assertEquals(listOf("waves"), walls(one))
        assertEquals("1h", one.getString("wevery"))
        val set = HomeConfig.merge(old, JSONObject().put("walls", JSONArray(listOf("peaks", "waves"))))
        assertEquals("peaks", set.getString("wall"))                           // the one showing left the set: the first of it shows
        val keep = HomeConfig.merge(old, JSONObject().put("wevery", "off"))
        assertEquals(listOf("dawn", "peaks"), walls(keep))                     // turning it off keeps the set for later
    }

    @Test fun aWebPageNeedsAGoodAddressAndIsNeverInTheRotation() {
        fun web(u: String?, vararg extra: Pair<String, Any>) = HomeConfig.clean(JSONObject().put("wall", "web").apply { if (u != null) put("wurl", u) }.also { o -> extra.forEach { o.put(it.first, it.second) } })
        val ok = web("http://192.168.1.10:2283/?a=b#c")
        assertEquals("web", ok.getString("wall"))
        assertEquals("http://192.168.1.10:2283/?a=b#c", ok.getString("wurl"))
        assertEquals(listOf("web"), walls(ok))
        assertEquals("HTTPS://x.io", web("  HTTPS://x.io  ").getString("wurl"))                      // trimmed, any case of the scheme
        for (bad in listOf("", "x.io", "ftp://x.io", "javascript:alert(1)", "file:///sdcard/a.html", "http://", "http:///a", "http://a b", "http://x.io/" + "a".repeat(500))) {
            val c = web(bad)
            assertEquals(bad, "", c.getString("wurl"))                                              // dropped
            assertEquals(bad, "night", c.getString("wall"))                                         // web with no good address: like an unknown wall
        }
        assertEquals("night", web(null).getString("wall"))
        assertEquals("http://x.io/" + "a".repeat(488), web("http://x.io/" + "a".repeat(488)).getString("wurl"))   // exactly 500 stays
        // it stays out of a set sent with others; the others are kept
        val mixed = HomeConfig.clean(JSONObject().put("wall", "dawn").put("wurl", "http://x.io").put("walls", JSONArray(listOf("dawn", "web", "peaks"))))
        assertEquals(listOf("dawn", "peaks"), walls(mixed))
        assertEquals("http://x.io", mixed.getString("wurl"))                                         // the address is kept for when it is chosen again
        // choosing it from a rotating set makes the set that one; choosing another leaves it
        val old = HomeConfig.clean(JSONObject().put("walls", JSONArray(listOf("dawn", "peaks"))).put("wevery", "1h").put("wurl", "http://x.io"))
        val on = HomeConfig.merge(old, JSONObject().put("wall", "web"))
        assertEquals("web", on.getString("wall")); assertEquals(listOf("web"), walls(on))
        assertEquals(listOf("waves"), walls(HomeConfig.merge(on, JSONObject().put("wall", "waves"))))
        assertEquals("night", HomeConfig.merge(on, JSONObject().put("wurl", "nope")).getString("wall"))   // its address cleared while showing
        assertEquals("http://x.io", HomeConfig.forward(on).getString("wurl"))
    }

    @Test fun webUpdateModeIsWhitelistedAndKeepsToday() {
        val d = HomeConfig.clean(JSONObject())
        assertEquals("live", d.getString("wmode")); assertEquals(5, d.getInt("wsnap")); assertEquals(false, d.getBoolean("wkeep"))   // today's behaviour
        for (m in HomeConfig.WMODES) assertEquals(m, HomeConfig.clean(JSONObject().put("wmode", m)).getString("wmode"))
        assertEquals("live", HomeConfig.clean(JSONObject().put("wmode", "SNAP")).getString("wmode"))   // exact words only
        assertEquals("live", HomeConfig.clean(JSONObject().put("wmode", "; rm")).getString("wmode"))
        for (m in HomeConfig.WSNAPS) assertEquals(m, HomeConfig.clean(JSONObject().put("wsnap", m)).getInt("wsnap"))
        for (bad in listOf(0, 2, 3, -5, 61, 1440, Int.MAX_VALUE)) assertEquals(bad.toString(), 5, HomeConfig.clean(JSONObject().put("wsnap", bad)).getInt("wsnap"))
        assertEquals(true, HomeConfig.clean(JSONObject().put("wkeep", true)).getBoolean("wkeep"))
        val m = HomeConfig.merge(HomeConfig.clean(JSONObject().put("wmode", "snap").put("wsnap", 30).put("wkeep", true)), JSONObject().put("wall", "dawn"))
        assertEquals("snap", m.getString("wmode")); assertEquals(30, m.getInt("wsnap")); assertEquals(true, m.getBoolean("wkeep"))   // kept when another wall is chosen
        assertEquals(60, HomeConfig.merge(m, JSONObject().put("wsnap", 60)).getInt("wsnap"))
        assertEquals("snap", HomeConfig.forward(m).getString("wmode"))
    }

    @Test fun photosAreFilesNamedByTheirNumber() {
        assertEquals("wall.jpg", HomeConfig.photoName("photo"))
        assertEquals("wall2.jpg", HomeConfig.photoName("photo2"))
        assertEquals("wall10.jpg", HomeConfig.photoName("photo10"))
        assertEquals(HomeConfig.PHOTO, HomeConfig.photoPath("photo"))
        assertEquals(HomeConfig.PHOTO_MAX, HomeConfig.PHOTOS.size)
        assertFalse(HomeConfig.isPhoto("photo11"))
    }

    @Test fun nextSkipsWhatCannotBeShown() {
        val w = listOf("a", "b", "c")
        assertEquals("b", HomeConfig.next(w, "a") { true })
        assertEquals("a", HomeConfig.next(w, "c") { true })                    // round the end
        assertEquals("c", HomeConfig.next(w, "a") { it != "b" })               // a photo gone: skipped
        assertEquals(null, HomeConfig.next(w, "a") { it == "a" })              // nothing else to show
        assertEquals("a", HomeConfig.next(w, "zzz") { true })                  // the current one is not in the set: start at the front
        assertEquals(null, HomeConfig.next(emptyList(), "a") { true })
    }

    @Test fun dueAndWait() {
        val h = 3_600_000L
        assertFalse(HomeConfig.due("off", 0, 99 * h, 0))
        assertFalse(HomeConfig.due("show", 0, 99 * h, 0))                      // "show" moves on when Home is shown, not by time
        assertFalse(HomeConfig.due("1h", 10 * h, 10 * h + 59 * 60_000, 0))
        assertEquals(true, HomeConfig.due("1h", 10 * h, 11 * h, 0))
        assertEquals(true, HomeConfig.due("30m", 10 * h, 10 * h + 30 * 60_000, 0))
        assertEquals(true, HomeConfig.due("6h", 10 * h, 9 * h, 0))             // the clock went back: not frozen
        val day = 24 * h
        assertFalse(HomeConfig.due("day", 5 * day + 1 * h, 5 * day + 23 * h, 0))
        assertEquals(true, HomeConfig.due("day", 5 * day + 23 * h, 6 * day + 1 * h, 0))   // the next calendar day, though only 2 hours later
        assertFalse(HomeConfig.due("day", 5 * day + 23 * h, 6 * day + 1 * h, -3 * h))     // in a zone 3 hours behind it is still the same evening
        assertEquals(20 * 60_000L, HomeConfig.wait("1h", 10 * h, 10 * h + 40 * 60_000, 0))
        assertEquals(0L, HomeConfig.wait("1h", 10 * h, 13 * h, 0))
        assertEquals(h, HomeConfig.wait("day", 5 * day, 6 * day - h, 0))      // until midnight
        assertEquals(null, HomeConfig.wait("show", 0, 0, 0))
        assertEquals(null, HomeConfig.wait("off", 0, 0, 0))
    }

    @Test fun everySceneHasItsRecipe() {
        val spec = JSONObject(WallSpec.JSON)
        assertEquals(HomeConfig.ART.toSet(), spec.keys().asSequence().toSet())
        for (id in HomeConfig.ART) {
            val o = spec.getJSONObject(id)
            assertEquals(true, o.getJSONArray("bg").length() >= 2)
            assertEquals(true, o.getDouble("shade") in 0.3..1.0)
            assertEquals(true, o.getJSONArray("layers").length() >= 1)
        }
    }

    @Test fun noteIsOneShortLine() {
        assertEquals("Tắt TV lúc 9h nhé", HomeConfig.clean(JSONObject().put("note", "  Tắt TV\n lúc   9h nhé ")).getString("note"))
        assertEquals(HomeConfig.NOTE_MAX, HomeConfig.clean(JSONObject().put("note", "x".repeat(500))).getString("note").length)
        assertEquals("", HomeConfig.clean(JSONObject()).getString("note"))
    }

    @Test fun dreamIsOffUntilSet() {
        assertFalse(HomeConfig.clean(JSONObject()).getBoolean("dream"))
        assertEquals(true, HomeConfig.merge(HomeConfig.clean(JSONObject()), JSONObject().put("dream", true)).getBoolean("dream"))
    }

    /** An older client keeps a newer TV Home's cards it does not know, and their sizes; junk names still go. */
    @Test fun aClientForwardsCardsItDoesNotKnow() {
        val f = HomeConfig.forward(JSONObject().put("widgets", JSONArray(listOf("system", "radar", "BAD name", "system")))
            .put("wsize", JSONObject().put("radar", "big").put("system", "huge")))
        assertEquals(listOf("system", "radar"), (0 until f.getJSONArray("widgets").length()).map { f.getJSONArray("widgets").getString(it) })
        assertEquals("big", f.getJSONObject("wsize").getString("radar"))
        assertFalse(f.getJSONObject("wsize").has("system"))
        assertEquals(listOf("system"), HomeConfig.clean(f).getJSONArray("widgets").let { a -> (0 until a.length()).map { a.getString(it) } })   // TV Home's own decides
    }
    @Test fun otherKeysAreKeptButNeverNavigationOrSystemKeys() {
        val m = HomeConfig.clean(JSONObject().put("keyapps", JSONObject().put("85", "a.b").put("166", "c.d").put("165", "e.f")
            .put("23", "no.ok").put("4", "no.back").put("3", "no.home").put("19", "no.up").put("26", "no.power").put("164", "no.mute").put("82", "no.menu").put("999", "too.big")))
        assertEquals(mapOf(85 to "a.b", 166 to "c.d", 165 to "e.f"), HomeConfig.keyApps(m.getJSONObject("keyapps")))
        assertTrue(HomeConfig.keyOther(85)); assertFalse(HomeConfig.keyOther(183)); assertFalse(HomeConfig.keyOther(7)); assertFalse(HomeConfig.keyOther(170))   // colours, numbers, dead keys have their own rows
        assertTrue(HomeConfig.keyOnHome(7) && HomeConfig.keyOnHome(183) && HomeConfig.keyOnHome(85)); assertFalse(HomeConfig.keyOnHome(170))   // a dead key is TV Setup's, everywhere
        for (k in listOf(62, 96, 97, 99, 100)) assertFalse("$k", HomeConfig.keyOther(k) || HomeConfig.keyAllowed(k))   // Space, a pad's A / B / X / Y: they click and go back
    }
    @Test fun keysAndPowerOnAppAreOffByDefaultAndKeepOnlyFreeKeys() {
        val c = HomeConfig.clean(JSONObject())
        assertFalse(c.getBoolean("keyon")); assertFalse(c.getBoolean("autoon")); assertFalse(c.getBoolean("autoall")); assertEquals("", c.getString("autoapp")); assertEquals(0, c.getJSONObject("keyapps").length())
        val m = HomeConfig.clean(JSONObject().put("keyon", true).put("autoon", true).put("autoapp", "a.b")
            .put("keyapps", JSONObject().put("183", "x.y").put("7", "x.z").put("170", "p.q").put("24", "no.vol").put("183x", "bad.one").put("184", "not a pkg")))
        assertEquals(mapOf(183 to "x.y", 7 to "x.z", 170 to "p.q"), HomeConfig.keyApps(m.getJSONObject("keyapps")))   // volume up (24), a bad name, a bad package: dropped
        assertEquals("a.b", m.getString("autoapp"))
        assertEquals("", HomeConfig.clean(JSONObject().put("autoon", true).put("autoapp", "x; rm -rf /")).getString("autoapp"))
        assertEquals("", HomeConfig.clean(JSONObject().put("autoon", false).put("autoall", true).put("autoapp", "a.b")).getString("autoapp"))   // switched off: no app left behind that "always" would still open
    }

    @Test fun lastAppIsItsOwnSettingOffByDefaultAndAFixedAppWins() {
        assertFalse(HomeConfig.clean(JSONObject()).getBoolean("autolast"))
        assertFalse(HomeConfig.clean(JSONObject().put("autolast", true)).getBoolean("autolast"))              // needs autoon
        assertTrue(HomeConfig.clean(JSONObject().put("autoon", true).put("autolast", true)).getBoolean("autolast"))
        val both = HomeConfig.clean(JSONObject().put("autoon", true).put("autolast", true).put("autoapp", "a.b"))
        assertEquals("a.b", both.getString("autoapp")); assertFalse(both.getBoolean("autolast"))              // a fixed app wins
        assertFalse(HomeConfig.clean(JSONObject().put("autoon", false).put("autolast", true)).getBoolean("autolast"))
    }

    @Test fun doubleAndHoldKeysKeepOnlyAllowedKeysAndGoodTargets() {
        val c = HomeConfig.clean(JSONObject().put("keydbl", JSONObject().put("183", "x.y").put("3", "x.z").put("4", "x.z").put("7", "x.z").put("82", "pin:a.b/c").put("186", "bad"))
            .put("keyhold", JSONObject().put("190", "do:voice").put("24", "x.y")))
        assertEquals(mapOf(183 to "x.y", 82 to "pin:a.b/c"), HomeConfig.keyMulti(c.getJSONObject("keydbl")))   // Home, Back, a number, a bad target: dropped
        assertEquals(mapOf(190 to "do:voice"), HomeConfig.keyMulti(c.getJSONObject("keyhold")))
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONObject("keydbl").length())                       // default: none
    }

    @Test fun keysSurviveTheForwardAndTheMerge() {
        val f = HomeConfig.forward(JSONObject().put("keyon", true).put("keyapps", JSONObject().put("185", "a.b")))
        assertEquals("a.b", f.getJSONObject("keyapps").getString("185"))
        val n = HomeConfig.merge(f, JSONObject().put("autoon", true))
        assertEquals(true, n.getBoolean("keyon")); assertEquals(true, n.getBoolean("autoon")); assertEquals("a.b", n.getJSONObject("keyapps").getString("185"))
    }

    @Test fun qrCardsAreKeptAndTheirKeyIsACardOnlyWithTheirContent() {
        val card = JSONObject().put("tpl", "link").put("f", JSONObject().put("url", "example.com")).put("cap", "Menu")
        val c = HomeConfig.clean(JSONObject().put("qrs", JSONObject().put("qr1", card).put("qr9", card).put("qr2", JSONObject().put("tpl", "wifi")))
            .put("widgets", JSONArray(listOf("clock", "qr1", "qr2", "qr3"))))
        assertEquals(listOf("qr1"), c.getJSONObject("qrs").keys().asSequence().toList())      // qr9 is no key, qr2 has nothing in it
        assertEquals(listOf("clock", "qr1"), List(c.getJSONArray("widgets").length()) { c.getJSONArray("widgets").getString(it) })
        assertEquals("big", HomeConfig.defaultSize("qr1"))                                      // read from the sofa
        // taking a card out of "qrs" takes its place off the screen too; the others stay
        val n = HomeConfig.merge(c, JSONObject().put("qrs", JSONObject()))
        assertEquals(listOf("clock"), List(n.getJSONArray("widgets").length()) { n.getJSONArray("widgets").getString(it) })
        // a size chosen for a QR card is kept
        val s = HomeConfig.merge(c, JSONObject().put("wsize", JSONObject().put("qr1", "small")))
        assertEquals("small", s.getJSONObject("wsize").getString("qr1"))
        assertTrue(HomeConfig.clean(s).getJSONObject("qrs").getJSONObject("qr1").getJSONObject("f").getString("url") == "example.com")
    }

    @Test fun liveTilesRoundTrip() {
        val k = HomeConfig.liveKey("dev.tvremote.setup", "ram")
        assertEquals("tile:dev.tvremote.setup/ram", k)
        assertTrue(HomeConfig.isLive(k)); assertFalse(HomeConfig.isLive("dev.tvremote.setup")); assertFalse(HomeConfig.isLive("tile:x/ram; rm"))
        val c = HomeConfig.clean(JSONObject().put("tiles", JSONArray(listOf(k, k, "junk", "tile:Bad Pkg/ram")))
            .put("dock", JSONArray(listOf("com.a.b", k))).put("hidden", JSONArray(listOf("tile:com.x.y/z1"))).put("order", JSONArray(listOf(k))))
        assertEquals(listOf(k), c.getJSONArray("tiles").let { a -> List(a.length()) { a.getString(it) } })
        assertEquals(listOf("com.a.b", k), dock(c))                    // a tile sits among the apps in the dock and the order
        assertEquals(emptyList<String>(), hidden(c))                  // never hidden: only apps are (hiddenKeepsAppsOnly)
        assertEquals(c.toString(), HomeConfig.clean(JSONObject(c.toString())).toString())   // cleaning twice changes nothing
        assertEquals("dev.tvremote.setup", HomeConfig.liveProvider(k)); assertEquals("ram", HomeConfig.liveId(k))
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONArray("tiles").length())
        assertEquals(HomeConfig.TILES_MAX, HomeConfig.clean(JSONObject().put("tiles", JSONArray((1..30).map { "tile:com.x.y/t$it" }))).getJSONArray("tiles").length())
    }

    @Test fun videoWallsAndTheirSettings() {
        assertTrue(HomeConfig.isVideo("vid:0a1b2c3d")); assertFalse(HomeConfig.isVideo("vid:0A1B2C3D")); assertFalse(HomeConfig.isVideo("vid:../etc")); assertFalse(HomeConfig.isVideo("vid:1234"))
        val c = HomeConfig.clean(JSONObject().put("wall", "vid:0a1b2c3d").put("walls", JSONArray(listOf("vid:0a1b2c3d", "vid:zz", "night", "vid:0a1b2c3d")))
            .put("vsound", true).put("vvol", 77).put("vfps", "24").put("vres", "999"))
        assertEquals("vid:0a1b2c3d", c.getString("wall"))
        assertEquals(listOf("vid:0a1b2c3d", "night"), c.getJSONArray("walls").let { a -> List(a.length()) { a.getString(it) } })
        assertFalse(c.has("vsound")); assertFalse(c.has("vvol")); assertEquals("24", c.getString("vfps")); assertEquals("", c.getString("vres"))
        val d = HomeConfig.clean(JSONObject())
        assertEquals("", d.getString("vfps"))
        assertEquals("night", HomeConfig.clean(JSONObject().put("wall", "vid:nothex!!")).getString("wall"))
    }

    // ---- themes ----
    private fun op(vararg kv: Pair<String, String>) = JSONObject().put("theme", JSONObject().also { o -> kv.forEach { (k, v) -> o.put(k, v) } })
    private fun themes(c: JSONObject) = c.getJSONArray("themes").let { a -> List(a.length()) { a.getJSONObject(it) } }

    @Test fun builtinThemesAreWholeCleanLooks() {
        assertTrue(HomeConfig.BUILTIN.size >= 4)
        for ((id, conf) in HomeConfig.BUILTIN) {
            assertEquals(id, HomeConfig.THEME_KEYS.sorted(), conf.keys().asSequence().toList().sorted())              // every key, in order: an apply leaves nothing of the look before
            assertEquals(id, HomeConfig.pickTheme(HomeConfig.clean(conf)).length(), conf.length())   // already clean: cleaning changes nothing
            assertTrue(HomeConfig.knownWall(conf.getString("wall")))
        }
    }

    @Test fun applySwitchesTheLookAndKeepsTheRest() {
        val old = JSONObject().put("dock", JSONArray(listOf("com.a.b"))).put("lang", "vi").put("keyon", true).put("wall", "ocean").put("cols", 8).put("focus", "ring")
            .put("qrs", JSONObject().put("qr1", JSONObject().put("tpl", "link").put("f", JSONObject().put("url", "https://x.dev")).put("cap", "x").put("show", true)))
            .put("widgets", JSONArray(listOf("system", "qr1")))
        val (id, look) = HomeConfig.BUILTIN.first { (_, l) -> l.getInt("cols") != 8 && l.getJSONArray("widgets").length() == 0 }   // any of the site's: they come and go
        val n = HomeConfig.merge(old, op("apply" to id))
        for (k in listOf("wall", "shade", "cols", "focus")) assertEquals(k, look.get(k), n.get(k))
        assertEquals(listOf("com.a.b"), dock(n)); assertEquals("vi", n.getString("lang")); assertTrue(n.getBoolean("keyon"))      // the apps, language, keys are not a look
        assertEquals(listOf("qr1"), n.getJSONArray("widgets").let { a -> List(a.length()) { a.getString(it) } })              // the cards go, the QR card stays
        assertTrue(n.getJSONObject("qrs").has("qr1"))
        assertEquals(id, HomeConfig.themeNow(n))
        assertFalse(n.has("theme"))                                                                                            // an operation, never stored
    }

    @Test fun unsavedLookIsKeptBeforeASwitch() {
        val (one, two) = HomeConfig.BUILTIN.map { it.first }.filter { it != "easy" && it != "default" }        // any two of the site's themes
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", "teal").put("cols", 7).put("shade", 70))
        assertFalse(c.has("before"))
        c = HomeConfig.merge(c, op("apply" to one))                                                                       // the look matched nothing: kept
        assertEquals("teal", c.getJSONObject("before").getString("wall")); assertEquals(one, HomeConfig.themeNow(c))
        c = HomeConfig.merge(c, op("apply" to two))                                                                         // that is a saved look: the slot stays
        assertEquals("teal", c.getJSONObject("before").getString("wall"))
        c = HomeConfig.merge(c, op("apply" to "before"))                                                                       // the way back; the look left (two) matches a theme
        assertEquals("teal", c.getString("wall")); assertEquals(7, c.getInt("cols")); assertEquals("before", HomeConfig.themeNow(c))
        c = HomeConfig.merge(c, JSONObject().put("wall", "ocean")); c = HomeConfig.merge(c, op("apply" to "easy"))             // a new unsaved look replaces the slot
        assertEquals("ocean", c.getJSONObject("before").getString("wall"))
        assertTrue(HomeConfig.themeUses(c, "ocean")); assertFalse(HomeConfig.themeUses(c, "teal"))                             // the slot keeps its pictures
        c = HomeConfig.merge(c, op("del" to "before")); assertFalse(c.has("before"))
        c = HomeConfig.merge(c, op("apply" to "before")); assertEquals("easy", HomeConfig.themeNow(c))                        // nothing there: nothing happens
    }

    @Test fun clockWidgetWaitingKeepsBarClock() {                   // a clock pushed out of a full column must not take the bar's clock with it
        val big = JSONObject().put("news", "big").put("system", "big").put("calendar", "big").put("clock", "big")
        val c = JSONObject().put("wplace", "left").put("wsize", big).put("widgets", org.json.JSONArray(listOf("news", "system", "calendar", "clock")))
        assertTrue("clock" !in HomeConfig.placed(c)); assertTrue(HomeConfig.barClock(c))
        assertFalse(HomeConfig.barClock(JSONObject().put("widgets", org.json.JSONArray(listOf("clock")))))
        val noted = JSONObject().put("widgets", org.json.JSONArray(listOf("calendar", "weather", "news", "adblock", "clock"))).put("note", "hi")
        assertTrue(HomeConfig.barClock(noted))                                                                              // the note took the clock's room
        assertTrue(HomeConfig.barClock(c, listOf("news")))                                                                  // TV Home passes what it really placed
    }

    @Test fun oldSavedThemeStillMatches() {                         // saved before wplace / tstyle / accent existed: clean() fills them, the theme must still read as "on"
        val old = JSONObject().put("wall", "teal").put("cols", 7)
        val c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", "teal").put("cols", 7))
            .put("themes", org.json.JSONArray().put(JSONObject().put("id", "t1").put("name", "Old").put("conf", old)))
        assertEquals("t1", HomeConfig.themeNow(c))
    }

    @Test fun saveApplyDeleteMine() {
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", "teal").put("cols", 7).put("shade", 70))
        c = HomeConfig.merge(c, op("save" to "  Evening  "))
        assertEquals(1, themes(c).size); assertEquals("Evening", themes(c)[0].getString("name")); assertEquals("t1", themes(c)[0].getString("id"))
        assertEquals("t1", HomeConfig.themeNow(c))
        val t1 = themes(c)[0].getJSONObject("conf")
        assertEquals("teal", t1.getString("wall")); assertEquals(7, t1.getInt("cols"))
        c = HomeConfig.merge(c, JSONObject().put("wall", "ocean").put("cols", 4))
        assertEquals("", HomeConfig.themeNow(c))
        c = HomeConfig.merge(c, op("save" to "evening"))                                                                       // same name: saved over, not a second
        assertEquals(1, themes(c).size); assertEquals("ocean", themes(c)[0].getJSONObject("conf").getString("wall"))
        c = HomeConfig.merge(c, op("save" to "Day"))
        assertEquals(listOf("t1", "t2"), themes(c).map { it.getString("id") })
        c = HomeConfig.merge(c, op("apply" to "easy")); c = HomeConfig.merge(c, op("apply" to "t1"))
        assertEquals("ocean", c.getString("wall")); assertEquals(4, c.getInt("cols"))
        c = HomeConfig.merge(c, op("del" to "t1"))
        assertEquals(listOf("t2"), themes(c).map { it.getString("id") })
        assertEquals(themes(c).size, themes(HomeConfig.merge(c, op("apply" to "nothing"))).size); assertEquals(c.getString("wall"), HomeConfig.merge(c, op("apply" to "nothing")).getString("wall"))                                  // an unknown id changes nothing
        // survives clean and a trip through forward (what the clients send)
        assertEquals(1, themes(HomeConfig.clean(c)).size)
        assertEquals("t2", HomeConfig.forward(JSONObject().put("theme", JSONObject().put("apply", "t2").put("junk", 1))).getJSONObject("theme").let { it.getString("apply") })
        assertFalse(HomeConfig.forward(JSONObject().put("theme", JSONObject())).has("theme"))
    }

    @Test fun themesAreCapped() {
        var c = JSONObject()
        for (i in 1..HomeConfig.THEMES_MAX + 3) c = HomeConfig.merge(c, op("save" to "T$i"))
        assertEquals(HomeConfig.THEMES_MAX, themes(c).size)
        assertEquals(HomeConfig.THEME_NAME_MAX, themes(HomeConfig.merge(JSONObject(), op("save" to "x".repeat(60))))[0].getString("name").length)
        val bad = JSONObject().put("themes", JSONArray().put(JSONObject().put("id", "../x").put("name", "a").put("conf", JSONObject())).put(JSONObject().put("id", "t1").put("name", " ").put("conf", JSONObject())))
        assertEquals(0, themes(HomeConfig.clean(bad)).size)
    }

    @Test fun aThemeKeepsItsFilesAliveAndAGoneOneIsSkipped() {
        val vid = "vid:0a1b2c3d"
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", vid).put("walls", JSONArray(listOf(vid, "photo2"))).put("wevery", "1h"))
        c = HomeConfig.merge(c, op("save" to "Mine"))
        c = HomeConfig.merge(c, JSONObject().put("wall", "night"))
        assertTrue(HomeConfig.themeUses(c, vid)); assertTrue(HomeConfig.themeUses(c, "photo2")); assertFalse(HomeConfig.themeUses(c, "photo3"))
        assertFalse(HomeConfig.themeUses(HomeConfig.merge(c, op("del" to "t1")), vid))                                         // the theme gone: free to delete
        // the video's file is gone: the photo of the set shows, never a black screen on a missing file
        val n = HomeConfig.merge(c, op("apply" to "t1")) { it != vid }
        assertEquals("photo2", n.getString("wall")); assertEquals(listOf("photo2"), walls(n))
        assertEquals("night", HomeConfig.merge(c, op("apply" to "t1")) { false }.getString("wall"))
    }

    @Test fun namesAreCleaned() {
        val long = "x".repeat(50)
        val g = JSONObject().put("com.google.android.youtube.tv", "  YouTube   TV ").put("dev.cobalt.youtube", long).put("pin:dev.a.b/c", "Kids")
            .put("tile:dev.tvremote.setup/ram", "Tile").put("bad pkg", "Nope").put("com.empty.app", "   ")
        val n = HomeConfig.clean(JSONObject().put("names", g)).getJSONObject("names")
        assertEquals("YouTube TV", n.getString("com.google.android.youtube.tv"))
        assertEquals(HomeConfig.NAME_MAX, n.getString("dev.cobalt.youtube").length)
        assertEquals("Kids", n.getString("pin:dev.a.b/c"))
        assertEquals(3, n.length())                                    // a live widget, a bad key and an empty name are dropped
        val many = JSONObject().also { o -> (1..150).forEach { o.put("com.app.n$it", "N$it") } }
        assertEquals(HomeConfig.NAMES_MAX, HomeConfig.clean(JSONObject().put("names", many)).getJSONObject("names").length())
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONObject("names").length())
        assertEquals(n.toString(), HomeConfig.clean(JSONObject().put("names", n)).getJSONObject("names").toString())
        val m = HomeConfig.merge(HomeConfig.clean(JSONObject().put("names", n)), JSONObject().put("names", JSONObject()))
        assertEquals(0, m.getJSONObject("names").length())             // an empty map clears them all
    }

    @Test fun marketAndNewsCardsHaveTheirOptionsAndOwnFeeds() {
        assertEquals(listOf("size", "look", "layout", "show", "btc", "fuel", "open"), HomeConfig.options("market").map { it.id })
        assertEquals(listOf("size", "look", "src", "open"), HomeConfig.options("news").map { it.id })
        assertTrue("market" in HomeConfig.WIDGETS && "news" in HomeConfig.WIDGETS)
        val c = HomeConfig.clean(JSONObject().put("feeds", JSONArray(listOf("https://a.x/r.xml", "ftp://no", "https://a.x/r.xml", "https://b.x/1", "https://b.x/2", "https://b.x/3", "https://b.x/4", "javascript:1"))))
        val f = c.getJSONArray("feeds")
        assertEquals(HomeConfig.FEEDS_MAX, f.length())                           // only web links, once each, at most five
        assertEquals("https://a.x/r.xml", f.getString(0)); assertEquals("https://b.x/1", f.getString(1))
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONArray("feeds").length())
    }

    @Test fun communityThemesKeepTheirSenderAndNoCapCutsThemOff() {
        fun one(id: String, extra: String) = "{\"id\":\"$id\",\"names\":{\"en\":\"N $id\"},\"conf\":{\"wall\":\"night\"}$extra}"
        val list = (1..60).map { one("p$it", "") } + one("c1", ",\"community\":true,\"by\":\"  Lan  Anh \"") + one("c2", ",\"community\":true")   // c2: no sender, so not a community one
        val r = HomeConfig.parseReady("{\"v\":1,\"themes\":[" + list.joinToString(",") + "]}", "99.0.0")
        assertEquals(62, r.size)                                                // more than the old cap of 40
        assertTrue(r.first { it.id == "c1" }.community); assertEquals("Lan Anh", r.first { it.id == "c1" }.by)
        assertFalse(r.first { it.id == "c2" }.community); assertFalse(r.first { it.id == "p1" }.community)
    }

    @Test fun prayerWidgetOptions() {
        assertEquals(listOf("size", "look", "method", "asr", "hijri", "open"), HomeConfig.options("prayer").map { it.id })
        assertEquals("auto", HomeConfig.optValue(JSONObject(), "prayer", "method"))
        assertEquals("big", HomeConfig.defaultSize("prayer"))
        assertTrue("prayer" in HomeConfig.TONAL && "prayer" in HomeConfig.schema().keys().asSequence().toList())
        val c = HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("prayer", JSONObject().put("method", "jakim").put("asr", "hanafi").put("hijri", "hijri_p1").put("hijri2", "x"))))
        assertEquals("jakim", HomeConfig.optValue(c, "prayer", "method")); assertEquals("hanafi", HomeConfig.optValue(c, "prayer", "asr")); assertEquals("hijri_p1", HomeConfig.optValue(c, "prayer", "hijri"))
        val bad = HomeConfig.clean(JSONObject().put("wopt", JSONObject().put("prayer", JSONObject().put("method", "nope"))))
        assertEquals("auto", HomeConfig.optValue(bad, "prayer", "method"))
    }

    @Test fun ownPicturesKeepOnlyRealTargetsAndIds() {
        val g = JSONObject().put("com.a.one", "0a1b2c3d").put("pin:com.a/x1", "ffffffff").put("tile:dev.tvremote.setup/ram", "0a1b2c3d")
            .put("folder:ab12", "0a1b2c3d").put("com.b.two", "NOTHEX!!").put("com.c.three", "0a1b2c3").put("", "0a1b2c3d")
        val c = HomeConfig.clean(JSONObject().put("pics", g)).getJSONObject("pics")
        assertEquals(setOf("com.a.one", "pin:com.a/x1"), c.keys().asSequence().toSet())     // no live widget, folder, bad id (short, not hex) or empty key
        assertEquals("0a1b2c3d", c.getString("com.a.one"))
        assertEquals(0, HomeConfig.clean(JSONObject()).getJSONObject("pics").length())     // off by default
        val many = JSONObject().also { o -> (1..HomeConfig.PICS_MAX + 5).forEach { o.put("com.app.n%03d".format(it), "0000%04x".format(it)) } }
        assertEquals(HomeConfig.PICS_MAX, HomeConfig.clean(JSONObject().put("pics", many)).getJSONObject("pics").length())
        assertEquals("pics put back to nothing is a change the page can send", 0, HomeConfig.merge(HomeConfig.clean(JSONObject().put("pics", g)), JSONObject().put("pics", JSONObject())).getJSONObject("pics").length())
        assertTrue(HomeConfig.picPath("0a1b2c3d").endsWith("/files/pics/0a1b2c3d.jpg"))
    }

    // ---- profiles (issue #46) ----
    private fun pop(json: String) = JSONObject().put("profile", JSONObject(json))
    private fun ids(c: JSONObject) = c.optJSONArray("profiles")?.let { a -> (0 until a.length()).map { a.getJSONObject(it).getString("id") } } ?: emptyList()

    @Test fun noProfilesIsToday() {
        val c = HomeConfig.merge(JSONObject(), JSONObject().put("cols", 7))
        assertFalse(c.has("profiles")); assertFalse(c.has("profile")); assertEquals("", HomeConfig.activeId(c))
        assertFalse(HomeConfig.merge(c, JSONObject().put("profiles", JSONArray().put(JSONObject().put("id", "p1").put("name", "x").put("conf", JSONObject()))).put("profile", "p1")).has("profiles"))   // a client cannot write them
    }

    @Test fun profilesSwitchKeepsEachHomeAndSharesTheTvsKeys() {
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", "teal").put("cols", 7).put("dock", JSONArray(listOf("a.b"))).put("lang", "fr").put("dream", true).put("keyon", true))
        c = HomeConfig.merge(c, pop("""{"add":{"name":"Kids","empty":true,"main":"Adults","hidden":["x.y","a.b"]}}"""))
        assertEquals(listOf("p1", "p2"), ids(c)); assertEquals("p1", c.getString("profile"))
        assertEquals("Adults", c.getJSONArray("profiles").getJSONObject(0).getString("name"))
        c = HomeConfig.merge(c, pop("""{"switch":"p2"}"""))
        assertEquals("p2", c.getString("profile")); assertEquals("p2", HomeConfig.activeId(c))
        assertEquals(HomeConfig.COLS_DEFAULT, c.getInt("cols")); assertEquals(0, c.getJSONArray("dock").length())     // the empty home: defaults, the dock is not the adults'
        assertEquals(listOf("x.y", "a.b"), (0 until c.getJSONArray("hidden").length()).map { c.getJSONArray("hidden").getString(it) })
        assertEquals("fr", c.getString("lang")); assertTrue(c.getBoolean("dream")); assertTrue(c.getBoolean("keyon"))   // the TV's own keys stay
        c = HomeConfig.merge(c, JSONObject().put("cols", 4).put("lang", "vi"))                                    // changes now belong to the kids' home (lang to the TV)
        c = HomeConfig.merge(c, pop("""{"switch":"p1"}"""))
        assertEquals(7, c.getInt("cols")); assertEquals("teal", c.getString("wall")); assertEquals("a.b", c.getJSONArray("dock").getString(0)); assertEquals("vi", c.getString("lang"))
        assertEquals("p1", HomeConfig.activeId(c))
        c = HomeConfig.merge(c, pop("""{"switch":"p2"}"""))
        assertEquals(4, c.getInt("cols"))                                                                         // the kids' home kept its change
        assertEquals(c.toString(), HomeConfig.clean(c).toString())                                                // a saved config reads back as it is
    }

    @Test fun profilesLimitsAndSanitizing() {
        var c = JSONObject()
        for (i in 1..HomeConfig.PROFILES_MAX + 3) c = HomeConfig.merge(c, pop("""{"add":{"name":"P$i"}}"""))
        assertEquals(HomeConfig.PROFILES_MAX, ids(c).size)
        c = HomeConfig.merge(c, pop("""{"rename":{"id":"p2","name":"  ${"x".repeat(40)}  "}}}"""))
        assertEquals(HomeConfig.PROFILE_NAME_MAX, c.getJSONArray("profiles").getJSONObject(1).getString("name").length)
        assertFalse(c.getJSONArray("profiles").getJSONObject(2).has("kids"))                                     // no kids switch: limits are TV Setup's
        assertEquals("p1", HomeConfig.merge(c, pop("""{"switch":"../x"}""")).getString("profile"))               // a bad or unknown id does nothing
        assertEquals("p1", HomeConfig.merge(c, pop("""{"switch":"p99"}""")).getString("profile"))
        assertEquals(null, HomeConfig.profileOp(JSONObject("""{"add":{"name":"  "},"del":"x/y"}""")))
        val bad = JSONObject().put("profiles", JSONArray().put(JSONObject().put("id", "p1").put("name", "a").put("conf", JSONObject())))     // one home is no choice
        assertFalse(HomeConfig.clean(bad).has("profiles"))
    }

    private fun conf(c: JSONObject, name: String) = c.getJSONArray("profiles").let { a -> (0 until a.length()).map { a.getJSONObject(it) }.first { it.getString("name") == name }.getJSONObject("conf") }

    @Test fun profilesPutSetsHomesByName() {
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("cols", 6).put("lang", "fr").put("dock", JSONArray(listOf("a.b"))))
        // a TV with one home: the first entry becomes it (renamed), the others are added; the TV's own keys stay
        c = HomeConfig.merge(c, pop("""{"put":[{"name":"Adults","conf":{"cols":7,"lang":"vi"}},{"name":"Kids","conf":{"cols":4,"dock":["k.k"],"qrs":{"qr1":{"wifi":"x"}}}}]}"""))
        assertEquals(listOf("p1", "p2"), ids(c)); assertEquals("p1", c.getString("profile"))
        assertEquals("Adults", c.getJSONArray("profiles").getJSONObject(0).getString("name"))
        assertEquals(7, c.getInt("cols")); assertEquals("a.b", c.getJSONArray("dock").getString(0)); assertEquals("fr", c.getString("lang"))   // the live home took cols, kept its dock
        assertEquals(4, conf(c, "Kids").getInt("cols")); assertEquals("k.k", conf(c, "Kids").getJSONArray("dock").getString(0))
        assertEquals(0, conf(c, "Kids").getJSONObject("qrs").length())                                                                  // a code never comes in from a client
        // the same name (any case) is replaced and keeps what was not sent; the home on is live at once; a new name is added up to the room
        c = HomeConfig.merge(c, pop("""{"put":[{"name":"kids","conf":{"cols":6}},{"name":"Guest","conf":{"cols":5}}]}"""))
        assertEquals(3, ids(c).size); assertEquals(6, conf(c, "Kids").getInt("cols")); assertEquals("k.k", conf(c, "Kids").getJSONArray("dock").getString(0))
        c = HomeConfig.merge(c, pop("""{"put":[{"name":"Adults","conf":{"cols":9}}]}"""))
        assertEquals(HomeConfig.COLS_MAX, c.getInt("cols")); assertEquals("p1", c.getString("profile"))
        for (i in 1..6) c = HomeConfig.merge(c, pop("""{"put":[{"name":"X$i","conf":{}}]}"""))
        assertEquals(HomeConfig.PROFILES_MAX, ids(c).size)                                                       // no room: ignored, never a sixth
        assertEquals(c.toString(), HomeConfig.clean(c).toString())
        assertEquals(null, HomeConfig.profileOp(JSONObject("""{"put":[{"name":" ","conf":{}},{"name":"A"},5]}""")))
    }

    @Test fun profilesConfIsWhatAClientMayRead() {
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("widgets", JSONArray(listOf("clock", "qr1"))).put("qrs", JSONObject().put("qr1", JSONObject().put("ssid", "s").put("pass", "secret"))).put("cols", 6))
        assertEquals(0, HomeConfig.profilesConf(c).length())                                                      // one home: none
        c = HomeConfig.merge(c, pop("""{"add":{"name":"Kids","empty":true}}"""))
        val l = HomeConfig.profilesConf(c)
        assertEquals(2, l.length()); assertEquals("p1", l.getJSONObject(0).getString("id"))
        assertEquals(6, l.getJSONObject(0).getJSONObject("conf").getInt("cols"))                                  // the home on: its live keys
        assertFalse(l.toString().contains("secret")); assertFalse(l.getJSONObject(0).getJSONObject("conf").has("qrs"))
        assertFalse(l.getJSONObject(0).getJSONObject("conf").getJSONArray("widgets").toString().contains("qr1"))
    }

    @Test fun profilesDeleteAndKeepOneHome() {
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("cols", 6))
        c = HomeConfig.merge(c, pop("""{"add":{"name":"B","empty":true}}"""))
        c = HomeConfig.merge(c, pop("""{"switch":"p2"}""")); c = HomeConfig.merge(c, JSONObject().put("cols", 3))
        c = HomeConfig.merge(c, pop("""{"del":"p2"}"""))                                                         // the home on is deleted: the other comes up, one left = no profiles
        assertFalse(c.has("profiles")); assertEquals(6, c.getInt("cols"))
        c = HomeConfig.merge(c, pop("""{"add":{"name":"B"}}""")); c = HomeConfig.merge(c, pop("""{"del":"p9"}"""))
        assertEquals(2, ids(c).size)
    }

    @Test fun aProfileLimitedToAListShowsOnlyThatSoALaterAppNeverAppears() {
        val have = listOf("com.a.one", "com.a.two", "com.a.three")
        val c = HomeConfig.merge(JSONObject(), JSONObject().put("hidden", JSONArray(listOf("com.a.three"))).put("dock", JSONArray(listOf("com.a.one"))))
        assertEquals(listOf("com.a.three"), HomeConfig.onlyHidden(c, null, have))                                   // no list: the profile's own hidden
        val more = have + "com.a.new"                                                                              // installed after the list was made
        assertEquals(listOf("com.a.three", "com.a.new"), HomeConfig.onlyHidden(c, setOf("com.a.two"), more))        // the dock's app stays, the new one is off
        assertEquals(more, HomeConfig.onlyHidden(JSONObject(), emptySet(), more))                                  // an empty list: nothing opens
    }

    @Test fun profileWallOfAGoneVideoFallsBack() {
        val vid = "vid:abcd1234"
        var c = HomeConfig.merge(JSONObject(), JSONObject().put("wall", vid).put("walls", JSONArray(listOf(vid))))
        c = HomeConfig.merge(c, pop("""{"add":{"name":"B"}}""")); c = HomeConfig.merge(c, JSONObject().put("wall", "teal"))
        c = HomeConfig.merge(c, pop("""{"switch":"p2"}"""), usable = { it != vid })
        assertEquals("night", c.getString("wall"))
    }

    @Test fun okOpensLeavesOutWidgetsWhoseOkActsInside() {
        assertFalse("open" in HomeConfig.options("recent").map { it.id })    // the marked app
        assertFalse("open" in HomeConfig.options("playing").map { it.id })   // play / pause
        assertTrue("open" in HomeConfig.options("weather").map { it.id })
    }

    @Test fun theLunarDateIsKeptOnlyOnceChosen() {
        assertFalse(HomeConfig.clean(JSONObject()).has("dlunar"))                 // absent = by language (Store.effective)
        assertEquals(false, HomeConfig.merge(JSONObject(), JSONObject().put("dlunar", false)).getBoolean("dlunar"))
        assertEquals(true, HomeConfig.clean(JSONObject().put("dlunar", true)).getBoolean("dlunar"))
        assertTrue(HomeConfig.lunarByDefault("vi")); assertFalse(HomeConfig.lunarByDefault("en"))
    }
}
