package com.example.tools

import java.util.Calendar
import java.util.TimeZone
import kotlin.math.PI
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

data class CityPreset(
    val id: String,
    val nameBn: String,
    val nameAr: String,
    val nameEn: String,
    val latitude: Double,
    val longitude: Double,
    val timeZoneId: String
)

data class ShiaPrayerTimes(
    val locationLabel: String,
    val fajr: String,
    val sunrise: String,
    val dhuhr: String,
    val asr: String,
    val sunset: String,
    val maghrib: String,
    val isha: String,
    val midnight: String,
    val qiblaBearingDegrees: Double
)

object PrayerTimesCalculator {

    const val KAABA_LAT = 21.422487
    const val KAABA_LON = 39.826206

    val presetCities = listOf(
        CityPreset("dhaka", "ঢাকা, বাংলাদেশ", "دكا، بنغلاديش", "Dhaka, Bangladesh", 23.8103, 90.4125, "Asia/Dhaka"),
        CityPreset("chittagong", "চট্টগ্রাম, বাংলাদেশ", "شيتاغونغ، بنغلاديش", "Chattogram, Bangladesh", 22.3569, 91.7832, "Asia/Dhaka"),
        CityPreset("sylhet", "সিলেট, বাংলাদেশ", "سيلهيت، بنغلاديش", "Sylhet, Bangladesh", 24.8949, 91.8687, "Asia/Dhaka"),
        CityPreset("rajshahi", "রাজশাহী, বাংলাদেশ", "راجشاهي، بنغلاديش", "Rajshahi, Bangladesh", 24.3745, 88.6042, "Asia/Dhaka"),
        CityPreset("najaf", "নাজাফ আল-আশরাফ, ইরাক", "النجف الأشرف، العراق", "Najaf al-Ashraf, Iraq", 32.0000, 44.3300, "Asia/Baghdad"),
        CityPreset("karbala", "কারবালা আল-মুকাদ্দাসাহ, ইরাক", "كربلاء المقدسة، العراق", "Karbala, Iraq", 32.6160, 44.0249, "Asia/Baghdad"),
        CityPreset("mashhad", "মাশহাদ, ইরান", "مشهد المقدسة، إيران", "Mashhad, Iran", 36.2605, 59.6168, "Asia/Tehran"),
        CityPreset("qom", "কোম, ইরান", "قم المقدسة، إيران", "Qom, Iran", 34.6416, 50.8746, "Asia/Tehran"),
        CityPreset("london", "লন্ডন, যুক্তরাজ্য", "لندن، المملكة المتحدة", "London, UK", 51.5072, -0.1276, "Europe/London")
    )

    fun findCity(id: String): CityPreset =
        presetCities.firstOrNull { it.id == id } ?: presetCities.first()

    fun calculateQiblaBearing(latitude: Double, longitude: Double): Double {
        val phiK = Math.toRadians(KAABA_LAT)
        val lambdaK = Math.toRadians(KAABA_LON)
        val phi = Math.toRadians(latitude)
        val lambda = Math.toRadians(longitude)
        val deltaLambda = lambdaK - lambda
        val y = sin(deltaLambda) * cos(phiK)
        val x = cos(phi) * sin(phiK) - sin(phi) * cos(phiK) * cos(deltaLambda)
        val bearing = Math.toDegrees(atan2(y, x))
        return (bearing + 360.0) % 360.0
    }

