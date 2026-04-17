package com.nishaantech.englishquest.ui.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.MusicManager
import com.nishaantech.englishquest.ui.theme.CoinGold
import com.nishaantech.englishquest.ui.theme.EnglishQuestTheme
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.OceanDeep
import com.nishaantech.englishquest.ui.theme.OrangeFun
import com.nishaantech.englishquest.ui.theme.SkyBlue
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark

@Composable
fun HomeScreen(
    onPlayClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onRewardsClick: () -> Unit = {},
    viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(androidx.compose.ui.platform.LocalContext.current))
) {
    val uiState by viewModel.uiState.collectAsState()

    // ── BGM lifecycle ─────────────────────────────────────────────────────────
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, viewModel.isMusicOn) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> if (viewModel.isMusicOn) MusicManager.start()
                Lifecycle.Event.ON_PAUSE  -> MusicManager.stop()
                else                      -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        if (viewModel.isMusicOn) MusicManager.start()
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            MusicManager.stop()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(OceanDeep, SkyBlue, Color(0xFF42A5F5))
                )
            )
    ) {
        DecoLayer()

        Column(
            modifier            = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // ── Top bar: [Level] [Coins] [Stars] [Streak] ────────────────────
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                PlayerLevelBadge(level = uiState.playerLevel)
                CoinChip(coins = uiState.totalCoins)
                StarChip(stars = uiState.totalStars)
                StreakChip(streak = uiState.streakDays)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ── XP bar ───────────────────────────────────────────────────────
            XpProgressBar(
                playerLevel       = uiState.playerLevel,
                xpProgressInLevel = uiState.xpProgressInLevel
            )

            Spacer(modifier = Modifier.height(4.dp))

            // ── Hero ─────────────────────────────────────────────────────────
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                MascotBadge()

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text          = stringResource(R.string.app_name),
                    fontSize      = 40.sp,
                    fontWeight    = FontWeight.ExtraBold,
                    color         = Color.White,
                    textAlign     = TextAlign.Center,
                    letterSpacing = (-0.5).sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text       = stringResource(R.string.home_tagline),
                    fontSize   = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = Color.White.copy(0.88f),
                    textAlign  = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White.copy(0.18f))
                        .border(1.5.dp, Color.White.copy(0.35f), RoundedCornerShape(24.dp))
                        .padding(horizontal = 22.dp, vertical = 11.dp)
                ) {
                    Text(
                        text       = stringResource(R.string.home_greeting, uiState.playerName),
                        fontSize   = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color      = Color.White,
                        textAlign  = TextAlign.Center
                    )
                }
            }

            // ── Play button + stats + bottom buttons ──────────────────────────
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                PulsingPlayButton(onClick = onPlayClick)

                Spacer(modifier = Modifier.height(24.dp))

                // ── Bottom action buttons: [Rewards] [Settings] ───────────────
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier              = Modifier.fillMaxWidth(),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    RewardsButton(
                        earnedRewards = uiState.earnedRewards,
                        totalRewards = uiState.totalRewards,
                        onClick = onRewardsClick,
                        modifier = Modifier.weight(1f)
                    )
                    SettingsButton(
                        onClick = onSettingsClick,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

// ── Rewards Button ────────────────────────────────────────────────────────────

@Composable
private fun RewardsButton(
    earnedRewards: Int,
    totalRewards: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rewardsCd = stringResource(R.string.cd_rewards)
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(0.18f))
            .border(1.dp, Color.White.copy(0.25f), RoundedCornerShape(18.dp))
            .semantics { contentDescription = rewardsCd; role = Role.Button }
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏆", fontSize = 26.sp)
        Spacer(modifier = Modifier.height(3.dp))
        Text("Rewards", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Text("$earnedRewards/$totalRewards earned", fontSize = 11.sp, color = Color.White.copy(0.72f))
    }
}

// ── Settings Button ───────────────────────────────────────────────────────────

@Composable
private fun SettingsButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val settingsCd = stringResource(R.string.settings_title)
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(0.18f))
            .border(1.dp, Color.White.copy(0.25f), RoundedCornerShape(18.dp))
            .semantics { contentDescription = settingsCd; role = Role.Button }
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("⚙️", fontSize = 26.sp)
        Spacer(modifier = Modifier.height(3.dp))
        Text("Settings", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Text("Sound, Haptics", fontSize = 11.sp, color = Color.White.copy(0.72f))
    }
}

// ── Star Chip ─────────────────────────────────────────────────────────────────

@Composable
private fun StarChip(stars: Int) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(SunshineYellow.copy(0.22f))
            .border(1.5.dp, SunshineYellow.copy(0.55f), RoundedCornerShape(24.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("⭐", fontSize = 18.sp)
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text       = "$stars",
            fontSize   = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White
        )
    }
}

// ── Coin Chip ─────────────────────────────────────────────────────────────────

