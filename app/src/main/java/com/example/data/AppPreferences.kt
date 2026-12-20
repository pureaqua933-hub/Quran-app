package com.example.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AppPreferences(context: Context) {
    private val prefs = context.getSharedPreferences("quran_pak_prefs", Context.MODE_PRIVATE)

    fun getSelectedCityId(): String =
        prefs.getString(KEY_CITY_ID, CityData.defaultCity.id) ?: CityData.defaultCity.id

    fun setSelectedCityId(cityId: String) {
        prefs.edit().putString(KEY_CITY_ID, cityId).apply()
    }

    fun isHanafiAsr(): Boolean = prefs.getBoolean(KEY_HANAFI_ASR, true)

    fun setHanafiAsr(hanafi: Boolean) {
        prefs.edit().putBoolean(KEY_HANAFI_ASR, hanafi).apply()
    }

    fun getLastReadSurah(): Int = prefs.getInt(KEY_LAST_SURAH, 1)

    fun setLastReadSurah(number: Int) {
        prefs.edit().putInt(KEY_LAST_SURAH, number).apply()
    }

    fun loadTasbeehState(): TasbeehState = TasbeehState(
        count = prefs.getInt(KEY_TASBEEH_COUNT, 0),
        target = prefs.getInt(KEY_TASBEEH_TARGET, 100),
        lifetimeCount = prefs.getInt(KEY_TASBEEH_LIFETIME, 0),
        selectedDhikrIndex = prefs.getInt(KEY_TASBEEH_DHIKR_IDX, 0)
            .coerceIn(0, AcademyAndPlansData.dhikrOptions.lastIndex)
    )

    fun saveTasbeehState(state: TasbeehState) {
        prefs.edit()
            .putInt(KEY_TASBEEH_COUNT, state.count)
            .putInt(KEY_TASBEEH_TARGET, state.target)
            .putInt(KEY_TASBEEH_LIFETIME, state.lifetimeCount)
            .putInt(KEY_TASBEEH_DHIKR_IDX, state.selectedDhikrIndex)
            .apply()
    }

    fun saveEnrollment(record: EnrollmentRecord) {
        val current = loadEnrollments().toMutableList()
        current.add(0, record)
        val arr = JSONArray()
        current.take(20).forEach { r ->
            arr.put(
                JSONObject()
                    .put("studentName", r.studentName)
                    .put("fatherName", r.fatherName)
                    .put("age", r.age)
                    .put("whatsappNumber", r.whatsappNumber)
                    .put("course", r.course)
                    .put("timestampMillis", r.timestampMillis)
            )
        }
        prefs.edit().putString(KEY_ENROLLMENTS, arr.toString()).apply()
    }

    fun loadEnrollments(): List<EnrollmentRecord> = runCatching {
        val raw = prefs.getString(KEY_ENROLLMENTS, null) ?: return emptyList()
        val arr = JSONArray(raw)
        val list = ArrayList<EnrollmentRecord>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                EnrollmentRecord(
                    studentName = obj.optString("studentName"),
                    fatherName = obj.optString("fatherName"),
                    age = obj.optString("age"),
                    whatsappNumber = obj.optString("whatsappNumber"),
                    course = obj.optString("course"),
                    timestampMillis = obj.optLong("timestampMillis")
                )
            )
        }
        list
    }.getOrDefault(emptyList())

    companion object {
        private const val KEY_CITY_ID = "selected_city_id"
        private const val KEY_HANAFI_ASR = "hanafi_asr"
        private const val KEY_LAST_SURAH = "last_read_surah"
        private const val KEY_TASBEEH_COUNT = "tasbeeh_count"
        private const val KEY_TASBEEH_TARGET = "tasbeeh_target"
        private const val KEY_TASBEEH_LIFETIME = "tasbeeh_lifetime"
        private const val KEY_TASBEEH_DHIKR_IDX = "tasbeeh_dhikr_idx"
        private const val KEY_ENROLLMENTS = "academy_enrollments"
    }
}
