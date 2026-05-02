package com.nishaantech.mathwiz.ui.result

import android.app.Activity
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
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalView
import kotlin.random.Random
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.ui.theme.AnimationColors
import com.nishaantech.mathwiz.ui.theme.AppStrings
import com.nishaantech.mathwiz.ui.theme.ContentPadding
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LetterSpacing
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Opacity
import com.nishaantech.mathwiz.ui.theme.ScoreThresholds
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.ThemeColorPalettes
import com.nishaantech.mathwiz.ui.theme.ThemeKey


@Composable
fun ResultScreen(
    score: Int,
    correct: Int,
    total: Int,
    timedBonusXp: Int = 0,
    timedModeActive: Boolean = false,
    onReplay: () -> Unit,
    onBackToChapter: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    val stars = when {
        score >= ScoreThresholds.EXCELLENT  -> 3
        score >= ScoreThresholds.ACCEPTABLE -> 2
        score >= ScoreThresholds.POOR       -> 1
        else                                -> 0
    }

    val playerVm = LocalPlayerViewModel.current
    var currentBadge by remember { mutableStateOf<Badge?>(null) }
    LaunchedEffect(Unit) {
        if (score >= ScoreThresholds.FAIR) SoundManager.playComplete()
        playerVm.badgeEvent.collect { badges ->
            badges.forEach { badge ->
                currentBadge = badge
                delay(3200)
                currentBadge = null
                delay(200)
            }
        }
    }

    val emoji = when {
        score >= 80 -> "\uD83C\uDF89"
        score >= 50 -> "\uD83D\uDE0A"
        else        -> "\uD83D\uDCAA"
    }
    val message = when {
        score >= ScoreThresholds.EXCELLENT -> AppStrings.RESULT_OUTSTANDING
        score >= ScoreThresholds.GOOD      -> AppStrings.RESULT_GREAT_JOB
        score >= ScoreThresholds.FAIR      -> AppStrings.RESULT_GOOD_EFFORT
        else                               -> AppStrings.RESULT_KEEP_PRACTISING
    }

    Box(Modifier.fillMaxSize()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(40.dp))

        // Emoji
        Text(text = emoji, fontSize = 80.sp)

        Spacer(Modifier.height(12.dp))

        // Message
        Text(
            text = message,
            style = KidsTextStyles.resultMessage.copy(color = theme.colors.textPrimary),
        )

        Spacer(Modifier.height(24.dp))

        // Duolingo-style Scoreboard
        DuolingoStyleScoreboard(
            score = score,
            correct = correct,
            total = total,
            stars = stars,
        )

        if (timedModeActive && timedBonusXp > 0) {
            Spacer(Modifier.height(16.dp))
            BonusXpCard(
                bonusXp  = timedBonusXp,
                modifier = Modifier.padding(horizontal = 32.dp),
            )
        }

        Spacer(Modifier.height(32.dp))

        // Buttons
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Replay — outlined
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(theme.colors.bgCard)
                    .border(2.dp, theme.colors.accentPrimary, RoundedCornerShape(16.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onReplay,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "\uD83D\uDD04  Play Again",
                    style = KidsTextStyles.buttonSecondary.copy(color = theme.colors.accentPrimary),
                )
            }

            // Back to chapter — gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .shadow(6.dp, RoundedCornerShape(16.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.3f))
                    .clip(RoundedCornerShape(16.dp))
                    .background(theme.colors.bgHero)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onBackToChapter,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "\uD83D\uDCDA  Back to Chapter",
                    style = KidsTextStyles.buttonSecondary.copy(color = Color.White),
                )
            }
        }

        Spacer(Modifier.height(32.dp))
    }

    if (stars >= 2) ConfettiOverlay()

    AnimatedVisibility(
        visible = currentBadge != null,
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp),
        enter = slideInVertically(tween(380)) { it / 2 } + fadeIn(tween(380)),
        exit  = slideOutVertically(tween(280)) { it / 2 } + fadeOut(tween(200)),
    ) {
        currentBadge?.let { BadgeToastCard(it) }
    }
    } // Box
}

@Composable
private fun BadgeToastCard(badge: Badge) {
    val theme = LocalAppTheme.current
    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .shadow(12.dp, RoundedCornerShape(24.dp), spotColor = badge.color.copy(alpha = 0.25f))
            .clip(RoundedCornerShape(24.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, badge.color.copy(alpha = 0.4f), RoundedCornerShape(24.dp))
            .padding(horizontal = 24.dp, vertical = 16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(badge.icon, fontSize = 40.sp)
            Column {
                Text(
                    text = "BADGE UNLOCKED",
                    style = KidsTextStyles.badgeCategory.copy(color = badge.color),
                )
                Text(
                    text = badge.name,
                    style = KidsTextStyles.badgeName.copy(color = theme.colors.textPrimary),
                )
                Text(
                    text = badge.description,
                    style = KidsTextStyles.badgeDescription.copy(color = theme.colors.textSecond),
                )
            }
        }
    }
}

