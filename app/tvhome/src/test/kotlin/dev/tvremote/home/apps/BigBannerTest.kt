package dev.tvremote.home.apps

import android.app.Application
import android.graphics.BitmapFactory
import android.graphics.drawable.BitmapDrawable
import androidx.test.core.app.ApplicationProvider
import dev.tvremote.home.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** An app's banner too big for the heap must not take Home down (crash 43667044): read smaller from the file, or no picture. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class BigBannerTest {
    private val c get() = ApplicationProvider.getApplicationContext<Application>()
    private val whole get() = BitmapFactory.decodeResource(c.resources, R.drawable.banner, BitmapFactory.Options().apply { inScaled = false })

    @Test fun aBigOneIsReadSmaller() {
        val w = whole.width
        val b = (sampled(c, c.resources, R.drawable.banner, 320, w - 1) as BitmapDrawable).bitmap
        assertEquals(w / 2, b.width)
        assertEquals(whole.height / 2, b.height)
    }

    @Test fun oneThatFitsOrIsXmlIsLeftToTheSystem() {
        assertNull(sampled(c, c.resources, R.drawable.banner, 320, 100_000))
        assertNull(sampled(c, c.resources, R.drawable.ic_tv, 320, 1))
    }

    @Test fun noMemoryIsNoPicture() {
        assertNull(pic<Any> { throw OutOfMemoryError() })
        assertTrue(pic { true }!!)
    }
}
