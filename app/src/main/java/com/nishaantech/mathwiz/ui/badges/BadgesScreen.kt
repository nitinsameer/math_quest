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
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.util.Logger
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun BadgesScreen(
    playerViewModel: com.nishaantech.mathwiz.ui.PlayerViewModel = com.nishaantech.mathwiz.ui.LocalPlayerViewModel.current
) {
    val theme = LocalAppTheme.current
    val playerState by playerViewModel.playerState.collectAsState()
    
    // Get all badges and mark them as unlocked based on player state
    val allBadges = BadgeDefinitions.getAllBadges().map { badge ->
        badge.copy(isUnlocked = playerState.unlockedBadges.contains(badge.id))
    }
    
    val unlockedCount = allBadges.count { it.isUnlocked }
    val totalCount = allBadges.size
    
    // ✅ Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("BadgesScreen")
        Logger.info("BadgesScreen", "Badges: $unlockedCount/$totalCount unlocked")
    }
    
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
                                style = KidsTextStyles.screenTitle.copy(
                                    color = theme.colors.textPrimary,
                                ),
                            )
                            Text(
                                "$unlockedCount / $totalCount unlocked",
                                style = KidsTextStyles.bodySecondary.copy(
                                    color = theme.colors.accentPrimary,
                                ),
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
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Computer Science Badges
            item {
                SubjectBadgeSection(
                    title = "💻 Computer Science",
                    subject = Subject.COMPUTER,
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // English Grammar Badges
            item {
                SubjectBadgeSection(
                    title = "📝 English Grammar",
                    subject = Subject.ENGLISH_GRAMMAR,
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Environmental Studies Badges
            item {
                SubjectBadgeSection(
                    title = "🌿 Environmental Studies",
                    subject = Subject.ENVIRONMENTAL_STUDIES,
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // General Knowledge Badges
            item {
                SubjectBadgeSection(
                    title = "🌐 General Knowledge",
                    subject = Subject.GENERAL_KNOWLEDGE,
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Hindi Badges
            item {
                SubjectBadgeSection(
                    title = "🕉️ Hindi",
                    subject = Subject.HINDI,
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
            }
            
            // Logical Reasoning Badges
            item {
                SubjectBadgeSection(
                    title = "🧠 Logical Reasoning",
                    subject = Subject.LOGICAL_REASONING,
                    unlockedBadgeIds = playerState.unlockedBadges,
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
            
            item {
                GlobalAchievementsGrid(
                    badges = BadgeDefinitions.getGlobalBadges(),
                    unlockedBadgeIds = playerState.unlockedBadges,
                    onBadgeClick = { selectedBadge = it }
                )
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
    unlockedBadgeIds: List<String>,
    onBadgeClick: (Badge) -> Unit
) {
    val theme = LocalAppTheme.current
    val badges = BadgeDefinitions.getBadgesForSubject(subject).map { badge ->
        badge.copy(isUnlocked = unlockedBadgeIds.contains(badge.id))
    }
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            title,
            style = KidsTextStyles.sectionTitle.copy(
                color = theme.colors.textPrimary,
            ),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        
        // Grid layout: 3 badges per row in cards
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            badges.chunked(3).forEach { row ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = theme.colors.bgCard
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        row.forEach { badge ->
                            SubjectBadgeGridItem(
                                badge = badge,
                                onBadgeClick = onBadgeClick,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        // Fill empty spaces in the last row
                        repeat(3 - row.size) {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectBadgeGridItem(
    badge: Badge,
    onBadgeClick: (Badge) -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = LocalAppTheme.current
    
    // Pulsing animation for unlocked badges
    val infiniteTransition = rememberInfiniteTransition(label = "subject_badge_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (badge.isUnlocked) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "subject_badge_scale"
    )
    
    // Shimmer animation for unlocked badges
    val shimmerAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "subject_badge_shimmer"
    )
    
    // Hexagon-like shape with rounded corners
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .scale(scale)
            .shadow(
                elevation = if (badge.isUnlocked) 8.dp else 4.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = if (badge.isUnlocked) badge.color else Color.Gray
            )
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (badge.isUnlocked)
                    Brush.radialGradient(
                        colors = listOf(
                            badge.color.copy(alpha = 0.4f),
                            badge.color.copy(alpha = 0.2f)
                        )
                    )
                else
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFE8F4F8),
                            Color(0xFFD0E8F0)
                        )
                    )
            )
            .border(
                width = if (badge.isUnlocked) 3.dp else 2.dp,
                color = if (badge.isUnlocked)
                    badge.color.copy(alpha = shimmerAlpha)
                else
                    Color(0xFFB0C4DE).copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable { onBadgeClick(badge) },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Badge icon
            Text(
                text = badge.icon,
                fontSize = if (badge.isUnlocked) 48.sp else 40.sp,
                modifier = Modifier.scale(if (badge.isUnlocked) 1f else 0.7f)
            )
            
            // Lock icon for locked badges - LARGE AND PROMINENT
            if (!badge.isUnlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(56.dp)
                        .shadow(4.dp, CircleShape)
                        .clip(CircleShape)
                        .background(Color(0xFF90A4AE).copy(alpha = 0.9f))
                        .border(2.dp, Color.White.copy(alpha = 0.8f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🔒", fontSize = 32.sp)
                }
            }
            
            // Shine effect for unlocked badges
            if (badge.isUnlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(16.dp)
                        .offset((-8).dp, 8.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = shimmerAlpha))
                )
            }
        }
    }
}

@Composable
fun GlobalAchievementsGrid(
    badges: List<Badge>,
    unlockedBadgeIds: List<String>,
    onBadgeClick: (Badge) -> Unit
) {
    val theme = LocalAppTheme.current
    val badgesWithUnlockStatus = badges.map { badge ->
        badge.copy(isUnlocked = unlockedBadgeIds.contains(badge.id))
    }
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Grid layout: 3 badges per row in cards
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            badgesWithUnlockStatus.chunked(3).forEach { row ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = theme.colors.bgCard
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        row.forEach { badge ->
                            GlobalBadgeGridItem(
                                badge = badge,
                                onBadgeClick = onBadgeClick,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        // Fill empty spaces in the last row
                        repeat(3 - row.size) {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GlobalBadgeGridItem(
    badge: Badge,
    onBadgeClick: (Badge) -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = LocalAppTheme.current
    
    // Pulsing animation for unlocked badges
    val infiniteTransition = rememberInfiniteTransition(label = "global_badge_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (badge.isUnlocked) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "global_badge_scale"
    )
    
    // Shimmer animation for unlocked badges
    val shimmerAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "global_badge_shimmer"
    )
    
    // Hexagon-like shape with rounded corners
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .scale(scale)
            .shadow(
                elevation = if (badge.isUnlocked) 8.dp else 4.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = if (badge.isUnlocked) badge.color else Color.Gray
            )
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (badge.isUnlocked)
                    Brush.radialGradient(
                        colors = listOf(
                            badge.color.copy(alpha = 0.4f),
                            badge.color.copy(alpha = 0.2f)
                        )
                    )
                else
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFE8F4F8),
                            Color(0xFFD0E8F0)
                        )
                    )
            )
            .border(
                width = if (badge.isUnlocked) 3.dp else 2.dp,
                color = if (badge.isUnlocked)
                    badge.color.copy(alpha = shimmerAlpha)
                else
                    Color(0xFFB0C4DE).copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable { onBadgeClick(badge) },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Badge icon
            Text(
                text = badge.icon,
                fontSize = if (badge.isUnlocked) 48.sp else 40.sp,
                modifier = Modifier.scale(if (badge.isUnlocked) 1f else 0.7f)
            )
            
            // Lock icon for locked badges - LARGE AND PROMINENT
            if (!badge.isUnlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(56.dp)
                        .shadow(4.dp, CircleShape)
                        .clip(CircleShape)
                        .background(Color(0xFF90A4AE).copy(alpha = 0.9f))
                        .border(2.dp, Color.White.copy(alpha = 0.8f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🔒", fontSize = 32.sp)
                }
            }
            
            // Shine effect for unlocked badges
            if (badge.isUnlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(16.dp)
                        .offset((-8).dp, 8.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = shimmerAlpha))
                )
            }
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
                        style = KidsTextStyles.buttonPrimary.copy(
                            color = if (badge.isUnlocked) badge.color else theme.colors.textPrimary,
                        ),
                    )
                    
                    // Badge Description
                    Text(
                        badge.description,
                        style = KidsTextStyles.badgeDescription.copy(
                            color = theme.colors.textSecond,
                        ),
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
                            style = KidsTextStyles.microLabel.copy(
                                color = if (badge.isUnlocked) Color(0xFF2E7D32) else Color(0xFFE65100),
                                textAlign = TextAlign.Start,
                            ),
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
                                    badge.color.copy(alpha = if (badge.isUnlocked) 0.3f else 0.15f),
                                    theme.colors.bgCard
                                )
                            )
                        )
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Title
                    Text(
                        if (badge.isUnlocked) "Congratulations!" else "Badge Locked",
                        style = KidsTextStyles.screenTitle.copy(
                            color = theme.colors.textPrimary,
                            textAlign = TextAlign.Center,
                            fontSize = 28.sp,
                        ),
                    )
                    
                    // Badge Icon (Large) with hexagon-like shape
                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .shadow(
                                elevation = if (badge.isUnlocked) 16.dp else 8.dp,
                                shape = RoundedCornerShape(24.dp),
                                spotColor = badge.color
                            )
                            .clip(RoundedCornerShape(24.dp))
                            .background(
                                if (badge.isUnlocked)
                                    Brush.radialGradient(
                                        colors = listOf(
                                            badge.color,
                                            badge.color.copy(alpha = 0.7f)
                                        )
                                    )
                                else
                                    Brush.radialGradient(
                                        colors = listOf(
                                            Color(0xFFE0E0E0),
                                            Color(0xFFC0C0C0)
                                        )
                                    )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Badge emoji icon
                        Text(
                            text = badge.icon,
                            fontSize = 90.sp,
                            modifier = Modifier.scale(if (badge.isUnlocked) 1f else 0.7f)
                        )
                        
                        // Lock overlay for locked badges
                        if (!badge.isUnlocked) {
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF424242).copy(alpha = 0.9f))
                                    .border(3.dp, Color.White.copy(alpha = 0.6f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🔒", fontSize = 36.sp)
                            }
                        }
                    }
                    
                    // Badge Name
                    Text(
                        badge.name,
                        style = KidsTextStyles.cardTitle.copy(
                            color = if (badge.isUnlocked) badge.color else theme.colors.textPrimary,
                            textAlign = TextAlign.Center,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                    )
                    
                    // Badge Description
                    Text(
                        badge.description,
                        style = KidsTextStyles.bodyPrimary.copy(
                            color = theme.colors.textSecond,
                            textAlign = TextAlign.Center,
                        ),
                    )
                    
                    // Unlock Condition Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                if (badge.isUnlocked)
                                    Color(0xFF4CAF50).copy(alpha = 0.15f)
                                else
                                    theme.colors.bgSecondary
                            )
                            .border(
                                width = 2.dp,
                                color = if (badge.isUnlocked)
                                    Color(0xFF4CAF50)
                                else
                                    theme.colors.border,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                if (badge.isUnlocked) "✓ You earned this by:" else "🔓 How to unlock:",
                                style = KidsTextStyles.caption.copy(
                                    color = if (badge.isUnlocked)
                                        Color(0xFF2E7D32)
                                    else
                                        theme.colors.textSecond,
                                    fontWeight = FontWeight.Bold,
                                ),
                            )
                            Text(
                                badge.unlockCondition,
                                style = KidsTextStyles.bodyPrimary.copy(
                                    color = theme.colors.textPrimary,
                                    textAlign = TextAlign.Center,
                                ),
                            )
                        }
                    }
                    
                    // Close Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        theme.colors.accentPrimary,
                                        theme.colors.accentSecond
                                    )
                                )
                            )
                            .clickable(onClick = onDismiss),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "OK",
                            style = KidsTextStyles.buttonPrimary.copy(
                                color = Color.White,
                                fontSize = 20.sp,
                            ),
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
