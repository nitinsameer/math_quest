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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ai.QuestionGenerator
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import kotlinx.coroutines.delay

@Composable
fun PracticeModeScreen(
    chapterId: String,
    chapterName: String,
    onBack: () -> Unit
) {
    val theme = LocalAppTheme.current
    var difficulty by remember { mutableStateOf(QuestionGenerator.Difficulty.EASY) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var questions by remember { mutableStateOf(
        QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
    ) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var correctCount by remember { mutableStateOf(0) }

    val currentQuestion = questions.getOrNull(currentQuestionIndex)

    // Score bounce on correct
    val scoreScale = remember { Animatable(1f) }
    LaunchedEffect(correctCount) {
        if (correctCount > 0) {
            scoreScale.animateTo(1.3f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh))
            scoreScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
    }

    // AI banner shimmer
    val shimmerTransition = rememberInfiniteTransition(label = "aiShimmer")
    val shimmerAlpha by shimmerTransition.animateFloat(
        initialValue = 0.65f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "shimmerAlpha",
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("← Back", fontFamily = NunitoFontFamily, fontWeight = FontWeight.Bold,
                    color = theme.colors.accentPrimary)
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = "Practice Mode",
                style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 20.sp, color = theme.colors.accentPrimary)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = chapterName,
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.colors.textPrimary)
        )

        Spacer(Modifier.height(16.dp))

        // Difficulty chips — staggered slide from left
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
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
                        currentQuestionIndex = 0
                        questions = QuestionGenerator.generateQuestionSet(chapterId, diff, 10)
                        selectedAnswer = null
                        isAnswered = false
                        correctCount = 0
                    }
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.colors.textSecond)
        )

        Spacer(Modifier.height(8.dp))

        // Score with bounce
        Text(
            text = "Score: $correctCount / ${currentQuestionIndex + if (isAnswered) 1 else 0}",
            modifier = Modifier.graphicsLayer { scaleX = scoreScale.value; scaleY = scoreScale.value },
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.colors.accentPrimary)
        )

        Spacer(Modifier.height(24.dp))

        if (currentQuestion != null) {
            // Question card — AnimatedContent slide on question change
            AnimatedContent(
                targetState = currentQuestionIndex,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally(tween(280)) { it } + fadeIn(tween(280)) togetherWith
                            slideOutHorizontally(tween(220)) { -it / 3 } + fadeOut(tween(180))
                    } else {
                        slideInHorizontally(tween(280)) { -it } + fadeIn(tween(280)) togetherWith
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                    }
                },
                label = "practiceQuestion",
            ) { _ ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = theme.colors.bgCard),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = currentQuestion.question,
                            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp,
                                color = theme.colors.textPrimary, textAlign = TextAlign.Center),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Options — staggered
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                currentQuestion.options.forEachIndexed { optIdx, option ->
                    OptionButton(
                        text = option,
                        isSelected = selectedAnswer == option,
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
                        }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Next button — bounces in from below
            AnimatedVisibility(
                visible = isAnswered,
                enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)) { it } + fadeIn(tween(200)),
                exit  = fadeOut(tween(150)),
            ) {
                Button(
                    onClick = {
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswer = null
                            isAnswered = false
                        } else {
                            currentQuestionIndex = 0
                            questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
                            selectedAnswer = null
                            isAnswered = false
                            correctCount = 0
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = theme.colors.accentPrimary)
                ) {
                    Text(
                        text = if (currentQuestionIndex < questions.size - 1) "Next Question" else "New Set \uD83E\uDD16",
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        // AI banner with shimmer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(theme.colors.accentPrimary.copy(alpha = 0.1f))
                .padding(12.dp)
                .graphicsLayer { alpha = shimmerAlpha }
        ) {
            Text(
                text = "\uD83E\uDD16 AI-Generated Questions \u2022 Unlimited Practice \u2022 No Internet Required",
                style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    color = theme.colors.accentPrimary, textAlign = TextAlign.Center),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DifficultyChip(
    label: String,
    isSelected: Boolean,
    index: Int = 0,
    onClick: () -> Unit
) {
    val theme = LocalAppTheme.current

    // Staggered slide from left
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
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else theme.colors.textSecond)
        )
    }
}

@Composable
private fun OptionButton(
    text: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isWrong: Boolean,
    enabled: Boolean,
    index: Int = 0,
    onClick: () -> Unit
) {
    val theme = LocalAppTheme.current

    // Staggered entrance
    val optAlpha  = remember(text) { Animatable(0f) }
    val optOffset = remember(text) { Animatable(20f) }
    LaunchedEffect(text) {
        optAlpha.snapTo(0f); optOffset.snapTo(20f)
        delay((index * 40).toLong())
        optAlpha.animateTo(1f, tween(240))
        optOffset.animateTo(0f, tween(240, easing = FastOutSlowInEasing))
    }

    val backgroundColor = when {
        isCorrect -> Color(0xFF22C55E).copy(alpha = 0.2f)
        isWrong   -> Color(0xFFEF4444).copy(alpha = 0.2f)
        isSelected -> theme.colors.accentPrimary.copy(alpha = 0.1f)
        else       -> theme.colors.bgCard
    }
    val borderColor = when {
        isCorrect  -> Color(0xFF22C55E)
        isWrong    -> Color(0xFFEF4444)
        isSelected -> theme.colors.accentPrimary
        else       -> theme.colors.bgSecondary
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = optAlpha.value; translationY = optOffset.value }
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = text,
                style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 16.sp, fontWeight = FontWeight.Bold,
                    color = theme.colors.textPrimary),
                modifier = Modifier.weight(1f)
            )
            if (isCorrect) Text("✓", fontSize = 20.sp, color = Color(0xFF22C55E))
            else if (isWrong) Text("✗", fontSize = 20.sp, color = Color(0xFFEF4444))
        }
    }
}
