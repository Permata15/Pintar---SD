package com.example.ui.chat

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ai.ChatMessage
import com.example.data.ai.KidAiClient

private val suggestions = listOf(
    "Kenapa langit berwarna biru? 🌤️",
    "Berapa 7 + 5? 🧮",
    "Apa bahasa Inggrisnya kucing? 🐱",
    "Apa bahasa Jermannya apel? 🍎",
    "Ceritakan kisah Nabi Nuh 🚢",
    "Planet apa yang paling besar? 🪐",
    "Kenapa ikan bisa bernapas di air? 🐟",
    "Bagaimana cara berwudhu? 💧",
    "Apa itu huruf vokal? 🔤",
    "Kenapa kita harus gosok gigi? 🦷"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KidChatScreen(
    messages: List<ChatMessage>,
    isThinking: Boolean,
    isConfigured: Boolean,
    autoRead: Boolean,
    usedToday: Int,
    dailyLimit: Int,
    onSend: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleAutoRead: () -> Unit,
    onClear: () -> Unit,
    onOpenParent: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val speechLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val heard = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!heard.isNullOrBlank()) onSend(heard)
    }

    LaunchedEffect(messages.size, isThinking) {
        val count = messages.size + if (isThinking) 1 else 0
        if (count > 0) listState.animateScrollToItem(count - 1)
    }

    val bob = rememberInfiniteTransition(label = "owl")
    val owlY by bob.animateFloat(-4f, 4f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "owlY")

    Column(modifier = modifier.fillMaxSize().imePadding()) {
        // Header
        Surface(shadowElevation = 2.dp) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(Color(0xFF6366F1), Color(0xFF06B6D4))))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🦉", fontSize = 40.sp, modifier = Modifier.graphicsLayer { translationY = owlY })
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Kak Pintar", style = MaterialTheme.typography.titleLarge, color = Color.White)
                        Text(
                            if (isConfigured) "Tanya apa saja! ($usedToday/$dailyLimit hari ini)" else "Perlu diaktifkan orang tua",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                    IconButton(onClick = onToggleAutoRead) {
                        Icon(
                            if (autoRead) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                            contentDescription = "Bacakan jawaban", tint = Color.White
                        )
                    }
                    IconButton(onClick = onClear) {
                        Icon(Icons.Rounded.DeleteSweep, contentDescription = "Hapus obrolan", tint = Color.White)
                    }
                }
            }
        }

        if (!isConfigured) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFFFEF3C7),
                border = BorderStroke(1.dp, Color(0xFFF59E0B))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🔑 Kak Pintar belum aktif", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Minta ayah atau ibu membuka menu Orang Tua → bagian \"Kak Pintar AI\" untuk memasang kunci AI gratis. Kak Pintar butuh internet.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Button(onClick = onOpenParent) { Text("Buka menu Orang Tua") }
                }
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(messages) { _, msg -> ChatBubble(msg, onSpeak) }
            if (isThinking) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🦉", fontSize = 26.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                            Text("Kak Pintar sedang berpikir… 🤔", modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(suggestions) { s ->
                AssistChip(onClick = { if (!isThinking) onSend(s) }, label = { Text(s) })
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledIconButton(
                onClick = {
                    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID")
                        putExtra(RecognizerIntent.EXTRA_PROMPT, "Ayo bertanya ke Kak Pintar! 🦉")
                    }
                    try {
                        speechLauncher.launch(intent)
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, "Fitur suara belum tersedia di HP ini. Ketik saja ya.", Toast.LENGTH_LONG).show()
                    }
                },
                modifier = Modifier.size(56.dp),
                colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color(0xFFEF4444))
            ) {
                Icon(Icons.Rounded.Mic, contentDescription = "Bicara", tint = Color.White, modifier = Modifier.size(30.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it.take(400) },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ketik pertanyaanmu…") },
                maxLines = 3,
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = {
                    if (draft.isNotBlank() && !isThinking) { onSend(draft); draft = "" }
                })
            )
            Spacer(modifier = Modifier.width(8.dp))
            FilledIconButton(
                onClick = { if (draft.isNotBlank() && !isThinking) { onSend(draft); draft = "" } },
                enabled = draft.isNotBlank() && !isThinking,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Kirim")
            }
        }
    }
}

