package com.nishaantech.englishquest.ui.rewards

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.model.RewardProgress
import com.nishaantech.englishquest.ui.theme.EnglishQuestTheme
import com.nishaantech.englishquest.ui.theme.OceanDeep
import com.nishaantech.englishquest.ui.theme.SkyBlue
import com.nishaantech.englishquest.ui.theme.SunshineYellow

@Composable
fun RewardsScreen(
    onBackClick: () -> Unit,
    viewModel: RewardsViewModel = viewModel(factory = RewardsViewModelFactory(androidx.compose.ui.platform.LocalContext.current))
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedReward by remember { mutableStateOf<com.nishaantech.englishquest.model.Reward?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(OceanDeep, SkyBlue, Color(0xFF42A5F5))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // ── Top bar with back button ─────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Text(
                    text = "🏆 Rewards",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(44.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Progress overview ────────────────────────────────────────────
            ProgressOverview(
                earned = uiState.totalEarned,
                total = uiState.totalRewards,
                modifier = Modifier.padding(horizontal = 22.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ── Scrollable content ───────────────────────────────────────────
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Level milestones section
                if (uiState.levelMilestones.isNotEmpty()) {
                    item {
                        SectionHeader("📚 Level Milestones")
                    }
                    items(uiState.levelMilestones) { reward ->
                        RewardCard(reward = reward, onRewardClick = { selectedReward = buildRewardFromProgress(it) })
                    }
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }

                // World mastery section
                if (uiState.worldMasteryRewards.isNotEmpty()) {
                    item {
                        SectionHeader("🌍 World Mastery")
                    }
                    items(uiState.worldMasteryRewards) { reward ->
                        RewardCard(reward = reward, onRewardClick = { selectedReward = buildRewardFromProgress(it) })
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }

        // Show reward popup when a reward is clicked
        if (selectedReward != null) {
            RewardUnlockPopup(
                reward = selectedReward!!,
                onDismiss = { selectedReward = null },
                showConfetti = true,
                showClaimButton = false
            )
        }
    }
}

// ── Progress Overview ────────────────────────────────────────────────────────

@Composable
private fun ProgressOverview(
    earned: Int,
    total: Int,
    modifier: Modifier = Modifier
) {
    val progress = if (total > 0) earned.toFloat() / total else 0f

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(0.18f))
            .border(1.dp, Color.White.copy(0.25f), RoundedCornerShape(18.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Your Progress",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(0.88f)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "$earned / $total Rewards Earned",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = SunshineYellow,
            trackColor = Color.White.copy(0.18f),
            strokeCap = StrokeCap.Round
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${(progress * 100).toInt()}% Complete",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White.copy(0.72f)
        )
    }
}

// ── Section Header ───────────────────────────────────────────────────────────

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.ExtraBold,
        color = Color.White,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

// ── Reward Card ──────────────────────────────────────────────────────────────

@Composable
private fun RewardCard(reward: RewardProgress, onRewardClick: (RewardProgress) -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (reward.isUnlocked)
                    Color.White.copy(0.22f)
                else
                    Color.White.copy(0.08f)
            )
            .border(
                1.dp,
                if (reward.isUnlocked)
                    Color.White.copy(0.35f)
                else
                    Color.White.copy(0.15f),
                RoundedCornerShape(16.dp)
            )
            .clickable(enabled = reward.isUnlocked) { onRewardClick(reward) }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Icon and info
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Icon circle
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            if (reward.isUnlocked)
                                SunshineYellow.copy(0.3f)
                            else
                                Color.White.copy(0.1f)
                        )
                        .border(
                            2.dp,
                            if (reward.isUnlocked)
                                SunshineYellow.copy(0.6f)
                            else
                                Color.White.copy(0.2f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Get reward icon from rewardId
                    val icon = getRewardIcon(reward.rewardId)
                    Text(icon, fontSize = 28.sp)
                }

                // Text info
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = getRewardName(reward.rewardId),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = getRewardDescription(reward.rewardId),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(0.72f)
                    )

                    if (!reward.isUnlocked && reward.targetValue > 1) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Progress: ${reward.currentValue}/${reward.targetValue}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(0.6f)
                        )
                    }
                }
            }

            // Status badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (reward.isUnlocked)
                            SunshineYellow.copy(0.3f)
                        else
                            Color.White.copy(0.1f)
                    )
                    .border(
                        1.dp,
                        if (reward.isUnlocked)
                            SunshineYellow.copy(0.6f)
                        else
                            Color.White.copy(0.2f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (reward.isUnlocked) "✓ Earned" else "🔒 Locked",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (reward.isUnlocked) SunshineYellow else Color.White.copy(0.6f)
                )
            }
        }

        // Unlock date if earned
        if (reward.isUnlocked && reward.unlockedDate != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Unlocked: ${formatDate(reward.unlockedDate)}",
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(0.5f)
            )
        }
    }
}

