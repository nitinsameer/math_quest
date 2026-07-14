package com.nishaantech.mathwiz.ui.dailychallenge

import android.app.Activity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.ui.components.ErrorState
import com.nishaantech.mathwiz.ui.components.LoadingState
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.statusBarsPadding
import com.nishaantech.mathwiz.ui.theme.BottomNavClearance
import com.nishaantech.mathwiz.ui.theme.Spacing
import com.nishaantech.mathwiz.ui.theme.AnimationColors
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.ContentPadding
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.util.Logger
import androidx.compose.runtime.LaunchedEffect

@Composable
fun DailyChallengeScreen(
    onChallengeStart: (challengeId: String) -> Unit,
    onViewResults: (challengeId: String) -> Unit,
    viewModel: DailyChallengeViewModel = hiltViewModel()
) {
    val theme = LocalAppTheme.current
    val uiState by viewModel.uiState.collectAsState()

    // ✅ Log screen view and reload on each composition
    LaunchedEffect(Unit) {
        Logger.trackScreenView("DailyChallengeScreen")
        viewModel.refreshChallenge()
    }
    
    // ✅ PHASE 5: Track daily challenge engagement
    LaunchedEffect(Unit) {
        com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent("daily_challenge_viewed")
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(Spacing.GIANT.dp)
            .padding(bottom = BottomNavClearance.STANDARD.dp),
        verticalArrangement = Arrangement.spacedBy(Spacing.GIANT.dp),
    ) {
        // Header
        Text(
            text = "🎯 ${stringResource(R.string.daily_challenge)}",
            style = KidsTextStyles.screenTitle.copy(
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )

        // Streak Card
        StreakCard(
            currentStreak = uiState.currentStreak,
            longestStreak = uiState.longestStreak,
        )

        // Loading State
        if (uiState.isLoading) {
            LoadingState(
                message = stringResource(R.string.daily_challenge_loading),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        // Error State
        if (uiState.errorMessage.isNotEmpty()) {
            ErrorState(
                message = uiState.errorMessage,
                onRetry = { viewModel.retryLoadChallenge() },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        // Challenge Card
        uiState.todayChallenge?.let { challenge ->
            if (!uiState.isLoading) {
                ChallengeCard(
                    challenge = challenge,
                    isCompleted = uiState.isChallengeCompleted,
                    onStartChallenge = {
                        onChallengeStart(challenge.id)
                    },
                )
                
                // Show results and questions inline when completed
                if (uiState.isChallengeCompleted && challenge.isCompleted) {
                    // Results Summary Card
                    ResultsSummaryCard(challenge = challenge)
                    
                    // Questions Review
                    Text(
                        text = "📝 ${stringResource(R.string.daily_challenge_review)}",
                        style = KidsTextStyles.cardTitle.copy(
                            fontWeight = FontWeight.Bold,
                            color = theme.colors.textPrimary,
                        ),
                        modifier = Modifier.padding(top = Spacing.MEDIUM.dp)
                    )
                    
                    challenge.questions.forEachIndexed { index, question ->
                        QuestionReviewCard(
                            questionNumber = index + 1,
                            question = question,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun StreakCard(
    currentStreak: Int,
    longestStreak: Int,
) {
    val theme = LocalAppTheme.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(CornerRadius.EXTRA_LARGE.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(theme.colors.accentPrimary, theme.colors.accentSecond)
                )
            )
            .padding(Spacing.COLOSSAL.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Current Streak
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        ) {
            Text(
                text = "🔥",
                fontSize = EmojiSizes.MEDIUM.sp,
            )
            Text(
                text = "$currentStreak",
                style = KidsTextStyles.cardTitle.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                ),
            )
            Text(
                text = stringResource(R.string.streak_day),
                style = KidsTextStyles.microLabel.copy(
                    color = Color.White.copy(alpha = 0.8f),
                ),
            )
        }

        // Longest Streak
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        ) {
            Text(
                text = "⭐",
                fontSize = EmojiSizes.MEDIUM.sp,
            )
            Text(
                text = "$longestStreak",
                style = KidsTextStyles.cardTitle.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                ),
            )
            Text(
                text = stringResource(R.string.daily_challenge_best_streak),
                style = KidsTextStyles.microLabel.copy(
                    color = Color.White.copy(alpha = 0.8f),
                ),
            )
        }
    }
}

@Composable
private fun ChallengeCard(
    challenge: com.nishaantech.mathwiz.data.model.DailyChallenge,
    isCompleted: Boolean,
    onStartChallenge: () -> Unit,
) {
    val theme = LocalAppTheme.current

    AnimatedVisibility(
        visible = true,
        enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(theme.colors.bgCard)
                .border(2.dp, theme.colors.accentPrimary, RoundedCornerShape(20.dp))
                .padding(24.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.GIANT.dp),
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = stringResource(R.string.daily_challenge),
                            style = KidsTextStyles.caption.copy(
                                color = theme.colors.textSecond,
                            ),
                        )
                        Text(
                            text = stringResource(R.string.daily_challenge_mixed),
                            style = KidsTextStyles.cardTitle.copy(
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textPrimary,
                            ),
                        )
                    }

                    if (isCompleted) {
                        Text(
                            text = "✅",
                            fontSize = 40.sp,
                        )
                    }
                }

                // Challenge Details
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(CornerRadius.MEDIUM.dp))
                        .background(theme.colors.bgSecondary)
                        .padding(Spacing.HUGE.dp),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.GIANT.dp),
                ) {
                    DetailItem(icon = "📚", label = stringResource(R.string.daily_challenge_questions), value = "${challenge.questionCount}", modifier = Modifier.weight(1f))
                    DetailItem(icon = "⭐", label = stringResource(R.string.daily_challenge_reward), value = "${challenge.xpReward} XP", modifier = Modifier.weight(1f))
                }

                // Start Button or Completed Button
                if (!isCompleted) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .shadow(6.dp, RoundedCornerShape(12.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.3f))
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(theme.colors.accentPrimary, theme.colors.accentSecond)
                                )
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onStartChallenge,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Start Challenge",
                            style = KidsTextStyles.buttonSecondary.copy(
                                color = Color.White,
                            ),
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.LARGE.dp)) {
                        // Completed Button (disabled, non-clickable)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(theme.colors.bgSecondary)
                                .border(
                                    2.dp,
                                    theme.colors.border,
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "✅",
                                    fontSize = 20.sp,
                                )
                                Text(
                                    text = "Completed",
                                    style = KidsTextStyles.buttonSecondary.copy(
                                        color = theme.colors.textSecond,
                                    ),
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.daily_challenge_come_back),
                            style = KidsTextStyles.microLabel.copy(
                                color = theme.colors.textSecond,
                                textAlign = TextAlign.Center,
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailItem(
    icon: String,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        modifier = modifier,
    ) {
        Text(text = icon, fontSize = FontSizes.FONT_SIZE_SET_NAME.sp)
        Text(
            text = label,
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
            ),
        )
        Text(
            text = value,
            style = KidsTextStyles.caption.copy(
                color = theme.colors.textPrimary,
            ),
        )
    }
}

