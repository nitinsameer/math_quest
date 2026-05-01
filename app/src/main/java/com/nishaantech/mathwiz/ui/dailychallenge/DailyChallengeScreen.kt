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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.ui.components.ErrorState
import com.nishaantech.mathwiz.ui.components.LoadingState
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import androidx.compose.ui.platform.LocalContext
import com.nishaantech.mathwiz.ui.theme.*

@Composable
fun DailyChallengeScreen(
    onChallengeStart: (challengeId: String) -> Unit,
    viewModel: DailyChallengeViewModel = viewModel(
        factory = DailyChallengeViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp
        )
    ),
) {
    val theme = LocalAppTheme.current
    val uiState by viewModel.uiState.collectAsState()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .verticalScroll(rememberScrollState())
            .padding(Spacing.GIANT.dp)
            .padding(bottom = 80.dp), // Add extra padding for bottom nav
        verticalArrangement = Arrangement.spacedBy(Spacing.GIANT.dp),
    ) {
        // Header
        Text(
            text = "🎯 ${AppStrings.DAILY_CHALLENGE}",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = FontSizes.FONT_SIZE_SECTION_HEADER.sp,
                fontWeight = FontWeight.ExtraBold,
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
                message = "Loading today's challenge...",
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
        if (uiState.todayChallenge != null && !uiState.isLoading) {
            ChallengeCard(
                challenge = uiState.todayChallenge!!,
                isCompleted = uiState.isChallengeCompleted,
                onStartChallenge = {
                    onChallengeStart(uiState.todayChallenge!!.id)
                },
            )
        }

        // Statistics
        if (uiState.stats.isNotEmpty()) {
            StatisticsSection(stats = uiState.stats)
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
        horizontalArrangement = Arrangement.spacedBy(Spacing.EXTREME.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Current Streak
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        ) {
            Text(
                text = "🔥",
                fontSize = EmojiSizes.MEDIUM.sp,
            )
            Text(
                text = "$currentStreak",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = FontSizes.FONT_SIZE_SECTION_HEADER.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                ),
            )
            Text(
                text = AppStrings.STREAK_DAY,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = FontSizes.FONT_SIZE_SMALL.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.8f),
                ),
            )
        }

        // Longest Streak
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        ) {
            Text(
                text = "⭐",
                fontSize = EmojiSizes.MEDIUM.sp,
            )
            Text(
                text = "$longestStreak",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = FontSizes.FONT_SIZE_SECTION_HEADER.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                ),
            )
            Text(
                text = AppStrings.DAILY_CHALLENGE_BEST_STREAK,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = FontSizes.FONT_SIZE_SMALL.sp,
                    fontWeight = FontWeight.Bold,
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
                            text = AppStrings.DAILY_CHALLENGE,
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = FontSizes.FONT_SIZE_DIFFICULTY_LABEL.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textSecond,
                            ),
                        )
                        Text(
                            text = "MIXED SUBJECTS",
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = FontSizes.FONT_SIZE_QUESTION.sp,
                                fontWeight = FontWeight.ExtraBold,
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
                    DetailItem(icon = "📚", label = "Questions", value = "${challenge.questionCount}")
                    DetailItem(icon = "⭐", label = "Reward", value = "${challenge.xpReward} XP")
                }
                
                // Show score if completed
                if (isCompleted) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(CornerRadius.MEDIUM.dp))
                            .background(theme.colors.accentPrimary.copy(alpha = 0.1f))
                            .padding(Spacing.HUGE.dp),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.GIANT.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "🎯",
                            fontSize = 24.sp,
                        )
                        Column {
                            Text(
                                text = "Score: ${challenge.score}%",
                                style = TextStyle(
                                    fontFamily = FredokaOneFontFamily,
                                    fontSize = FontSizes.FONT_SIZE_DIFFICULTY_LABEL.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = theme.colors.textPrimary,
                                ),
                            )
                            Text(
                                text = "Correct: ${challenge.correctAnswers}/${challenge.questionCount}",
                                style = TextStyle(
                                    fontFamily = NunitoFontFamily,
                                    fontSize = FontSizes.FONT_SIZE_LABEL.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = theme.colors.textSecond,
                                ),
                            )
                        }
                    }
                }

                // Start Button or Completed Message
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
                            text = "Start Challenge 🚀",
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            ),
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.LARGE.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(theme.colors.bgSecondary),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "✅ Challenge Completed!",
                                style = TextStyle(
                                    fontFamily = FredokaOneFontFamily,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = theme.colors.accentPrimary,
                                ),
                            )
                        }
                        Text(
                            text = "Come back tomorrow for a new challenge! 🌟",
                            style = TextStyle(
                                fontFamily = NunitoFontFamily,
                                fontSize = FontSizes.FONT_SIZE_CARD_TAGLINE.sp,
                                fontWeight = FontWeight.SemiBold,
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
) {
    val theme = LocalAppTheme.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
        modifier = Modifier.fillMaxWidth(0.5f),
    ) {
        Text(text = icon, fontSize = FontSizes.FONT_SIZE_SET_NAME.sp)
        Text(
            text = label,
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = FontSizes.FONT_SIZE_SMALL.sp,
                fontWeight = FontWeight.Bold,
                color = theme.colors.textSecond,
            ),
        )
        Text(
            text = value,
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = FontSizes.FONT_SIZE_LABEL.sp,
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )
    }
}

@Composable
private fun StatisticsSection(
    stats: Map<String, com.nishaantech.mathwiz.data.model.DailyChallengeStats>,
) {
    val theme = LocalAppTheme.current

    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.HUGE.dp),
    ) {
        Text(
            text = "📊 Statistics",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = FontSizes.FONT_SIZE_DIFFICULTY_LABEL.sp,
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )

        stats.forEach { (subject, stat) ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(theme.colors.bgCard)
                    .border(1.5.dp, theme.colors.border, RoundedCornerShape(12.dp))
                    .padding(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp)) {
                        Text(
                            text = subject.uppercase(),
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = FontSizes.FONT_SIZE_LABEL.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textPrimary,
                            ),
                        )
                        Text(
                            text = "${stat.completedCount} completed • Avg: ${String.format("%.1f", stat.averageScore)}%",
                            style = TextStyle(
                                fontFamily = NunitoFontFamily,
                                fontSize = FontSizes.FONT_SIZE_SMALL.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = theme.colors.textSecond,
                            ),
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(theme.colors.accentPrimary.copy(alpha = 0.2f))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(
                            text = "${stat.averageScore.toInt()}%",
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = FontSizes.FONT_SIZE_SMALL.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.accentPrimary,
                            ),
                        )
                    }
                }
            }
        }
    }
}

