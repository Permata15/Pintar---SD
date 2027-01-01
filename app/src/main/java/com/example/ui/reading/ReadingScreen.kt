package com.example.ui.reading

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceCoachManager
import com.example.domain.ReadingStories
import com.example.domain.ReadingStory
import com.example.ui.components.BouncyCard

@Composable
fun ReadingScreen(
    isSpeaking: Boolean,
    onSpeak: (List<VoiceCoachManager.Segment>) -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    var openId by rememberSaveable { mutableStateOf<String?>(null) }
    var playingId by rememberSaveable { mutableStateOf<String?>(null) }
    val story = ReadingStories.all.firstOrNull { it.id == openId }

    if (story == null) {
        StoryList(
            onOpen = { openId = it.id },
            modifier = modifier
        )
    } else {
        BackHandler {
            onStop()
            playingId = null
            openId = null
        }
        StoryDetail(
            story = story,
            isPlaying = isSpeaking && playingId == story.id,
            onListen = {
                playingId = story.id
                onSpeak(
                    story.paragraphs.map { VoiceCoachManager.Segment(it, "id-ID") } +
                        VoiceCoachManager.Segment(story.moral, "id-ID")
                )
            },
            onStop = {
                onStop()
                playingId = null
            },
            onBack = {
                onStop()
                playingId = null
                openId = null
            },
            modifier = modifier
        )
    }
}

@Composable
private fun StoryList(onOpen: (ReadingStory) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        item {
            Text("📚 Bacaan Seru", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Cerita pendek dengan gambar. Tekan Dengarkan untuk dibacakan.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        items(ReadingStories.all, key = { it.id }) { story ->
            BouncyCard(
                onClick = { onOpen(story) },
                modifier = Modifier.fillMaxWidth(),
                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(story.scene, fontSize = 22.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(story.tag, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text(story.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryDetail(
    story: ReadingStory,
    isPlaying: Boolean,
    onListen: () -> Unit,
    onStop: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(vertical = 24.dp, horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(story.scene, fontSize = 56.sp, textAlign = TextAlign.Center)
                Spacer(Modifier.height(8.dp))
                Text(story.title, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
            }
        }

        story.paragraphs.forEach { paragraph ->
            Text(paragraph, style = MaterialTheme.typography.bodyLarge, fontSize = 18.sp, lineHeight = 28.sp)
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "💡 Pesan moral: ${story.moral}",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(14.dp)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            if (isPlaying) {
                Button(onClick = onStop, modifier = Modifier.weight(1f)) { Text("⏹ Berhenti") }
            } else {
                Button(onClick = onListen, modifier = Modifier.weight(1f)) { Text("🔊 Dengarkan") }
            }
            OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) { Text("⬅ Daftar") }
        }
        Spacer(Modifier.height(24.dp))
    }
}