@Composable
private fun DuolingoStyleScoreboard(
    score: Int,
    correct: Int,
    total: Int,
    stars: Int,
) {
    val theme = LocalAppTheme.current
    val themeConfig = theme
    
    // Theme-specific colors based on current theme
    val scoreboardBg: Color
    val scoreboardBorder: Color
    val cardBg: Color
    val cardBorder: Color
    val titleColor: Color
    val setsColor: Color
    val correctColor: Color
    val questionsColor: Color
    val overallColor: Color
    
    when (themeConfig.key) {
        ThemeKey.JUNGLE -> {
            scoreboardBg = ThemeColorPalettes.Jungle.SCOREBOARD_BG
            scoreboardBorder = ThemeColorPalettes.Jungle.SCOREBOARD_BORDER
            cardBg = ThemeColorPalettes.Jungle.CARD_BG
            cardBorder = ThemeColorPalettes.Jungle.CARD_BORDER
            titleColor = ThemeColorPalettes.Jungle.TITLE_COLOR
            setsColor = ThemeColorPalettes.Jungle.SETS_COLOR
            correctColor = ThemeColorPalettes.Jungle.CORRECT_COLOR
            questionsColor = ThemeColorPalettes.Jungle.QUESTIONS_COLOR
            overallColor = ThemeColorPalettes.Jungle.OVERALL_COLOR
        }
        ThemeKey.CANDY -> {
            scoreboardBg = ThemeColorPalettes.Candy.SCOREBOARD_BG
            scoreboardBorder = ThemeColorPalettes.Candy.SCOREBOARD_BORDER
            cardBg = ThemeColorPalettes.Candy.CARD_BG
            cardBorder = ThemeColorPalettes.Candy.CARD_BORDER
            titleColor = ThemeColorPalettes.Candy.TITLE_COLOR
            setsColor = ThemeColorPalettes.Candy.SETS_COLOR
            correctColor = ThemeColorPalettes.Candy.CORRECT_COLOR
            questionsColor = ThemeColorPalettes.Candy.QUESTIONS_COLOR
            overallColor = ThemeColorPalettes.Candy.OVERALL_COLOR
        }
        ThemeKey.CARTOONISH -> {
            scoreboardBg = ThemeColorPalettes.Cartoonish.SCOREBOARD_BG
            scoreboardBorder = ThemeColorPalettes.Cartoonish.SCOREBOARD_BORDER
            cardBg = ThemeColorPalettes.Cartoonish.CARD_BG
            cardBorder = ThemeColorPalettes.Cartoonish.CARD_BORDER
            titleColor = ThemeColorPalettes.Cartoonish.TITLE_COLOR
            setsColor = ThemeColorPalettes.Cartoonish.SETS_COLOR
            correctColor = ThemeColorPalettes.Cartoonish.CORRECT_COLOR
            questionsColor = ThemeColorPalettes.Cartoonish.QUESTIONS_COLOR
            overallColor = ThemeColorPalettes.Cartoonish.OVERALL_COLOR
        }
        else -> { // SPACE (default)
            scoreboardBg = ThemeColorPalettes.Space.SCOREBOARD_BG
            scoreboardBorder = ThemeColorPalettes.Space.SCOREBOARD_BORDER
            cardBg = ThemeColorPalettes.Space.CARD_BG
            cardBorder = ThemeColorPalettes.Space.CARD_BORDER
            titleColor = ThemeColorPalettes.Space.TITLE_COLOR
            setsColor = ThemeColorPalettes.Space.SETS_COLOR
            correctColor = ThemeColorPalettes.Space.CORRECT_COLOR
            questionsColor = ThemeColorPalettes.Space.QUESTIONS_COLOR
            overallColor = ThemeColorPalettes.Space.OVERALL_COLOR
        }
    }

    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = scoreboardBorder.copy(alpha = 0.2f))
            .clip(RoundedCornerShape(24.dp))
            .background(scoreboardBg)
            .border(3.dp, scoreboardBorder, RoundedCornerShape(24.dp))
            .padding(20.dp),
    ) {
        Column {
            // Title with trophy icon
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(text = "🏆", fontSize = EmojiSizes.SMALL.sp)
                Text(
                    text = "My scoreboard",
                    style = KidsTextStyles.sectionTitle.copy(color = titleColor),
                )
            }

            Spacer(Modifier.height(16.dp))

            // Grid of stats (2x2)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Sets done
                    ScoreboardCard(
                        value = "1",
                        label = "sets done",
                        valueColor = setsColor,
                        cardBg = cardBg,
                        cardBorder = cardBorder,
                        modifier = Modifier.weight(1f),
                    )
                    // Correct
                    ScoreboardCard(
                        value = "$correct",
                        label = "correct",
                        valueColor = correctColor,
                        cardBg = cardBg,
                        cardBorder = cardBorder,
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Questions
                    ScoreboardCard(
                        value = "$total",
                        label = "questions",
                        valueColor = questionsColor,
                        cardBg = cardBg,
                        cardBorder = cardBorder,
                        modifier = Modifier.weight(1f),
                    )
                    // Overall percentage
                    ScoreboardCard(
                        value = "$score%",
                        label = "overall",
                        valueColor = overallColor,
                        cardBg = cardBg,
                        cardBorder = cardBorder,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreboardCard(
    value: String,
    label: String,
    valueColor: Color,
    cardBg: Color,
    cardBorder: Color,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    Box(
        modifier = modifier
            .height(100.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(cardBg)
            .border(2.dp, cardBorder, RoundedCornerShape(16.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = value,
                style = KidsTextStyles.statValue.copy(
                    fontSize = FontSizes.HERO.sp,
                    color = valueColor,
                ),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = KidsTextStyles.scoreTileLabel.copy(color = theme.colors.textSecond),
            )
        }
    }
}

@Composable
private fun StatChip(value: String, label: String, bg: Color, color: Color) {
    val theme = LocalAppTheme.current
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(CornerRadius.MEDIUM.dp))
            .background(bg)
            .padding(horizontal = ContentPadding.CHIP_HORIZONTAL.dp, vertical = ContentPadding.CHIP_VERTICAL.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = value,
            style = KidsTextStyles.sectionTitle.copy(color = color),
        )
        Text(
            text = label,
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
                letterSpacing = LetterSpacing.CAPS_BADGE.sp,
            ),
        )
    }
}

// ── Confetti ───────────────────────────────────────────────────────────────────

private data class ConfettiParticle(
    val startX: Float,
    val phaseY: Float,
    val speedY: Float,
    val driftX: Float,
    val rotSpeed: Float,
    val initRot: Float,
    val halfW: Float,
    val halfH: Float,
    val color: Color,
    val isRect: Boolean,
)

private val ConfettiColors = listOf(
    AnimationColors.CONFETTI_PURPLE,
    AnimationColors.CONFETTI_ORANGE,
    AnimationColors.CONFETTI_GREEN,
    AnimationColors.CONFETTI_YELLOW,
    AnimationColors.CONFETTI_PINK,
    AnimationColors.CONFETTI_BLUE,
    AnimationColors.CONFETTI_RED,
    AnimationColors.CONFETTI_CYAN,
)

@Composable
private fun ConfettiOverlay() {
    val particles = remember {
        val rng = Random(42)
        List(90) { i ->
            val sz = rng.nextFloat() * 10f + 7f
            ConfettiParticle(
                startX   = rng.nextFloat(),
                phaseY   = rng.nextFloat(),
                speedY   = rng.nextFloat() * 0.00035f + 0.00020f,
                driftX   = (rng.nextFloat() - 0.5f) * 0.00012f,
                rotSpeed = (rng.nextFloat() - 0.5f) * 0.30f,
                initRot  = rng.nextFloat() * 360f,
                halfW    = sz,
                halfH    = sz * 0.45f,
                color    = ConfettiColors[i % ConfettiColors.size],
                isRect   = rng.nextBoolean(),
            )
        }
    }

    var frameMs by remember { mutableStateOf(0L) }
    LaunchedEffect(Unit) {
        while (true) {
            withInfiniteAnimationFrameMillis { frameMs = it }
        }
    }

    val t = frameMs
    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { p ->
            val rawY  = (p.phaseY + t * p.speedY) % 1.2f
            val yNorm = rawY - 0.1f
            val xNorm = ((p.startX + t * p.driftX) % 1f + 1f) % 1f
            val alpha = when {
                yNorm < 0.05f -> (yNorm + 0.1f) / 0.15f
                yNorm > 0.85f -> (1.1f - yNorm) / 0.25f
                else          -> 1f
            }.coerceIn(0f, 1f)
            if (alpha <= 0f) return@forEach

            withTransform({
                translate(xNorm * size.width, yNorm * size.height)
                rotate(p.initRot + t * p.rotSpeed)
            }) {
                val col = p.color.copy(alpha = alpha * 0.85f)
                if (p.isRect) {
                    drawRect(col, topLeft = Offset(-p.halfW, -p.halfH), size = Size(p.halfW * 2f, p.halfH * 2f))
                } else {
                    drawCircle(col, radius = p.halfH * 1.2f, center = Offset.Zero)
                }
            }
        }
    }
}


