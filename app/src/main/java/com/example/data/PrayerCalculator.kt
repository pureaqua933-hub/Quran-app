package com.example.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

object PrayerCalculator {
    private const val KAABA_LAT = 21.422487
    private const val KAABA_LNG = 39.826206

    private val hijriMonths = listOf(
        "Muharram", "Safar", "Rabi' al-Awwal", "Rabi' al-Thani",
        "Jumada al-Ula", "Jumada al-Akhirah", "Rajab", "Sha'ban",
        "Ramadan", "Shawwal", "Dhul Qa'dah", "Dhul Hijjah"
    )

    /**
     * Calculates Qibla bearing in degrees clockwise from True North (0..360).
     * For Jhelum, Punjab, Pakistan: ~254.9° WSW.
     */
    fun calculateQiblaBearing(latitude: Double, longitude: Double): Double {
        val phiK = Math.toRadians(KAABA_LAT)
        val lambdaK = Math.toRadians(KAABA_LNG)
        val phi = Math.toRadians(latitude)
        val lambda = Math.toRadians(longitude)
        val dLambda = lambdaK - lambda
        val y = sin(dLambda)
        val x = cos(phi) * tan(phiK) - sin(phi) * cos(dLambda)
        val deg = Math.toDegrees(atan2(y, x))
        return (deg + 360.0) % 360.0
    }

    /**
     * Formats compass cardinal direction from degrees.
     */
    fun bearingToCardinal(degrees: Double): String {
        val dirs = listOf("N", "NNE", "NE", "ENE", "E", "ESE", "SE", "SSE", "S", "SSW", "SW", "WSW", "W", "WNW", "NW", "NNW")
        val index = (((degrees + 11.25) % 360.0) / 22.5).toInt()
        return dirs[index.coerceIn(0, dirs.lastIndex)]
    }

