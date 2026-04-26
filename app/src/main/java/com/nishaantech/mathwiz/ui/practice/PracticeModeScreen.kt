package com.nishaantech.mathwiz.ui.practice

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ai.QuestionGenerator
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import kotlinx.coroutines.delay

private val subjectMeta = mapOf(
    "Mathematics"           to Pair("🔢", Color(0xFF6C35DE)),
    "English Grammar"       to Pair("📝", Color(0xFF10B981)),
    "General Knowledge"     to Pair("🌍", Color(0xFF0EA5E9)),
    "Environmental Studies" to Pair("🌱", Color(0xFF059669)),
    "Hindi Grammar"         to Pair("🇮🇳", Color(0xFFFF6B35)),
    "Computer"              to Pair("💻", Color(0xFF8B5CF6)),
)

@Composable
fun PracticeModeScreen(
    subjectName: String,
    onBack: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val decoded = subjectName.replace("|", "/")
    val (subjectIcon, _) = subjectMeta[decoded] ?: Pair("🤖", theme.colors.accentPrimary)
    val accentColor = theme.colors.accentPrimary

    var difficulty by remember { mutableStateOf(QuestionGenerator.Difficulty.EASY) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var questions by remember { mutableStateOf<List<QuizQuestion>>(
        QuestionGenerator.generateQuestionSet(decoded, difficulty, 10)
    ) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }

    val currentQuestion = questions.getOrNull(currentIndex)

    // Score bounce
    val scoreScale = remember { Animatable(1f) }
    LaunchedEffect(correctCount) {
        if (correctCount > 0) {
            scoreScale.animateTo(1.3f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh))
            scoreScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
    }

    // AI shimmer
    val shimmer = rememberInfiniteTransition(label = "shimmer")
    val shimmerAlpha by shimmer.animateFloat(
        initialValue = 0.6f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "shimmerAlpha",
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
    ) {
        // ── Header ────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(theme.colors.bgHero)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 20.dp),
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(theme.colors.btnText.copy(alpha = 0.2f))
                            .clickable(onClick = onBack)
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(
                            "‹ Back",
                            style = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = theme.colors.btnText),
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    // Score pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(theme.colors.btnText.copy(alpha = 0.2f))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                            .graphicsLayer { scaleX = scoreScale.value; scaleY = scoreScale.value },
                    ) {
                        Text(
                            text = "⭐ $correctCount / ${currentIndex + if (isAnswered) 1 else 0}",
                            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 14.sp, color = theme.colors.btnText),
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(subjectIcon, fontSize = 32.sp)
                    Column {
                        Text(
                            text = "AI Practice",
                            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 22.sp, color = theme.colors.btnText),
                        )
                        Text(
                            text = "$decoded • Grade 2",
                            style = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = theme.colors.btnText.copy(alpha = 0.85f)),
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {
            // ── Difficulty chips ──────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf(
                    "Easy"   to QuestionGenerator.Difficulty.EASY,
                    "Medium" to QuestionGenerator.Difficulty.MEDIUM,
                    "Hard"   to QuestionGenerator.Difficulty.HARD,
                ).forEachIndexed { idx, (label, diff) ->
                    DifficultyChip(
                        label = label,
                        isSelected = difficulty == diff,
                        index = idx,
                        onClick = {
                            difficulty = diff
                            currentIndex = 0
                            questions = QuestionGenerator.generateQuestionSet(decoded, diff, 10)
                            selectedAnswer = null
                            isAnswered = false
                            correctCount = 0
                        },
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Progress bar
            val progress = (currentIndex + if (isAnswered) 1 else 0).toFloat() / questions.size
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(theme.colors.bgSecondary),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .height(6.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(theme.colors.accentPrimary),
                )
            }

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Question ${currentIndex + 1} of ${questions.size}",
                style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.colors.textSecond),
            )

            Spacer(Modifier.height(16.dp))

            if (currentQuestion != null) {
                // Question card
                AnimatedContent(
                    targetState = currentIndex,
                    transitionSpec = {
                        if (targetState > initialState)
                            slideInHorizontally(tween(280)) { it } + fadeIn(tween(280)) togetherWith slideOutHorizontally(tween(220)) { -it / 3 } + fadeOut(tween(180))
                        else
                            slideInHorizontally(tween(280)) { -it } + fadeIn(tween(280)) togetherWith slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                    },
                    label = "questionSlide",
                ) { _ ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.12f))
                            .clip(RoundedCornerShape(20.dp))
                            .background(theme.colors.bgCard)
                            .border(2.dp, theme.colors.accentPrimary.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
                            .padding(24.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = currentQuestion.question,
                            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 20.sp, color = theme.colors.textPrimary, textAlign = TextAlign.Center, lineHeight = 28.sp),
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // Options
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    currentQuestion.options.forEachIndexed { optIdx, option ->
                        OptionButton(
                            text = option,
                            isCorrect = isAnswered && option == currentQuestion.correctAnswer,
                            isWrong = isAnswered && selectedAnswer == option && option != currentQuestion.correctAnswer,
                            enabled = !isAnswered,
                            index = optIdx,
                            onClick = {
                                if (!isAnswered) {
                                    selectedAnswer = option
                                    isAnswered = true
                                    if (option == currentQuestion.correctAnswer) correctCount++
                                }
                            },
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                // Next button
                AnimatedVisibility(
                    visible = isAnswered,
                    enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)) { it } + fadeIn(tween(200)),
                    exit  = fadeOut(tween(150)),
                ) {
                    val isLast = currentIndex == questions.size - 1
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .shadow(6.dp, RoundedCornerShape(16.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.3f))
                            .clip(RoundedCornerShape(16.dp))
                            .background(Brush.horizontalGradient(listOf(theme.colors.accentPrimary, theme.colors.accentPrimary.copy(alpha = 0.7f))))
                            .clickable {
                                if (!isLast) {
                                    currentIndex++
                                    selectedAnswer = null
                                    isAnswered = false
                                } else {
                                    currentIndex = 0
                                    questions = QuestionGenerator.generateQuestionSet(decoded, difficulty, 10)
                                    selectedAnswer = null
                                    isAnswered = false
                                    correctCount = 0
                                }
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (!isLast) "Next Question →" else "New Set 🤖",
                            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = Color.White),
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // AI badge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(theme.colors.accentPrimary.copy(alpha = 0.08f))
                    .padding(12.dp)
                    .graphicsLayer { alpha = shimmerAlpha },
            ) {
                Text(
                    text = "🤖 AI-Generated • Grade 2 • Unlimited Practice • No Internet Required",
                    style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = theme.colors.accentPrimary, textAlign = TextAlign.Center),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
private fun DifficultyChip(
    label: String,
    isSelected: Boolean,
    index: Int = 0,
    onClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val chipAlpha  = remember { Animatable(0f) }
    val chipOffset = remember { Animatable(-40f) }
    LaunchedEffect(Unit) {
        delay((index * 60).toLong())
        chipAlpha.animateTo(1f, tween(260))
        chipOffset.animateTo(0f, tween(260, easing = FastOutSlowInEasing))
    }
    Box(
        modifier = Modifier
            .graphicsLayer { alpha = chipAlpha.value; translationX = chipOffset.value }
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) theme.colors.accentPrimary else theme.colors.bgSecondary)
            .border(1.5.dp, if (isSelected) theme.colors.accentPrimary else theme.colors.border, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 8.dp),
    ) {
        Text(
            text = label,
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = if (isSelected) theme.colors.btnText else theme.colors.textSecond),
        )
    }
}

@Composable
private fun OptionButton(
    text: String,
    isCorrect: Boolean,
    isWrong: Boolean,
    enabled: Boolean,
    index: Int = 0,
    onClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val optAlpha  = remember(text) { Animatable(0f) }
    val optOffset = remember(text) { Animatable(20f) }
    LaunchedEffect(text) {
        optAlpha.snapTo(0f); optOffset.snapTo(20f)
        delay((index * 40).toLong())
        optAlpha.animateTo(1f, tween(240))
        optOffset.animateTo(0f, tween(240, easing = FastOutSlowInEasing))
    }

    val bg = when {
        isCorrect -> Color(0xFF22C55E).copy(alpha = 0.15f)
        isWrong   -> Color(0xFFEF4444).copy(alpha = 0.15f)
        else      -> theme.colors.bgCard
    }
    val border = when {
        isCorrect -> Color(0xFF22C55E)
        isWrong   -> Color(0xFFEF4444)
        else      -> theme.colors.bgSecondary
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = optAlpha.value; translationY = optOffset.value }
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(2.dp, border, RoundedCornerShape(14.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = text,
                style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = theme.colors.textPrimary),
                modifier = Modifier.weight(1f),
            )
            when {
                isCorrect -> Text("✓", fontSize = 18.sp, color = Color(0xFF22C55E))
                isWrong   -> Text("✗", fontSize = 18.sp, color = Color(0xFFEF4444))
            }
        }
    }
}
