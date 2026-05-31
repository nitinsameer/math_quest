package com.nishaantech.mathwiz.ui.chapterdetail

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import kotlinx.coroutines.delay
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.SemanticColors

private val DoneGreen = SemanticColors.SUCCESS
private val DoneGreenBg = SemanticColors.SUCCESS.copy(alpha = 0.12f)
private val ProOrange = Color(0xFFFF6B35)
private val ProOrangeBg = Color(0xFFFFF0EB)

@Composable
fun ChapterDetailScreen(
    chapterId: String,
    onBack: () -> Unit,
    onSetClick: (setIndex: Int) -> Unit,
    viewModel: ChapterDetailViewModel = hiltViewModel(),
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    
    // ✅ FIX: Collect loading and error states
    val chapter by viewModel.chapter.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val playerState by viewModel.playerState.collectAsState()

    // ✅ FIX: Handle loading and error states
    when {
        isLoading -> {
            LoadingScreen()
            return
        }
        error != null -> {
            ErrorScreen(
                message = error ?: "Unknown error",
                onRetry = { viewModel.retry() },
                onBack = onBack
            )
            return
        }
        chapter == null -> {
            ErrorScreen(
                message = "Chapter not found",
                onRetry = { viewModel.retry() },
                onBack = onBack
            )
            return
        }
    }

    // ✅ FIX: Use local variable to avoid smart cast issues
    val currentChapter = chapter ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
    ) {
        // Sticky header
        TopBar(chapter = currentChapter, onBack = onBack)

        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(16.dp))

            TimedModeToggleCard(
                isEnabled = playerState.timedModeEnabled,
                onToggle  = { playerVm.setTimedMode(!playerState.timedModeEnabled) },
                modifier  = Modifier.padding(horizontal = 16.dp),
            )

            Spacer(Modifier.height(20.dp))

            // ✅ FIX #32: Filter sets by actual difficulty level instead of hardcoded indices
            // This prevents data loss when sets are reordered or JSON structure changes
            val beginnerSets = currentChapter.sets
                .mapIndexed { idx, set -> idx to set }
                .filter { (_, set) -> set.level == com.nishaantech.mathwiz.data.model.QuizLevel.BEGINNER }
                .map { (idx, _) -> idx }
            
            if (beginnerSets.isNotEmpty()) {
                DifficultySection(
                    emoji = "\uD83C\uDF31",
                    label = "Beginner",
                    chipLabel = "Sets ${beginnerSets.map { it + 1 }.joinToString(" & ")}",
                    chipBg = DoneGreenBg,
                    chipColor = DoneGreen,
                    subtitle = "Simple questions to build confidence",
                    setIndices = beginnerSets,
                    chapter = currentChapter,
                    playerState = playerState,
                    onSetClick = onSetClick,
                )

                Spacer(Modifier.height(20.dp))
            }

            // ✅ FIX #32: Filter sets by actual difficulty level instead of hardcoded indices
            val proSets = currentChapter.sets
                .mapIndexed { idx, set -> idx to set }
                .filter { (_, set) -> set.level == com.nishaantech.mathwiz.data.model.QuizLevel.PRO }
                .map { (idx, _) -> idx }
            
            if (proSets.isNotEmpty()) {
                DifficultySection(
                    emoji = "\uD83D\uDD25",
                    label = "Pro",
                    chipLabel = "Sets ${proSets.map { it + 1 }.joinToString(" & ")}",
                    chipBg = ProOrangeBg,
                    chipColor = ProOrange,
                    subtitle = "Challenging questions for the Math Wizard in you!",
                    setIndices = proSets,
                    chapter = currentChapter,
                    playerState = playerState,
                    onSetClick = onSetClick,
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

// ── Top Bar ───────────────────────────────────────────────────────────────────

@Composable
private fun TopBar(chapter: Chapter, onBack: () -> Unit) {
    val theme = LocalAppTheme.current

    // Chapter icon spin + scale bounce on enter
    val iconRotation = remember { Animatable(0f) }
    val iconScale    = remember { Animatable(0.7f) }
    LaunchedEffect(Unit) {
        iconRotation.animateTo(360f, tween(500, easing = FastOutSlowInEasing))
        iconScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        BackButton(onBack = onBack)

        Column {
            Text(
                text = chapter.icon,
                fontSize = 30.sp,
                modifier = Modifier.graphicsLayer {
                    rotationZ = iconRotation.value
                    scaleX = iconScale.value
                    scaleY = iconScale.value
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                },
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = chapter.name,
                style = KidsTextStyles.cardTitle.copy(
                    color = theme.colors.textPrimary,
                ),
            )
            Text(
                text = "${chapter.sets.size} Sets \u00B7 ${chapter.subtitle}",
                style = KidsTextStyles.microLabel.copy(
                    color = theme.colors.textSecond,
                ),
            )
        }
    }
}

@Composable
private fun BackButton(onBack: () -> Unit) {
    val theme = LocalAppTheme.current
    Box(
        modifier = Modifier
            .size(42.dp)
            .shadow(2.dp, RoundedCornerShape(14.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.12f))
            .clip(RoundedCornerShape(14.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.bgSecondary, RoundedCornerShape(14.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onBack,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "\u2039",
            style = KidsTextStyles.cardTitle.copy(
                color = theme.colors.textPrimary,
                textAlign = TextAlign.Center,
            ),
        )
    }
}

// ── Difficulty Section ────────────────────────────────────────────────────────

@Composable
private fun DifficultySection(
    emoji: String,
    label: String,
    chipLabel: String,
    chipBg: Color,
    chipColor: Color,
    subtitle: String,
    setIndices: List<Int>,
    chapter: Chapter,
    playerState: PlayerState,
    onSetClick: (Int) -> Unit,
) {
    val theme = LocalAppTheme.current
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "$emoji $label",
                style = KidsTextStyles.bodySecondary.copy(
                    color = theme.colors.textPrimary,
                ),
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .background(chipBg)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(
                    text = chipLabel,
                    style = KidsTextStyles.microLabel.copy(
                        color = chipColor,
                    ),
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = subtitle,
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
            ),
        )

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            setIndices.forEachIndexed { tileIdx, idx ->
                val setProgress = playerState.getSetProgress(chapter.id, idx)
                val isDone = setProgress?.done == true
                val bestScore = setProgress?.bestScore ?: 0
                val setNumber = idx + 1
                SetTileCard(
                    modifier = Modifier.weight(1f),
                    setNumber = setNumber,
                    isDone = isDone,
                    bestScore = bestScore,
                    onClick = { onSetClick(idx) },
                    index = tileIdx,
                )
            }
        }
    }
}

// ── Set Tile ──────────────────────────────────────────────────────────────────

@Composable
private fun SetTileCard(
    modifier: Modifier = Modifier,
    setNumber: Int,
    isDone: Boolean,
    bestScore: Int,
    onClick: () -> Unit,
    index: Int = 0,
) {
    val theme = LocalAppTheme.current

    // Staggered slide from right
    val tileAlpha  = remember { Animatable(0f) }
    val tileOffset = remember { Animatable(40f) }
    LaunchedEffect(Unit) {
        delay((index * 60).toLong())
        tileAlpha.animateTo(1f, tween(280))
        tileOffset.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = tween(120),
        label = "tileScale",
    )

    val bg = if (isDone) DoneGreenBg else theme.colors.bgCard
    val borderColor = if (isDone) DoneGreen else theme.colors.bgSecondary

    Box(
        modifier = modifier
            .graphicsLayer { scaleX = scale; scaleY = scale; alpha = tileAlpha.value; translationX = tileOffset.value }
            .shadow(2.dp, RoundedCornerShape(18.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.06f))
            .clip(RoundedCornerShape(18.dp))
            .background(bg)
            .border(2.5.dp, borderColor, RoundedCornerShape(18.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick,
            )
            .padding(top = 18.dp, start = 14.dp, end = 14.dp, bottom = 18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (isDone) "\u2705" else "\u25B6\uFE0F",
                fontSize = 28.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Set $setNumber",
                style = KidsTextStyles.bodyPrimary.copy(
                    color = theme.colors.textPrimary,
                ),
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "10 questions",
                style = KidsTextStyles.microLabel.copy(
                    color = theme.colors.textSecond,
                ),
            )
            if (isDone) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Best: $bestScore%",
                    style = KidsTextStyles.microLabel.copy(
                        color = DoneGreen,
                    ),
                )
            }
        }
    }
}








// ── Loading Screen ────────────────────────────────────────────────────────────

@Composable
private fun LoadingScreen() {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "📚",
                fontSize = 64.sp,
            )
            
            Text(
                text = "Loading chapter...",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        }
    }
}

// ── Error Screen ──────────────────────────────────────────────────────────────

@Composable
private fun ErrorScreen(
    message: String,
    onRetry: () -> Unit,
    onBack: () -> Unit,
) {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(
                text = "😕",
                fontSize = 80.sp,
            )
            
            Text(
                text = "Oops!",
                style = KidsTextStyles.heroName.copy(color = theme.colors.textPrimary),
            )
            
            Text(
                text = message,
                style = KidsTextStyles.bodySecondary.copy(
                    color = theme.colors.textSecond,
                    textAlign = TextAlign.Center
                ),
            )
            
            Spacer(Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Back button
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .background(theme.colors.bgSecondary)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onBack
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Go Back",
                        style = KidsTextStyles.buttonPrimary.copy(color = theme.colors.textPrimary),
                    )
                }
                
                // Retry button
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .background(theme.colors.accentPrimary)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onRetry
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Try Again",
                        style = KidsTextStyles.buttonPrimary.copy(color = Color.White),
                    )
                }
            }
        }
    }
}