@Composable
private fun ChatBubble(msg: ChatMessage, onSpeak: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.fromChild) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        if (!msg.fromChild) {
            Text("🦉", fontSize = 26.sp)
            Spacer(modifier = Modifier.width(6.dp))
        }
        Surface(
            shape = RoundedCornerShape(
                topStart = 20.dp, topEnd = 20.dp,
                bottomStart = if (msg.fromChild) 20.dp else 4.dp,
                bottomEnd = if (msg.fromChild) 4.dp else 20.dp
            ),
            color = when {
                msg.isError -> Color(0xFFFEE2E2)
                msg.fromChild -> Color(0xFF6366F1)
                else -> MaterialTheme.colorScheme.surface
            },
            shadowElevation = 1.dp,
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    msg.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (msg.fromChild) Color.White else MaterialTheme.colorScheme.onSurface
                )
                if (!msg.fromChild && !msg.isError) {
                    TextButton(onClick = { onSpeak(msg.text) }, contentPadding = PaddingValues(0.dp)) {
                        Text("🔊 Dengarkan", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
        if (msg.fromChild) {
            Spacer(modifier = Modifier.width(6.dp))
            Text("🧒", fontSize = 26.sp)
        }
    }
}

/** Kartu pengaturan AI untuk menu Orang Tua. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiSettingsCard(
    apiKey: String,
    model: String,
    dailyLimit: Int,
    enabled: Boolean,
    testStatus: String,
    onSave: (key: String, model: String, limit: Int, enabled: Boolean) -> Unit,
    onTest: () -> Unit
) {
    val context = LocalContext.current
    var key by remember(apiKey) { mutableStateOf(apiKey) }
    var chosenModel by remember(model) { mutableStateOf(model) }
    var limit by remember(dailyLimit) { mutableIntStateOf(dailyLimit) }
    var on by remember(enabled) { mutableStateOf(enabled) }
    var showKey by remember { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, Color(0xFF6366F1).copy(alpha = 0.4f)),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🦉", fontSize = 28.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Kak Pintar AI", style = MaterialTheme.typography.titleMedium)
                    Text("Chat tanya-jawab untuk anak (Google Gemini)", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = on, onCheckedChange = { on = it })
            }
            Text(
                "Cara memasang: buka aistudio.google.com → masuk dengan akun Google → \"Get API key\" → salin kuncinya ke sini. Ada kuota gratis. Kunci hanya disimpan di HP ini.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(onClick = {
                try {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://aistudio.google.com/apikey")))
                } catch (_: Exception) {
                }
            }) { Text("🌐 Buka Google AI Studio") }
            OutlinedTextField(
                value = key,
                onValueChange = { key = it.trim() },
                label = { Text("Kunci API Gemini") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(onClick = { showKey = !showKey }) { Text(if (showKey) "Sembunyi" else "Lihat") }
                }
            )
            Text("Model AI", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KidAiClient.MODEL_CHOICES.forEach { m ->
                    FilterChip(selected = chosenModel == m, onClick = { chosenModel = m }, label = { Text(m) })
                }
            }
            Text("Batas pertanyaan per hari", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(10, 20, 40, 80).forEach { n ->
                    FilterChip(selected = limit == n, onClick = { limit = n }, label = { Text("$n") })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { onSave(key, chosenModel, limit, on) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6366F1))
                ) { Text("Simpan") }
                OutlinedButton(onClick = {
                    onSave(key, chosenModel, limit, on)
                    onTest()
                }) { Text("Uji koneksi") }
            }
            if (testStatus.isNotBlank()) {
                Text(testStatus, style = MaterialTheme.typography.bodyMedium)
            }
            Text(
                "Catatan: Kak Pintar diatur agar menjawab dengan bahasa anak, menolak topik yang tidak cocok untuk anak, dan tidak meminta data pribadi. Tetap dampingi anak saat menggunakan fitur ini.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
