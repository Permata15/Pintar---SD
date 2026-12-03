package com.example.ui.video

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceCoachManager
import com.example.ui.components.BouncyCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow

/** Daftar video (dipakai di menu Main). */
@Composable
fun VideoShelf(onOpen: (VideoLesson) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("🎬 Video Belajar", style = MaterialTheme.typography.titleLarge)
        Text(
            "Video animasi bersuara: Matematika, Sains, Seni Budaya Islam, Bahasa Inggris & Bahasa Jerman. Bisa diputar tanpa internet!",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(vertical = 4.dp)) {
            items(VideoLibrary.all, key = { it.id }) { v ->
                BouncyCard(
                    onClick = { onOpen(v) },
                    modifier = Modifier.width(170.dp),
                    borderColor = v.subject.accentColor.copy(alpha = 0.4f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(84.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Brush.linearGradient(listOf(v.subject.containerColor, v.subject.accentColor.copy(alpha = 0.45f)))),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(v.emoji, fontSize = 40.sp)
                            Text(
                                "▶", fontSize = 18.sp, color = Color.White,
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(6.dp)
                                    .clip(CircleShape)
                                    .background(v.subject.accentColor)
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(v.title, style = MaterialTheme.typography.titleSmall, maxLines = 2)
                        Text("${v.subject.emoji} ${v.scenes.size} adegan", style = MaterialTheme.typography.labelSmall, color = v.subject.accentColor)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VideoPlayerScreen(
    lessonId: String,
    isSpeaking: StateFlow<Boolean>,
    onSpeak: (List<VoiceCoachManager.Segment>) -> Unit,
    onStop: () -> Unit,
    onFinished: () -> Unit,
    onExit: () -> Unit
) {
    val lesson = remember(lessonId) { VideoLibrary.byId(lessonId) }
    var index by remember { mutableIntStateOf(0) }
    var playing by remember { mutableStateOf(true) }
    var finished by remember { mutableStateOf(false) }
    var visibleCount by remember { mutableIntStateOf(0) }
    val scene = lesson.scenes[index]

    val exit = {
        onStop()
        onExit()
    }
    BackHandler { exit() }

    // Munculkan benda satu per satu (untuk adegan menghitung)
    LaunchedEffect(index) {
        visibleCount = 0
        if (scene.count > 0) {
            repeat(scene.count) {
                delay(420)
                visibleCount++
            }
        }
    }

    // Mesin pemutar: bacakan narasi, tunggu selesai, lanjut adegan berikutnya
    LaunchedEffect(index, playing) {
        if (!playing) {
            onStop()
            return@LaunchedEffect
        }
        delay(350)
        onSpeak(scene.narration)
        val estimate = scene.narration.sumOf { it.text.length } * 75L + 1500L
        var waited = 0L
        // tunggu suara mulai (maks 1,5 dtk)
        while (!isSpeaking.value && waited < 1500) { delay(100); waited += 100 }
        if (isSpeaking.value) {
            var t = 0L
            while (isSpeaking.value && t < estimate + 8000) { delay(120); t += 120 }
        } else {
            delay(estimate) // tidak ada mesin suara: jeda sesuai panjang teks
        }
        delay(if (scene.count > 0) maxOf(700L, scene.count * 420L - waited) else 900L)
        if (index < lesson.scenes.lastIndex) {
            index++
        } else {
            playing = false
            if (!finished) {
                finished = true
                onFinished()
            }
        }
    }

    val pulse = rememberInfiniteTransition(label = "pulse")
    val scale by pulse.animateFloat(1f, 1.08f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "scale")
    val tilt by pulse.animateFloat(-4f, 4f, infiniteRepeatable(tween(1300), RepeatMode.Reverse), label = "tilt")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(lesson.subject.containerColor, Color.White)))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = exit) { Icon(Icons.Rounded.Close, contentDescription = "Tutup video") }
            Column(modifier = Modifier.weight(1f)) {
                Text("${lesson.emoji} ${lesson.title}", style = MaterialTheme.typography.titleMedium, color = lesson.subject.accentColor)
                Text(lesson.subject.title, style = MaterialTheme.typography.labelMedium)
            }
        }
        LinearProgressIndicator(
            progress = { (index + 1f) / lesson.scenes.size },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = lesson.subject.accentColor
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = index,
                transitionSpec = {
                    (slideInHorizontally { it / 2 } + fadeIn() + scaleIn(initialScale = 0.85f)) togetherWith
                        (slideOutHorizontally { -it / 2 } + fadeOut())
                },
                label = "scene"
            ) { i ->
                val s = lesson.scenes[i]
                Column(
                    modifier = Modifier.widthIn(max = 560.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(32.dp),
                        color = Color.White,
                        shadowElevation = 6.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(230.dp)
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (s.count > 0) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    val shown = if (i == index) visibleCount else s.count
                                    repeat(shown) { Text(s.visual, fontSize = 44.sp) }
                                }
                            } else {
                                Text(
                                    text = s.visual,
                                    fontSize = if (s.visual.length > 10) 40.sp else if (s.visual.length > 4) 64.sp else 110.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.graphicsLayer {
                                        scaleX = scale
                                        scaleY = scale
                                        rotationZ = tilt
                                    }
                                )
                            }
                        }
                    }
                    Text(
                        text = s.caption,
                        fontSize = if (s.caption.length > 16) 30.sp else 44.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = lesson.subject.accentColor,
                        textAlign = TextAlign.Center
                    )
                    s.subCaption?.let {
                        Text(it, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { if (index > 0) { index--; playing = true } }, modifier = Modifier.size(56.dp)) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Sebelumnya", modifier = Modifier.size(36.dp))
            }
            FilledIconButton(
                onClick = {
                    if (!playing && index == lesson.scenes.lastIndex && finished) {
                        index = 0
                        finished = false
                    }
                    playing = !playing
                },
                modifier = Modifier.size(76.dp),
                colors = IconButtonDefaults.filledIconButtonColors(containerColor = lesson.subject.accentColor)
            ) {
                Icon(
                    imageVector = when {
                        playing -> Icons.Rounded.Pause
                        finished -> Icons.Rounded.Replay
                        else -> Icons.Rounded.PlayArrow
                    },
                    contentDescription = if (playing) "Jeda" else "Putar",
                    modifier = Modifier.size(44.dp),
                    tint = Color.White
                )
            }
            IconButton(onClick = { if (index < lesson.scenes.lastIndex) { index++; playing = true } }, modifier = Modifier.size(56.dp)) {
                Icon(Icons.Rounded.SkipNext, contentDescription = "Berikutnya", modifier = Modifier.size(36.dp))
            }
        }
        Text(
            "Adegan ${index + 1} dari ${lesson.scenes.size}",
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
