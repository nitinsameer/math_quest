package com.nishaantech.mathwiz.ui.badges

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.Subject
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun BadgesScreen() {
    val theme = LocalAppTheme.current
    val allBadges = BadgeDefinitions.getAllBadges()
    val unlockedCount = allBadges.count { it.isUnlocked }
    val totalCount = allBadges.size
    
    var selectedBadge by remember { mutableStateOf<Badge?>(null) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("🏅", fontSize = 40.sp)
                        Column {
                            Text(
                                "My Badges",
                                fontFamily = FredokaOneFontFamily,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textPrimary
                            )
                            Text(
                                "$unlockedCount / $totalCount unlocked",
                                fontFamily = NunitoFontFamily,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.accentPrimary
                            )
                        }
                    }
                }
            }
            
            // Mathematics Badges
            item {
                SubjectBadgeSection(
                    title = "📐 Mathematics",
                    subject = Subject.MATHEMATICS,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Computer Science Badges
            item {
                SubjectBadgeSection(
                    title = "💻 Computer Science",
                    subject = Subject.COMPUTER,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // English Grammar Badges
            item {
                SubjectBadgeSection(
                    title = "📝 English Grammar",
                    subject = Subject.ENGLISH_GRAMMAR,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Environmental Studies Badges
            item {
                SubjectBadgeSection(
                    title = "🌿 Environmental Studies",
                    subject = Subject.ENVIRONMENTAL_STUDIES,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // General Knowledge Badges
            item {
                SubjectBadgeSection(
                    title = "🌐 General Knowledge",
                    subject = Subject.GENERAL_KNOWLEDGE,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Hindi Badges
            item {
                SubjectBadgeSection(
                    title = "🕉️ Hindi",
                    subject = Subject.HINDI,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Global Achievements
            item {
                Text(
                    "🌟 Global Achievements",
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.colors.textPrimary,
                    modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
                )
            }
            
            items(BadgeDefinitions.getGlobalBadges()) { badge ->
                BadgeCard(badge, onClick = { selectedBadge = badge })
            }
        }
    }
    
    // Badge Detail Popup
    selectedBadge?.let { badge ->
        BadgeDetailPopup(
            badge = badge,
            onDismiss = { selectedBadge = null }
        )
    }
}

@Composable
fun SubjectBadgeSection(
    title: String,
    subject: Subject,
    onBadgeClick: (Badge) -> Unit
) {
    val theme = LocalAppTheme.current
    val badges = BadgeDefinitions.getBadgesForSubject(subject)
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            title,
            fontFamily = FredokaOneFontFamily,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = theme.colors.textPrimary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        
        badges.forEach { badge ->
            BadgeCard(badge, onClick = { onBadgeClick(badge) })
        }
    }
}

@Composable
fun BadgeCard(
    badge: Badge,
    onClick: () -> Unit
) {
    val theme = LocalAppTheme.current
    
    // Pulsing animation for unlocked badges
    val infiniteTransition = rememberInfiniteTransition(label = "badge_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (badge.isUnlocked) 1.03f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "badge_scale"
    )
    
    // Lock rotation for locked badges
    val lockRotation by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lock_rotation"
    )
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = theme.colors.bgCard
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (badge.isUnlocked) 12.dp else 6.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            badge.color.copy(alpha = if (badge.isUnlocked) 0.25f else 0.15f),
                            badge.color.copy(alpha = if (badge.isUnlocked) 0.15f else 0.08f)
                        )
                    )
                )
                .border(
                    width = 3.dp,
                    color = if (badge.isUnlocked) badge.color else badge.color.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Badge Icon with Lock Overlay
                Box(
                    modifier = Modifier.size(90.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Badge background circle
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .shadow(
                                elevation = if (badge.isUnlocked) 8.dp else 4.dp,
                                shape = CircleShape,
                                spotColor = badge.color
                            )
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        badge.color.copy(alpha = if (badge.isUnlocked) 1f else 0.6f),
                                        badge.color.copy(alpha = if (badge.isUnlocked) 0.8f else 0.4f)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Badge emoji icon
                        Text(
                            text = badge.icon,
                            fontSize = 48.sp,
                            modifier = Modifier.scale(if (badge.isUnlocked) 1f else 0.85f)
                        )
                    }
                    
                    // Lock icon overlay for locked badges
                    if (!badge.isUnlocked) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .align(Alignment.BottomEnd)
                                .rotate(lockRotation)
                                .shadow(4.dp, CircleShape)
                                .clip(CircleShape)
                                .background(Color(0xFF424242)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🔒", fontSize = 20.sp)
                        }
                    }
                }
                
                // Badge Info
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Badge Name
                    Text(
                        badge.name,
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (badge.isUnlocked) badge.color else theme.colors.textPrimary
                    )
                    
                    // Badge Description
                    Text(
                        badge.description,
                        fontFamily = NunitoFontFamily,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = theme.colors.textSecond
                    )
                    
                    // Unlock Status
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (badge.isUnlocked) 
                                    Color(0xFF4CAF50).copy(alpha = 0.2f)
                                else 
                                    Color(0xFFFF9800).copy(alpha = 0.2f)
                            )
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            if (badge.isUnlocked) "✓ UNLOCKED" else "🔓 ${badge.unlockCondition}",
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (badge.isUnlocked) Color(0xFF2E7D32) else Color(0xFFE65100),
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BadgeDetailPopup(
    badge: Badge,
    onDismiss: () -> Unit
) {
    val theme = LocalAppTheme.current
    val scope = rememberCoroutineScope()
    
    // Animation states
    var showConfetti by remember { mutableStateOf(false) }
    val scale = remember { Animatable(0.5f) }
    val rotation = remember { Animatable(-10f) }
    
    LaunchedEffect(Unit) {
        // Play sound
        if (badge.isUnlocked) {
            SoundManager.playCorrect()
        }
        
        // Entrance animation
        launch {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        launch {
            rotation.animateTo(
                targetValue = 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        }
        
        // Show confetti for unlocked badges
        if (badge.isUnlocked) {
            delay(300)
            showConfetti = true
            delay(3000)
            showConfetti = false
        }
    }
    
    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Confetti effect
            if (showConfetti) {
                ConfettiEffect()
            }
            
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .scale(scale.value)
                    .rotate(rotation.value),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = theme.colors.bgCard
                ),
                elevation = CardDefaults.cardElevation(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    badge.color.copy(alpha = 0.3f),
                                    theme.colors.bgCard
                                )
                            )
                        )
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Badge Icon (Large)
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .shadow(16.dp, CircleShape, spotColor = badge.color)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        badge.color,
                                        badge.color.copy(alpha = 0.7f)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = badge.icon,
                            fontSize = 80.sp
                        )
                    }
                    
                    // Status Badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (badge.isUnlocked) 
                                    Color(0xFF4CAF50) 
                                else 
                                    Color(0xFFFF9800)
                            )
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    ) {
                        Text(
                            if (badge.isUnlocked) "✓ UNLOCKED" else "🔒 LOCKED",
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    
                    // Badge Name
                    Text(
                        badge.name,
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = badge.color,
                        textAlign = TextAlign.Center
                    )
                    
                    // Badge Description
                    Text(
                        badge.description,
                        fontFamily = NunitoFontFamily,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = theme.colors.textSecond,
                        textAlign = TextAlign.Center
                    )
                    
                    // Unlock Condition
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(theme.colors.bgSecondary)
                            .padding(16.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                if (badge.isUnlocked) "How You Earned It:" else "How to Unlock:",
                                fontFamily = FredokaOneFontFamily,
                                fontSize = 14.sp,
                                color = theme.colors.textSecond
                            )
                            Text(
                                badge.unlockCondition,
                                fontFamily = NunitoFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textPrimary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    
                    // Close Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(badge.color)
                            .clickable(onClick = onDismiss)
                            .padding(vertical = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Close",
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConfettiEffect() {
    // Simple confetti effect with animated emojis
    val confettiItems = remember {
        listOf("🎉", "🎊", "⭐", "✨", "🌟", "💫", "🏆", "🎯")
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        confettiItems.forEachIndexed { index, emoji ->
            val offsetY = remember { Animatable(0f) }
            val offsetX = remember { Animatable(0f) }
            val rotation = remember { Animatable(0f) }
            
            LaunchedEffect(Unit) {
                launch {
                    offsetY.animateTo(
                        targetValue = 1000f,
                        animationSpec = tween(2000 + index * 100, easing = LinearEasing)
                    )
                }
                launch {
                    offsetX.animateTo(
                        targetValue = (index % 2) * 200f - 100f,
                        animationSpec = tween(2000, easing = FastOutSlowInEasing)
                    )
                }
                launch {
                    rotation.animateTo(
                        targetValue = 360f * (index % 2),
                        animationSpec = tween(2000, easing = LinearEasing)
                    )
                }
            }
            
            Text(
                text = emoji,
                fontSize = 32.sp,
                modifier = Modifier
                    .offset(
                        x = (index * 50).dp + offsetX.value.dp,
                        y = offsetY.value.dp
                    )
                    .rotate(rotation.value)
            )
        }
    }
}
