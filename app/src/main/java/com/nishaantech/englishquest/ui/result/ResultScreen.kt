package com.nishaantech.englishquest.ui.result

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.RewardSummary
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.LevelData
import com.nishaantech.englishquest.ui.common.UiConstants
import com.nishaantech.englishquest.ui.common.CelebrationBurstLayer
import com.nishaantech.englishquest.ui.common.FloatingCoinsLayer
import com.nishaantech.englishquest.ui.rewards.RewardUnlockPopup
import com.nishaantech.englishquest.ui.theme.CoinGold
import com.nishaantech.englishquest.ui.theme.CoralRed
import com.nishaantech.englishquest.ui.theme.EnglishQuestTheme
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.OceanDeep
import com.nishaantech.englishquest.ui.theme.OrangeFun
import com.nishaantech.englishquest.ui.theme.PinkFun
import com.nishaantech.englishquest.ui.theme.PurpleFun
import com.nishaantech.englishquest.ui.theme.SkyBlue
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark
import kotlinx.coroutines.delay
import kotlin.random.Random

private val confettiColors = listOf(
    SunshineYellow, SkyBlue, GrassGreen,
    CoralRed, PurpleFun, OrangeFun
)

@Composable
fun ResultScreen(
    worldId: String,
    levelIndex: Int,
    stars: Int,
    onNextLevel: (nextLevelIndex: Int) -> Unit,
    onBackToMap: () -> Unit,
    onHome: () -> Unit,
    onRetry: () -> Unit,
    viewModel: ResultViewModel = viewModel()
) {
    val uiState    by viewModel.uiState.collectAsState()
    val reward     = uiState.reward
    val totalLevels = LevelData.forWorld(worldId).size
    val hasNextLevel = stars > 0 && levelIndex + 1 < totalLevels

    // Clear the reward when the screen leaves composition
    DisposableEffect(Unit) { onDispose { viewModel.consumeReward() } }

    // Coin sound — synced with the coin counter animation delay (800 ms)
    val coinsEarned = reward?.coinsEarned ?: 0
    LaunchedEffect(coinsEarned) {
        if (coinsEarned > 0) {
            delay(800)
            SoundManager.playCoin()
        }
    }

    val gradientColors = when (stars) {
        3    -> listOf(PurpleFun.copy(alpha = 0.8f), PurpleFun, PurpleFun.copy(alpha = 0.6f))
        2    -> listOf(OceanDeep.copy(alpha = 0.8f), OceanDeep, SkyBlue)
        1    -> listOf(GrassGreen.copy(alpha = 0.8f), GrassGreen, GrassGreen.copy(alpha = 0.6f))
        else -> listOf(CoralRed.copy(alpha = 0.8f), CoralRed, CoralRed.copy(alpha = 0.6f))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors))
    ) {
        if (stars == 3) ConfettiLayer()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 26.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            ResultHeader(stars = stars)

            Spacer(modifier = Modifier.height(16.dp))

            // Animated star row
            AnimatedStarsRow(stars = stars)

            Spacer(modifier = Modifier.height(20.dp))

            // Score card — coins + stars
            ScoreCard(levelIndex = levelIndex, stars = stars, reward = reward)

            Spacer(modifier = Modifier.height(16.dp))

            // XP bar — always shown
            XpBar(
                reward            = reward,
                playerLevel       = uiState.playerLevel,
                xpProgressInLevel = uiState.xpProgressInLevel
            )

            // Level-up banner — only if leveled up
            if (reward?.leveledUp == true) {
                Spacer(modifier = Modifier.height(12.dp))
                LevelUpBanner(newLevel = reward.playerLevelAfter)
            }

            // World-unlock banner — only if a new world was unlocked
            if (reward?.worldUnlockedName != null) {
                Spacer(modifier = Modifier.height(12.dp))
                WorldUnlockBanner(worldName = reward.worldUnlockedName)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action buttons
            ActionButtons(
                stars          = stars,
                hasNextLevel   = hasNextLevel,
                nextLevelIndex = levelIndex + 1,
                onNextLevel    = onNextLevel,
                onBackToMap    = onBackToMap,
                onHome         = onHome,
                onRetry        = onRetry
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Celebration burst — quick radial glow on screen entry
        CelebrationBurstLayer(stars = stars)

        // Floating coins — rise up when coins were earned
        FloatingCoinsLayer(coinsEarned = reward?.coinsEarned ?: 0)

        // Reward unlock popup — show if a new reward was unlocked
        val unlockedReward = uiState.unlockedReward
        if (unlockedReward != null) {
            var showRewardPopup by remember { mutableStateOf(true) }
            if (showRewardPopup) {
                RewardUnlockPopup(
                    reward = unlockedReward,
                    onDismiss = { showRewardPopup = false },
                    onClaim = { /* Optional: add claim logic here */ }
                )
            }
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun ResultHeader(stars: Int) {
    val (emoji, title, subtitle) = when (stars) {
        3    -> Triple("🎉", "Perfect!", "You nailed it!")
        2    -> Triple("👏", "Well Done!", "Almost perfect — keep going!")
        1    -> Triple("💪", "Good Try!", "Practice makes perfect!")
        else -> Triple("😅", "Try Again!", "You can do better!")
    }

    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue   = if (visible) 1f else 0f,
        animationSpec = tween(600),
        label         = "headerAlpha"
    )
    LaunchedEffect(Unit) { delay(150); visible = true }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier            = Modifier.alpha(alpha)
    ) {
        Text(emoji, fontSize = 60.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text(title, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Spacer(modifier = Modifier.height(2.dp))
        Text(subtitle, fontSize = 15.sp, color = Color.White.copy(0.8f), textAlign = TextAlign.Center)
    }
}

// ── Stars ─────────────────────────────────────────────────────────────────────

@Composable
private fun AnimatedStarsRow(stars: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment     = Alignment.Bottom
    ) {
        listOf(1 to 80.dp, 0 to 100.dp, 2 to 80.dp).forEachIndexed { dropStep, (starIdx, size) ->
            AnimatedStar(earned = starIdx < stars, size = size, delayMs = dropStep * 220)
        }
    }
}

@Composable
private fun AnimatedStar(earned: Boolean, size: Dp, delayMs: Int) {
    val scale = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(delayMs.toLong())
        scale.animateTo(1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium))
    }
    Text(
        text     = if (earned) "⭐" else "☆",
        fontSize = (size.value * 0.55f).sp,
        modifier = Modifier.scale(scale.value),
        color    = if (earned) CoinGold else Color.White.copy(0.3f)
    )
}

// ── Score card ────────────────────────────────────────────────────────────────

@Composable
private fun ScoreCard(levelIndex: Int, stars: Int, reward: RewardSummary?) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (visible) 1f else 0.82f, tween(480, 650), label = "cardScale")
    val alpha by animateFloatAsState(if (visible) 1f else 0f,    tween(480, 650), label = "cardAlpha")
    LaunchedEffect(Unit) { visible = true }

    // Animated coin counter
    var displayedCoins by remember { mutableIntStateOf(0) }
    val coinsTarget = reward?.coinsEarned ?: 0
    LaunchedEffect(coinsTarget) {
        delay(800)
        if (coinsTarget == 0) return@LaunchedEffect
        val step = maxOf(1, coinsTarget / 12)
        while (displayedCoins < coinsTarget) {
            delay(45)
            displayedCoins = minOf(displayedCoins + step, coinsTarget)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .alpha(alpha)
            .clip(RoundedCornerShape(28.dp))
            .background(Color.White.copy(0.16f))
            .border(2.dp, Color.White.copy(0.28f), RoundedCornerShape(28.dp))
            .padding(22.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(0.2f))
                    .padding(horizontal = 18.dp, vertical = 7.dp)
            ) {
                Text("🏆  Level ${levelIndex + 1} Complete!", fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                StatPill("⭐", "Stars", "$stars / 3")
                if (coinsTarget > 0) {
                    StatPill("🪙", "Coins", "+$displayedCoins")
                } else {
                    StatPill("🪙", "Coins", "–")
                }
            }
        }
    }
}

