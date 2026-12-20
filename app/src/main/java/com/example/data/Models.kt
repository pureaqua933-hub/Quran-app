package com.example.data

data class CityInfo(
    val id: String,
    val name: String,
    val region: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val utcOffsetHours: Double
) {
    val displayFull: String get() = "$name, $region, $country"
    val displayShort: String get() = "$name, $country"
}

data class PrayerTimeItem(
    val name: String,
    val arabicName: String,
    val urduName: String,
    val timeMillis: Long,
    val formattedTime: String,
    val isNext: Boolean = false
)

data class HijriDateInfo(
    val day: Int,
    val monthNumber: Int,
    val monthName: String,
    val year: Int
) {
    val formatted: String get() = "$day $monthName $year AH"
}

data class SurahInfo(
    val number: Int,
    val arabicName: String,
    val englishName: String,
    val meaning: String,
    val revelationType: String,
    val totalAyahs: Int
) {
    val audioUrl: String
        get() = "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/$number.mp3"
}

data class AyahItem(
    val numberInSurah: Int,
    val arabicText: String,
    val urduTranslation: String
)

data class SurahDetailData(
    val surah: SurahInfo,
    val ayahs: List<AyahItem>,
    val isFromOfflineCache: Boolean = false
)

data class DuaItem(
    val id: Int,
    val title: String,
    val category: String,
    val arabic: String,
    val urdu: String,
    val englishMeaning: String,
    val reference: String
)

data class AcademyCourse(
    val id: String,
    val title: String,
    val arabicTitle: String,
    val description: String,
    val duration: String,
    val schedule: String
)

data class TeacherInfo(
    val name: String,
    val role: String,
    val experience: String,
    val languages: String
)

data class SubscriptionPlan(
    val id: String,
    val name: String,
    val price: String,
    val billingCycle: String,
    val badge: String?,
    val features: List<String>
)

data class EnrollmentRecord(
    val studentName: String,
    val fatherName: String,
    val age: String,
    val whatsappNumber: String,
    val course: String,
    val timestampMillis: Long
)

data class DhikrOption(
    val title: String,
    val arabic: String,
    val urduMeaning: String
)

data class TasbeehState(
    val count: Int = 0,
    val target: Int = 100,
    val lifetimeCount: Int = 0,
    val selectedDhikrIndex: Int = 0
)

object AppPaymentConfig {
    const val WALLET_ACCOUNT_TITLE = "OMAR SHAHZAD"
    const val JAZZCASH_NUMBER = "03295676002"
    const val EASYPAISA_NUMBER = "03295676002"
    const val WHATSAPP_DISPLAY_NUMBER = "03161528322"
    const val WHATSAPP_INTERNATIONAL = "923161528322"
    const val BANK_NAME = "UBL (United Bank Limited)"
    const val BANK_SHORT_NAME = "UBL"
    const val ACCOUNT_TITLE = "Umar Shahzad"
    const val ACCOUNT_NUMBER = "2864343178211"
    const val IBAN = "PK67UNIL0109000343178211"
    const val SWIFT_NOTE = "Confirm on WhatsApp (03161528322)"
}
