package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DailyBarStat
import com.example.data.ParentReportSummary
import com.example.data.SubjectMasteryReport
import com.example.data.local.QuizSessionEntity
import com.example.domain.Subject
import com.example.ui.ParentGateState
import com.example.ui.components.BouncyCard
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.WrongCoral
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ParentDashboardScreen(
    gateState: ParentGateState,
    report: ParentReportSummary,
    onAnswerGate: (Int) -> Unit,
    onLockGate: () -> Unit,
    onUpdateChildName: (String) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onToggleUnlockAll: (Boolean) -> Unit,
    onToggleSoundEffects: () -> Unit,
    onResetProgress: () -> Unit,
    onGoToLearn: () -> Unit,
    extraSection: @Composable () -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (!gateState.isUnlocked) {
        ParentGateView(
            gateState = gateState,
            onSelectAnswer = onAnswerGate,
            modifier = modifier
        )
    } else {
        ParentReportContent(
            report = report,
            onLockGate = onLockGate,
            onUpdateChildName = onUpdateChildName,
            onUpdateDailyGoal = onUpdateDailyGoal,
            onToggleUnlockAll = onToggleUnlockAll,
            onToggleSoundEffects = onToggleSoundEffects,
            onResetProgress = onResetProgress,
            onGoToLearn = onGoToLearn,
            extraSection = extraSection,
            modifier = modifier
        )
    }
}