// ── Helper functions ────────────────────────────────────────────────────────

private fun getRewardIcon(rewardId: String): String {
    return when {
        rewardId == "level_5" -> "⭐"
        rewardId == "level_10" -> "📚"
        rewardId == "level_15" -> "🎓"
        rewardId == "level_20" -> "🧠"
        rewardId == "level_25" -> "👑"
        rewardId == "level_30" -> "🏆"
        rewardId == "world_name-island" -> "🏝️"
        rewardId == "world_royal-city" -> "👑"
        rewardId == "world_action-arena" -> "⚡"
        rewardId == "world_color-kingdom" -> "🎨"
        rewardId == "world_position-planet" -> "🧭"
        rewardId == "world_bridge-builder-bay" -> "🌉"
        rewardId == "world_opposite-world" -> "🔄"
        rewardId == "world_twin-town" -> "👯"
        rewardId == "world_number-forest" -> "🔢"
        rewardId == "world_identity-castle" -> "🏰"
        rewardId == "world_mystery-mask-land" -> "🎭"
        rewardId == "world_target-town" -> "🎯"
        rewardId == "world_time-travel-zone" -> "⏰"
        rewardId == "world_sentence-factory" -> "🏭"
        rewardId == "world_expression-theater" -> "🎪"
        rewardId == "world_stop-go-city" -> "🚦"
        rewardId == "world_big-letter-hills" -> "🔤"
        rewardId == "world_detective-city" -> "🔍"
        rewardId == "world_robot-assist-lab" -> "🤖"
        rewardId == "world_speed-galaxy" -> "🚀"
        rewardId == "world_emotion-park" -> "😊"
        rewardId == "world_balance-world" -> "⚖️"
        else -> "🎁"
    }
}

private fun getRewardName(rewardId: String): String {
    return when {
        rewardId == "level_5" -> "Rising Star"
        rewardId == "level_10" -> "Bright Scholar"
        rewardId == "level_15" -> "Word Master"
        rewardId == "level_20" -> "Grammar Guru"
        rewardId == "level_25" -> "Language Legend"
        rewardId == "level_30" -> "English Expert"
        rewardId == "world_name-island" -> "Name Island Master"
        rewardId == "world_royal-city" -> "Royal City Master"
        rewardId == "world_action-arena" -> "Action Arena Master"
        rewardId == "world_color-kingdom" -> "Color Kingdom Master"
        rewardId == "world_position-planet" -> "Position Planet Master"
        rewardId == "world_bridge-builder-bay" -> "Bridge Builder Bay Master"
        rewardId == "world_opposite-world" -> "Opposite World Master"
        rewardId == "world_twin-town" -> "Twin Town Master"
        rewardId == "world_number-forest" -> "Number Forest Master"
        rewardId == "world_identity-castle" -> "Identity Castle Master"
        rewardId == "world_mystery-mask-land" -> "Mystery Mask Land Master"
        rewardId == "world_target-town" -> "Target Town Master"
        rewardId == "world_time-travel-zone" -> "Time Travel Zone Master"
        rewardId == "world_sentence-factory" -> "Sentence Factory Master"
        rewardId == "world_expression-theater" -> "Expression Theater Master"
        rewardId == "world_stop-go-city" -> "Stop Go City Master"
        rewardId == "world_big-letter-hills" -> "Big Letter Hills Master"
        rewardId == "world_detective-city" -> "Detective City Master"
        rewardId == "world_robot-assist-lab" -> "Robot Assist Lab Master"
        rewardId == "world_speed-galaxy" -> "Speed Galaxy Master"
        rewardId == "world_emotion-park" -> "Emotion Park Master"
        rewardId == "world_balance-world" -> "Balance World Master"
        else -> "Unknown Reward"
    }
}

