package com.example.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.concurrent.TimeUnit

class QuranRepository(private val context: Context) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .build()

    private val cacheDir: File
        get() = File(context.filesDir, "surah_cache").apply {
            if (!exists()) mkdirs()
        }

    suspend fun loadSurahDetail(surahNumber: Int): Result<SurahDetailData> = withContext(Dispatchers.IO) {
        val surah = SurahMetadata.findByNumber(surahNumber)

        // 1. Check disk cache first for instant loading
        readFromCache(surahNumber)?.let { cachedAyahs ->
            if (cachedAyahs.isNotEmpty()) {
                return@withContext Result.success(
                    SurahDetailData(surah = surah, ayahs = cachedAyahs, isFromOfflineCache = true)
                )
            }
        }

        // 2. Fetch full Arabic (quran-uthmani) + Urdu (ur.jalandhry) from AlQuran Cloud API
        val networkResult = runCatching {
            val url = "https://api.alquran.cloud/v1/surah/$surahNumber/editions/quran-uthmani,ur.jalandhry"
            val request = Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    error("HTTP ${response.code}")
                }
                val body = response.body?.string() ?: error("Empty response")
                parseAlQuranEditions(body)
            }
        }

        networkResult.getOrNull()?.let { fetchedAyahs ->
            if (fetchedAyahs.isNotEmpty()) {
                writeToCache(surahNumber, fetchedAyahs)
                return@withContext Result.success(
                    SurahDetailData(surah = surah, ayahs = fetchedAyahs, isFromOfflineCache = false)
                )
            }
        }

        // 3. Fallback to bundled essential Surahs when offline
        BundledQuranData.getBundled(surahNumber)?.let { bundled ->
            return@withContext Result.success(
                SurahDetailData(surah = surah, ayahs = bundled, isFromOfflineCache = true)
            )
        }

        Result.failure(
            networkResult.exceptionOrNull()
                ?: IllegalStateException("Unable to load Surah $surahNumber offline. Please check internet connection.")
        )
    }

    private fun parseAlQuranEditions(jsonString: String): List<AyahItem> {
        val root = JSONObject(jsonString)
        val dataArray = root.getJSONArray("data")
        if (dataArray.length() < 2) error("Incomplete editions")

        val arabicEdition = dataArray.getJSONObject(0).getJSONArray("ayahs")
        val urduEdition = dataArray.getJSONObject(1).getJSONArray("ayahs")
        val count = minOf(arabicEdition.length(), urduEdition.length())

        val result = ArrayList<AyahItem>(count)
        for (i in 0 until count) {
            val arObj = arabicEdition.getJSONObject(i)
            val urObj = urduEdition.getJSONObject(i)
            result.add(
                AyahItem(
                    numberInSurah = arObj.getInt("numberInSurah"),
                    arabicText = arObj.getString("text").trim(),
                    urduTranslation = urObj.getString("text").trim()
                )
            )
        }
        return result
    }

    private fun readFromCache(surahNumber: Int): List<AyahItem>? = runCatching {
        val file = File(cacheDir, "surah_$surahNumber.json")
        if (!file.exists()) return null
        val arr = JSONArray(file.readText())
        val items = ArrayList<AyahItem>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            items.add(
                AyahItem(
                    numberInSurah = obj.getInt("n"),
                    arabicText = obj.getString("ar"),
                    urduTranslation = obj.getString("ur")
                )
            )
        }
        items
    }.getOrNull()

    private fun writeToCache(surahNumber: Int, ayahs: List<AyahItem>) {
        runCatching {
            val arr = JSONArray()
            for (a in ayahs) {
                arr.put(
                    JSONObject()
                        .put("n", a.numberInSurah)
                        .put("ar", a.arabicText)
                        .put("ur", a.urduTranslation)
                )
            }
            File(cacheDir, "surah_$surahNumber.json").writeText(arr.toString())
        }
    }
}
