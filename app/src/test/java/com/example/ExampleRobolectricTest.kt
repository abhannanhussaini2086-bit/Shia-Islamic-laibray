package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.tools.IslamicCalendarCalculator
import com.example.tools.PrayerTimesCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name and calculators work accurately`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Shia Islamic Library", appName)

        val qiblaDhaka = PrayerTimesCalculator.calculateQiblaBearing(23.8103, 90.4125)
        assertTrue(qiblaDhaka in 270.0..285.0)

        val hijri = IslamicCalendarCalculator.gregorianToHijri(2026, 12, 3)
        assertTrue(hijri.year >= 1447)
    }
}