@Composable
private fun ResultsSummaryCard(
    challenge: com.nishaantech.mathwiz.data.model.DailyChallenge,
) {
    val theme = LocalAppTheme.current
    val stars = when {
        challenge.score >= 90 -> 3
        challenge.score >= 70 -> 2
        challenge.score >= 60 -> 1
        else -> 0
    }
    val xpEarned = challenge.correctAnswers * 10

    AnimatedVisibility(
        visible = true,
        enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(
                            theme.colors.accentPrimary.copy(alpha = 0.15f),
                            theme.colors.accentSecond.copy(alpha = 0.1f)
                        )
                    )
                )
                .border(2.dp, theme.colors.accentPrimary.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                .padding(24.dp),
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.LARGE.dp),
            ) {
                // Celebration emoji
                Text(
                    text = if (stars == 3) "🎉" else if (stars >= 2) "🌟" else "👍",
                    fontSize = 48.sp,
                )

                // Stars
                Text(
                    text = "⭐".repeat(stars) + "☆".repeat((3 - stars).coerceAtLeast(0)),
                    style = KidsTextStyles.heroName.copy(
                        color = theme.colors.textPrimary,
                        letterSpacing = 4.sp,
                    ),
                )

                // Score
                Text(
                    text = "${challenge.score}%",
                    style = KidsTextStyles.heroName.copy(
                        fontSize = 48.sp,
                        color = theme.colors.accentPrimary,
                    ),
                )

                // Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    StatItem(
                        icon = "✅",
                        label = "Correct",
                        value = "${challenge.correctAnswers}",
                    )
                    StatItem(
                        icon = "❌",
                        label = "Wrong",
                        value = "${challenge.questionCount - challenge.correctAnswers}",
                    )
                    StatItem(
                        icon = "⭐",
                        label = "XP Earned",
                        value = "+$xpEarned",
                    )
                }

                // Motivational message
                val message = when {
                    stars == 3 -> "Perfect! You're a champion! 🏆"
                    stars == 2 -> "Great job! Keep it up! 💪"
                    stars == 1 -> "Good effort! Try again tomorrow! 🌟"
                    else -> "Keep practicing! You'll do better! 💪"
                }
                
                Text(
                    text = message,
                    style = KidsTextStyles.bodyPrimary.copy(
                        color = theme.colors.textPrimary,
                        textAlign = TextAlign.Center,
                    ),
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    icon: String,
    label: String,
    value: String,
) {
    val theme = LocalAppTheme.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.EXTRA_SMALL.dp),
    ) {
        Text(text = icon, fontSize = 24.sp)
        Text(
            text = value,
            style = KidsTextStyles.cardTitle.copy(
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )
        Text(
            text = label,
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
            ),
        )
    }
}