@Composable
private fun StatPill(emoji: String, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Color.White.copy(0.2f))
                .border(2.dp, Color.White.copy(0.38f), CircleShape),
            contentAlignment = Alignment.Center
        ) { Text(emoji, fontSize = 32.sp) }
        Spacer(modifier = Modifier.height(8.dp))
        Text(value, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Text(label, fontSize = 13.sp, color = Color.White.copy(0.72f))
    }
}

// ── XP bar ────────────────────────────────────────────────────────────────────

@Composable
private fun XpBar(reward: RewardSummary?, playerLevel: Int, xpProgressInLevel: Float) {
    // Animate from pre-gain progress to post-gain progress
    var animatedProgress by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(xpProgressInLevel) {
        delay(1000)
        animatedProgress = xpProgressInLevel
    }
    val progressAnim by animateFloatAsState(
        targetValue   = animatedProgress,
        animationSpec = tween(1200, easing = LinearEasing),
        label         = "xpBar"
    )

    // Animated XP counter
    var displayedXp by remember { mutableIntStateOf(0) }
    val xpTarget = reward?.xpEarned ?: 0
    LaunchedEffect(xpTarget) {
        delay(UiConstants.Anim.FeedbackAutoAdvanceMs)
        if (xpTarget == 0) return@LaunchedEffect
        val step = maxOf(1, xpTarget / 15)
        while (displayedXp < xpTarget) {
            delay(40)
            displayedXp = minOf(displayedXp + step, xpTarget)
        }
    }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(700); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter   = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 2 }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White.copy(0.12f))
                .border(1.5.dp, Color.White.copy(0.22f), RoundedCornerShape(20.dp))
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            Column {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    // Level badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(SunshineYellow)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text       = "Lv $playerLevel",
                            fontSize   = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color      = TextDark
                        )
                    }

                    // XP gained
                    Text(
                        text       = if (xpTarget > 0) "+$displayedXp XP" else "No XP — try for a higher score!",
                        fontSize   = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color      = if (xpTarget > 0) SunshineYellow else Color.White.copy(0.5f)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress      = { progressAnim.coerceIn(0f, 1f) },
                    modifier      = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp)),
                    color         = SunshineYellow,
                    trackColor    = Color.White.copy(0.18f),
                    strokeCap     = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text     = "Level ${playerLevel + 1} →",
                    fontSize = 11.sp,
                    color    = Color.White.copy(0.45f),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