@Composable
private fun ParentGateView(
    gateState: ParentGateState,
    onSelectAnswer: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 460.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 4.dp,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.VerifiedUser,
                        contentDescription = "Gerbang Orang Tua",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Text(
                    text = "Area Khusus Orang Tua",
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Untuk membuka laporan kemajuan berkala dan pengaturan, selesaikan hitungan berikut:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "${gateState.leftOperand} + ${gateState.rightOperand} = ?",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                    )
                }

                if (gateState.errorAttempt) {
                    Text(
                        text = "Jawaban belum tepat, silakan coba soal baru di atas.",
                        style = MaterialTheme.typography.labelMedium,
                        color = WrongCoral
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    gateState.options.forEach { option ->
                        BouncyCard(
                            onClick = { onSelectAnswer(option) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("parent_gate_option_$option"),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 14.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$option",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ParentReportContent(
    report: ParentReportSummary,
    onLockGate: () -> Unit,
    onUpdateChildName: (String) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onToggleUnlockAll: (Boolean) -> Unit,
    onToggleSoundEffects: () -> Unit,
    onResetProgress: () -> Unit,
    onGoToLearn: () -> Unit,
    extraSection: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    var showNameDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var draftName by remember(report.profile.childName) { mutableStateOf(report.profile.childName) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dasbor Orang Tua",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Siswa: ${report.profile.childName}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(
                                onClick = {
                                    draftName = report.profile.childName
                                    showNameDialog = true
                                },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Edit,
                                    contentDescription = "Ubah nama anak",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = onLockGate,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("lock_parent_button")
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Kunci")
                    }
                }
            }

            item {
                // Automatic Periodic Narrative Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Assessment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Laporan Kemajuan Otomatis",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = report.periodicNarrative,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item {
                // 4 KPI Metric Cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    KpiStatBox("Total Poin", "${report.profile.totalPoints} ⭐", SunnyAmber, Modifier.weight(1f))
                    KpiStatBox("Akurasi", "${report.overallAccuracyPercent}%", SuccessGreen, Modifier.weight(1f))
                    KpiStatBox("Sesi Kuis", "${report.totalSessions}", SkyPrimary, Modifier.weight(1f))
                    KpiStatBox("Durasi", "${report.totalMinutesStudied} mnt", MaterialTheme.colorScheme.tertiary, Modifier.weight(1f))
                }
            }

            item {
                // Weekly 7-Day Activity Canvas Chart
                WeeklyActivityChartCard(bars = report.weeklyBars)
            }

            item {
                Text(
                    text = "Penguasaan per Mata Pelajaran",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            items(report.subjectReports, key = { it.subject.name }) { item ->
                SubjectMasteryCard(report = item)
            }

            item {
                Text(
                    text = "Riwayat Sesi Terbaru",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            if (report.recentSessions.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(text = "📚", fontSize = 36.sp)
                            Text(
                                text = "Belum ada riwayat kuis tersimpan",
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Setiap kuis yang diselesaikan anak akan tercatat otomatis secara berkala di sini.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Button(onClick = onGoToLearn, shape = RoundedCornerShape(50)) {
                                Text("Mulai Belajar Sekarang")
                            }
                        }
                    }
                }
            } else {
                items(report.recentSessions.take(8), key = { it.id }) { session ->
                    SessionHistoryRow(session = session)
                }
            }

            item {
                // Parent Controls Card
                ParentControlsCard(
                    dailyGoal = report.profile.dailyGoalQuestions,
                    unlockAll = report.profile.unlockAllLevels,
                    soundEffectsEnabled = report.profile.soundEffectsEnabled,
                    onUpdateDailyGoal = onUpdateDailyGoal,
                    onToggleUnlockAll = onToggleUnlockAll,
                    onToggleSoundEffects = onToggleSoundEffects,
                    onRequestReset = { showResetDialog = true }
                )
            }

            item { extraSection() }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showNameDialog) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("Ubah Nama Anak") },
            text = {
                OutlinedTextField(
                    value = draftName,
                    onValueChange = { draftName = it },
                    label = { Text("Nama Panggilan") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateChildName(draftName)
                        showNameDialog = false
                    }
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Atur Ulang Semua Progres?") },
            text = {
                Text("Semua poin bintang, lencana, dan riwayat sesi kuis akan dihapus dari perangkat ini.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WrongCoral)
                ) {
                    Text("Hapus & Reset", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun KpiStatBox(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = accent,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun WeeklyActivityChartCard(bars: List<DailyBarStat>) {
    val maxQuestions = (bars.maxOfOrNull { it.questionsCount } ?: 0).coerceAtLeast(10)
    val primaryColor = MaterialTheme.colorScheme.primary
    val mutedColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
    val gridColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Aktivitas 7 Hari Terakhir",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Jumlah soal dikerjakan",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                if (bars.isEmpty()) return@Canvas
                val barSlotWidth = size.width / bars.size
                val barWidth = (barSlotWidth * 0.46f).coerceAtLeast(12f)

                // Subtle horizontal baseline & midpoint line
                drawLine(
                    color = gridColor,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 2f
                )
                drawLine(
                    color = gridColor,
                    start = Offset(0f, size.height * 0.5f),
                    end = Offset(size.width, size.height * 0.5f),
                    strokeWidth = 1.5f
                )

                bars.forEachIndexed { idx, stat ->
                    val ratio = (stat.questionsCount.toFloat() / maxQuestions).coerceIn(0f, 1f)
                    val barHeight = (size.height * ratio).coerceAtLeast(if (stat.questionsCount > 0) 10f else 4f)
                    val left = idx * barSlotWidth + (barSlotWidth - barWidth) / 2f
                    val top = size.height - barHeight
                    drawRoundRect(
                        color = if (stat.isToday) primaryColor else mutedColor,
                        topLeft = Offset(left, top),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                bars.forEach { stat ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${stat.questionsCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (stat.isToday) primaryColor else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = stat.dayLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (stat.isToday) primaryColor else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectMasteryCard(report: SubjectMasteryReport) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = report.subject.emoji, fontSize = 22.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = report.subject.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "${report.highestTierUnlocked.title} • ${report.starsEarned}/${report.maxStars} ⭐",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = if (report.totalAnswered > 0) "${report.accuracyPercent}%" else "Belum dimulai",
                    style = MaterialTheme.typography.labelLarge,
                    color = report.subject.accentColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { if (report.totalAnswered > 0) report.accuracyPercent / 100f else 0f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = report.subject.accentColor,
                trackColor = report.subject.containerColor,
                strokeCap = StrokeCap.Round
            )
            if (report.totalAnswered > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${report.totalCorrect} benar dari ${report.totalAnswered} soal dijawab",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SessionHistoryRow(session: QuizSessionEntity) {
    val subject = Subject.entries.firstOrNull { it.name == session.subjectName } ?: Subject.MATH
    val formatter = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("id-ID")) }
    val dateText = formatter.format(Date(session.timestampMillis))

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(subject.containerColor),
                contentAlignment = Alignment.Center
            ) {
                Text(text = subject.emoji, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${subject.title} (Jenjang ${session.tierLevel})",
                    style = MaterialTheme.typography.titleMedium
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$dateText • ${session.durationSeconds} dtk",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${session.correctCount}/${session.totalCount} benar",
                    style = MaterialTheme.typography.labelLarge,
                    color = SuccessGreen
                )
                Text(
                    text = "+${session.pointsEarned} poin",
                    style = MaterialTheme.typography.labelSmall,
                    color = SunnyAmber,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun ParentControlsCard(
    dailyGoal: Int,
    unlockAll: Boolean,
    soundEffectsEnabled: Boolean,
    onUpdateDailyGoal: (Int) -> Unit,
    onToggleUnlockAll: (Boolean) -> Unit,
    onToggleSoundEffects: () -> Unit,
    onRequestReset: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Pengaturan Belajar Orang Tua",
                style = MaterialTheme.typography.titleLarge
            )

            Column {
                Text(
                    text = "Target Soal Harian",
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    modifier = Modifier.padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(10, 15, 25).forEach { goal ->
                        FilterChip(
                            selected = dailyGoal == goal,
                            onClick = { onUpdateDailyGoal(goal) },
                            label = { Text("$goal soal") }
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LockOpen,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Buka Semua Jenjang", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Izinkan anak memilih Jenjang 2 & 3 kapan saja",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Switch(
                    checked = unlockAll,
                    onCheckedChange = onToggleUnlockAll,
                    modifier = Modifier.testTag("unlock_all_levels_switch")
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Efek Suara Kuis", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Nada ceria saat jawaban benar atau selesai",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = soundEffectsEnabled,
                    onCheckedChange = { onToggleSoundEffects() },
                    modifier = Modifier.testTag("sound_effects_switch")
                )
            }

            OutlinedButton(
                onClick = onRequestReset,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("reset_progress_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = WrongCoral),
                border = BorderStroke(1.dp, WrongCoral.copy(alpha = 0.5f))
            ) {
                Icon(Icons.Rounded.DeleteForever, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Reset Semua Progres Belajar")
            }
        }
    }
}
