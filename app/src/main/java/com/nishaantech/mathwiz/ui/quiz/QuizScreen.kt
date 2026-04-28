package com.nishaantech.mathwiz.ui.quiz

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    chapterId: String,
    setIndex: Int,
    timedModeEnabled: Boolean = false,
    onFinish: (score: Int, correct: Int, total: Int, timedBonusXp: Int, timedModeActive: Boolean) -> Unit,
    onBack: () -> Unit,
    viewModel: QuizViewModel = viewModel(
        key     = "$chapterId-$setIndex",
        factory = QuizViewModel.factory(
            chapterId, setIndex, timedModeEnabled,
            LocalContext.current.applicationContext as MathWizApp,
        ),
    ),
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val state by viewModel.state.collectAsState()
    var showQuitDialog by remember { mutableStateOf(false) }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    BackHandler {
        if (state.timedModeActive) viewModel.stopTimer()
        showQuitDialog = true
    }

    if (showQuitDialog) {
        AlertDialog(
            onDismissRequest = {
                showQuitDialog = false
                if (state.timedModeActive && !state.isAnswered) viewModel.startTimer()
            },
            title = {
                Text("Quit Quiz?", fontFamily = FredokaOneFontFamily, fontSize = 20.sp,
                    color = theme.colors.textPrimary)
            },
            text = {
                Text("Your progress will be lost.", fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.SemiBold, color = theme.colors.textSecond)
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.stopTimer()
                    showQuitDialog = false
                    onBack()
                }) {
                    Text("Quit", color = Color(0xFFDC2626), fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showQuitDialog = false
                    if (state.timedModeActive && !state.isAnswered) viewModel.startTimer()
                }) {
                    Text("Continue", color = theme.colors.accentPrimary, fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold)
                }
            },
        )
    }

    val progressFraction by animateFloatAsState(
        targetValue    = if (state.totalQuestions > 0) (state.currentIndex + 1f) / state.totalQuestions else 0f,
        animationSpec  = tween(400),
        label          = "quizProgress",
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .shadow(2.dp, RoundedCornerShape(12.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.1f))
                    .clip(RoundedCornerShape(12.dp))
                    .background(theme.colors.bgCard)
                    .border(2.dp, theme.colors.bgSecondary, RoundedCornerShape(12.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null,
                        onClick           = { showQuitDialog = true },
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text("\u2039", style = TextStyle(fontSize = 22.sp, color = theme.colors.textPrimary, fontWeight = FontWeight.Bold))
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text  = "Set ${setIndex + 1}",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = theme.colors.textPrimary),
                )
                Text(
                    text  = "Question ${state.currentIndex + 1} of ${state.totalQuestions}",
                    style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold, color = theme.colors.textSecond),
                )
            }

            if (state.timedModeActive) {
                TimerArc(
                    timeLeft  = state.timeLeftSeconds,
                    totalTime = 30,
                )
                Spacer(Modifier.width(8.dp))
            }

            // Score pill
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .border(1.5.dp, theme.colors.border, RoundedCornerShape(30.dp))
                    .background(theme.colors.bgCard)
                    .padding(horizontal = 12.dp, vertical = 5.dp),
            ) {
                Text(
                    text  = "${theme.navEmojis.home} ${state.correctCount}/${state.totalQuestions}",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 14.sp, color = theme.colors.accentPrimary),
                )
            }
        }

        // ── Progress Bar ──────────────────────────────────────────────────────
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
                    .background(Brush.horizontalGradient(listOf(theme.colors.accentPrimary, theme.colors.accentSecond))),
            )
        }

        Spacer(Modifier.height(20.dp))

        // ── Scrollable content ────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Question card — slides in from right on each new question
            AnimatedContent(
                targetState = state.currentIndex,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally(tween(280)) { it } + fadeIn(tween(280)) togetherWith
                            slideOutHorizontally(tween(220)) { -it / 3 } + fadeOut(tween(180))
                    } else {
                        slideInHorizontally(tween(280)) { -it } + fadeIn(tween(280)) togetherWith
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                    }
                },
                label = "questionSlide",
            ) { questionIndex ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.1f))
                        .clip(RoundedCornerShape(20.dp))
                        .background(theme.colors.bgCard)
                        .border(2.dp, theme.colors.accentPrimary, RoundedCornerShape(20.dp))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text  = state.questionText,
                        style = TextStyle(
                            fontFamily  = FredokaOneFontFamily,
                            fontSize    = 26.sp,
                            color       = theme.colors.textPrimary,
                            textAlign   = TextAlign.Center,
                            lineHeight  = 34.sp,
                        ),
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            // Bonus XP popup
            if (state.showBonusPopup) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    BonusXpPopup(value = state.bonusPopupValue)
                }
            }

            // Options — staggered fade+slide up, keyed on question index
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                state.options.forEachIndexed { optIndex, option ->
                    OptionButton(
                        text  = option,
                        state = when {
                            !state.isAnswered               -> OptionState.IDLE
                            state.isTimeUp && option == state.correctAnswer -> OptionState.CORRECT_TIMEOUT
                            option == state.correctAnswer   -> OptionState.CORRECT
                            option == state.selectedAnswer  -> OptionState.WRONG
                            else                            -> OptionState.DIMMED
                        },
                        onClick = { viewModel.selectAnswer(option) },
                        entranceDelay = state.currentIndex * 0 + optIndex * 40, // stagger per option
                    )
                }
            }

            // Time-up feedback
            if (state.isTimeUp) {
                TimeUpFeedback(correctAnswer = state.correctAnswer)
            }

            // Hint button — shown before answering (not in timed mode)
            if (!state.isAnswered && !state.timedModeActive && state.hintsRemaining > 0) {
                HintButton(
                    onClick = { viewModel.showHint() },
                    hintsRemaining = state.hintsRemaining,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            // Hint dialog
            if (state.showHintDialog) {
                val currentQ = viewModel.getCurrentQuestion()
                if (currentQ != null) {
                    HintDialog(
                        question = currentQ,
                        hintLevel = state.currentHintLevel,
                        hintsRemaining = state.hintsRemaining,
                        onDismiss = { viewModel.dismissHint() },
                    )
                }
            }

            // Next button — bounces in from below after answering
            AnimatedVisibility(
                visible = state.isAnswered,
                enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)) { it } + fadeIn(tween(200)),
                exit  = fadeOut(tween(150)),
            ) {
                val isLast = state.currentIndex == state.totalQuestions - 1
                GradientButton(
                    text    = if (isLast) "See Results \uD83C\uDF89" else "Next Question \u2192",
                    onClick = {
                        viewModel.advance { score, correct, total, timedBonusXp ->
                            playerVm.recordQuizResult(chapterId, setIndex, score, correct, total, timedBonusXp)
                            onFinish(score, correct, total, timedBonusXp, timedModeEnabled)
                        }
                    },
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

// ── Time-up Feedback ───────────────────────────────────────────────────────────

@Composable
private fun TimeUpFeedback(correctAnswer: String) {
    val theme = LocalAppTheme.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFEE2E2))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text("\u23F0", fontSize = 20.sp)
        Text(
            text  = "Time's up! The answer was: $correctAnswer",
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize   = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                color      = Color(0xFF991B1B),
            ),
        )
    }
}

