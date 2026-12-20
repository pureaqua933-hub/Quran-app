package com.example.util

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class AudioPlaybackState(
    val activeUrl: String? = null,
    val isPreparing: Boolean = false,
    val isPlaying: Boolean = false,
    val positionMs: Int = 0,
    val durationMs: Int = 0,
    val errorMessage: String? = null
)

class SurahAudioPlayer {
    private var mediaPlayer: MediaPlayer? = null
    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    fun togglePlayPause(url: String) {
        val current = _state.value
        if (current.activeUrl == url && mediaPlayer != null) {
            if (current.isPlaying) {
                mediaPlayer?.pause()
                _state.value = current.copy(isPlaying = false, positionMs = mediaPlayer?.currentPosition ?: 0)
            } else if (!current.isPreparing) {
                mediaPlayer?.start()
                _state.value = current.copy(isPlaying = true, errorMessage = null)
            }
            return
        }
        startStreaming(url)
    }

    fun startStreaming(url: String) {
        release()
        _state.value = AudioPlaybackState(activeUrl = url, isPreparing = true, isPlaying = false)
        runCatching {
            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(url)
                setOnPreparedListener { player ->
                    player.start()
                    _state.value = AudioPlaybackState(
                        activeUrl = url,
                        isPreparing = false,
                        isPlaying = true,
                        positionMs = 0,
                        durationMs = player.duration.coerceAtLeast(0),
                        errorMessage = null
                    )
                }
                setOnCompletionListener {
                    _state.value = _state.value.copy(
                        isPlaying = false,
                        positionMs = _state.value.durationMs
                    )
                }
                setOnErrorListener { _, _, _ ->
                    _state.value = _state.value.copy(
                        isPreparing = false,
                        isPlaying = false,
                        errorMessage = "Audio unavailable right now. Check internet and tap Retry."
                    )
                    true
                }
                prepareAsync()
            }
            mediaPlayer = mp
        }.onFailure {
            _state.value = AudioPlaybackState(
                activeUrl = url,
                isPreparing = false,
                isPlaying = false,
                errorMessage = "Could not start audio stream. Check internet connection."
            )
        }
    }

    fun seekTo(positionMs: Int) {
        runCatching {
            mediaPlayer?.let { mp ->
                val clamped = positionMs.coerceIn(0, mp.duration.coerceAtLeast(0))
                mp.seekTo(clamped)
                _state.value = _state.value.copy(positionMs = clamped)
            }
        }
    }

    fun syncProgress() {
        val mp = mediaPlayer ?: return
        if (_state.value.isPlaying) {
            runCatching {
                _state.value = _state.value.copy(
                    positionMs = mp.currentPosition.coerceAtLeast(0),
                    durationMs = mp.duration.coerceAtLeast(0)
                )
            }
        }
    }

    fun stop() {
        release()
        _state.value = AudioPlaybackState()
    }

    fun release() {
        runCatching {
            mediaPlayer?.stop()
        }
        runCatching {
            mediaPlayer?.release()
        }
        mediaPlayer = null
    }
}

class DuaAudioSpeaker(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private val _playingDuaId = MutableStateFlow<Int?>(null)
    val playingDuaId: StateFlow<Int?> = _playingDuaId.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
                val arLocale = Locale("ar", "SA")
                val result = tts?.setLanguage(arLocale)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.ENGLISH)
                }
                tts?.setSpeechRate(0.82f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        _playingDuaId.value = null
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _playingDuaId.value = null
                    }
                })
            }
        }
    }

    fun toggleSpeak(duaId: Int, arabicText: String, englishFallback: String) {
        if (_playingDuaId.value == duaId) {
            stop()
            return
        }
        if (!isReady) return
        val arAvail = tts?.isLanguageAvailable(Locale("ar")) ?: TextToSpeech.LANG_NOT_SUPPORTED
        val textToSpeak = if (arAvail >= TextToSpeech.LANG_AVAILABLE) {
            tts?.setLanguage(Locale("ar"))
            arabicText
        } else {
            tts?.setLanguage(Locale.ENGLISH)
            englishFallback
        }
        _playingDuaId.value = duaId
        tts?.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "dua_$duaId")
    }

    fun stop() {
        tts?.stop()
        _playingDuaId.value = null
    }

    fun shutdown() {
        runCatching { tts?.stop() }
        runCatching { tts?.shutdown() }
        tts = null
    }
}