private fun getRewardDescription(rewardId: String): String {
    return when {
        rewardId == "level_5" -> "Reached Level 5"
        rewardId == "level_10" -> "Reached Level 10"
        rewardId == "level_15" -> "Reached Level 15"
        rewardId == "level_20" -> "Reached Level 20"
        rewardId == "level_25" -> "Reached Level 25"
        rewardId == "level_30" -> "Reached Level 30"
        rewardId == "world_name-island" -> "Completed all levels in Name Island"
        rewardId == "world_royal-city" -> "Completed all levels in Royal City"
        rewardId == "world_action-arena" -> "Completed all levels in Action Arena"
        rewardId == "world_color-kingdom" -> "Completed all levels in Color Kingdom"
        rewardId == "world_position-planet" -> "Completed all levels in Position Planet"
        rewardId == "world_bridge-builder-bay" -> "Completed all levels in Bridge Builder Bay"
        rewardId == "world_opposite-world" -> "Completed all levels in Opposite World"
        rewardId == "world_twin-town" -> "Completed all levels in Twin Town"
        rewardId == "world_number-forest" -> "Completed all levels in Number Forest"
        rewardId == "world_identity-castle" -> "Completed all levels in Identity Castle"
        rewardId == "world_mystery-mask-land" -> "Completed all levels in Mystery Mask Land"
        rewardId == "world_target-town" -> "Completed all levels in Target Town"
        rewardId == "world_time-travel-zone" -> "Completed all levels in Time Travel Zone"
        rewardId == "world_sentence-factory" -> "Completed all levels in Sentence Factory"
        rewardId == "world_expression-theater" -> "Completed all levels in Expression Theater"
        rewardId == "world_stop-go-city" -> "Completed all levels in Stop Go City"
        rewardId == "world_big-letter-hills" -> "Completed all levels in Big Letter Hills"
        rewardId == "world_detective-city" -> "Completed all levels in Detective City"
        rewardId == "world_robot-assist-lab" -> "Completed all levels in Robot Assist Lab"
        rewardId == "world_speed-galaxy" -> "Completed all levels in Speed Galaxy"
        rewardId == "world_emotion-park" -> "Completed all levels in Emotion Park"
        rewardId == "world_balance-world" -> "Completed all levels in Balance World"
        else -> "Achievement unlocked"
    }
}

private fun formatDate(timestamp: Long): String {
    val date = java.util.Date(timestamp)
    val format = java.text.SimpleDateFormat("MMM d, yyyy", java.util.Locale.getDefault())
    return format.format(date)
}

// ── Helper function to build Reward from RewardProgress ──────────────────────

private fun buildRewardFromProgress(progress: RewardProgress): com.nishaantech.englishquest.model.Reward {
    return com.nishaantech.englishquest.model.Reward(
        id = progress.rewardId,
        type = if (progress.targetValue > 1) 
            com.nishaantech.englishquest.model.RewardType.LEVEL_MILESTONE 
        else 
            com.nishaantech.englishquest.model.RewardType.WORLD_MASTERY,
        name = getRewardName(progress.rewardId),
        description = getRewardDescription(progress.rewardId),
        icon = getRewardIcon(progress.rewardId),
        triggerValue = progress.targetValue,
        isUnlocked = progress.isUnlocked,
        unlockedDate = progress.unlockedDate
    )
}

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun RewardsScreenPreview() {
    EnglishQuestTheme {
        RewardsScreen(onBackClick = {})
    }
}
