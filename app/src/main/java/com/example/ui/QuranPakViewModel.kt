package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AcademyAndPlansData
import com.example.data.AppPreferences
import com.example.data.CityData
import com.example.data.CityInfo
import com.example.data.EnrollmentRecord
import com.example.data.HijriDateInfo
import com.example.data.PrayerCalculator
import com.example.data.PrayerTimeItem
import com.example.data.QuranRepository
import com.example.data.SubscriptionPlan
import com.example.data.SurahDetailData
import com.example.data.SurahMetadata
import com.example.data.TasbeehState
import com.example.util.AudioPlaybackState
import com.example.util.DuaAudioSpeaker
import com.example.util.SurahAudioPlayer
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

sealed interface SurahDetailUiState {
    data object Idle : SurahDetailUiState
    data class Loading(val surahNumber: Int) : SurahDetailUiState
    data class Success(val data: SurahDetailData) : SurahDetailUiState
    data class Error(val surahNumber: Int, val message: String) : SurahDetailUiState
}

enum class MainTab(val label: String) {
    HOME("Home"),
    QURAN("Quran"),
    NAMAZ("Namaz"),
    QIBLA("Qibla"),
    MORE("More")
}

sealed interface AppDestination {
    data class Tab(val tab: MainTab) : AppDestination
    data class SurahDetail(val surahNumber: Int) : AppDestination
    data object Duain : AppDestination
    data object Tasbeeh : AppDestination
    data object BasriAcademy : AppDestination
    data object SubscriptionPlans : AppDestination
    data class Payment(val plan: SubscriptionPlan) : AppDestination
}

class QuranPakViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = AppPreferences(application)
    private val repository = QuranRepository(application)
    val surahAudioPlayer = SurahAudioPlayer()
    val duaSpeaker = DuaAudioSpeaker(application)

    private val _selectedCity = MutableStateFlow(CityData.findById(prefs.getSelectedCityId()))
    val selectedCity: StateFlow<CityInfo> = _selectedCity.asStateFlow()

    private val _hanafiAsr = MutableStateFlow(prefs.isHanafiAsr())
    val hanafiAsr: StateFlow<Boolean> = _hanafiAsr.asStateFlow()

    private val _showCitySheet = MutableStateFlow(false)
    val showCitySheet: StateFlow<Boolean> = _showCitySheet.asStateFlow()

    private val _gregorianDate = MutableStateFlow(PrayerCalculator.formatGregorianDate())
    val gregorianDate: StateFlow<String> = _gregorianDate.asStateFlow()

    private val _hijriDate = MutableStateFlow(PrayerCalculator.getHijriDate())
    val hijriDate: StateFlow<HijriDateInfo> = _hijriDate.asStateFlow()

    private val _prayers = MutableStateFlow(
        PrayerCalculator.calculatePrayerTimes(_selectedCity.value, hanafiAsr = _hanafiAsr.value)
    )
    val prayers: StateFlow<List<PrayerTimeItem>> = _prayers.asStateFlow()

    private val _nextPrayer = MutableStateFlow(
        PrayerCalculator.getNextPrayerCountdown(_selectedCity.value, _prayers.value, hanafiAsr = _hanafiAsr.value)
    )
    val nextPrayer: StateFlow<Pair<PrayerTimeItem, String>> = _nextPrayer.asStateFlow()

    private val _lastReadSurahNumber = MutableStateFlow(prefs.getLastReadSurah())
    val lastReadSurahNumber: StateFlow<Int> = _lastReadSurahNumber.asStateFlow()

    private val _surahDetailState = MutableStateFlow<SurahDetailUiState>(SurahDetailUiState.Idle)
    val surahDetailState: StateFlow<SurahDetailUiState> = _surahDetailState.asStateFlow()

    val audioState: StateFlow<AudioPlaybackState> = surahAudioPlayer.state
    val playingDuaId: StateFlow<Int?> = duaSpeaker.playingDuaId

    private val _tasbeehState = MutableStateFlow(prefs.loadTasbeehState())
    val tasbeehState: StateFlow<TasbeehState> = _tasbeehState.asStateFlow()

    private val _enrollments = MutableStateFlow(prefs.loadEnrollments())
    val enrollments: StateFlow<List<EnrollmentRecord>> = _enrollments.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppDestination>>(listOf(AppDestination.Tab(MainTab.HOME)))
    val backStack: StateFlow<List<AppDestination>> = _backStack.asStateFlow()

    val currentDestination: AppDestination
        get() = _backStack.value.lastOrNull() ?: AppDestination.Tab(MainTab.HOME)

    private var tickerJob: Job? = null
    private var loadSurahJob: Job? = null

    init {
        startClockTicker()
    }

    private fun startClockTicker() {
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (isActive) {
                val now = System.currentTimeMillis()
                val city = _selectedCity.value
                val hanafi = _hanafiAsr.value
                val calculated = PrayerCalculator.calculatePrayerTimes(city, now, hanafi)
                _prayers.value = calculated
                _nextPrayer.value = PrayerCalculator.getNextPrayerCountdown(city, calculated, now, hanafi)
                _gregorianDate.value = PrayerCalculator.formatGregorianDate(now)
                _hijriDate.value = PrayerCalculator.getHijriDate(now)
                surahAudioPlayer.syncProgress()
                delay(1000L)
            }
        }
    }

    fun navigateToTab(tab: MainTab) {
        duaSpeaker.stop()
        _backStack.value = listOf(AppDestination.Tab(tab))
    }

    fun navigateTo(destination: AppDestination) {
        if (destination is AppDestination.SurahDetail) {
            loadSurah(destination.surahNumber)
        }
        val stack = _backStack.value
        if (stack.lastOrNull() != destination) {
            _backStack.value = stack + destination
        }
    }

    fun navigateBack(): Boolean {
        val stack = _backStack.value
        return if (stack.size > 1) {
            val popped = stack.last()
            if (popped is AppDestination.Duain) {
                duaSpeaker.stop()
            }
            _backStack.value = stack.dropLast(1)
            true
        } else {
            val current = stack.firstOrNull()
            if (current is AppDestination.Tab && current.tab != MainTab.HOME) {
                _backStack.value = listOf(AppDestination.Tab(MainTab.HOME))
                true
            } else {
                false
            }
        }
    }

    fun openCitySelector() {
        _showCitySheet.value = true
    }

    fun dismissCitySelector() {
        _showCitySheet.value = false
    }

    fun selectCity(city: CityInfo) {
        prefs.setSelectedCityId(city.id)
        _selectedCity.value = city
        val now = System.currentTimeMillis()
        val updated = PrayerCalculator.calculatePrayerTimes(city, now, _hanafiAsr.value)
        _prayers.value = updated
        _nextPrayer.value = PrayerCalculator.getNextPrayerCountdown(city, updated, now, _hanafiAsr.value)
        _showCitySheet.value = false
    }

    fun toggleHanafiAsr(hanafi: Boolean) {
        prefs.setHanafiAsr(hanafi)
        _hanafiAsr.value = hanafi
        val now = System.currentTimeMillis()
        val updated = PrayerCalculator.calculatePrayerTimes(_selectedCity.value, now, hanafi)
        _prayers.value = updated
        _nextPrayer.value = PrayerCalculator.getNextPrayerCountdown(_selectedCity.value, updated, now, hanafi)
    }

    fun loadSurah(surahNumber: Int) {
        val validNum = surahNumber.coerceIn(1, SurahMetadata.allSurahs.size)
        _lastReadSurahNumber.value = validNum
        prefs.setLastReadSurah(validNum)
        loadSurahJob?.cancel()
        _surahDetailState.value = SurahDetailUiState.Loading(validNum)
        loadSurahJob = viewModelScope.launch {
            val res = repository.loadSurahDetail(validNum)
            res.onSuccess { data ->
                _surahDetailState.value = SurahDetailUiState.Success(data)
            }.onFailure { err ->
                _surahDetailState.value = SurahDetailUiState.Error(
                    surahNumber = validNum,
                    message = err.message ?: "Unable to fetch Surah text. Check your connection."
                )
            }
        }
    }

    fun toggleSurahAudio(surahNumber: Int) {
        val url = SurahMetadata.findByNumber(surahNumber).audioUrl
        surahAudioPlayer.togglePlayPause(url)
    }

    fun seekSurahAudio(positionMs: Int) {
        surahAudioPlayer.seekTo(positionMs)
    }

    fun incrementTasbeeh() {
        val current = _tasbeehState.value
        val updated = current.copy(
            count = current.count + 1,
            lifetimeCount = current.lifetimeCount + 1
        )
        _tasbeehState.value = updated
        prefs.saveTasbeehState(updated)
    }

    fun resetTasbeeh() {
        val updated = _tasbeehState.value.copy(count = 0)
        _tasbeehState.value = updated
        prefs.saveTasbeehState(updated)
    }

    fun setTasbeehTarget(target: Int) {
        val updated = _tasbeehState.value.copy(target = target)
        _tasbeehState.value = updated
        prefs.saveTasbeehState(updated)
    }

    fun selectDhikr(index: Int) {
        val safeIdx = index.coerceIn(0, AcademyAndPlansData.dhikrOptions.lastIndex)
        val updated = _tasbeehState.value.copy(selectedDhikrIndex = safeIdx)
        _tasbeehState.value = updated
        prefs.saveTasbeehState(updated)
    }

    fun submitEnrollment(record: EnrollmentRecord) {
        prefs.saveEnrollment(record)
        _enrollments.value = prefs.loadEnrollments()
    }

    override fun onCleared() {
        super.onCleared()
        tickerJob?.cancel()
        loadSurahJob?.cancel()
        surahAudioPlayer.release()
        duaSpeaker.shutdown()
    }
}
