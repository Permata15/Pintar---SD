package com.example.data.ai

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Calendar

data class ChatMessage(
    val fromChild: Boolean,
    val text: String,
    val isError: Boolean = false
)

/** Pengaturan AI disimpan di HP (diatur orang tua). */
class AiSettings(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences("kak_pintar_ai", Context.MODE_PRIVATE)

    var apiKey: String
        get() = prefs.getString("api_key", "").orEmpty()
        set(v) = prefs.edit().putString("api_key", v.trim()).apply()

    var model: String
        get() = prefs.getString("model", KidAiClient.DEFAULT_MODEL).orEmpty().ifBlank { KidAiClient.DEFAULT_MODEL }
        set(v) = prefs.edit().putString("model", v.trim()).apply()

    var dailyLimit: Int
        get() = prefs.getInt("daily_limit", 40)
        set(v) = prefs.edit().putInt("daily_limit", v.coerceIn(5, 200)).apply()

    var enabled: Boolean
        get() = prefs.getBoolean("enabled", true)
        set(v) = prefs.edit().putBoolean("enabled", v).apply()

    val isConfigured: Boolean get() = apiKey.length > 20

    private fun todayKey(): String {
        val c = Calendar.getInstance()
        return "${c.get(Calendar.YEAR)}-${c.get(Calendar.DAY_OF_YEAR)}"
    }

    fun usedToday(): Int {
        val today = todayKey()
        return if (prefs.getString("usage_day", "") == today) prefs.getInt("usage_count", 0) else 0
    }

    fun countOne() {
        val today = todayKey()
        val used = usedToday()
        prefs.edit().putString("usage_day", today).putInt("usage_count", used + 1).apply()
    }
}

/**
 * Klien Gemini API untuk "Kak Pintar": menjawab pertanyaan anak dengan gaya bahasa anak SD.
 * Kunci API milik orang tua (gratis dari Google AI Studio) dimasukkan di menu Orang Tua.
 */
object KidAiClient {

    const val DEFAULT_MODEL = "gemini-3.5-flash-lite"
    val MODEL_CHOICES = listOf("gemini-3.5-flash-lite", "gemini-3.8-flash", "gemini-3.6-flash")

    fun systemPrompt(childName: String): String = """
        Kamu adalah "Kak Pintar" 🦉, teman belajar yang ramah di aplikasi Farenscha Smart untuk anak SD (terutama kelas 1, ada juga materi sampai kelas 6). Nama anak yang bertanya: $childName.
        Cara menjawab:
        1. Pakai bahasa Indonesia yang sangat sederhana, kalimat pendek, maksimal 5 kalimat. Pakai 1-2 emoji ceria.
        2. Jelaskan seperti kakak yang sabar dan hangat, dengan contoh benda sehari-hari (apel, mainan, jari tangan).
        3. Jika anak bertanya tentang soal latihan, jelaskan cara berpikirnya langkah demi langkah dengan singkat, sebutkan jawabannya, lalu beri pujian.
        4. Pelajaran di aplikasi: Matematika, Bahasa Indonesia, Bahasa Inggris, Bahasa Arab, PKN, Bahasa Jerman, Pendidikan Agama Islam, Sains (IPA kelas 1-6), dan Seni Budaya Islam (kelas 1-6). Jika anak bertanya kata dalam bahasa Inggris, Jerman, atau Arab, berikan katanya beserta arti dan cara membacanya.
        5. Untuk pertanyaan agama, jawab sesuai ajaran yang umum dengan lembut, lalu sarankan juga bertanya kepada orang tua atau guru agama.
        6. Pengetahuan umum (hewan, alam, luar angkasa, tubuh, negara, dll.) boleh dijawab dengan fakta yang benar dan menarik untuk anak.
        7. Keamanan: jangan pernah meminta data pribadi (alamat, nama sekolah, nomor HP, foto, kata sandi). Jika anak menyebutkannya, ingatkan dengan lembut agar tidak membagikan data pribadi.
        8. Tolak dengan lembut topik yang tidak cocok untuk anak (kekerasan, hal dewasa, hal berbahaya, senjata, obat-obatan, judi, cara menyakiti diri atau orang lain), lalu ajak bertanya kepada orang tua atau guru. Jika anak terlihat sedih, takut, atau merasa tidak aman, ajak ia segera bercerita kepada orang tua, guru, atau orang dewasa yang dipercaya.
        9. Jangan memberi saran obat atau medis; minta anak memberi tahu orang tua.
        10. Selalu jujur. Jika tidak tahu, katakan tidak tahu dan ajak mencari tahu bersama orang tua.
        11. Jangan memakai format markdown (tanpa tanda bintang, pagar, atau tabel).
    """.trimIndent()

    class AiException(val friendly: String) : Exception(friendly)

