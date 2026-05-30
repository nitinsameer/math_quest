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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.data.model.DailyChallengeQuestion
import com.nishaantech.mathwiz.ui.components.LoadingState
import com.nishaantech.mathwiz.ui.theme.AppEmojis
import com.nishaantech.mathwiz.ui.theme.BottomNavClearance
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.Spacing
import com.nishaantech.mathwiz.util.Logger

@Composable
fun DailyChallengeResultScreen(
    onBack: () -> Unit,
    viewModel: DailyChallengeViewModel = hiltViewModel()
) {
    val theme = LocalAppTheme.current
    val uiState by viewModel.uiState.collectAsState()

    // ✅ Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("DailyChallengeResultScreen")
        viewModel.refreshChallenge()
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
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
    ) {
        // Top Bar with Back Button and Title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.LARGE.dp, vertical = Spacing.MEDIUM.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Back button
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(CornerRadius.SMALL.dp))
                    .background(theme.colors.bgCard)
                    .border(
                        1.5.dp,
                        theme.colors.border,
                        RoundedCornerShape(CornerRadius.SMALL.dp)
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onBack
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = AppEmojis.ARROW_LEFT,
                    style = KidsTextStyles.cardTitle.copy(
                        color = theme.colors.textPrimary,
                        textAlign = TextAlign.Center,
                    ),
                )
            }

            Spacer(Modifier.weight(1f))

            // Title - using centralized string resource
            Text(
                text = "${AppEmojis.TARGET} ${stringResource(R.string.daily_challenge)}",
                style = KidsTextStyles.screenTitle.copy(
                    fontWeight = FontWeight.Bold,
                    color = theme.colors.textPrimary,
                ),
            )

            Spacer(Modifier.weight(1f))

            // Placeholder for symmetry
            Box(modifier = Modifier.size(40.dp))
        }

        // Loading State
        if (uiState.isLoading) {
            LoadingState(
                message = stringResource(R.string.daily_challenge_loading),
                modifier = Modifier.fillMaxWidth(),
            )
            return
        }

        val challenge = uiState.todayChallenge
        if (challenge == null || !challenge.isCompleted) {
            // If not completed, go back
            LaunchedEffect(Unit) {
                onBack()
            }
            return
        }

        // Scrollable content - REMOVED ResultCard, only showing questions
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.LARGE.dp)
                .padding(bottom = BottomNavClearance.STANDARD.dp),
            verticalArrangement = Arrangement.spacedBy(Spacing.LARGE.dp),
        ) {
            Spacer(modifier = Modifier.height(Spacing.SMALL.dp))

            // Questions Review - directly showing questions without header
            challenge.questions.forEachIndexed { index, question ->
                QuestionReviewCard(
                    questionNumber = index + 1,
                    question = question,
                )
            }

            Spacer(modifier = Modifier.height(Spacing.MEDIUM.dp))
        }
    }
}

@Composable
private fun QuestionReviewCard(
    questionNumber: Int,
    question: DailyChallengeQuestion,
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
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (isCorrect) AppEmojis.CHECK else AppEmojis.CROSS,
                        fontSize = FontSizes.CARD_TITLE.sp,
                    )
                    Text(
                        text = stringResource(R.string.quiz_question_number, questionNumber),
                        style = KidsTextStyles.caption.copy(
                            fontWeight = FontWeight.Bold,
                            color = theme.colors.textPrimary,
                        ),
                    )
                }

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

                    val prefix = when {
                        isCorrectAnswer -> "${AppEmojis.CHECK} "
                        isUserAnswer && !isCorrect -> "${AppEmojis.CROSS} "
                        else -> ""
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
                            text = "$prefix$option",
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
