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
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.ContentPadding
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.Spacing
import com.nishaantech.mathwiz.ui.theme.TouchTargets
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleDescription
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleButton
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleProgress
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleError
import com.nishaantech.mathwiz.util.Logger
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    chapterId: String,
    setIndex: Int,
    timedModeEnabled: Boolean = false,
    onFinish: (score: Int, correct: Int, total: Int, timedBonusXp: Int, timedModeActive: Boolean) -> Unit,
    onBack: () -> Unit,
    quizRepository: QuizRepository,
    viewModel: QuizViewModel = viewModel(
        key = "$chapterId-$setIndex",
        factory = QuizViewModel.factory(chapterId, setIndex, timedModeEnabled, quizRepository)
    ),
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val state by viewModel.state.collectAsState()
    val isLoadingQuestions by viewModel.isLoadingQuestions.collectAsState()  // ✅ NEW
    var showQuitDialog by remember { mutableStateOf(false) }

    // ✅ Log quiz screen view
    LaunchedEffect(chapterId, setIndex) {
        Logger.trackScreenView("QuizScreen")
        Logger.trackQuizStart(chapterId, setIndex, timedModeEnabled)
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
            }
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
                Text(stringResource(R.string.quiz_quit_title), style = KidsTextStyles.buttonPrimary.copy(color = theme.colors.textPrimary))
            },
            text = {
                Text(stringResource(R.string.quiz_exit_body), style = KidsTextStyles.bodySecondary.copy(color = theme.colors.textSecond))
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.stopTimer()
                    showQuitDialog = false
                    onBack()
                }) {
                    Text(stringResource(R.string.quiz_exit_confirm), style = KidsTextStyles.bodyPrimary.copy(color = SemanticColors.ERROR))
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showQuitDialog = false
                    if (state.timedModeActive && !state.isAnswered) viewModel.startTimer()
                }) {
                    Text(stringResource(R.string.quiz_continue), style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary))
                }
            },
            containerColor = theme.colors.bgCard,
            titleContentColor = theme.colors.textPrimary,
            textContentColor = theme.colors.textSecond,
        )
    }

    val progressFraction by animateFloatAsState(
        targetValue    = if (state.totalQuestions > 0) (state.currentIndex + 1f) / state.totalQuestions else 0f,
        animationSpec  = tween(400),
        label          = "quizProgress",
    )

    // ✅ FIX #1: Show loading indicator while questions load
    if (isLoadingQuestions) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(theme.colors.bgPrimary),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = theme.colors.accentPrimary,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Loading quiz...",
                    style = KidsTextStyles.bodyPrimary.copy(
                        color = theme.colors.textPrimary
                    )
                )
            }
        }
        return  // ← Exit early while loading
    }

    // ✅ Check if questions failed to load
    if (state.totalQuestions == 0) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(theme.colors.bgPrimary),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "Failed to load quiz",
                    style = KidsTextStyles.bodyPrimary.copy(
                        color = SemanticColors.ERROR
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                TextButton(onClick = onBack) {
                    Text("Go Back", style = KidsTextStyles.buttonPrimary)
                }
            }
        }
        return  // ← Exit early on error
    }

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
                    .size(TouchTargets.MIN.dp)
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
                Text("‹", style = KidsTextStyles.cardTitle.copy(color = theme.colors.textPrimary))
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text  = "Set ${setIndex + 1}",
                    style = KidsTextStyles.quizTopBar.copy(color = theme.colors.textPrimary),
                )
                Text(
                    text  = stringResource(R.string.quiz_question, state.currentIndex + 1, state.totalQuestions),
                    style = KidsTextStyles.quizSubtitle.copy(color = theme.colors.textSecond),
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
                    text  = stringResource(R.string.quiz_score_pill, state.correctCount, state.totalQuestions),
                    style = KidsTextStyles.quizTopBar.copy(color = theme.colors.accentPrimary),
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
                .background(theme.colors.bgSecondary)
                .accessibleProgress(
                    current = state.currentIndex + 1,
                    total = state.totalQuestions,
                    label = "Quiz progress"
                ),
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
                        style = KidsTextStyles.questionText.copy(color = theme.colors.textPrimary),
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

            // ✅ NEW: Error message display (rate limit or other errors)
            if (state.errorMessage.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEF4444).copy(alpha = 0.15f))
                        .border(1.5.dp, Color(0xFFEF4444), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                        .accessibleError(state.errorMessage),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.errorMessage,
                        style = KidsTextStyles.caption.copy(
                            color = Color(0xFFEF4444),
                            textAlign = TextAlign.Center
                        ),
                    )
                }
                Spacer(Modifier.height(12.dp))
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
                        enabled = state.errorMessage.isEmpty(), // ✅ NEW: Disable if rate limited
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
                    text    = if (isLast) stringResource(R.string.quiz_see_results) else stringResource(R.string.quiz_next_question),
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
            .clip(RoundedCornerShape(CornerRadius.LARGE.dp))
            .background(theme.colors.wrongAnswer)
            .padding(horizontal = ContentPadding.CARD_INTERNAL.dp, vertical = Spacing.HUGE.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.EXTRA_LARGE.dp),
    ) {
        Text("\u23F0", fontSize = EmojiSizes.SMALL.sp)
        Text(
            text  = stringResource(R.string.quiz_times_up, correctAnswer),
            style = KidsTextStyles.bodySecondary.copy(color = theme.colors.textPrimary),
        )
    }
}

// ── Option Button ──────────────────────────────────────────────────────────────

private enum class OptionState { IDLE, CORRECT, WRONG, DIMMED, CORRECT_TIMEOUT }

@Composable
private fun OptionButton(text: String, state: OptionState, onClick: () -> Unit, entranceDelay: Int = 0, enabled: Boolean = true) {
    val theme = LocalAppTheme.current
    val haptic  = LocalHapticFeedback.current
    val density = LocalDensity.current

    // ✅ Accessibility description for screen readers
    val accessibilityLabel = when (state) {
        OptionState.CORRECT -> "Correct answer: $text"
        OptionState.WRONG -> "Wrong answer: $text"
        OptionState.DIMMED -> "Not selected: $text"
        else -> "Option: $text"
    }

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
                if (state == OptionState.IDLE && enabled)
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null,
                        onClick           = onClick,
                    )
                else Modifier
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
        contentAlignment = Alignment.CenterStart  // ✅ FIX #38: Align text to center-start for consistency
    ) {
        Text(
            text  = "$prefix$text",
            style = KidsTextStyles.optionText.copy(color = textColor),
            modifier = Modifier.fillMaxWidth(),  // ✅ FIX #38: Ensure text fills available width
            textAlign = TextAlign.Start  // ✅ FIX #38: Align text to start (left)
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
            style = KidsTextStyles.buttonSecondary.copy(color = Color.White),
        )
    }
}