@Composable
private fun CoinChip(coins: Int) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(CoinGold.copy(0.22f))
            .border(1.5.dp, CoinGold.copy(0.55f), RoundedCornerShape(24.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🪙", fontSize = 18.sp)
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text       = "$coins",
            fontSize   = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White
        )
    }
}

// ── Player level badge ────────────────────────────────────────────────────────

@Composable
private fun PlayerLevelBadge(level: Int) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(SunshineYellow.copy(0.22f))
            .border(1.5.dp, SunshineYellow.copy(0.55f), RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🏅", fontSize = 20.sp)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text       = stringResource(R.string.level_badge, level),
            fontSize   = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White
        )
    }
}

// ── XP progress bar ───────────────────────────────────────────────────────────

@Composable
private fun XpProgressBar(playerLevel: Int, xpProgressInLevel: Float) {
    var animated by remember { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue   = if (animated) xpProgressInLevel else 0f,
        animationSpec = tween(900),
        label         = "homeXpBar"
    )
    LaunchedEffect(xpProgressInLevel) { animated = true }

    Column {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text       = "Level $playerLevel",
                fontSize   = 11.sp,
                color      = Color.White.copy(0.6f),
                fontWeight = FontWeight.Medium
            )
            Text(
                text       = "Level ${playerLevel + 1}",
                fontSize   = 11.sp,
                color      = Color.White.copy(0.6f),
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        LinearProgressIndicator(
            progress      = { progress.coerceIn(0f, 1f) },
            modifier      = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color         = SunshineYellow,
            trackColor    = Color.White.copy(0.18f),
            strokeCap     = StrokeCap.Round
        )
    }
}

// ── Decorative background ─────────────────────────────────────────────────────

@Composable
private fun DecoLayer() {
    Box(modifier = Modifier.fillMaxSize()) {
        listOf(
            Triple("⭐", 0.08f, 0.05f), Triple("☁️", 0.72f, 0.03f),
            Triple("⭐", 0.50f, 0.08f), Triple("☁️", 0.20f, 0.12f),
            Triple("✨", 0.88f, 0.14f), Triple("☁️", 0.40f, 0.85f),
            Triple("⭐", 0.85f, 0.75f),
        ).forEach { (emoji, xFrac, yFrac) ->
            Text(
                text     = emoji,
                fontSize = 28.sp,
                modifier = Modifier.padding(start = (xFrac * 360).dp, top = (yFrac * 800).dp),
                color    = Color.White.copy(0.35f)
            )
        }
    }
}

// ── Mascot ────────────────────────────────────────────────────────────────────

@Composable
private fun MascotBadge() {
    Box(
        modifier = Modifier
            .size(156.dp)
            .clip(CircleShape)
            .background(Color.White.copy(0.12f))
            .border(3.dp, Color.White.copy(0.3f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(Color.White.copy(0.22f)),
            contentAlignment = Alignment.Center
        ) { Text("🦉", fontSize = 70.sp) }
    }
}

// ── Play button ───────────────────────────────────────────────────────────────

@Composable
private fun PulsingPlayButton(onClick: () -> Unit) {
    val playCd = stringResource(R.string.cd_play)
    val infinite = rememberInfiniteTransition(label = "pulse")
    val pulse by infinite.animateFloat(
        1f, 1.04f,
        infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label = "pulse"
    )
    var appeared by remember { mutableStateOf(false) }
    val appear by animateFloatAsState(if (appeared) 1f else 0.7f, tween(450), label = "appear")
    LaunchedEffect(Unit) { appeared = true }

    Button(
        onClick   = onClick,
        modifier  = Modifier
            .semantics {
                contentDescription = playCd
                role = Role.Button
            }
            .scale(appear * pulse)
            .fillMaxWidth()
            .height(72.dp),
        shape     = RoundedCornerShape(36.dp),
        colors    = ButtonDefaults.buttonColors(containerColor = SunshineYellow, contentColor = TextDark),
        elevation = ButtonDefaults.buttonElevation(10.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = playCd,
            tint = TextDark,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(stringResource(R.string.play_button), fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 3.sp)
    }
}

// ── Streak chip ───────────────────────────────────────────────────────────────

@Composable
private fun StreakChip(streak: Int) {
    val label =
        if (streak == 0) stringResource(R.string.streak_none)
        else stringResource(
            R.string.streak_days,
            streak,
            if (streak == 1) "" else stringResource(R.string.suffix_plural_s)
        )
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(OrangeFun.copy(0.22f))
            .border(1.5.dp, OrangeFun.copy(0.55f), RoundedCornerShape(24.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🔥", fontSize = 18.sp)
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text       = label,
            fontSize   = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White
        )
    }
}

// ── Stat card ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun HomeScreenPreview() {
    EnglishQuestTheme { HomeScreen(onPlayClick = {}, onSettingsClick = {}) }
}