// ── Level-up banner ───────────────────────────────────────────────────────────

@Composable
private fun LevelUpBanner(newLevel: Int) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(1800); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter   = slideInVertically(spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium)) { it } + fadeIn(tween(250))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(CoinGold, OrangeFun)))
                .border(2.dp, Color.White.copy(0.4f), RoundedCornerShape(20.dp))
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🏅", fontSize = 36.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text       = "Level Up!",
                        fontSize   = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Text(
                        text       = "You reached Level $newLevel 🎉",
                        fontSize   = 14.sp,
                        color      = Color.White.copy(0.88f)
                    )
                }
            }
        }
    }
}

// ── World-unlock banner ───────────────────────────────────────────────────────

@Composable
private fun WorldUnlockBanner(worldName: String) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(2200); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter   = slideInVertically(spring(Spring.DampingRatioLowBouncy, Spring.StiffnessMedium)) { it } + fadeIn(tween(300))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(GrassGreen.copy(alpha = 0.8f), GrassGreen)))
                .border(2.dp, Color.White.copy(0.35f), RoundedCornerShape(20.dp))
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🔓", fontSize = 36.sp)
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text       = "New World Unlocked!",
                        fontSize   = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Text(
                        text       = worldName,
                        fontSize   = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color      = Color.White.copy(0.9f)
                    )
                }
            }
        }
    }
}

// ── Action buttons ────────────────────────────────────────────────────────────

