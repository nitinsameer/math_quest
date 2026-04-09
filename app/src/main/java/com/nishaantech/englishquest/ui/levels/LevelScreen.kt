package com.nishaantech.englishquest.ui.levels

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.model.Level
import com.nishaantech.englishquest.ui.theme.CoinGold
import com.nishaantech.englishquest.ui.theme.EnglishQuestTheme
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.OrangeFun
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark

private val zigzagOffsets: List<Dp> = listOf(
    (-70).dp, 70.dp, (-70).dp, 70.dp, 0.dp
)

@Composable
fun LevelScreen(
    worldId: String,
    onLevelClick: (levelIndex: Int) -> Unit,
    onBack: () -> Unit,
    viewModel: LevelViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(worldId) { viewModel.load(worldId) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0A1628), Color(0xFF0D2748), Color(0xFF1565C0))
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {

            LevelTopBar(
                worldEmoji = uiState.world?.emoji ?: "🏝️",
                worldName  = uiState.world?.name  ?: "",
                onBack     = onBack
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                uiState.levels.forEachIndexed { idx, level ->
                    val xOffset = zigzagOffsets.getOrElse(idx) { 0.dp }

                    LevelNode(
                        level   = level,
                        xOffset = xOffset,
                        onClick = { if (level.isUnlocked) onLevelClick(level.index) }
                    )

                    if (idx < uiState.levels.lastIndex) {
                        LevelConnector(
                            fromOffset  = xOffset,
                            toOffset    = zigzagOffsets.getOrElse(idx + 1) { 0.dp },
                            isCompleted = level.starsEarned > 0
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun LevelTopBar(worldEmoji: String, worldName: String, onBack: () -> Unit) {
    val backCd = stringResource(R.string.cd_back)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, start = 12.dp, end = 20.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.18f))
                .border(1.5.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                .semantics {
                    contentDescription = backCd
                    role = Role.Button
                }
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = backCd,
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(text = worldEmoji, fontSize = 30.sp)

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = worldName,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

@Composable
private fun LevelNode(level: Level, xOffset: Dp, onClick: () -> Unit) {
    val cd = stringResource(
        R.string.cd_level_node,
        level.title,
        if (level.isUnlocked) stringResource(R.string.cd_level_unlocked) else stringResource(R.string.cd_level_locked),
        stringResource(R.string.cd_stars_earned, level.starsEarned)
    )
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.4f,
        animationSpec = tween(durationMillis = 420, delayMillis = level.index * 90),
        label = "nodeScale_${level.index}"
    )
    LaunchedEffect(Unit) { visible = true }

    val isCompleted  = level.starsEarned > 0
    val isUnlocked   = level.isUnlocked

    val nodeGradient = when {
        isCompleted -> Brush.linearGradient(listOf(GrassGreen, Color(0xFF43A047)))
        isUnlocked  -> Brush.linearGradient(listOf(SunshineYellow, OrangeFun))
        else        -> Brush.linearGradient(listOf(Color(0xFF37474F), Color(0xFF546E7A)))
    }

    val ringColor = when {
        isCompleted -> GrassGreen
        isUnlocked  -> SunshineYellow
        else        -> Color.White.copy(alpha = 0.2f)
    }

    val labelColor = if (isUnlocked) Color.White else Color.White.copy(alpha = 0.4f)
    val nodeSize   = 92.dp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .offset(x = xOffset)
            .scale(scale)
    ) {
        // Stars above node
        StarsRow(stars = level.starsEarned)

        Spacer(modifier = Modifier.height(6.dp))

        // Outer ring (glow effect)
        Box(
            modifier = Modifier
                .size(nodeSize + 10.dp)
                .clip(CircleShape)
                .background(ringColor.copy(alpha = 0.22f))
                .border(2.5.dp, ringColor.copy(alpha = 0.55f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            // Inner node
            Box(
                modifier = Modifier
                    .size(nodeSize)
                    .clip(CircleShape)
                    .background(nodeGradient)
                    .semantics {
                        contentDescription = cd
                        role = Role.Button
                    }
                    .clickable(enabled = isUnlocked, onClick = onClick),
                contentAlignment = Alignment.Center
            ) {
                when {
                    !isUnlocked -> Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = stringResource(R.string.cd_level_locked),
                        tint = Color.White,
                        modifier = Modifier.size(34.dp)
                    )
                    isCompleted -> Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = stringResource(R.string.cd_stars_earned, level.starsEarned),
                        tint = Color.White,
                        modifier = Modifier.size(38.dp)
                    )
                    else -> Text(
                        text = "${level.index + 1}",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextDark
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = level.title,
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = labelColor
        )
        Text(
            text = level.subtitle,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = labelColor.copy(alpha = 0.75f),
            textAlign = TextAlign.Center,
            modifier = Modifier.width(130.dp)
        )
    }
}

@Composable
private fun StarsRow(stars: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(3) { i ->
            Text(
                text = if (i < stars) "⭐" else "☆",
                fontSize = 20.sp,
                color = if (i < stars) CoinGold else Color.White.copy(alpha = 0.28f)
            )
        }
    }
}

@Composable
private fun LevelConnector(fromOffset: Dp, toOffset: Dp, isCompleted: Boolean) {
    val dotColor = if (isCompleted)
        GrassGreen.copy(alpha = 0.9f)
    else
        Color.White.copy(alpha = 0.3f)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.offset(x = (fromOffset + toOffset) / 2),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        repeat(5) {
            Box(
                modifier = Modifier
                    .size(width = 8.dp, height = 8.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun LevelScreenPreview() {
    EnglishQuestTheme {
        LevelScreen(worldId = "name-island", onLevelClick = {}, onBack = {})
    }
}
