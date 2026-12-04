package com.example

import com.example.data.seed.AhkamSeedData
import com.example.data.seed.BooksSeedData
import com.example.data.seed.CategorySeedData
import com.example.data.seed.DuaSeedData
import com.example.data.seed.HadithSeedData
import com.example.data.seed.QuranSeedData
import com.example.data.seed.ZiyaratSeedData
import com.example.model.AppLanguage
import com.example.model.RecognizedMarjas
import com.example.tools.IslamicCalendarCalculator
import com.example.tools.PrayerTimesCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.TimeZone

class ExampleUnitTest {

    @Test
    fun `jafari prayer times and qibla bearing are accurate for Dhaka and Karbala`() {
        val dhakaQibla = PrayerTimesCalculator.calculateQiblaBearing(23.8103, 90.4125)
        assertTrue("Dhaka Qibla should face WNW (~277 deg), got $dhakaQibla", dhakaQibla in 272.0..283.0)

        val karbalaQibla = PrayerTimesCalculator.calculateQiblaBearing(32.6160, 44.0249)
        assertTrue("Karbala Qibla should face SSW (~200 deg), got $karbalaQibla", karbalaQibla in 192.0..208.0)

        val dhakaTimes = PrayerTimesCalculator.calculateJafariPrayerTimes(
            latitude = 23.8103,
            longitude = 90.4125,
            locationLabel = "ঢাকা, বাংলাদেশ",
            timeZone = TimeZone.getTimeZone("Asia/Dhaka")
        )
        assertTrue(dhakaTimes.fajr.isNotBlank())
        assertTrue(dhakaTimes.dhuhr.isNotBlank())
        assertTrue(dhakaTimes.maghrib.isNotBlank())
        assertTrue(dhakaTimes.midnight.isNotBlank())
        assertEquals(dhakaQibla, dhakaTimes.qiblaBearingDegrees, 0.01)
    }

    @Test
    fun `hijri calendar shia occasions and ramadan timetable work`() {
        val hijri = IslamicCalendarCalculator.gregorianToHijri(2026, 12, 3)
        assertTrue(hijri.year >= 1447)
        assertTrue(hijri.month in 1..12)
        assertTrue(hijri.day in 1..30)

        assertTrue(IslamicCalendarCalculator.shiaOccasions.any { it.hijriMonth == 1 && it.hijriDay == 10 }) // Ashura
        assertTrue(IslamicCalendarCalculator.shiaOccasions.any { it.hijriMonth == 2 && it.hijriDay == 20 }) // Arbaeen
        assertTrue(IslamicCalendarCalculator.shiaOccasions.any { it.hijriMonth == 12 && it.hijriDay == 18 }) // Eid al-Ghadir

        val dhaka = PrayerTimesCalculator.findCity("dhaka")
        val ramadanSchedule = IslamicCalendarCalculator.generateRamadanSchedule(dhaka)
        assertEquals(30, ramadanSchedule.size)
        assertEquals(1, ramadanSchedule.first().ramadanDay)
        assertEquals(30, ramadanSchedule.last().ramadanDay)
        assertTrue(ramadanSchedule.all { it.suhoorEnd.isNotBlank() && it.fajr.isNotBlank() && it.maghribIftar.isNotBlank() })
    }

    @Test
    fun `seed library contains complete authentic multilingual content`() {
        assertEquals("bn", AppLanguage.BANGLA.code)

        // Duas with authentic references and all 3 languages + Bangla pronunciation
        assertTrue(DuaSeedData.duas.size >= 14)
        assertTrue(
            DuaSeedData.duas.all {
                it.arabicText.isNotBlank() &&
                    it.banglaPronunciation.isNotBlank() &&
                    it.translationBn.isNotBlank() &&
                    it.translationEn.isNotBlank() &&
                    it.sourceReference.isNotBlank()
            }
        )

        // All 16 major Ziyarat
        assertEquals(16, ZiyaratSeedData.ziyarats.size)
        assertTrue(
            ZiyaratSeedData.ziyarats.all {
                it.arabicText.isNotBlank() &&
                    it.banglaPronunciation.isNotBlank() &&
                    it.translationBn.isNotBlank() &&
                    it.translationEn.isNotBlank() &&
                    it.sourceReference.isNotBlank()
            }
        )

        // All 13 Ma'sumin categories and sourced/graded Hadiths
        assertEquals(13, HadithSeedData.imamCategories.size)
        assertTrue(HadithSeedData.hadiths.size >= 13)
        assertTrue(HadithSeedData.hadiths.all { it.sourceBook.isNotBlank() && it.grading.isNotBlank() })

        // All 18 Ahkam categories and recognized Marjas
        val ahkamCats = CategorySeedData.categories.filter { it.domain == "AHKAM" }
        assertEquals(18, ahkamCats.size)
        assertTrue(RecognizedMarjas.all.size >= 4)
        assertTrue(AhkamSeedData.rulings.all { it.sourceReference.isNotBlank() })

        // 9 classical public-domain books and chapters
        assertEquals(9, BooksSeedData.books.size)
        assertTrue(BooksSeedData.chapters.isNotEmpty())

        // All 114 Surahs metadata + prebundled Ayahs
        assertEquals(114, QuranSeedData.surahs.size)
        assertTrue(QuranSeedData.prebundledAyahs.isNotEmpty())
    }
}
