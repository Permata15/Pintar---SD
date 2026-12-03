package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.domain.QuizOption
import com.example.domain.QuizQuestion
import com.example.domain.Subject
import com.example.ui.QuizResultSummary
import com.example.ui.QuizUiState
import com.example.ui.components.AudioSpeakButton
import com.example.ui.components.BouncyCard
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.MascotBubble
import com.example.ui.components.StarRatingRow
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SunnyAmber
import com.example.ui.theme.WrongCoral
import com.example.ui.theme.WrongCoralContainer
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    quizState: QuizUiState,
    autoReadEnabled: Boolean,
    isSpeaking: Boolean,
    onSpeakQuestion: (QuizQuestion) -> Unit,
    onSpeakOption: (QuizOption) -> Unit,
    onToggleAutoRead: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPlayAgain: () -> Unit,
    onExitQuiz: () -> Unit,
    onAskAi: ((QuizQuestion) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onExitQuiz()
    }

    val result = quizState.resultSummary
    val subject = quizState.subject

    Box(modifier = modifier.fillMaxSize()) {
        if (result != null) {
            QuizResultView(
                result = result,
                onPlayAgain = onPlayAgain,
                onDone = onExitQuiz
            )
        } else {
            val question = quizState.currentQuestion
            val total = quizState.questions.size.coerceAtLeast(1)
            val progressTarget = (quizState.currentIndex + if (quizState.isAnswerRevealed) 1 else 0).toFloat() / total
            val animatedProgress by animateFloatAsState(
                targetValue = progressTarget.coerceIn(0f, 1f),
                animationSpec = tween(450),
                label = "quiz_progress"
            )

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        ),
                        navigationIcon = {
                            IconButton(
                                onClick = onExitQuiz,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("quiz_close_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Keluar kuis"
                                )
                            }
                        },
                        title = {
                            Column {
                                Text(
                                    text = "${subject.title} • Jenjang ${quizState.tier.level}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = subject.accentColor
                                )
                                LinearProgressIndicator(
                                    progress = { animatedProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 4.dp)
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = subject.accentColor,
                                    trackColor = subject.containerColor,
                                    strokeCap = StrokeCap.Round
                                )
                            }
                        },
                        actions = {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = SunnyAmber.copy(alpha = 0.2f),
                                modifier = Modifier.padding(end = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = "Poin sesi",
                                        tint = SunnyAmber,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = "+${quizState.earnedPoints}",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                            IconButton(
                                onClick = onToggleAutoRead,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("quiz_voice_toggle")
                            ) {
                                Icon(
                                    imageVector = if (autoReadEnabled) {
                                        Icons.AutoMirrored.Rounded.VolumeUp
                                    } else {
                                        Icons.AutoMirrored.Rounded.VolumeOff
                                    },
                                    contentDescription = "Suara otomatis",
                                    tint = if (autoReadEnabled) subject.accentColor else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    )
                }
            ) { innerPadding ->
                if (question != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 680.dp)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Soal ${quizState.currentIndex + 1} dari $total",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (quizState.sessionStreak >= 2) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = MaterialTheme.colorScheme.tertiaryContainer
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.LocalFireDepartment,
                                                contentDescription = "Beruntun",
                                                tint = MaterialTheme.colorScheme.tertiary,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "Beruntun x${quizState.sessionStreak} (+5 bonus!)",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer
                                            )
                                        }
                                    }
                                }
                            }

                            // Question Card
                            QuestionPromptCard(
                                question = question,
                                isSpeaking = isSpeaking,
                                onSpeak = { onSpeakQuestion(question) }
                            )

                            // Options
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                question.options.forEachIndexed { idx, option ->
                                    QuizOptionCard(
                                        index = idx,
                                        option = option,
                                        isArabicSubject = subject == Subject.ARABIC,
                                        isSelected = quizState.selectedOptionIndex == idx,
                                        isRevealed = quizState.isAnswerRevealed,
                                        isCorrectOption = idx == question.correctIndex,
                                        accentColor = subject.accentColor,
                                        onSpeakOption = { onSpeakOption(option) },
                                        onSelect = { onSelectOption(idx) }
                                    )
                                }
                            }

                            // Feedback & Next Button
                            AnimatedVisibility(
                                visible = quizState.isAnswerRevealed,
                                enter = fadeIn() + slideInVertically { it / 3 }
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    val bannerColor = if (quizState.isCorrectAnswer) SuccessGreen else WrongCoral
                                    val prefix = if (quizState.isCorrectAnswer) "Hebat! 🎉 " else "Yuk Belajar Bareng! 💡 "
                                    MascotBubble(
                                        message = prefix + question.explanation,
                                        accentColor = bannerColor
                                    )

                                    if (onAskAi != null) {
                                        OutlinedButton(
                                            onClick = { onAskAi(question) },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(48.dp),
                                            shape = RoundedCornerShape(16.dp)
                                        ) {
                                            Text("🦉 Tanya Kak Pintar tentang soal ini", style = MaterialTheme.typography.titleSmall)
                                        }
                                    }

                                    Button(
                                        onClick = onNextQuestion,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(56.dp)
                                            .testTag("quiz_next_button"),
                                        shape = RoundedCornerShape(18.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = subject.accentColor
                                        )
                                    ) {
                                        Text(
                                            text = if (quizState.isLastQuestion) "Lihat Hasil Bintang!" else "Soal Berikutnya",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = Color.White
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
        }

        // Confetti Celebration Particle Overlay
        ConfettiBurstOverlay(triggerId = quizState.confettiBurstId)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuestionPromptCard(
    question: QuizQuestion,
    isSpeaking: Boolean,
    onSpeak: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 3.dp,
        border = BorderStroke(2.dp, question.subject.accentColor.copy(alpha = 0.28f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = question.prompt,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Arabic Display Box if present
            if (!question.arabicDisplay.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = question.subject.containerColor.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, question.subject.accentColor.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 28.dp, vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                            Text(
                                text = question.arabicDisplay,
                                fontSize = 38.sp,
                                fontFamily = FontFamily.Default,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (!question.transliteration.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = question.transliteration,
                                style = MaterialTheme.typography.titleMedium,
                                color = question.subject.accentColor
                            )
                        }
                    }
                }
            }

            // Visual Math Counters if present
            if (!question.visualGroup1Emoji.isNullOrBlank() && question.visualGroup1Count > 0) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = question.subject.containerColor.copy(alpha = 0.65f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            repeat(question.visualGroup1Count) {
                                Text(text = question.visualGroup1Emoji, fontSize = 28.sp)
                            }
                        }
                        if (!question.visualOperator.isNullOrBlank() && question.visualGroup2Count > 0) {
                            Text(
                                text = question.visualOperator,
                                style = MaterialTheme.typography.headlineMedium,
                                color = question.subject.accentColor
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                repeat(question.visualGroup2Count) {
                                    Text(text = question.visualGroup2Emoji ?: question.visualGroup1Emoji, fontSize = 28.sp)
                                }
                            }
                        }
                    }
                }
            }

            AudioSpeakButton(
                isSpeaking = isSpeaking,
                label = if (isSpeaking) "Sedang Membacakan..." else "Dengarkan Soal",
                accentColor = question.subject.accentColor,
                onClick = onSpeak,
                modifier = Modifier.testTag("quiz_speak_question_button")
            )
        }
    }
}

