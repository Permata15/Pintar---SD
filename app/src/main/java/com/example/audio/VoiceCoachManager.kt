package com.example.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class VoiceCoachManager(context: Context) {

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    @Volatile private var isTtsReady = false
    private var pendingUtterance: Triple<String, String, String?>? = null

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val toneGenerator: ToneGenerator? = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, 75)
    } catch (_: Exception) {
        null
    }

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isTtsReady = true
                tts?.setSpeechRate(0.92f) // Slightly slower for Grade 1 clarity
                tts?.setPitch(1.06f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }
                })
                val pending = pendingUtterance
                pendingUtterance = null
                if (pending != null) {
                    mainHandler.post { speak(pending.first, pending.second, pending.third) }
                }
            }
        }
    }

    fun speak(text: String, localeTag: String = "id-ID", fallbackPhonetic: String? = null) {
        val engine = tts ?: return
        if (!isTtsReady) {
            // Mesin suara belum siap (biasanya beberapa detik pertama) -> simpan dulu, putar saat siap
            pendingUtterance = Triple(text, localeTag, fallbackPhonetic)
            return
        }

        val desiredLocale = when (localeTag) {
            "en-US" -> Locale.US
            "ar-SA" -> Locale("ar", "SA")
            else -> Locale("id", "ID")
        }

        val availability = engine.isLanguageAvailable(desiredLocale)
        var textToSpeak = text
        if (availability == TextToSpeech.LANG_MISSING_DATA ||
            availability == TextToSpeech.LANG_NOT_SUPPORTED
        ) {
            val indonesianLocale = Locale("id", "ID")
            val idAvail = engine.isLanguageAvailable(indonesianLocale)
            if (idAvail >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = indonesianLocale
            } else {
                engine.language = Locale.getDefault()
            }
            if (!fallbackPhonetic.isNullOrBlank()) {
                textToSpeak = fallbackPhonetic
            }
        } else {
            engine.language = desiredLocale
        }

        try {
            engine.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
        } catch (_: Exception) {
            _isSpeaking.value = false
        }
    }

    fun stopSpeaking() {
        pendingUtterance = null
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        _isSpeaking.value = false
    }

    fun playCorrectChime(enabled: Boolean) {
        if (!enabled) return
        val tg = toneGenerator ?: return
        try {
            tg.startTone(ToneGenerator.TONE_PROP_BEEP2, 160)
        } catch (_: Exception) {
        }
    }

    fun playWrongChime(enabled: Boolean) {
        if (!enabled) return
        val tg = toneGenerator ?: return
        try {
            tg.startTone(ToneGenerator.TONE_PROP_NACK, 180)
        } catch (_: Exception) {
        }
    }

    fun playFanfare(enabled: Boolean) {
        if (!enabled) return
        val tg = toneGenerator ?: return
        try {
            tg.startTone(ToneGenerator.TONE_PROP_ACK, 130)
            mainHandler.postDelayed({
                try {
                    tg.startTone(ToneGenerator.TONE_PROP_BEEP2, 220)
                } catch (_: Exception) {
                }
            }, 150)
        } catch (_: Exception) {
        }
    }

    fun release() {
        stopSpeaking()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        try {
            toneGenerator?.release()
        } catch (_: Exception) {
        }
    }
}
