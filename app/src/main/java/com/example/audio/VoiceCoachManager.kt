package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Suara pemandu (Text-to-Speech) + efek bunyi lembut.
 * - Memilih suara terbaik yang terpasang untuk tiap bahasa (Indonesia, Inggris, Jerman, Arab).
 * - Kecepatan & nada disesuaikan per bahasa agar jelas untuk anak.
 * - Bisa membacakan kalimat campuran bahasa secara berurutan tanpa terpotong.
 */
class VoiceCoachManager(context: Context) {

    data class Segment(val text: String, val localeTag: String, val fallback: String? = null)

    private data class LangProfile(val locales: List<Locale>, val rate: Float, val pitch: Float)

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    @Volatile private var isTtsReady = false
    private val pending = mutableListOf<List<Segment>>()
    private val voiceCache = ConcurrentHashMap<String, Voice?>()
    @Volatile private var lastUtteranceId: String? = null

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val profiles = mapOf(
        "id-ID" to LangProfile(listOf(Locale("id", "ID"), Locale("in", "ID"), Locale("id")), 0.95f, 1.08f),
        "en-US" to LangProfile(listOf(Locale.US, Locale.UK, Locale("en")), 0.86f, 1.06f),
        "de-DE" to LangProfile(listOf(Locale.GERMANY, Locale("de", "AT"), Locale("de")), 0.84f, 1.04f),
        "ar-SA" to LangProfile(listOf(Locale("ar", "SA"), Locale("ar", "EG"), Locale("ar")), 0.78f, 1.0f)
    )

    private val sfx = SoftSoundFx()

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                try {
                    engine.setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                            .build()
                    )
                } catch (_: Exception) {
                }
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId == lastUtteranceId) _isSpeaking.value = false
                    }

                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        if (utteranceId == lastUtteranceId) _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        if (utteranceId == lastUtteranceId) _isSpeaking.value = false
                    }
                })
                isTtsReady = true
                _isReady.value = true
                // Siapkan suara tiap bahasa di awal agar ucapan pertama tidak tersendat
                Thread { profiles.keys.forEach { bestVoice(it) } }.start()
                val queued = synchronized(pending) { pending.toList().also { pending.clear() } }
                queued.lastOrNull()?.let { segments -> mainHandler.post { speakSegments(segments) } }
            }
        }
    }

    /** Ucapkan satu teks dalam satu bahasa. */
    fun speak(text: String, localeTag: String = "id-ID", fallbackPhonetic: String? = null) {
        speakSegments(listOf(Segment(text, localeTag, fallbackPhonetic)))
    }

    /** Ucapkan beberapa potongan berurutan, masing-masing dengan bahasanya sendiri. */
    fun speakSegments(segments: List<Segment>) {
        val clean = segments.filter { it.text.isNotBlank() }
        if (clean.isEmpty()) return
        val engine = tts ?: return
        if (!isTtsReady) {
            synchronized(pending) {
                pending.clear()
                pending.add(clean)
            }
            return
        }
        try {
            engine.stop()
        } catch (_: Exception) {
        }
        clean.forEachIndexed { index, seg ->
            val (textToSpeak, tag) = resolve(engine, seg)
            val profile = profiles[tag] ?: profiles.getValue("id-ID")
            try {
                engine.setSpeechRate(profile.rate)
                engine.setPitch(profile.pitch)
                val id = UUID.randomUUID().toString()
                if (index == clean.lastIndex) lastUtteranceId = id
                engine.speak(
                    cleanForSpeech(textToSpeak),
                    if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD,
                    Bundle(),
                    id
                )
                if (index < clean.lastIndex) engine.playSilentUtterance(180, TextToSpeech.QUEUE_ADD, "gap_$id")
            } catch (_: Exception) {
                _isSpeaking.value = false
            }
        }
    }

    /** Menentukan bahasa/suara untuk satu potongan; jika suara bahasa itu belum terpasang, pakai pelafalan Indonesia. */
    private fun resolve(engine: TextToSpeech, seg: Segment): Pair<String, String> {
        val tag = if (profiles.containsKey(seg.localeTag)) seg.localeTag else "id-ID"
        if (applyVoice(engine, tag)) return seg.text to tag
        // Bahasa tidak tersedia di HP: baca dengan suara Indonesia
        applyVoice(engine, "id-ID")
        val text = if (!seg.fallback.isNullOrBlank()) seg.fallback else seg.text
        return text to "id-ID"
    }

    private fun applyVoice(engine: TextToSpeech, tag: String): Boolean {
        val voice = bestVoice(tag)
        if (voice != null) {
            return try {
                engine.voice = voice
                true
            } catch (_: Exception) {
                false
            }
        }
        val profile = profiles[tag] ?: return false
        for (loc in profile.locales) {
            val avail = try { engine.isLanguageAvailable(loc) } catch (_: Exception) { TextToSpeech.LANG_NOT_SUPPORTED }
            if (avail >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = loc
                return true
            }
        }
        return false
    }

    /** Suara terbaik terpasang (tanpa internet, kualitas tertinggi) untuk bahasa tsb. */
    private fun bestVoice(tag: String): Voice? {
        if (voiceCache.containsKey(tag)) return voiceCache[tag]
        val engine = tts ?: return null
        val profile = profiles[tag] ?: return null
        val voices = try { engine.voices?.toList().orEmpty() } catch (_: Exception) { emptyList() }
        val lang = profile.locales.first().language
        val altLang = if (lang == "id") "in" else lang
        val candidates = voices.filter { v ->
            (v.locale.language == lang || v.locale.language == altLang) &&
                !v.features.orEmpty().contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)
        }
        val preferredCountries = profile.locales.map { it.country }.filter { it.isNotEmpty() }
        val best = candidates.sortedWith(
            compareBy<Voice>(
                { if (it.isNetworkConnectionRequired) 1 else 0 },
                { val i = preferredCountries.indexOf(it.locale.country); if (i < 0) 9 else i },
                { -it.quality },
                { it.latency }
            )
        ).firstOrNull()
        if (best != null) voiceCache[tag] = best else voiceCache.remove(tag)
        return best
    }

    /** Apakah suara bahasa ini terpasang di HP. */
    fun isLanguageInstalled(tag: String): Boolean {
        val engine = tts ?: return false
        if (!isTtsReady) return false
        if (bestVoice(tag) != null) return true
        return profiles[tag]?.locales?.any {
            try { engine.isLanguageAvailable(it) >= TextToSpeech.LANG_AVAILABLE } catch (_: Exception) { false }
        } == true
    }

    private fun cleanForSpeech(text: String): String =
        text.replace("___", "...")
            .replace("…", ", ")
            .replace(Regex("[\\p{So}\\p{Cn}]"), " ") // buang emoji agar tidak dibaca aneh
            .replace(Regex("\\s+"), " ")
            .trim()

    fun stopSpeaking() {
        synchronized(pending) { pending.clear() }
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        _isSpeaking.value = false
    }

    fun playCorrectChime(enabled: Boolean) {
        if (enabled) sfx.play(SoftSoundFx.Kind.CORRECT)
    }

    fun playWrongChime(enabled: Boolean) {
        if (enabled) sfx.play(SoftSoundFx.Kind.WRONG)
    }

    fun playFanfare(enabled: Boolean) {
        if (enabled) sfx.play(SoftSoundFx.Kind.FANFARE)
    }

    fun playPop(enabled: Boolean) {
        if (enabled) sfx.play(SoftSoundFx.Kind.POP)
    }

    fun release() {
        stopSpeaking()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        sfx.release()
    }
}

