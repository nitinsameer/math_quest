package com.nishaantech.englishquest.ui.rewards

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.Reward
import com.nishaantech.englishquest.ui.theme.OceanDeep
import com.nishaantech.englishquest.ui.theme.SkyBlue
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark

/**
 * Celebration popup shown when a player unlocks a new reward.
 * Features:
 * - Celebratory animation (scale + fade)
 * - Large reward icon display
 * - Reward name and description
 * - Sound effect (if enabled)
 * - Haptic feedback (if enabled)
 * - Claim button to dismiss
 */
@Composable
fun RewardUnlockPopup(
    reward: Reward,
    onDismiss: () -> Unit,
    onClaim: () -> Unit = {},
    showConfetti: Boolean = true,
    showClaimButton: Boolean = true
) {
    var appeared by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (appeared) 1f else 0.5f,
        animationSpec = tween(600),
        label = "rewardPopupScale"
    )

    LaunchedEffect(Unit) {
        appeared = true
        // Play reward unlock sound only if showing claim button (i.e., newly earned)
        if (showClaimButton) {
            SoundManager.playRewardUnlock()
        }
    }

    // Show confetti when popup appears

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(0.6f)),
            contentAlignment = Alignment.Center
        ) {
            // Show confetti first (behind)
            if (showConfetti && appeared) {
                RewardConfettiLayer()
            }

            Column(
                modifier = Modifier
                    .width(320.dp)
                    .scale(scale)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(OceanDeep, SkyBlue)
                        )
                    )
                    .border(3.dp, Color.White.copy(0.3f), RoundedCornerShape(28.dp))
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Celebration header
                Text(
                    text = "🎉 REWARD UNLOCKED! 🎉",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SunshineYellow,
                    textAlign = TextAlign.Center,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Large reward icon
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(0.15f))
                        .border(2.dp, Color.White.copy(0.3f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(reward.icon, fontSize = 60.sp)
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Reward name
                Text(
                    text = reward.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Reward description
                Text(
                    text = reward.description,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(0.88f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Claim button (only show if newly earned)
                if (showClaimButton) {
                    Button(
                        onClick = {
                            onClaim()
                            onDismiss()
                        },
                        modifier = Modifier
                            .width(200.dp)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SunshineYellow,
                            contentColor = TextDark
                        ),
                        elevation = ButtonDefaults.buttonElevation(8.dp)
                    ) {
                        Text(
                            text = "CLAIM",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp
                        )
                    }
                } else {
                    // Close button for already-claimed rewards
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .width(200.dp)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SunshineYellow,
                            contentColor = TextDark
                        ),
                        elevation = ButtonDefaults.buttonElevation(8.dp)
                    ) {
                        Text(
                            text = "CLOSE",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp
                        )
                    }
                }
            }
        }
    }
}

// ── Reward Confetti Layer ────────────────────────────────────────────────────

private data class RewardConfettiParticle(
    val x: Float,
    val color: Color,
    val size: androidx.compose.ui.unit.Dp,
    val speed: Float,
    val delay: Int
)

@Composable
private fun RewardConfettiLayer() {
    val confettiColors = listOf(
        SunshineYellow,
        Color(0xFFFF6B6B),
        Color(0xFF4ECDC4),
        Color(0xFFFFE66D),
        Color(0xFF95E1D3),
        Color(0xFFC7CEEA)
    )

    val particles = remember {
        List(40) {
            RewardConfettiParticle(
                x = kotlin.random.Random.nextFloat(),
                color = confettiColors.random(),
                size = kotlin.random.Random.nextInt(8, 16).dp,
                speed = kotlin.random.Random.nextFloat() * 1500f + 1000f,
                delay = kotlin.random.Random.nextInt(0, 300)
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        particles.forEach { RewardConfettiDot(it) }
    }
}

@Composable
private fun RewardConfettiDot(p: RewardConfettiParticle) {
    val y = remember { androidx.compose.animation.core.Animatable(-0.05f) }
    LaunchedEffect(p) {
        kotlinx.coroutines.delay(p.delay.toLong())
        y.animateTo(
            1.1f,
            androidx.compose.animation.core.tween(
                p.speed.toInt(),
                easing = androidx.compose.animation.core.LinearEasing
            )
        )
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .offset(
                x = (p.x * 380).dp,
                y = (y.value * 820).dp
            )
    ) {
        Box(
            modifier = Modifier
                .size(p.size)
                .clip(RoundedCornerShape(50))
                .background(p.color)
        )
    }
}
