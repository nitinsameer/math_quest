package com.nishaantech.englishquest.ui.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.model.MiniGame
import com.nishaantech.englishquest.model.WorldData
import com.nishaantech.englishquest.ui.gameplay.games.BattleQuizGame
import com.nishaantech.englishquest.ui.gameplay.games.MatchPairsGame
import com.nishaantech.englishquest.ui.gameplay.games.SentenceBuilderGame
import com.nishaantech.englishquest.ui.gameplay.games.TapChooseGame
import com.nishaantech.englishquest.ui.gameplay.games.WordRunnerGame
import com.nishaantech.englishquest.ui.theme.CoinGold
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark

private val BgGradient = listOf(Color(0xFF0A1628), Color(0xFF0D2748), Color(0xFF1565C0))

@Composable
fun GameplayScreen(
    worldId: String,
    levelIndex: Int,
    onResult: (stars: Int) -> Unit,
    onBack: () -> Unit,
    viewModel: GameplayViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val world   = remember(worldId) { WorldData.findById(worldId) }

    LaunchedEffect(worldId, levelIndex) {
        viewModel.load(worldId, levelIndex)
    }

    LaunchedEffect(uiState.phase) {
        if (uiState.phase == GamePhase.DONE) {
            onResult(uiState.starsEarned)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(BgGradient))
    ) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {

            GameTopBar(
                worldEmoji = world?.emoji ?: "🌍",
                worldName  = world?.name  ?: "",
                levelIndex = levelIndex,
                onBack     = onBack
            )

            // Dispatch to the appropriate game composable.
            // Each game manages its own internal state and calls onComplete(stars) when done.
            if (uiState.errorMessage != null) {
                GameplayError(message = uiState.errorMessage, onBack = onBack)
            } else when (val game = uiState.miniGame) {
                is MiniGame.TapChoose      -> TapChooseGame(game)      { viewModel.finishGame(it) }
                is MiniGame.SentenceBuilder-> SentenceBuilderGame(game) { viewModel.finishGame(it) }
                is MiniGame.WordRunner     -> WordRunnerGame(game)      { viewModel.finishGame(it) }
                is MiniGame.BattleQuiz     -> BattleQuizGame(game)      { viewModel.finishGame(it) }
                is MiniGame.MatchPairs     -> MatchPairsGame(game)      { viewModel.finishGame(it) }
                null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.loading), color = Color.White, fontSize = 18.sp)
                }
            }
        }
    }
}

@Composable
private fun GameplayError(message: String?, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text("⚠️", fontSize = 54.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = message ?: "Something went wrong.",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(18.dp))
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SunshineYellow, contentColor = TextDark)
        ) {
            Text("Back", fontWeight = FontWeight.ExtraBold)
        }
    }
}

// ── Shared top bar ────────────────────────────────────────────────────────────

@Composable
fun GameTopBar(
    worldEmoji: String,
    worldName: String,
    levelIndex: Int,
    onBack: () -> Unit
) {
    val backCd = stringResource(R.string.cd_back)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, start = 12.dp, end = 16.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back button
        Box(
            modifier = Modifier
                .size(52.dp)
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
                modifier = Modifier.size(26.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text       = stringResource(R.string.level_title, levelIndex + 1),
            fontSize   = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White,
            modifier   = Modifier.weight(1f)
        )

        // World badge
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(CoinGold.copy(alpha = 0.22f))
                .border(1.dp, CoinGold.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                .padding(horizontal = 12.dp, vertical = 7.dp)
        ) {
            Text(
                text       = "$worldEmoji $worldName",
                fontSize   = 14.sp,
                fontWeight = FontWeight.Bold,
                color      = Color.White
            )
        }
    }
}