@Composable
private fun ActionButtons(
    stars: Int,
    hasNextLevel: Boolean,
    nextLevelIndex: Int,
    onNextLevel: (Int) -> Unit,
    onBackToMap: () -> Unit,
    onHome: () -> Unit,
    onRetry: () -> Unit
) {
    val retryCd = stringResource(R.string.try_again)
    val nextCd = stringResource(R.string.next_level)
    val backToMapCd = stringResource(R.string.back_to_map)
    val homeCd = stringResource(R.string.home)
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (visible) 1f else 0f, tween(500, 1100), label = "btnAlpha")
    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier              = Modifier.fillMaxWidth().alpha(alpha),
        verticalArrangement   = Arrangement.spacedBy(12.dp),
        horizontalAlignment   = Alignment.CenterHorizontally
    ) {
        if (stars == 0) {
            val retryInteraction = remember { MutableInteractionSource() }
            val isRetryPressed   by retryInteraction.collectIsPressedAsState()
            val retryScale       by animateFloatAsState(
                targetValue   = if (isRetryPressed) 0.93f else 1f,
                animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
                label         = "retryScale"
            )
            Button(
                onClick           = onRetry,
                interactionSource = retryInteraction,
                modifier          = Modifier
                    .semantics {
                        contentDescription = retryCd
                        role = Role.Button
                    }
                    .scale(retryScale)
                    .fillMaxWidth()
                    .height(UiConstants.Buttons.PrimaryHeight),
                shape             = RoundedCornerShape(33.dp),
                colors            = ButtonDefaults.buttonColors(containerColor = CoralRed, contentColor = Color.White),
                elevation         = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Text("↺", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.try_again), fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
            }
        } else if (hasNextLevel) {
            val nextInteraction = remember { MutableInteractionSource() }
            val isNextPressed   by nextInteraction.collectIsPressedAsState()
            val nextScale       by animateFloatAsState(
                targetValue   = if (isNextPressed) 0.93f else 1f,
                animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
                label         = "nextScale"
            )
            Button(
                onClick           = { onNextLevel(nextLevelIndex) },
                interactionSource = nextInteraction,
                modifier          = Modifier
                    .semantics {
                        contentDescription = nextCd
                        role = Role.Button
                    }
                    .scale(nextScale)
                    .fillMaxWidth()
                    .height(UiConstants.Buttons.PrimaryHeight),
                shape             = RoundedCornerShape(33.dp),
                colors            = ButtonDefaults.buttonColors(containerColor = SunshineYellow, contentColor = TextDark),
                elevation         = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Text(stringResource(R.string.next_level), fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
            }
        }

        Button(
            onClick   = onBackToMap,
            modifier  = Modifier
                .semantics {
                    contentDescription = backToMapCd
                    role = Role.Button
                }
                .fillMaxWidth()
                .height(58.dp),
            shape     = RoundedCornerShape(29.dp),
            colors    = ButtonDefaults.buttonColors(containerColor = Color.White.copy(0.2f), contentColor = Color.White),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Text(stringResource(R.string.back_to_map), fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }

        Button(
            onClick   = onHome,
            modifier  = Modifier
                .semantics {
                    contentDescription = homeCd
                    role = Role.Button
                }
                .fillMaxWidth()
                .height(52.dp),
            shape     = RoundedCornerShape(26.dp),
            colors    = ButtonDefaults.buttonColors(containerColor = Color.White.copy(0.11f), contentColor = Color.White.copy(0.75f)),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Text("🏠  ${stringResource(R.string.home)}", fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}

// ── Confetti ──────────────────────────────────────────────────────────────────

private data class ConfettiParticle(val x: Float, val color: Color, val size: Dp, val speed: Float, val delay: Int)

@Composable
private fun ConfettiLayer() {
    val particles = remember {
        List(30) {
            ConfettiParticle(
                x     = Random.nextFloat(),
                color = confettiColors.random(),
                size  = Random.nextInt(6, 15).dp,
                speed = Random.nextFloat() * 1200f + 800f,
                delay = Random.nextInt(0, 700)
            )
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        particles.forEach { ConfettiDot(it) }
    }
}

@Composable
private fun ConfettiDot(p: ConfettiParticle) {
    val y = remember { Animatable(-0.05f) }
    LaunchedEffect(p) {
        delay(p.delay.toLong())
        y.animateTo(1.1f, tween(p.speed.toInt(), easing = LinearEasing))
    }
    Box(modifier = Modifier.fillMaxSize().offset(x = (p.x * 380).dp, y = (y.value * 820).dp)) {
        Box(modifier = Modifier.size(p.size).clip(CircleShape).background(p.color))
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun ResultScreenPreview() {
    EnglishQuestTheme {
        ResultScreen(
            worldId    = "name-island",
            levelIndex = 0,
            stars      = 3,
            onNextLevel  = {},
            onBackToMap  = {},
            onHome       = {},
            onRetry      = {}
        )
    }
}