    /**
     * Calculates prayer times using the Shia Ithna-Ashari (Leva Institute Qom / Jafari) standard:
     * Fajr angle: 16°, Sunset/Maghrib angle: 4° below horizon, Isha angle: 14°,
     * Midnight: midpoint between Sunset and Fajr (Jafari convention).
     */
    fun calculateJafariPrayerTimes(
        latitude: Double,
        longitude: Double,
        locationLabel: String,
        timeZone: TimeZone = TimeZone.getDefault(),
        calendar: Calendar = Calendar.getInstance(timeZone)
    ): ShiaPrayerTimes {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val tzOffsetHours = timeZone.getOffset(calendar.timeInMillis) / 3600000.0

        val jd = julianDate(year, month, day) - longitude / (15.0 * 24.0)
        val (decl, eqTime) = sunPosition(jd)

        val dhuhr = 12.0 + tzOffsetHours - longitude / 15.0 - eqTime
        val sunrise = dhuhr - hourAngle(latitude, decl, 0.833)
        val sunset = dhuhr + hourAngle(latitude, decl, 0.833)
        val fajr = dhuhr - hourAngle(latitude, decl, 16.0)
        val maghrib = dhuhr + hourAngle(latitude, decl, 4.0)
        val isha = dhuhr + hourAngle(latitude, decl, 14.0)
        val asr = dhuhr + asrHourAngle(latitude, decl, 1.0)

        // Jafari midnight = midpoint between sunset and next fajr
        val nightDuration = (fajr + 24.0) - sunset
        val midnight = (sunset + nightDuration / 2.0) % 24.0

        return ShiaPrayerTimes(
            locationLabel = locationLabel,
            fajr = formatHours(fajr),
            sunrise = formatHours(sunrise),
            dhuhr = formatHours(dhuhr),
            asr = formatHours(asr),
            sunset = formatHours(sunset),
            maghrib = formatHours(maghrib),
            isha = formatHours(isha),
            midnight = formatHours(midnight),
            qiblaBearingDegrees = calculateQiblaBearing(latitude, longitude)
        )
    }

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun sunPosition(jd: Double): Pair<Double, Double> {
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * sinDeg(g) + 0.020 * sinDeg(2 * g))
        val e = 23.439 - 0.00000036 * d
        val ra = Math.toDegrees(atan2(cosDeg(e) * sinDeg(l), cosDeg(l))) / 15.0
        val decl = Math.toDegrees(asin(sinDeg(e) * sinDeg(l)))
        val eqTime = q / 15.0 - fixHour(ra)
        return decl to eqTime
    }

    private fun hourAngle(lat: Double, decl: Double, angle: Double): Double {
        val term = (-sinDeg(angle) - sinDeg(lat) * sinDeg(decl)) / (cosDeg(lat) * cosDeg(decl))
        val clamped = term.coerceIn(-1.0, 1.0)
        return Math.toDegrees(acos(clamped)) / 15.0
    }

    private fun asrHourAngle(lat: Double, decl: Double, factor: Double): Double {
        val angle = -Math.toDegrees(atan2(1.0, factor + tan(Math.toRadians(kotlin.math.abs(lat - decl)))))
        val term = (sinDeg(angle) - sinDeg(lat) * sinDeg(decl)) / (cosDeg(lat) * cosDeg(decl))
        val clamped = term.coerceIn(-1.0, 1.0)
        return Math.toDegrees(acos(clamped)) / 15.0
    }

    private fun sinDeg(d: Double) = sin(d * PI / 180.0)
    private fun cosDeg(d: Double) = cos(d * PI / 180.0)
    private fun fixAngle(a: Double): Double {
        val r = a % 360.0
        return if (r < 0) r + 360.0 else r
    }

    private fun fixHour(h: Double): Double {
        val r = h % 24.0
        return if (r < 0) r + 24.0 else r
    }

    private fun formatHours(rawHours: Double): String {
        val hNorm = fixHour(rawHours)
        val totalMinutes = kotlin.math.round(hNorm * 60.0).toInt() % (24 * 60)
        val hours24 = totalMinutes / 60
        val mins = totalMinutes % 60
        val amPm = if (hours24 < 12) "AM" else "PM"
        val hours12 = when {
            hours24 == 0 -> 12
            hours24 > 12 -> hours24 - 12
            else -> hours24
        }
        return "%02d:%02d %s".format(hours12, mins, amPm)
    }
}
