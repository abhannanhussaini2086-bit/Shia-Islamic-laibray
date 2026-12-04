package com.example.tools

import java.util.Calendar
import kotlin.math.floor

data class HijriDate(
    val day: Int,
    val month: Int,
    val year: Int,
    val monthNameBn: String,
    val monthNameAr: String,
    val monthNameEn: String
)

data class ShiaOccasion(
    val hijriMonth: Int,
    val hijriDay: Int,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val descriptionBn: String,
    val descriptionEn: String,
    val isMartyrdomOrMourning: Boolean = false
)

data class RamadanDaySchedule(
    val ramadanDay: Int,
    val suhoorEnd: String,
    val fajr: String,
    val maghribIftar: String
)

object IslamicCalendarCalculator {

    private val monthsBn = listOf(
        "মুহাররম", "সফর", "রবিউল আউয়াল", "রবিউস সানি",
        "জমাদিউল আউয়াল", "জমাদিউস সানি", "রজব", "শাবান",
        "রমজান", "শাওয়াল", "জিলক্বদ", "জিলহজ্জ"
    )
    private val monthsAr = listOf(
        "محرم", "صفر", "ربيع الأول", "ربيع الآخر",
        "جمادى الأولى", "جمادى الآخرة", "رجب", "شعبان",
        "رمضان", "شوال", "ذو القعدة", "ذو الحجة"
    )
    private val monthsEn = listOf(
        "Muharram", "Safar", "Rabi al-Awwal", "Rabi al-Thani",
        "Jumada al-Awwal", "Jumada al-Thani", "Rajab", "Sha'ban",
        "Ramadan", "Shawwal", "Dhu al-Qi'dah", "Dhu al-Hijjah"
    )

    fun todayHijri(calendar: Calendar = Calendar.getInstance()): HijriDate {
        val gYear = calendar.get(Calendar.YEAR)
        val gMonth = calendar.get(Calendar.MONTH) + 1
        val gDay = calendar.get(Calendar.DAY_OF_MONTH)
        return gregorianToHijri(gYear, gMonth, gDay)
    }

    fun gregorianToHijri(year: Int, month: Int, day: Int): HijriDate {
        var y = year
        var m = month
        if (m < 3) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        val jd = floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524

        val l = jd - 1948440 + 10632
        val n = floor((l - 1) / 10631.0)
        val l2 = l - 10631 * n + 354
        val j = (floor((10985 - l2) / 5316.0) * floor((50 * l2) / 17719.0)) +
            (floor(l2 / 5670.0) * floor((43 * l2) / 15238.0))
        val l3 = l2 - (floor((30 - j) / 15.0) * floor((17719 * j) / 50.0)) -
            (floor(j / 16.0) * floor((15238 * j) / 43.0)) + 29
        val hMonth = floor((24 * l3) / 709.0).toInt().coerceIn(1, 12)
        val hDay = (l3 - floor((709 * hMonth) / 24.0)).toInt().coerceIn(1, 30)
        val hYear = (30 * n + j - 30).toInt()

        return HijriDate(
            day = hDay,
            month = hMonth,
            year = hYear,
            monthNameBn = monthsBn[hMonth - 1],
            monthNameAr = monthsAr[hMonth - 1],
            monthNameEn = monthsEn[hMonth - 1]
        )
    }

