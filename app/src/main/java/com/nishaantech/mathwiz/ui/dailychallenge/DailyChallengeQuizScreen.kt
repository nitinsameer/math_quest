package com.nishaantech.mathwiz.ui.dailychallenge

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.ui.theme.AnimationDurations
import com.nishaantech.mathwiz.ui.theme.AppStrings
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.Spacing
import kotlinx.coroutines.delay

@Composable
fun DailyChallengeQuizScreen(
    onFinish: (score: Int, correct: Int, total: Int) -> Unit,
    onBack: () -> Unit,
    viewModel: DailyChallengeQuizViewModel = viewModel(
        factory = DailyChallengeQuizViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp
        )
    ),
) {
    val theme = LocalAppTheme.current
    val uiState by viewModel.uiState.collectAsState()
    var showExitDialog by remember { mutableStateOf(false) }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    BackHandler {
        if (!uiState.isCompleted) {
            showExitDialog = true
        } else {
            onBack()
        }
    }

    // Exit confirmation dialog
    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = {
                Text(
                    "Exit Challenge?",
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 20.sp,
                    color = theme.colors.textPrimary
                )
            },
            text = {
                Text(
                    "Your progress will be lost. Are you sure?",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    color = theme.colors.textSecond
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showExitDialog = false
                    onBack()
                }) {
                    Text("Exit", color = SemanticColors.ERROR, fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("Continue", color = theme.colors.accentPrimary, fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold)
                }
            },
        )
    }

    val challenge = uiState.challenge
    if (challenge == null || uiState.isLoading) {
        // Loading state
        Box(
            modifier = Modifier.fillMaxSize().background(theme.colors.bgPrimary),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading challenge...", style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 16.sp, color = theme.colors.textSecond))
        }
        return
    }

    if (uiState.errorMessage.isNotEmpty()) {
        // Error state - just go back
        LaunchedEffect(Unit) {
            onBack()
        }
        return
    }

    val progressFraction by animateFloatAsState(
        targetValue = if (challenge.questions.isNotEmpty()) (uiState.currentQuestionIndex + 1f) / challenge.questions.size else 0f,
        animationSpec = tween(AnimationDurations.CARD_ENTRANCE),
        label = "dailyChallengeProgress",
    )

    val currentQuestion = viewModel.getCurrentQuestion()
    val currentAnswer = viewModel.getCurrentAnswer()
    val isAnswered = currentAnswer.isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "🎯 Daily Challenge",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = FontSizes.FONT_SIZE_DIFFICULTY_LABEL.sp,
                        color = theme.colors.textPrimary,
                        fontWeight = FontWeight.Bold
                    ),
                )
                Text(
                    text = "Question ${uiState.currentQuestionIndex + 1}/${challenge.questions.size}",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = FontSizes.FONT_SIZE_LABEL.sp,
                        fontWeight = FontWeight.Bold,
                        color = theme.colors.textSecond
                    ),
                )
            }

            // Score pill
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .border(1.5.dp, theme.colors.border, RoundedCornerShape(30.dp))
                    .background(theme.colors.bgCard)
                    .padding(horizontal = 12.dp, vertical = 5.dp),
            ) {
                val correctCount = uiState.userAnswers.filterIndexed { index, answer ->
                    answer == challenge.questions.getOrNull(index)?.correctAnswer
                }.size
                Text(
                    text = "${theme.navEmojis.home} $correctCount/${challenge.questions.size}",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = FontSizes.FONT_SIZE_LABEL.sp,
                        color = theme.colors.accentPrimary
                    ),
                )
            }

            Spacer(Modifier.width(8.dp))

            // Exit button
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(theme.colors.bgCard)
                    .border(1.5.dp, theme.colors.border, RoundedCornerShape(10.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            if (!uiState.isCompleted) {
                                showExitDialog = true
                            } else {
                                onBack()
                            }
                        }
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "✕",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 20.sp,
                        color = theme.colors.textPrimary,
                        fontWeight = FontWeight.Bold,
                    ),
                )
            }
        }

        // Progress Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(8.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(theme.colors.bgSecondary),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progressFraction)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(theme.colors.accentPrimary, theme.colors.accentSecond)
                        )
                    ),
            )
        }

        Spacer(Modifier.height(20.dp))

        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (currentQuestion != null) {
                // Subject tag + Question card
                AnimatedContent(
                    targetState = uiState.currentQuestionIndex,
                    transitionSpec = {
                        if (targetState > initialState) {
                            slideInHorizontally(tween(AnimationDurations.SLIDE_IN)) { it } + fadeIn(tween(AnimationDurations.SLIDE_IN)) togetherWith
                                    slideOutHorizontally(tween(AnimationDurations.FADE_OUT)) { -it / 3 } + fadeOut(tween(AnimationDurations.FADE_OUT))
                        } else {
                            slideInHorizontally(tween(AnimationDurations.SLIDE_IN)) { -it } + fadeIn(tween(AnimationDurations.SLIDE_IN)) togetherWith
                                    slideOutHorizontally(tween(AnimationDurations.FADE_OUT)) { it / 3 } + fadeOut(tween(AnimationDurations.FADE_OUT))
                        }
                    },
                    label = "questionSlide",
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        // Subject tag
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(theme.colors.accentPrimary.copy(alpha = 0.15f))
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                        ) {
                            Text(
                                text = "📚 ${currentQuestion.subject}",
                                style = TextStyle(
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = theme.colors.accentPrimary,
                                ),
                            )
                        }

                        // Question card
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(
                                    4.dp,
                                    RoundedCornerShape(20.dp),
                                    spotColor = theme.colors.accentPrimary.copy(alpha = 0.1f)
                                )
                                .clip(RoundedCornerShape(20.dp))
                                .background(theme.colors.bgCard)
                                .border(2.dp, theme.colors.accentPrimary, RoundedCornerShape(20.dp))
                                .padding(24.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = currentQuestion.question,
                                style = TextStyle(
                                    fontFamily = FredokaOneFontFamily,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = theme.colors.textPrimary,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 36.sp,
                                ),
                            )
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))

                // Options
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    currentQuestion.options.forEachIndexed { optIndex, option ->
                        OptionButton(
                            text = option,
                            state = when {
                                !isAnswered -> OptionState.IDLE
                                option == currentQuestion.correctAnswer -> OptionState.CORRECT
                                option == currentAnswer -> OptionState.WRONG
                                else -> OptionState.DIMMED
                            },
                            onClick = { viewModel.selectAnswer(option) },
                            entranceDelay = uiState.currentQuestionIndex * 0 + optIndex * 40,
                        )
                    }
                }

                // Next button
                AnimatedVisibility(
                    visible = isAnswered,
                    enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)) { it } + fadeIn(tween(AnimationDurations.FADE_IN)),
                    exit = fadeOut(tween(AnimationDurations.FADE_OUT)),
                ) {
                    val isLast = uiState.currentQuestionIndex == challenge.questions.size - 1
                    GradientButton(
                        text = if (isLast) "See Results 🎉" else "Next Question →",
                        onClick = {
                            if (isLast) {
                                // Complete challenge
                                viewModel.completeChallenge { score, correct, total ->
                                    onFinish(score, correct, total)
                                }
                            } else {
                                viewModel.nextQuestion()
                            }
                        },
                    )
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

// Option States
private enum class OptionState { IDLE, CORRECT, WRONG, DIMMED }

@Composable
private fun OptionButton(
    text: String,
    state: OptionState,
    onClick: () -> Unit,
    entranceDelay: Int = 0
) {
    val theme = LocalAppTheme.current
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current

    // Staggered entrance
    val optAlpha = remember(text) { Animatable(0f) }
    val optOffset = remember(text) { Animatable(20f) }
    LaunchedEffect(text) {
        optAlpha.snapTo(0f); optOffset.snapTo(20f)
        delay(entranceDelay.toLong())
        optAlpha.animateTo(1f, tween(260))
        optOffset.animateTo(0f, tween(260, easing = FastOutSlowInEasing))
    }

    val targetBg = when (state) {
        OptionState.IDLE, OptionState.CORRECT, OptionState.WRONG -> theme.colors.bgSecondary
        OptionState.DIMMED -> theme.colors.bgSecondary.copy(alpha = 0.5f)
    }

    val targetBorder = when (state) {
        OptionState.IDLE, OptionState.CORRECT, OptionState.WRONG -> theme.colors.accentPrimary
        OptionState.DIMMED -> theme.colors.border.copy(alpha = 0.3f)
    }

    val borderWidth = when (state) {
        OptionState.CORRECT, OptionState.WRONG -> 3.dp
        else -> 2.dp
    }

    val textColor = when (state) {
        OptionState.DIMMED -> theme.colors.textPrimary.copy(alpha = 0.3f)
        else -> theme.colors.textPrimary
    }

    val prefix = when (state) {
        OptionState.CORRECT -> "✅ "
        OptionState.WRONG -> "❌ "
        else -> ""
    }

    val bg by animateColorAsState(targetBg, tween(220), label = "optBg")
    val border by animateColorAsState(targetBorder, tween(220), label = "optBorder")

    val scale = remember { Animatable(1f) }
    val shakeX = remember { Animatable(0f) }

    LaunchedEffect(state) {
        when (state) {
            OptionState.CORRECT -> {
                SoundManager.playCorrect()
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                scale.animateTo(1.06f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
                scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
            }
            OptionState.WRONG -> {
                SoundManager.playWrong()
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                delay(AnimationDurations.STAGGER_DELAY_SMALL.toLong())
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                val px = with(density) { Spacing.EXTRA_LARGE.dp.toPx() }
                repeat(3) {
                    shakeX.animateTo(px, tween(AnimationDurations.STAGGER_DELAY_SMALL))
                    shakeX.animateTo(-px, tween(AnimationDurations.STAGGER_DELAY_SMALL))
                }
                shakeX.animateTo(0f, tween(AnimationDurations.STAGGER_DELAY_SMALL))
            }
            else -> Unit
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
                translationX = shakeX.value
                alpha = optAlpha.value
                translationY = optOffset.value
            }
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .border(borderWidth, border, RoundedCornerShape(16.dp))
            .then(
                if (state == OptionState.IDLE)
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onClick,
                    )
                else Modifier
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        Text(
            text = "$prefix$text",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
            ),
        )
    }
}

@Composable
private fun GradientButton(text: String, onClick: () -> Unit) {
    val theme = LocalAppTheme.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(
                6.dp,
                RoundedCornerShape(16.dp),
                spotColor = theme.colors.accentPrimary.copy(alpha = 0.3f)
            )
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(theme.colors.accentPrimary, theme.colors.accentSecond)
                )
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 24.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            ),
        )
    }
}