// ── Option Button ──────────────────────────────────────────────────────────────

private enum class OptionState { IDLE, CORRECT, WRONG, DIMMED, CORRECT_TIMEOUT }

@Composable
private fun OptionButton(text: String, state: OptionState, onClick: () -> Unit, entranceDelay: Int = 0) {
    val theme = LocalAppTheme.current
    val haptic  = LocalHapticFeedback.current
    val density = LocalDensity.current

    // Staggered entrance: fade + slide up
    val optAlpha = remember(text) { Animatable(0f) }
    val optOffset = remember(text) { Animatable(20f) }
    LaunchedEffect(text) {
        optAlpha.snapTo(0f); optOffset.snapTo(20f)
        delay(entranceDelay.toLong())
        optAlpha.animateTo(1f, tween(260))
        optOffset.animateTo(0f, tween(260, easing = FastOutSlowInEasing))
    }

    // All states use theme colors — no green/red for correct/wrong
    val targetBg = when (state) {
        OptionState.IDLE, OptionState.CORRECT, OptionState.CORRECT_TIMEOUT, OptionState.WRONG -> theme.colors.bgSecondary
        OptionState.DIMMED -> theme.colors.bgSecondary.copy(alpha = 0.5f)
    }
    
    val targetBorder = when (state) {
        OptionState.IDLE, OptionState.CORRECT, OptionState.CORRECT_TIMEOUT, OptionState.WRONG -> theme.colors.accentPrimary
        OptionState.DIMMED -> theme.colors.border.copy(alpha = 0.3f)
    }
    
    val borderWidth = when (state) {
        OptionState.CORRECT, OptionState.CORRECT_TIMEOUT, OptionState.WRONG -> 3.dp
        else -> 2.dp
    }
    
    val textColor = when (state) {
        OptionState.DIMMED -> theme.colors.textPrimary.copy(alpha = 0.3f)
        else -> theme.colors.textPrimary
    }
    
    val prefix = when (state) {
        OptionState.CORRECT, OptionState.CORRECT_TIMEOUT -> "\u2705 "
        OptionState.WRONG                                -> "\u274C "
        else                                             -> ""
    }

    val bg     by animateColorAsState(targetBg,     tween(220), label = "optBg")
    val border by animateColorAsState(targetBorder, tween(220), label = "optBorder")

    val scale  = remember { Animatable(1f) }
    val shakeX = remember { Animatable(0f) }

    LaunchedEffect(state) {
        when (state) {
            OptionState.CORRECT -> {
                SoundManager.playCorrect()
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                scale.animateTo(1.06f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
                scale.animateTo(1f,    spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
            }
            OptionState.WRONG -> {
                SoundManager.playWrong()
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                kotlinx.coroutines.delay(120)
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                val px = with(density) { 8.dp.toPx() }
                repeat(3) {
                    shakeX.animateTo( px, tween(55))
                    shakeX.animateTo(-px, tween(55))
                }
                shakeX.animateTo(0f, tween(55))
            }
            else -> Unit
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX       = scale.value
                scaleY       = scale.value
                translationX = shakeX.value
                alpha        = optAlpha.value
                translationY = optOffset.value
            }
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .border(borderWidth, border, RoundedCornerShape(16.dp))
            .then(
                if (state == OptionState.IDLE)
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null,
                        onClick           = onClick,
                    )
                else Modifier
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        Text(
            text  = "$prefix$text",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize   = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color      = textColor,
            ),
        )
    }
}

// ── Gradient Button ────────────────────────────────────────────────────────────

@Composable
private fun GradientButton(text: String, onClick: () -> Unit) {
    val theme = LocalAppTheme.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(6.dp, RoundedCornerShape(16.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.3f))
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.horizontalGradient(listOf(theme.colors.accentPrimary, theme.colors.accentSecond)))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication        = null,
                onClick           = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text  = text,
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize   = 18.sp,
                color      = Color.White,
            ),
        )
    }
}