/** Efek bunyi lembut yang disintesis (nada sinus dengan fade), lebih nyaman di telinga anak. */
class SoftSoundFx {
    enum class Kind { CORRECT, WRONG, FANFARE, POP }

    private val sampleRate = 22050
    private val buffers = ConcurrentHashMap<Kind, ShortArray>()
    private var current: AudioTrack? = null

    init {
        Thread {
            buffers[Kind.CORRECT] = notes(listOf(659.25 to 0.09, 987.77 to 0.16), 0.45)
            buffers[Kind.WRONG] = notes(listOf(330.0 to 0.12, 262.0 to 0.18), 0.35)
            buffers[Kind.FANFARE] = notes(listOf(523.25 to 0.1, 659.25 to 0.1, 783.99 to 0.1, 1046.5 to 0.28), 0.45)
            buffers[Kind.POP] = notes(listOf(880.0 to 0.05, 1320.0 to 0.05), 0.35)
        }.start()
    }

    private fun notes(seq: List<Pair<Double, Double>>, volume: Double): ShortArray {
        val out = ArrayList<Short>()
        seq.forEach { (freq, dur) ->
            val n = (sampleRate * dur).toInt()
            for (i in 0 until n) {
                val t = i.toDouble() / sampleRate
                val attack = (i / (sampleRate * 0.008)).coerceAtMost(1.0)
                val decay = exp(-3.5 * t / dur)
                val v = sin(2 * PI * freq * t) * 0.8 + sin(4 * PI * freq * t) * 0.2
                out.add((v * attack * decay * volume * Short.MAX_VALUE).toInt().toShort())
            }
        }
        return out.toShortArray()
    }

    fun play(kind: Kind) {
        val data = buffers[kind] ?: return
        Thread {
            try {
                synchronized(this) {
                    current?.let { try { it.stop(); it.release() } catch (_: Exception) {} }
                    val track = AudioTrack.Builder()
                        .setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_GAME)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                .build()
                        )
                        .setAudioFormat(
                            AudioFormat.Builder()
                                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                                .setSampleRate(sampleRate)
                                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                                .build()
                        )
                        .setTransferMode(AudioTrack.MODE_STATIC)
                        .setBufferSizeInBytes(data.size * 2)
                        .build()
                    track.write(data, 0, data.size)
                    track.play()
                    current = track
                }
            } catch (_: Exception) {
            }
        }.start()
    }

    fun release() {
        synchronized(this) {
            try { current?.release() } catch (_: Exception) {}
            current = null
        }
    }
}
