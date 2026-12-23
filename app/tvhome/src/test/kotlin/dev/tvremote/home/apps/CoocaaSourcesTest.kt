package dev.tvremote.home.apps

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowContentResolver

/** Coocaa's two source providers: the second answers when the first is missing, empty, broken or has other columns. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class CoocaaSourcesTest {
    private class Fake(val answer: () -> Cursor?) : ContentProvider() {
        override fun onCreate() = true
        override fun query(u: Uri, p: Array<out String>?, s: String?, a: Array<out String>?, o: String?) = answer()
        override fun getType(u: Uri): String? = null
        override fun insert(u: Uri, v: ContentValues?): Uri? = null
        override fun delete(u: Uri, s: String?, a: Array<out String>?) = 0
        override fun update(u: Uri, v: ContentValues?, s: String?, a: Array<out String>?) = 0
    }

    private fun cursor(vararg rows: Array<Any?>) = MatrixCursor(arrayOf("sourceName", "sourceIndex", "displayName")).apply { rows.forEach { addRow(it) } }
    private fun main(answer: () -> Cursor?) = ShadowContentResolver.registerProviderInternal("com.skyworth.tv.provider", Fake(answer))
    private fun sdk(answer: () -> Cursor?) = ShadowContentResolver.registerProviderInternal("com.skyworth.tv.sdk.provider", Fake(answer))
    private fun read() = Inputs.coocaaSources(RuntimeEnvironment.getApplication().contentResolver)
    private val hdmi = listOf(Triple("HDMI", 1, "Box"))

    @Test fun noProviderListsNothing() = assertEquals(emptyList<Any>(), read())

    @Test fun theFirstProviderWins() {
        main { cursor(arrayOf("HDMI", 1, "Box")) }; sdk { cursor(arrayOf("AV", 0, "Video")) }
        assertEquals(hdmi, read())
    }

    @Test fun missingFallsBack() { sdk { cursor(arrayOf("HDMI", 1, "Box")) }; assertEquals(hdmi, read()) }

    @Test fun emptyNullBrokenAndStrangeColumnsFallBack() {
        sdk { cursor(arrayOf("HDMI", 1, "Box")) }
        for (bad in listOf<() -> Cursor?>({ cursor() }, { null }, { throw SecurityException("no") }, { MatrixCursor(arrayOf("x")).apply { addRow(arrayOf("y")) } })) {
            main(bad)
            assertEquals(hdmi, read())
        }
    }

    @Test fun namelessRowsAreSkippedAndAnEmptyLabelIsTheName() {
        main { cursor(arrayOf(null, 0, "x"), arrayOf("AV", 0, "")) }
        assertEquals(listOf(Triple("AV", 0, "AV")), read())
    }
}
