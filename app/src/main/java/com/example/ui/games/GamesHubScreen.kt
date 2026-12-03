package com.example.ui.games

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.GameScoreEntity
import com.example.ui.components.BouncyCard

@Composable
fun GamesHubScreen(
    scores: Map<String, GameScoreEntity>,
    onOpenGame: (GameInfo) -> Unit,
    onOpenVideo: (com.example.ui.video.VideoLesson) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(shape = RoundedCornerShape(26.dp), shadowElevation = 4.dp) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(Color(0xFFFF6B35), Color(0xFFEC4899))))
                            .padding(20.dp)
                    ) {
                        Column {
                            Text("🎮 Main & Nonton Sambil Belajar", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                            Text(
                                "Setiap game melatih berhitung, membaca, dan kosakata. Kumpulkan bintang & poin!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.92f)
                            )
                        }
                    }
                }
            }
            item { com.example.ui.video.VideoShelf(onOpen = onOpenVideo) }

            GameCatalog.all.groupBy { it.subject }.forEach { (subject, games) ->
            item(key = "hdr_${subject.name}") {
                Text(
                    "${subject.emoji} Game ${subject.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = subject.accentColor,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
            items(games, key = { it.id }) { game ->
                val s = scores[game.id]
                BouncyCard(
                    onClick = { onOpenGame(game) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("game_card_${game.id}"),
                    borderColor = game.subject.accentColor.copy(alpha = 0.35f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(game.subject.containerColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(game.emoji, fontSize = 32.sp)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(game.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                game.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${game.subject.emoji} ${game.skill}" +
                                    if (s != null && s.playCount > 0) "  •  Terbaik: ${s.bestScore}" else "  •  Baru!",
                                style = MaterialTheme.typography.labelMedium,
                                color = game.subject.accentColor
                            )
                        }
                        Text("▶️", fontSize = 26.sp)
                    }
                }
            }
            }
        }
    }
}

/** Menjalankan game sesuai jenisnya. Tombol "Main Lagi" membuat sesi baru. */
@Composable
fun GameHostScreen(
    gameId: String,
    bestScore: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onTap: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onFinish: (gameId: String, score: Int, stars: Int) -> Unit,
    onStopAudio: () -> Unit,
    onExit: () -> Unit
) {
    val info = remember(gameId) { GameCatalog.byId(gameId) }
    var session by remember { mutableIntStateOf(0) }
    val exit = {
        onStopAudio()
        onExit()
    }
    BackHandler { exit() }
    val cb = GameCallbacks(
        onCorrect = onCorrect,
        onWrong = onWrong,
        onTap = onTap,
        onSpeak = onSpeak,
        onFinish = { score, stars -> onFinish(info.id, score, stars) },
        onReplay = { session++ },
        onExit = exit
    )
    key(session) {
        when (info.kind) {
            GameKind.WHACK -> WhackMoleGame(info, bestScore, cb)
            GameKind.BALLOON -> BalloonPopGame(info, bestScore, cb)
            GameKind.MEMORY -> MemoryMatchGame(info, bestScore, cb)
            GameKind.WORD_BUILDER -> WordBuilderGame(info, bestScore, cb)
            GameKind.CATCH -> CatchGame(info, bestScore, cb)
            GameKind.MONSTER -> HungryMonsterGame(info, bestScore, cb)
            GameKind.SORT -> SortGame(info, bestScore, cb)
        }
    }
}
