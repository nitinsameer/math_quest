package com.nishaantech.mathwiz.ui.components

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.ui.theme.AnimationColors
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.util.Logger
import kotlinx.coroutines.delay
import kotlin.random.Random

/**
 * Badge Unlock Animation - The WOW Factor! 🎉
 * 
 * Features:
 * - Confetti burst from center
 * - Badge pops from center with spring animation
 * - Celebration message from character
 * - Haptic feedback (vibration)
 * - Celebration sound
 */
@Composable
fun BadgeUnlockAnimation(
    badge: Badge?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    
    // Survive configuration changes
    var isAnimating by rememberSaveable { mutableStateOf(false) }
    
    LaunchedEffect(badge) {
        if (badge != null && !isAnimating) {
            isAnimating = true
        }
    }
    
    // Show animation when badge is not null and animating
    AnimatedVisibility(
        visible = badge != null && isAnimating,
        enter = fadeIn(tween(300)),
        exit = fadeOut(tween(300)),
        modifier = modifier
    ) {
        badge?.let {
            BadgeUnlockContent(
                badge = it,
                context = context,
                onDismiss = {
                    isAnimating = false
                    onDismiss()
                }
            )
        }
    }
}

@Composable
private fun BadgeUnlockContent(
    badge: Badge,
    context: Context,
    onDismiss: () -> Unit
) {
    val theme = LocalAppTheme.current
    val announcement = stringResource(
        R.string.badge_unlocked_announcement,
        badge.name,
        badge.description
    )
    
    // Trigger effects on mount
    LaunchedEffect(badge.id) {
        // Play celebration sound with error handling
        try {
            SoundManager.playBadgeUnlock()
        } catch (e: Exception) {
            Logger.trackError("BadgeUnlock", "Sound playback failed: ${e.message}", e)
        }
        
        // Trigger haptic feedback with error handling
        try {
            triggerHapticFeedback(context)
        } catch (e: Exception) {
            Logger.trackError("BadgeUnlock", "Haptic feedback failed: ${e.message}", e)
        }
        
        // Auto-dismiss after 3.5 seconds
        delay(3500)
        onDismiss()
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .semantics {
                contentDescription = announcement
                liveRegion = LiveRegionMode.Polite
            },
        contentAlignment = Alignment.Center
    ) {
        // Confetti burst overlay
        BadgeConfettiOverlay()
        
        // Badge card with pop animation
        BadgeUnlockCard(badge = badge)
        
        // Celebration message
        CelebrationMessage(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 120.dp)
        )
    }
}

@Composable
private fun BadgeUnlockCard(badge: Badge) {
    val theme = LocalAppTheme.current
    val scale = remember { Animatable(0f) }
    val rotation = remember { Animatable(-15f) }
    
    LaunchedEffect(badge.id) {
        // Pop from center with spring animation
        scale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        )
        
        // Slight rotation wiggle
        rotation.animateTo(
            targetValue = 0f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        )
    }
    
    Box(
        modifier = Modifier
            .padding(horizontal = 32.dp)
            .graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
                rotationZ = rotation.value
                transformOrigin = TransformOrigin.Center
            }
            .shadow(
                elevation = 24.dp,
                shape = RoundedCornerShape(32.dp),
                spotColor = badge.color.copy(alpha = 0.5f)
            )
            .clip(RoundedCornerShape(32.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        theme.colors.bgCard,
                        theme.colors.bgCard.copy(alpha = 0.95f)
                    )
                )
            )
            .border(
                width = 3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        badge.color.copy(alpha = 0.6f),
                        badge.color.copy(alpha = 0.3f)
                    )
                ),
                shape = RoundedCornerShape(32.dp)
            )
            .padding(32.dp)
            .semantics {
                contentDescription = "${badge.name}. ${badge.description}"
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // "BADGE UNLOCKED" label
            Text(
                text = stringResource(R.string.badge_unlocked),
                style = KidsTextStyles.badgeCategory.copy(
                    color = badge.color,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
            )
            
            // Badge icon (large and animated)
            Text(
                text = badge.icon,
                fontSize = 120.sp,
                modifier = Modifier
                    .padding(vertical = 16.dp)
            )
            
            // Badge name
            Text(
                text = badge.name,
                style = KidsTextStyles.badgeName.copy(
                    color = theme.colors.textPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            
            // Badge description
            Text(
                text = badge.description,
                style = KidsTextStyles.badgeDescription.copy(
                    color = theme.colors.textSecond,
                    fontSize = 16.sp
                )
            )
        }
    }
}

@Composable
private fun CelebrationMessage(modifier: Modifier = Modifier) {
    val theme = LocalAppTheme.current
    val messages = listOf(
        stringResource(R.string.celebration_you_did_it),
        stringResource(R.string.celebration_amazing_work),
        stringResource(R.string.celebration_fantastic),
        stringResource(R.string.celebration_youre_a_star),
        stringResource(R.string.celebration_incredible),
        stringResource(R.string.celebration_well_done)
    )
    
    val message = remember { messages.random() }
    val alpha = remember { Animatable(0f) }
    
    LaunchedEffect(Unit) {
        delay(300)
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(600, easing = FastOutSlowInEasing)
        )
    }
    
    Text(
        text = message,
        style = KidsTextStyles.heroName.copy(
            color = Color.White.copy(alpha = alpha.value),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        ),
        modifier = modifier.semantics {
            contentDescription = message
            liveRegion = LiveRegionMode.Polite
        }
    )
}