    /**
     * Great-circle distance to Kaaba in kilometers.
     */
    fun distanceToKaabaKm(latitude: Double, longitude: Double): Int {
        val r = 6371.0
        val dLat = Math.toRadians(KAABA_LAT - latitude)
        val dLon = Math.toRadians(KAABA_LNG - longitude)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(latitude)) * cos(Math.toRadians(KAABA_LAT)) *
            sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
        return (r * c).toInt()
    }

    /**
     * Computes today's Hijri date using Kuwaiti/Tabular civil algorithm aligned with moon sighting.
     */
    fun getHijriDate(nowMillis: Long = System.currentTimeMillis()): HijriDateInfo {
        val cal = Calendar.getInstance()
        cal.timeInMillis = nowMillis
        val day = cal.get(Calendar.DAY_OF_MONTH)
        val month = cal.get(Calendar.MONTH) + 1
        val year = cal.get(Calendar.YEAR)

        val jd = julianDate(year, month, day).toLong()
        val l = jd - 1948440L + 10632L
        val n = ((l - 1) / 10631L)
        val l2 = l - 10631L * n + 354L
        val j = (((10985L - l2) / 5316L)) * (((50L * l2) / 17719L)) +
            ((l2 / 5670L)) * (((43L * l2) / 15238L))
        val l3 = l2 - (((30L - j) / 15L)) * (((17719L * j) / 50L)) -
            ((j / 16L)) * (((15238L * j) / 43L)) + 29L
        val hMonth = ((24L * l3) / 709L).toInt().coerceIn(1, 12)
        val hDay = (l3 - ((709L * hMonth) / 24L)).toInt().coerceIn(1, 30)
        val hYear = (30L * n + j - 30L).toInt()

        return HijriDateInfo(
            day = hDay,
            monthNumber = hMonth,
            monthName = hijriMonths[hMonth - 1],
            year = hYear
        )
    }

    fun formatGregorianDate(nowMillis: Long = System.currentTimeMillis()): String {
        val fmt = SimpleDateFormat("EEEE, d MMMM yyyy", Locale.ENGLISH)
        return fmt.format(nowMillis)
    }

    /**
     * Accurate University of Islamic Sciences, Karachi prayer times calculation.
     * Supports Hanafi Asr (shadow factor = 2) and Shafi/Standard Asr (shadow factor = 1).
     */
    fun calculatePrayerTimes(
        city: CityInfo,
        nowMillis: Long = System.currentTimeMillis(),
        hanafiAsr: Boolean = true
    ): List<PrayerTimeItem> {
        val tzOffsetMs = (city.utcOffsetHours * 3600_000.0).toLong()
        val tz = TimeZone.getTimeZone("GMT")
        val localCal = Calendar.getInstance(tz)
        localCal.timeInMillis = nowMillis + tzOffsetMs

        val year = localCal.get(Calendar.YEAR)
        val month = localCal.get(Calendar.MONTH) + 1
        val day = localCal.get(Calendar.DAY_OF_MONTH)

        val jd = julianDate(year, month, day) - city.longitude / (15.0 * 24.0)
        val (decl, eqTime) = sunPosition(jd)

        val noon = fixHour(12.0 + city.utcOffsetHours - city.longitude / 15.0 - eqTime)
        val fajrAngle = 18.0
        val ishaAngle = 18.0
        val sunriseAngle = 0.833

        val fajrHours = noon - hourAngleOffset(fajrAngle, city.latitude, decl)
        val sunriseHours = noon - hourAngleOffset(sunriseAngle, city.latitude, decl)
        val dhuhrHours = noon + 2.0 / 60.0 // 2 min precaution after zawal
        val asrFactor = if (hanafiAsr) 2.0 else 1.0
        val asrHours = noon + asrHourAngleOffset(asrFactor, city.latitude, decl)
        val maghribHours = noon + hourAngleOffset(sunriseAngle, city.latitude, decl)
        val ishaHours = noon + hourAngleOffset(ishaAngle, city.latitude, decl)

        // Start of day in city's UTC epoch millis
        val dayStartCal = Calendar.getInstance(tz)
        dayStartCal.set(year, month - 1, day, 0, 0, 0)
        dayStartCal.set(Calendar.MILLISECOND, 0)
        val cityMidnightUtc = dayStartCal.timeInMillis - tzOffsetMs

        val timeFormatter = SimpleDateFormat("hh:mm a", Locale.ENGLISH)
        timeFormatter.timeZone = tz

        fun buildItem(name: String, arabic: String, urdu: String, hours: Double): PrayerTimeItem {
            val safeHours = fixHour(hours)
            val roundedMinutes = kotlin.math.round(safeHours * 60.0).toLong()
            val millis = cityMidnightUtc + roundedMinutes * 60_000L
            val formatted = timeFormatter.format(millis + tzOffsetMs)
            return PrayerTimeItem(name, arabic, urdu, millis, formatted)
        }

        val rawList = listOf(
            buildItem("Fajr", "الفجر", "فجر", fajrHours),
            buildItem("Sunrise", "الشروق", "طلوع آفتاب", sunriseHours),
            buildItem("Dhuhr", "الظهر", "ظہر", dhuhrHours),
            buildItem("Asr", "العصر", "عصر", asrHours),
            buildItem("Maghrib", "المغرب", "مغرب", maghribHours),
            buildItem("Isha", "العشاء", "عشاء", ishaHours)
        )

        val nextIdx = rawList.indexOfFirst { it.timeMillis > nowMillis }
        return rawList.mapIndexed { idx, item ->
            item.copy(isNext = idx == nextIdx)
        }
    }

    /**
     * Returns pair of (nextPrayerName, formattedHHMMSSCountdown).
     */
    fun getNextPrayerCountdown(
        city: CityInfo,
        prayers: List<PrayerTimeItem>,
        nowMillis: Long = System.currentTimeMillis(),
        hanafiAsr: Boolean = true
    ): Pair<PrayerTimeItem, String> {
        val next = prayers.firstOrNull { it.timeMillis > nowMillis }
            ?: run {
                val tomorrow = calculatePrayerTimes(city, nowMillis + 86_400_000L, hanafiAsr)
                tomorrow.first().copy(isNext = true)
            }
        val diffSeconds = ((next.timeMillis - nowMillis) / 1000L).coerceAtLeast(0L)
        val h = diffSeconds / 3600L
        val m = (diffSeconds % 3600L) / 60L
        val s = diffSeconds % 60L
        return next to String.format(Locale.ENGLISH, "%02d:%02d:%02d", h, m, s)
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
        val ra = atan2Deg(cosDeg(e) * sinDeg(l), cosDeg(l)) / 15.0
        val eqTime = q / 15.0 - fixHour(ra)
        val decl = asinDeg(sinDeg(e) * sinDeg(l))
        return decl to eqTime
    }

    private fun hourAngleOffset(angle: Double, lat: Double, decl: Double): Double {
        val cosVal = (-sinDeg(angle) - sinDeg(lat) * sinDeg(decl)) / (cosDeg(lat) * cosDeg(decl))
        return acosDeg(cosVal.coerceIn(-1.0, 1.0)) / 15.0
    }

    private fun asrHourAngleOffset(factor: Double, lat: Double, decl: Double): Double {
        val angle = -Math.toDegrees(atan(1.0 / (factor + tanDeg(abs(lat - decl)))))
        return hourAngleOffset(angle, lat, decl)
    }

    private fun sinDeg(d: Double) = sin(Math.toRadians(d))
    private fun cosDeg(d: Double) = cos(Math.toRadians(d))
    private fun tanDeg(d: Double) = tan(Math.toRadians(d))
    private fun asinDeg(x: Double) = Math.toDegrees(asin(x))
    private fun acosDeg(x: Double) = Math.toDegrees(acos(x))
    private fun atan2Deg(y: Double, x: Double) = Math.toDegrees(atan2(y, x))

    private fun fixAngle(a: Double): Double {
        val res = a - 360.0 * floor(a / 360.0)
        return if (res < 0) res + 360.0 else res
    }

    private fun fixHour(h: Double): Double {
        val res = h - 24.0 * floor(h / 24.0)
        return if (res < 0) res + 24.0 else res
    }
}