@Composable
private fun QuizOptionCard(
    index: Int,
    option: QuizOption,
    isArabicSubject: Boolean,
    isSelected: Boolean,
    isRevealed: Boolean,
    isCorrectOption: Boolean,
    accentColor: Color,
    onSpeakOption: () -> Unit,
    onSelect: () -> Unit
) {
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(isRevealed, isSelected) {
        if (isRevealed && isSelected && !isCorrectOption) {
            val pattern = listOf(-16f, 16f, -12f, 12f, -6f, 0f)
            pattern.forEach { target ->
                shakeOffset.animateTo(target, tween(45))
            }
        }
    }

    val containerColor by animateColorAsState(
        targetValue = when {
            !isRevealed -> MaterialTheme.colorScheme.surface
            isCorrectOption -> SuccessGreenContainer
            isSelected -> WrongCoralContainer
            else -> MaterialTheme.colorScheme.surface
        },
        label = "option_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            !isRevealed -> accentColor.copy(alpha = 0.30f)
            isCorrectOption -> SuccessGreen
            isSelected -> WrongCoral
            else -> MaterialTheme.colorScheme.outlineVariant
        },
        label = "option_border"
    )

    val letters = listOf("A", "B", "C", "D")
    val badgeLetter = letters.getOrElse(index) { "${index + 1}" }

    BouncyCard(
        onClick = onSelect,
        enabled = !isRevealed,
        modifier = Modifier
            .fillMaxWidth()
            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
            .testTag("quiz_option_$index"),
        containerColor = containerColor,
        borderColor = borderColor,
        shape = RoundedCornerShape(20.dp),
        elevation = if (isRevealed) 1.dp else 3.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            isRevealed && isCorrectOption -> SuccessGreen
                            isRevealed && isSelected -> WrongCoral
                            else -> accentColor.copy(alpha = 0.14f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isRevealed && isCorrectOption) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Benar",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                } else {
                    Text(
                        text = badgeLetter,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isRevealed && isSelected) Color.White else accentColor
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            if (!option.emoji.isNullOrBlank()) {
                Text(text = option.emoji, fontSize = 24.sp)
                Spacer(modifier = Modifier.width(10.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = option.text,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = if (isArabicSubject) FontFamily.Default else MaterialTheme.typography.titleMedium.fontFamily,
                        fontSize = if (isArabicSubject && option.secondaryText != null) 22.sp else 16.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (!option.secondaryText.isNullOrBlank()) {
                    Text(
                        text = option.secondaryText,
                        style = MaterialTheme.typography.labelMedium,
                        color = accentColor
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onSpeakOption),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = "Dengarkan pilihan ${option.text}",
                    tint = accentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun QuizResultView(
    result: QuizResultSummary,
    onPlayAgain: () -> Unit,
    onDone: () -> Unit
) {
    val trophyScale = remember { Animatable(0.65f) }
    LaunchedEffect(Unit) {
        trophyScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 520.dp)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_celebration_trophy),
                contentDescription = "Piala Kemenangan",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size((170 * trophyScale.value).dp)
                    .clip(RoundedCornerShape(32.dp))
            )

            StarRatingRow(stars = result.starsEarned, starSize = 42.dp)

            Text(
                text = when (result.starsEarned) {
                    3 -> "Luar Biasa! Juara Bintang!"
                    2 -> "Bagus Sekali! Terus Berlatih!"
                    else -> "Semangat! Kamu Bisa Lebih Baik!"
                },
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Text(
                text = "${result.subject.title} • ${result.tier.title}",
                style = MaterialTheme.typography.titleMedium,
                color = result.subject.accentColor
            )

            if (result.unlockedNextTier) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = SuccessGreenContainer,
                    border = BorderStroke(1.dp, SuccessGreen)
                ) {
                    Text(
                        text = "🔓 Jenjang Berikutnya Terbuka!",
                        style = MaterialTheme.typography.labelLarge,
                        color = SuccessGreen,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }

            if (result.sticker != null) {
                RewardCard(result = result)
            } else if (result.starsEarned < 2) {
                Text(
                    text = "Raih minimal 2 bintang (${(result.totalCount + 1) / 2} jawaban benar) untuk mendapat stiker hadiah 🎁",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ResultStatColumn("Jawaban Benar", "${result.correctCount}/${result.totalCount}")
                    ResultStatColumn("Poin Didapat", "+${result.pointsEarned} ⭐")
                    ResultStatColumn("Waktu", "${result.durationSeconds} dtk")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onPlayAgain,
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("result_play_again_button"),
                    shape = RoundedCornerShape(18.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Main Lagi", style = MaterialTheme.typography.titleMedium)
                }

                Button(
                    onClick = onDone,
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("result_done_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = result.subject.accentColor
                    )
                ) {
                    Text(
                        text = "Selesai",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun RewardCard(result: QuizResultSummary) {
    val pop = remember { Animatable(0.3f) }
    LaunchedEffect(result.sticker) {
        pop.animateTo(1f, spring(dampingRatio = Spring.DampingRatioHighBouncy, stiffness = Spring.StiffnessLow))
    }
    val sticker = result.sticker ?: return
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = SuccessGreenContainer,
        border = BorderStroke(2.dp, SuccessGreen)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("🎁 HADIAH BARU!", style = MaterialTheme.typography.titleLarge, color = SuccessGreen)
            Text(text = sticker.emoji, fontSize = (64 * pop.value).sp)
            Text(
                text = "Stiker \"${sticker.name}\"",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            result.trophy?.let { trophy ->
                Text(
                    text = "${trophy.emoji} ${trophy.name}!",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
            }
            if (result.bonusPoints > 0) {
                Text(
                    text = "+${result.bonusPoints} koin bonus 🪙",
                    style = MaterialTheme.typography.labelLarge,
                    color = SuccessGreen
                )
            }
            Text(
                text = "Lihat koleksimu di menu Lencana",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ResultStatColumn(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
