package dev.tvremote.home.wall

import android.graphics.BitmapFactory
import android.graphics.ColorSpace
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** A wallpaper is read into sRGB where Android can (8+); older ones are left alone (the field is not there). */
@RunWith(RobolectricTestRunner::class)
class SrgbTest {
    @Test @Config(sdk = [34]) fun readIntoSrgb() = assertEquals(ColorSpace.get(ColorSpace.Named.SRGB), Wall.srgb(BitmapFactory.Options()).inPreferredColorSpace)

    @Test @Config(sdk = [23]) fun oldAndroidIsLeftAlone() = assertNotNull(Wall.srgb(BitmapFactory.Options()))
}