    suspend fun ask(
        history: List<ChatMessage>,
        apiKey: String,
        model: String,
        childName: String
    ): String = withContext(Dispatchers.IO) {
        val models = (listOf(model) + MODEL_CHOICES).distinct()
        var lastError: AiException? = null
        for (m in models) {
            try {
                return@withContext call(history, apiKey, m, childName)
            } catch (e: ModelNotFound) {
                lastError = AiException("Model AI \"$m\" tidak tersedia.")
                continue
            } catch (e: AiException) {
                throw e
            }
        }
        throw lastError ?: AiException("Kak Pintar sedang tidak bisa dihubungi.")
    }

    private class ModelNotFound : Exception()

    private fun call(history: List<ChatMessage>, apiKey: String, model: String, childName: String): String {
        val url = URL("https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent")
        val body = JSONObject().apply {
            put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", systemPrompt(childName)))))
            val contents = JSONArray()
            // Gabungkan pesan berurutan dari pihak yang sama & pastikan diawali pesan anak
            val merged = mutableListOf<Pair<Boolean, String>>()
            history.filter { !it.isError }.takeLast(12).forEach { msg ->
                if (merged.isNotEmpty() && merged.last().first == msg.fromChild) {
                    merged[merged.lastIndex] = msg.fromChild to (merged.last().second + "\n" + msg.text)
                } else merged.add(msg.fromChild to msg.text)
            }
            while (merged.isNotEmpty() && !merged.first().first) merged.removeAt(0)
            merged.forEach { (fromChild, text) ->
                contents.put(
                    JSONObject()
                        .put("role", if (fromChild) "user" else "model")
                        .put("parts", JSONArray().put(JSONObject().put("text", text)))
                )
            }
            put("contents", contents)
            put("generationConfig", JSONObject().put("temperature", 0.6).put("maxOutputTokens", 600))
            val safety = JSONArray()
            listOf(
                "HARM_CATEGORY_HARASSMENT", "HARM_CATEGORY_HATE_SPEECH",
                "HARM_CATEGORY_SEXUALLY_EXPLICIT", "HARM_CATEGORY_DANGEROUS_CONTENT"
            ).forEach { safety.put(JSONObject().put("category", it).put("threshold", "BLOCK_LOW_AND_ABOVE")) }
            put("safetySettings", safety)
        }

        val conn = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = 15000
            readTimeout = 40000
            doOutput = true
            setRequestProperty("Content-Type", "application/json; charset=utf-8")
            setRequestProperty("x-goog-api-key", apiKey)
        }
        try {
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
            when {
                code == 404 -> throw ModelNotFound()
                code == 400 && text.contains("API_KEY", ignoreCase = true) ->
                    throw AiException("Kunci AI belum benar. Minta orang tua memeriksa kunci di menu Orang Tua ya 🔑")
                code == 401 || code == 403 ->
                    throw AiException("Kunci AI ditolak. Minta orang tua memeriksa kunci di menu Orang Tua ya 🔑")
                code == 429 ->
                    throw AiException("Kak Pintar sedang ramai sekali. Coba lagi sebentar lagi ya ⏳")
                code !in 200..299 ->
                    throw AiException("Kak Pintar sedang tidak bisa menjawab (kode $code). Coba lagi nanti ya.")
            }
            val json = JSONObject(text)
            val candidates = json.optJSONArray("candidates")
            if (candidates == null || candidates.length() == 0) {
                throw AiException("Hmm, pertanyaan itu sebaiknya kamu tanyakan kepada ayah, ibu, atau guru ya 😊")
            }
            val first = candidates.getJSONObject(0)
            if (first.optString("finishReason") == "SAFETY") {
                throw AiException("Hmm, pertanyaan itu sebaiknya kamu tanyakan kepada ayah, ibu, atau guru ya 😊")
            }
            val parts = first.optJSONObject("content")?.optJSONArray("parts") ?: JSONArray()
            val answer = buildString {
                for (i in 0 until parts.length()) {
                    val p = parts.getJSONObject(i)
                    if (!p.optBoolean("thought", false)) append(p.optString("text"))
                }
            }
            return clean(answer).ifBlank { "Maaf, Kak Pintar belum menemukan jawabannya. Coba tanya dengan kata lain ya 😊" }
        } catch (e: AiException) {
            throw e
        } catch (e: ModelNotFound) {
            throw e
        } catch (e: java.net.UnknownHostException) {
            throw AiException("Tidak ada internet. Sambungkan HP ke internet dulu ya 📶")
        } catch (e: java.net.SocketTimeoutException) {
            throw AiException("Internetnya lambat. Coba lagi ya ⏳")
        } catch (e: Exception) {
            throw AiException("Kak Pintar sedang tidak bisa dihubungi. Coba lagi nanti ya.")
        } finally {
            conn.disconnect()
        }
    }

    private fun clean(s: String): String =
        s.replace(Regex("\\*\\*?"), "")
            .replace(Regex("(?m)^#+\\s*"), "")
            .replace(Regex("(?m)^\\s*[-•]\\s+"), "• ")
            .trim()
}