    val shiaOccasions: List<ShiaOccasion> = listOf(
        ShiaOccasion(1, 1, "হিজরি নববর্ষ ও মুহাররমের শোক শুরু", "بداية السنة الهجرية وشهر محرم", "Islamic New Year & Muharram Begins", "কারবালার শোকের মাস মুহাররম শুরু।", "Beginning of Muharram mourning season.", true),
        ShiaOccasion(1, 9, "তাসুআ (হযরত আব্বাস আ.-এর স্মরণ)", "تاسوعاء الحسين (ع)", "Tasu'a (9th Muharram)", "হযরত আবুল ফজল আব্বাস (আ.)-এর ত্যাগ ও কারবালার নবম দিন।", "9th Muharram commemorating Hazrat Abbas ibn Ali (a.s.).", true),
        ShiaOccasion(1, 10, "আশুরা (ইমাম হুসাইন আ.-এর শাহাদাত)", "يوم عاشوراء — استشهاد الإمام الحسين (ع)", "Day of Ashura (Martyrdom of Imam Hussain a.s.)", "৬১ হিজরিতে কারবালায় ইমাম হুসাইন (আ.) ও তাঁর ৭২ সঙ্গীর শাহাদাত। জিয়ারতে আশুরা পাঠ।", "Martyrdom of Imam Hussain (a.s.) and his companions at Karbala (61 AH).", true),
        ShiaOccasion(2, 20, "আরবাঈন (চেহলাম — ইমাম হুসাইন আ.)", "أربعين الإمام الحسين (ع)", "Arbaeen (40th Day of Ashura)", "আশুরার ৪০তম দিন; জিয়ারতে আরবাঈন পাঠ মুস্তাহাব।", "40th day after Ashura; reciting Ziyarat Arbaeen.", true),
        ShiaOccasion(2, 28, "মহানবী (সা.) ও ইমাম হাসান (আ.)-এর ওফাত/শাহাদাত", "وفاة النبي محمد (ص) وشهادة الإمام الحسن (ع)", "Passing of Prophet Muhammad (s.a.w.) & Imam Hasan (a.s.)", "শোক ও দরূদ পাঠের দিবস।", "Day of remembrance and mourning.", true),
        ShiaOccasion(3, 17, "মহানবী (সা.) ও ইমাম সাদিক (আ.)-এর বিলাদাত", "ولادة النبي محمد (ص) والإمام الصادق (ع)", "Birth of Prophet Muhammad (s.a.w.) & Imam al-Sadiq (a.s.)", "মুসলিম ঐক্য সপ্তাহ ও আনন্দ দিবস।", "Celebration of the Noble Prophet's and 6th Imam's birth.", false),
        ShiaOccasion(6, 3, "হযরত ফাতেমা যাহরা (সা.আ.)-এর শাহাদাত", "استشهاد السيدة فاطمة الزهراء (س)", "Martyrdom of Sayyida Fatima al-Zahra (s.a.)", "ফাতেমিয়া শোক দিবস (তাঁর জিয়ারত পাঠ)।", "Fatimiyyah commemoration of Lady Fatima (s.a.).", true),
        ShiaOccasion(7, 13, "ইমাম আলী (আ.)-এর শুভ বিলাদাত (পবিত্র কাবায়)", "ولادة أمير المؤمنين علي (ع) في الكعبة", "Birth of Imam Ali (a.s.) inside the Kaaba", "রজব মাসের ১৩ তারিখ পবিত্র কাবা শরীফে জন্ম।", "Birth of Amir al-Mu'minin inside the Holy Kaaba.", false),
        ShiaOccasion(7, 27, "মাবআস (নবুওয়াত প্রকাশ দিবস)", "يوم المبعث النبوي الشريف", "Yawm al-Mab'ath (Prophetic Mission)", "মহানবী (সা.)-এর আনুষ্ঠানিক নবুওয়াত ঘোষণা।", "Anniversary of the Prophetic Mission.", false),
        ShiaOccasion(8, 3, "ইমাম হুসাইন (আ.)-এর শুভ বিলাদাত", "ولادة الإمام الحسين (ع)", "Birth of Imam Hussain (a.s.)", "৩ শাবান আনন্দ ও শুকরিয়া দিবস।", "Birth of the 3rd Imam in Medina.", false),
        ShiaOccasion(8, 15, "নিম-ই শাবান (ইমাম আল-মাহদী আ.-এর বিলাদাত)", "ولادة الإمام المهدي المنتظر (عج) — النصف من شعبان", "15th Sha'ban — Birth of Imam al-Mahdi (a.s.)", "শবে বরাত ও ১২তম ইমাম হুজ্জাত ইবনুল হাসান (আ.)-এর শুভ জন্মদিন।", "Birth of the 12th Imam and Night of Mercy.", false),
        ShiaOccasion(9, 19, "ইমাম আলী (আ.)-এর মাথায় আঘাত ও প্রথম কদর রাত্রি", "ليلة القدر الأولى وضربة الإمام علي (ع)", "19th Ramadan — Night of Qadr & Strike on Imam Ali (a.s.)", "লাইলাতুল কদরের ইবাদত ও জওশান কাবীর পাঠ।", "First potential Night of Decree and assault on Imam Ali (a.s.) in Kufa.", true),
        ShiaOccasion(9, 21, "ইমাম আলী (আ.)-এর শাহাদাত ও কদর রাত্রি", "استشهاد أمير المؤمنين علي (ع) وليلة القدر", "21st Ramadan — Martyrdom of Imam Ali (a.s.)", "মসজিদে কুফায় ইমাম আলী (আ.)-এর শাহাদাত ও শবে কদর।", "Martyrdom of Imam Ali (a.s.) and second major Night of Decree.", true),
        ShiaOccasion(9, 23, "শ্রেষ্ঠ লাইলাতুল কদর (২৩ রমজান)", "ليلة القدر الكبرى (٢٣ رمضان)", "23rd Ramadan — Major Night of Decree", "কুরআন মাথায় রেখে তওবা, জওশান কাবীর ও আমল।", "Primary Night of Qadr in Shia tradition.", false),
        ShiaOccasion(10, 1, "ঈদুল ফিতর", "عيد الفطر المبارك", "Eid al-Fitr", "রমজানের সমাপ্তি, জাকাতুল ফিতরাহ ও ঈদের নামাজ।", "Celebration marking the end of Ramadan.", false),
        ShiaOccasion(12, 9, "আরাফাহ দিবস (দোয়ায়ে আরাফাহ)", "يوم عرفة", "Day of Arafah", "ইমাম হুসাইন (আ.)-এর দোয়ায়ে আরাফাহ পাঠের দিন।", "Day of Arafah and recitation of Dua Arafah.", false),
        ShiaOccasion(12, 10, "ঈদুল আজহা", "عيد الأضحى المبارك", "Eid al-Adha", "হজের সমাপ্তি ও কোরবানি।", "Feast of Sacrifice.", false),
        ShiaOccasion(12, 18, "ঈদুল গাদীর (শ্রেষ্ঠ ঈদ)", "عيد الغدير الأغر", "Eid al-Ghadir", "গাদীর খুম্মে ইমাম আলী (আ.)-এর বেলায়েত ঘোষণার মহান দিবস।", "Anniversary of the Prophet's declaration at Ghadir Khumm.", false),
        ShiaOccasion(12, 24, "ঈদুল মুবাহালা", "يوم المباهلة", "Day of Mubahala", "নাজরানের খ্রিস্টানদের সাথে সত্যের মোকাবেলায় আহলে বাইতের বিজয়।", "Event of Mubahala featuring the Ahl al-Bayt (Qur'an 3:61).", false)
    )

    fun generateRamadanSchedule(city: CityPreset): List<RamadanDaySchedule> {
        val baseCal = Calendar.getInstance()
        return (1..30).map { day ->
            val dayCal = (baseCal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, day - 1) }
            val times = PrayerTimesCalculator.calculateJafariPrayerTimes(
                latitude = city.latitude,
                longitude = city.longitude,
                locationLabel = city.nameEn,
                calendar = dayCal
            )
            RamadanDaySchedule(
                ramadanDay = day,
                suhoorEnd = times.fajr,
                fajr = times.fajr,
                maghribIftar = times.maghrib
            )
        }
    }
}