@Composable
private fun QuestionReviewCard(
    questionNumber: Int,
    question: com.nishaantech.mathwiz.data.model.DailyChallengeQuestion,
) {
    val theme = LocalAppTheme.current
    val isCorrect = question.userAnswer == question.correctAnswer

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(CornerRadius.LARGE.dp))
            .background(theme.colors.bgCard)
            .border(
                Spacing.EXTRA_SMALL.dp,
                if (isCorrect) SemanticColors.SUCCESS else SemanticColors.ERROR,
                RoundedCornerShape(CornerRadius.LARGE.dp)
            )
            .padding(Spacing.LARGE.dp),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.MEDIUM.dp),
        ) {
            // Question header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Question $questionNumber",
                    style = KidsTextStyles.caption.copy(
                        fontWeight = FontWeight.Bold,
                        color = theme.colors.textPrimary,
                    ),
                )

                // Subject tag
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(CornerRadius.SMALL.dp))
                        .background(theme.colors.accentPrimary.copy(alpha = 0.15f))
                        .padding(horizontal = Spacing.MEDIUM.dp, vertical = Spacing.EXTRA_SMALL.dp),
                ) {
                    Text(
                        text = question.subject,
                        style = KidsTextStyles.microLabel.copy(
                            color = theme.colors.accentPrimary,
                        ),
                    )
                }
            }

            // Question text
            Text(
                text = question.question,
                style = KidsTextStyles.bodyPrimary.copy(
                    color = theme.colors.textPrimary,
                ),
            )

            // Options
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
            ) {
                question.options.forEach { option ->
                    val isUserAnswer = option == question.userAnswer
                    val isCorrectAnswer = option == question.correctAnswer

                    val backgroundColor = when {
                        isCorrectAnswer -> SemanticColors.SUCCESS.copy(alpha = 0.15f)
                        isUserAnswer && !isCorrect -> SemanticColors.ERROR.copy(alpha = 0.15f)
                        else -> theme.colors.bgSecondary
                    }

                    val borderColor = when {
                        isCorrectAnswer -> SemanticColors.SUCCESS
                        isUserAnswer && !isCorrect -> SemanticColors.ERROR
                        else -> theme.colors.border
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(CornerRadius.MEDIUM.dp))
                            .background(backgroundColor)
                            .border(
                                1.5.dp,
                                borderColor,
                                RoundedCornerShape(CornerRadius.MEDIUM.dp)
                            )
                            .padding(horizontal = Spacing.MEDIUM.dp, vertical = Spacing.SMALL.dp),
                    ) {
                        Text(
                            text = option,
                            style = KidsTextStyles.bodySecondary.copy(
                                color = theme.colors.textPrimary,
                                fontWeight = if (isCorrectAnswer || isUserAnswer) FontWeight.Bold else FontWeight.Normal,
                            ),
                        )
                    }
                }
            }
        }
    }
}
