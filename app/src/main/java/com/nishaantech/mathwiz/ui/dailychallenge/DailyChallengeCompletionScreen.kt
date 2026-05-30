package com.nishaantech.mathwiz.ui.dailychallenge

import android.app.Activity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.util.Logger
import kotlinx.coroutines.delay

@Composable
fun DailyChallengeCompletionScreen(
    score: Int,
    correct: Int,
    total: Int,
    stars: Int,
    onContinue: () -> Unit,
) {
    val theme = LocalAppTheme.current
    var showContent by remember { mutableStateOf(false) }

    // Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("DailyChallengeCompletionScreen")
        showContent = true
        // Auto-dismiss after 3.5 seconds
        delay(3500)
        onContinue()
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = showContent,
            enter = slideInVertically(spring()) { it / 4 } + fadeIn(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                // Lottie Animation based on stars
                LottieAnimationSection(stars = stars)

                Spacer(modifier = Modifier.height(32.dp))

                // Message based on stars
                MessageSection(stars = stars, score = score)

                Spacer(modifier = Modifier.height(24.dp))

                // Stats
                StatsSection(correct = correct, total = total, score = score, stars = stars)

                Spacer(modifier = Modifier.height(40.dp))

                // Continue Button
                ContinueButton(onClick = onContinue, theme = theme)
            }
        }
    }
}

@Composable
private fun LottieAnimationSection(stars: Int) {
    val animationRes = when (stars) {
        3 -> "celebration_3stars.json"
        2 -> "thumbs_up_2stars.json"
        1 -> "encouragement_1star.json"
        else -> "keep_learning_0stars.json"
    }

    val composition by rememberLottieComposition(
        LottieCompositionSpec.Asset(animationRes)
    )

    Box(
        modifier = Modifier.size(200.dp),
        contentAlignment = Alignment.Center,
    ) {
        LottieAnimation(
            composition = composition,
            iterations = LottieConstants.IterateForever,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Composable
private fun MessageSection(stars: Int, score: Int) {
    val theme = LocalAppTheme.current

    val (emoji, title, subtitle) = when (stars) {
        3 -> Triple(
            "🎉",
            "Perfect! You're a Champion! 🏆",
            "All 3 stars earned!"
        )
        2 -> Triple(
            "👏",
            "Great Job! Keep it up! 🌟",
            "2 stars earned!"
        )
        1 -> Triple(
            "💪",
            "Good Effort! Try Again Tomorrow! 🌟",
            "1 star earned!"
        )
        else -> Triple(
            "📚",
            "Keep Practicing! You'll Do Better! 💪",
            "Keep learning!"
        )
    }

    Text(
        text = emoji,
        fontSize = 48.sp,
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = title,
        style = KidsTextStyles.heroName.copy(
            fontWeight = FontWeight.Bold,
            color = theme.colors.textPrimary,
            textAlign = TextAlign.Center,
        ),
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = subtitle,
        style = KidsTextStyles.bodySecondary.copy(
            color = theme.colors.textSecond,
            textAlign = TextAlign.Center,
        ),
    )
}

@Composable
private fun StatsSection(correct: Int, total: Int, score: Int, stars: Int) {
    val theme = LocalAppTheme.current
    val xpEarned = correct * 10

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(theme.colors.bgCard)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        StatItem(
            icon = "⭐",
            label = "Stars",
            value = "$stars/3",
            theme = theme,
        )

        StatItem(
            icon = "✅",
            label = "Correct",
            value = "$correct/$total",
            theme = theme,
        )

        StatItem(
            icon = "📊",
            label = "Score",
            value = "$score%",
            theme = theme,
        )

        StatItem(
            icon = "⚡",
            label = "XP",
            value = "+$xpEarned",
            theme = theme,
        )
    }
}

@Composable
private fun StatItem(
    icon: String,
    label: String,
    value: String,
    theme: com.nishaantech.mathwiz.ui.theme.AppTheme,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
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
private fun ContinueButton(
    onClick: () -> Unit,
    theme: com.nishaantech.mathwiz.ui.theme.AppTheme,
) {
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
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Continue",
            style = KidsTextStyles.buttonSecondary.copy(
                color = Color.White,
            ),
        )
    }
}
