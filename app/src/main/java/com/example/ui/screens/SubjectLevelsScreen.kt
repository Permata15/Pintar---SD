package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ChildProfileEntity
import com.example.data.local.SubjectProgressEntity
import com.example.domain.DifficultyTier
import com.example.domain.FlashCardItem
import com.example.domain.QuestionGenerator
import com.example.domain.Rewards
import com.example.domain.Subject
import com.example.ui.components.BouncyCard
import com.example.ui.components.MascotBubble
import com.example.ui.components.StarRatingRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectLevelsScreen(
    subject: Subject,
    profile: ChildProfileEntity,
    progressList: List<SubjectProgressEntity>,
    flashCards: List<FlashCardItem>,
    onFlashCardTap: (FlashCardItem) -> Unit,
    onStartTier: (DifficultyTier) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = subject.emoji, fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = subject.title,
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("subject_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            val listState = rememberLazyListState()
            val highestUnlocked = if (profile.unlockAllLevels) 1 else progressList
                .filter { it.subjectName == subject.name && it.unlocked }
                .maxOfOrNull { it.tierLevel } ?: 1
            LaunchedEffect(subject, highestUnlocked) {
                // Langsung gulir ke jenjang terakhir yang terbuka (4 item pertama adalah header)
                if (highestUnlocked > 2) listState.scrollToItem((highestUnlocked + 4 - 2).coerceAtLeast(0))
            }
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    MascotBubble(
                        message = subject.mascotTip,
                        accentColor = subject.accentColor
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Kartu Suara Kilat",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "Ketuk untuk mendengar 🔊",
                                style = MaterialTheme.typography.labelMedium,
                                color = subject.accentColor
                            )
                        }

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(flashCards, key = { it.id }) { card ->
                                FlashCardTile(
                                    card = card,
                                    subject = subject,
                                    onClick = { onFlashCardTap(card) }
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Pilih Jenjang Tantangan",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                item {
                    val cleared = progressList.count { it.subjectName == subject.name && it.bestStars >= 2 }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = subject.containerColor
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "🎁", fontSize = 26.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Lulus $cleared dari ${DifficultyTier.MAX_LEVEL} jenjang",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = subject.accentColor
                                )
                                Text(
                                    text = "Setiap jenjang berisi ${QuestionGenerator.questionsPerLevel(subject)} soal${if (QuestionGenerator.gradeLabel(subject, 1) != null) " untuk Kelas 1 sampai Kelas 6 SD" else ""}. Lulus = stiker hadiah + koin bonus. Tiap 5 jenjang dapat piala!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                items(DifficultyTier.entries, key = { it.level }) { tier ->
                    val progress = progressList.firstOrNull {
                        it.subjectName == subject.name && it.tierLevel == tier.level
                    }
                    val isUnlocked = tier == DifficultyTier.LEVEL_1 ||
                        profile.unlockAllLevels ||
                        (progress?.unlocked == true)
                    val stars = progress?.bestStars ?: 0

                    TierChallengeCard(
                        subject = subject,
                        tier = tier,
                        topic = QuestionGenerator.topicFor(subject, tier.level) +
                            "  •  ${QuestionGenerator.questionsPerLevel(subject)} soal",
                        stars = stars,
                        bestScore = progress?.bestScore ?: 0,
                        isUnlocked = isUnlocked,
                        rewardEmoji = Rewards.stickerFor(subject, tier.level).emoji,
                        rewardEarned = stars >= 2,
                        trophyEmoji = Rewards.trophyFor(subject, tier.level)?.emoji,
                        onClick = { onStartTier(tier) }
                    )
                }

                item { Spacer(modifier = Modifier.height(12.dp)) }
            }
        }
    }
}

@Composable
private fun FlashCardTile(
    card: FlashCardItem,
    subject: Subject,
    onClick: () -> Unit
) {
    BouncyCard(
        onClick = onClick,
        modifier = Modifier
            .width(156.dp)
            .testTag("flashcard_${card.id}"),
        containerColor = subject.containerColor.copy(alpha = 0.65f),
        borderColor = subject.accentColor.copy(alpha = 0.35f),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = card.emoji, fontSize = 24.sp)
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = "Dengarkan ${card.secondaryText}",
                    tint = subject.accentColor,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = card.primaryText,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = if (subject == Subject.ARABIC) FontFamily.Default else MaterialTheme.typography.titleLarge.fontFamily
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = card.secondaryText,
                style = MaterialTheme.typography.labelLarge,
                color = subject.accentColor,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = card.meaning,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}

@Composable
private fun TierChallengeCard(
    subject: Subject,
    tier: DifficultyTier,
    topic: String,
    stars: Int,
    bestScore: Int,
    isUnlocked: Boolean,
    rewardEmoji: String,
    rewardEarned: Boolean,
    trophyEmoji: String?,
    onClick: () -> Unit
) {
    BouncyCard(
        onClick = onClick,
        enabled = isUnlocked,
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (isUnlocked) 1f else 0.65f)
            .testTag("tier_card_${tier.level}"),
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = if (isUnlocked) subject.accentColor.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outlineVariant
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(16.dp),
                color = if (isUnlocked) subject.containerColor else MaterialTheme.colorScheme.surfaceVariant
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isUnlocked) {
                        Text(text = tier.badgeEmoji, fontSize = 28.sp)
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Jenjang terkunci",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = tier.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = "${tier.ageLabel} • +${tier.pointsPerCorrect} poin/soal",
                    style = MaterialTheme.typography.labelMedium,
                    color = subject.accentColor,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = topic,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = if (isUnlocked) tier.description else "Raih minimal 2 bintang di jenjang sebelumnya untuk membuka!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (rewardEarned) "Hadiah didapat: $rewardEmoji${trophyEmoji ?: ""}"
                    else "Hadiah: 🎁 stiker${if (trophyEmoji != null) " + 🏆 piala" else ""}",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (rewardEarned) subject.accentColor else MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (isUnlocked) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StarRatingRow(stars = stars, starSize = 20.dp)
                        if (bestScore > 0) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = subject.containerColor,
                                border = BorderStroke(1.dp, subject.accentColor.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = "Skor Terbaik: $bestScore",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = subject.accentColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        if (isUnlocked) subject.accentColor else MaterialTheme.colorScheme.surfaceVariant
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isUnlocked) Icons.Rounded.PlayArrow else Icons.Rounded.Lock,
                    contentDescription = if (isUnlocked) "Mulai ${tier.title}" else "Terkunci",
                    tint = if (isUnlocked) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}
