package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.ChildProfileEntity
import com.example.data.local.SubjectProgressEntity
import com.example.domain.DifficultyTier
import com.example.domain.Subject
import com.example.ui.components.BouncyCard
import com.example.ui.components.StarRatingRow
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunnyAmber

@Composable
fun HomeScreen(
    onOpenVideos: () -> Unit = {},
    onOpenChat: () -> Unit = {},
    onOpenReading: () -> Unit = {},
    profile: ChildProfileEntity,
    allProgress: List<SubjectProgressEntity>,
    todayQuestions: Int,
    onSubjectClick: (Subject) -> Unit,
    onToggleAutoRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dailyGoal = profile.dailyGoalQuestions.coerceAtLeast(1)
    val dailyRatio = (todayQuestions.toFloat() / dailyGoal).coerceIn(0f, 1f)
    val animatedDailyProgress by animateFloatAsState(
        targetValue = dailyRatio,
        animationSpec = tween(600),
        label = "daily_progress"
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                // Header Greeting & Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_mascot_owl),
                            contentDescription = "Avatar Kak Bintang",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Halo, ${profile.childName}!",
                                style = MaterialTheme.typography.headlineSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CloudOff,
                                    contentDescription = "Mode Offline",
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "Mode Offline Aktif",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SuccessGreen
                                )
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = SunnyAmber.copy(alpha = 0.18f),
                            border = BorderStroke(1.dp, SunnyAmber.copy(alpha = 0.5f)),
                            modifier = Modifier.testTag("home_points_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = "Poin Bintang",
                                    tint = SunnyAmber,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${profile.totalPoints}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            modifier = Modifier.testTag("home_streak_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Streak Hari",
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "${profile.currentStreak}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }

                        IconButton(
                            onClick = onToggleAutoRead,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("toggle_auto_read_button")
                        ) {
                            Icon(
                                imageVector = if (profile.autoReadEnabled) {
                                    Icons.AutoMirrored.Rounded.VolumeUp
                                } else {
                                    Icons.AutoMirrored.Rounded.VolumeOff
                                },
                                contentDescription = if (profile.autoReadEnabled) {
                                    "Suara otomatis aktif"
                                } else {
                                    "Suara otomatis mati"
                                },
                                tint = if (profile.autoReadEnabled) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }

            item {
                // Hero Adventure Banner
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 4.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(166.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_adventure),
                            contentDescription = "Pulau Belajar Kelas 1 SD",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xD90F172A),
                                            Color(0x991E3A8A),
                                            Color(0x331E3A8A)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.22f)
                            ) {
                                Text(
                                    text = "Kelas 1 SD • 5 Pelajaran",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "Petualangan Belajar Seru!",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Pilih pelajaran di bawah, kumpulkan bintang & buka jenjang juara.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                            }
                        }
                    }
                }
            }

            item {
                // Daily Goal Progress Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Target Belajar Hari Ini",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "$todayQuestions / $dailyGoal soal",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { animatedDailyProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = if (dailyRatio >= 1f) SuccessGreen else MaterialTheme.colorScheme.primary,
                            trackColor = Color.White.copy(alpha = 0.7f),
                            strokeCap = StrokeCap.Round
                        )
                        if (dailyRatio >= 1f) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "🎉 Target hari ini tercapai! Hebat sekali!",
                                style = MaterialTheme.typography.labelMedium,
                                color = SuccessGreen
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Pilih Mata Pelajaran",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickCard("🎬", "Video Belajar", "Tonton & dengarkan", Color(0xFFFFEDD5), Color(0xFFEA580C), Modifier.weight(1f), onOpenVideos)
                    QuickCard("🦉", "Tanya Kak Pintar", "Ngobrol dengan AI", Color(0xFFE0E7FF), Color(0xFF4F46E5), Modifier.weight(1f), onOpenChat)
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickCard("📚", "Bacaan Seru", "Cerita bergambar", Color(0xFFDCFCE7), Color(0xFF15803D), Modifier.weight(1f), onOpenReading)
                }
            }

            items(Subject.entries, key = { it.name }) { subject ->
                val subjectRows = allProgress.filter { it.subjectName == subject.name }
                val totalStars = subjectRows.sumOf { it.bestStars }
                val maxStars = DifficultyTier.entries.size * 3
                val highestLevel = subjectRows
                    .filter { it.unlocked || profile.unlockAllLevels }
                    .maxOfOrNull { it.tierLevel } ?: 1

                SubjectCard(
                    subject = subject,
                    starsEarned = totalStars,
                    maxStars = maxStars,
                    highestTier = DifficultyTier.fromLevel(highestLevel),
                    onClick = { onSubjectClick(subject) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun SubjectCard(
    subject: Subject,
    starsEarned: Int,
    maxStars: Int,
    highestTier: DifficultyTier,
    onClick: () -> Unit
) {
    BouncyCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("subject_card_${subject.name.lowercase()}"),
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = subject.accentColor.copy(alpha = 0.35f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(62.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(subject.containerColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = subject.emoji,
                    style = MaterialTheme.typography.displaySmall
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subject.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subject.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StarRatingRow(stars = (starsEarned * 3 / maxStars.coerceAtLeast(1)).coerceIn(0, 3), starSize = 18.dp)
                    Text(
                        text = "$starsEarned/$maxStars ⭐ • ${highestTier.badgeEmoji} Jenjang ${highestTier.level}/${DifficultyTier.MAX_LEVEL}",
                        style = MaterialTheme.typography.labelMedium,
                        color = subject.accentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(subject.accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForwardIos,
                    contentDescription = "Buka ${subject.title}",
                    tint = subject.accentColor,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}


@Composable
private fun QuickCard(
    emoji: String,
    title: String,
    subtitle: String,
    bg: Color,
    accent: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    com.example.ui.components.BouncyCard(onClick = onClick, modifier = modifier, borderColor = accent.copy(alpha = 0.35f)) {
        Row(
            modifier = Modifier
                .background(bg)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 30.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, color = accent)
                Text(subtitle, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
