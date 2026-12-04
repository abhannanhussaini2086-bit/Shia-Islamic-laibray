package com.example.tools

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
    val activeItemId: String? = null,
    val activeTitle: String = "",
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val isRepeatEnabled: Boolean = false,
    val usingTtsFallback: Boolean = false,
    val statusMessage: String? = null
)

class AudioPlaybackManager(context: Context) {

    private val appContext = context.applicationContext
    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    private var currentTextFallback: String = ""
    private var currentAudioUrl: String = ""

    init {
        tts = TextToSpeech(appContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _state.value = _state.value.copy(isPlaying = true, isBuffering = false)
                }

                override fun onDone(utteranceId: String?) {
                    if (_state.value.isRepeatEnabled && currentTextFallback.isNotBlank()) {
                        speakArabicOrFallback(currentTextFallback)
                    } else {
                        _state.value = _state.value.copy(isPlaying = false)
                    }
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _state.value = _state.value.copy(
                        isPlaying = false,
                        isBuffering = false,
                        statusMessage = "Audio playback unavailable on this device."
                    )
                }
            })
        }
    }

    fun playOrToggle(itemId: String, title: String, audioUrl: String, arabicTextFallback: String) {
        val current = _state.value
        if (current.activeItemId == itemId && current.isPlaying) {
            pause()
            return
        }
        if (current.activeItemId == itemId && !current.isPlaying && mediaPlayer != null && !current.usingTtsFallback) {
            mediaPlayer?.start()
            _state.value = current.copy(isPlaying = true, statusMessage = null)
            return
        }

        stop()
        currentTextFallback = arabicTextFallback
        currentAudioUrl = audioUrl

        if (audioUrl.isNotBlank()) {
            startMediaPlayer(itemId, title, audioUrl, arabicTextFallback)
        } else {
            _state.value = _state.value.copy(
                activeItemId = itemId,
                activeTitle = title,
                usingTtsFallback = true,
                isBuffering = false,
                statusMessage = "Playing built-in Arabic voice recitation"
            )
            speakArabicOrFallback(arabicTextFallback)
        }
    }

    private fun startMediaPlayer(itemId: String, title: String, audioUrl: String, fallbackText: String) {
        _state.value = _state.value.copy(
            activeItemId = itemId,
            activeTitle = title,
            isBuffering = true,
            isPlaying = false,
            usingTtsFallback = false,
            statusMessage = null
        )
        runCatching {
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(audioUrl)
                isLooping = _state.value.isRepeatEnabled
                setOnPreparedListener { mp ->
                    mp.start()
                    _state.value = _state.value.copy(isPlaying = true, isBuffering = false)
                }
                setOnCompletionListener {
                    if (!_state.value.isRepeatEnabled) {
                        _state.value = _state.value.copy(isPlaying = false)
                    }
                }
                setOnErrorListener { _, _, _ ->
                    _state.value = _state.value.copy(
                        usingTtsFallback = true,
                        isBuffering = false,
                        statusMessage = "Stream offline — switched to device recitation"
                    )
                    speakArabicOrFallback(fallbackText)
                    true
                }
                prepareAsync()
            }
        }.onFailure {
            _state.value = _state.value.copy(
                usingTtsFallback = true,
                isBuffering = false,
                statusMessage = "Stream unavailable — playing device recitation"
            )
            speakArabicOrFallback(fallbackText)
        }
    }

    private fun speakArabicOrFallback(text: String) {
        if (!ttsReady || text.isBlank()) {
            _state.value = _state.value.copy(
                isPlaying = false,
                statusMessage = "Add an audio URL in Admin Panel or enable Arabic TTS."
            )
            return
        }
        val arLocale = Locale("ar")
        val availability = tts?.isLanguageAvailable(arLocale) ?: TextToSpeech.LANG_NOT_SUPPORTED
        if (availability >= TextToSpeech.LANG_AVAILABLE) {
            tts?.language = arLocale
        } else {
            tts?.language = Locale.US
        }
        tts?.speak(text.take(1500), TextToSpeech.QUEUE_FLUSH, null, "shia_recite")
        _state.value = _state.value.copy(isPlaying = true)
    }

    fun pause() {
        if (_state.value.usingTtsFallback) {
            tts?.stop()
        } else {
            runCatching {
                if (mediaPlayer?.isPlaying == true) mediaPlayer?.pause()
            }
        }
        _state.value = _state.value.copy(isPlaying = false)
    }

    fun toggleRepeat() {
        val next = !_state.value.isRepeatEnabled
        runCatching { mediaPlayer?.isLooping = next }
        _state.value = _state.value.copy(isRepeatEnabled = next)
    }

    fun stop() {
        runCatching {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        }
        mediaPlayer = null
        tts?.stop()
        _state.value = _state.value.copy(
            activeItemId = null,
            activeTitle = "",
            isPlaying = false,
            isBuffering = false,
            statusMessage = null
        )
    }

    fun release() {
        stop()
        tts?.shutdown()
        tts = null
    }
}