/**
 * Get optimal particle count based on device capabilities
 */
private fun getOptimalParticleCount(context: Context): Int {
    val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        ?: return 80 // Default for unknown devices
    
    val memoryInfo = ActivityManager.MemoryInfo()
    activityManager.getMemoryInfo(memoryInfo)
    
    return when {
        activityManager.isLowRamDevice -> 40 // Low-end devices
        memoryInfo.totalMem < 2L * 1024 * 1024 * 1024 -> 60 // < 2GB RAM
        memoryInfo.totalMem < 4L * 1024 * 1024 * 1024 -> 80 // < 4GB RAM
        else -> 120 // >= 4GB RAM (high-end)
    }
}

/**
 * Confetti overlay specifically for badge unlocks
 * More particles and longer duration than regular confetti
 */
@Composable
private fun BadgeConfettiOverlay() {
    val context = LocalContext.current
    val particleCount = remember { getOptimalParticleCount(context) }
    
    val particles = remember(particleCount) {
        val rng = Random(42) // ✅ Stable seed for consistent behavior
        List(particleCount) { i ->
            val sz = rng.nextFloat() * 12f + 8f
            ConfettiParticle(
                startX = 0.5f, // Start from center
                startY = 0.5f, // Start from center
                velocityX = (rng.nextFloat() - 0.5f) * 0.0008f,
                velocityY = rng.nextFloat() * 0.0004f + 0.0002f,
                rotSpeed = (rng.nextFloat() - 0.5f) * 0.35f,
                initRot = rng.nextFloat() * 360f,
                halfW = sz,
                halfH = sz * 0.45f,
                color = ConfettiColors[i % ConfettiColors.size],
                isRect = rng.nextBoolean(),
            )
        }
    }
    
    var frameMs by remember { mutableStateOf(0L) }
    LaunchedEffect(Unit) {
        try {
            while (true) {
                withInfiniteAnimationFrameMillis { frameMs = it }
            }
        } catch (e: kotlinx.coroutines.CancellationException) {
            // Properly cancelled - cleanup if needed
            throw e
        }
    }
    
    val t = frameMs
    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { p ->
            // Calculate position with burst from center
            val age = t * 0.001f // Age in seconds
            val xNorm = (p.startX + p.velocityX * t).coerceIn(0f, 1f)
            val yNorm = (p.startY + p.velocityY * t + age * age * 0.00015f).coerceIn(0f, 1.2f)
            
            // Fade in at start, fade out at end
            val alpha = when {
                age < 0.2f -> age / 0.2f
                yNorm > 1.0f -> (1.2f - yNorm) / 0.2f
                else -> 1f
            }.coerceIn(0f, 1f)
            
            if (alpha <= 0f) return@forEach
            
            withTransform({
                translate(xNorm * size.width, yNorm * size.height)
                rotate(p.initRot + t * p.rotSpeed)
            }) {
                val col = p.color.copy(alpha = alpha * 0.9f)
                if (p.isRect) {
                    drawRect(
                        col,
                        topLeft = Offset(-p.halfW, -p.halfH),
                        size = Size(p.halfW * 2f, p.halfH * 2f)
                    )
                } else {
                    drawCircle(col, radius = p.halfH * 1.3f, center = Offset.Zero)
                }
            }
        }
    }
}

private data class ConfettiParticle(
    val startX: Float,
    val startY: Float,
    val velocityX: Float,
    val velocityY: Float,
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

/**
 * Check if device has vibration permission
 */
private fun hasVibrationPermission(context: Context): Boolean {
    return try {
        context.checkSelfPermission(android.Manifest.permission.VIBRATE) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
    } catch (e: Exception) {
        Logger.trackError("BadgeUnlock", "Permission check failed: ${e.message}", e)
        false
    }
}

/**
 * Trigger haptic feedback (vibration) for badge unlock
 */
private fun triggerHapticFeedback(context: Context) {
    // Check permission first
    if (!hasVibrationPermission(context)) {
        Logger.info("BadgeUnlock", "Vibration permission not granted")
        return
    }
    
    try {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vibratorManager?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
        
        vibrator?.let {
            // Check if device has vibrator capability
            if (!it.hasVibrator()) {
                Logger.info("BadgeUnlock", "Device has no vibrator")
                return
            }
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                // Create a celebration pattern: short-long-short
                val timings = longArrayOf(0, 50, 100, 150, 100, 50)
                val amplitudes = intArrayOf(0, 100, 0, 255, 0, 100)
                val effect = VibrationEffect.createWaveform(timings, amplitudes, -1)
                it.vibrate(effect)
            } else {
                @Suppress("DEPRECATION")
                it.vibrate(longArrayOf(0, 50, 100, 150, 100, 50), -1)
            }
        }
    } catch (e: Exception) {
        Logger.trackError("BadgeUnlock", "Vibration failed: ${e.message}", e)
    }
}
