package dev.tvremote.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The clock widget's time zone option: its label "City · UTC +1" (no DST / STD) and the day line in the chosen zone. */
class ZoneLabelTest {
    @Test fun labels() {
        assertEquals("Paris · UTC +1", WidgetSettings.zoneLabel("Paris", 60))
        assertEquals("New York · UTC -5", WidgetSettings.zoneLabel("New York", -300))
        assertEquals("Kolkata · UTC +5:30", WidgetSettings.zoneLabel("Kolkata", 330))
        assertEquals("Reykjavik · UTC", WidgetSettings.zoneLabel("Reykjavik", 0))
    }

    @Test fun everyCityIsAKnownZone() {
        HomeConfig.CITIES.forEach { assertTrue(it, java.util.TimeZone.getTimeZone(it).id == it) }
    }

    @Test fun viDayFollowsTheZone() {
        val d = java.util.Date(1_700_000_000_000L)   // Tue 2023-11-14 22:13 UTC: already Wednesday in Tokyo
        assertEquals("T3", dev.tvremote.home.widgets.viDay(d, java.util.TimeZone.getTimeZone("UTC")))
        assertEquals("T4", dev.tvremote.home.widgets.viDay(d, java.util.TimeZone.getTimeZone("Asia/Tokyo")))
    }
}
