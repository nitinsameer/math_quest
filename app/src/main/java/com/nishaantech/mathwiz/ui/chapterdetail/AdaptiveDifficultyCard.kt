package com.nishaantech.mathwiz.ui.chapterdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.data.AdaptiveDifficultyManager
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily

private val WeakRed     = Color(0xFFEF4444)
private val ImprovingYellow = Color(0xFFF59E0B)
private val GoodGreen   = Color(0xFF22C55E)
private val MasteredPurple = Color(0xFF6C35DE)

/**
 * Shows accuracy tracking, weak area status, and recommended level for a chapter.
 * Only visible after the player has attempted at least one set.
 *
 * Rules:
 *  accuracy < 60%  → ⚠️ Weak — shown in red
 *  60% ≤ acc ≤ 70% → 📈 Improving — shown in yellow
 *  accuracy > 70%  → ✅ Removed from weak list — shown in green
 *  accuracy > 85%  → 🌟 Mastered
 */
@Composable
fun AdaptiveDifficultyCard(
    playerState: PlayerState,
    chapterId: String,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    val accuracy = playerState.chapterAccuracy[chapterId]

    // Only show after first attempt
    if (accuracy == null || accuracy.totalQuestions == 0) return

    val pct = accuracy.accuracyPercentage
    val isWeak = accuracy.isWeakTopic
    val hasImproved = accuracy.shouldBeRemovedFromWeak

    val (statusIcon, statusText, statusColor) = when {
        pct < 60  -> Triple("⚠️", "Weak area — practice to reach 70%", WeakRed)
        pct <= 70 -> Triple("📈", "Improving — keep going!", ImprovingYellow)
        pct <= 85 -> Triple("✅", "Good progress — removed from weak list", GoodGreen)
        else      -> Triple("🌟", "Mastered!", MasteredPurple)
    }

    val accentColor = Color(AdaptiveDifficultyManager.getAccuracyColor(pct))

    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(18.dp), spotColor = accentColor.copy(alpha = 0.12f))
            .clip(RoundedCornerShape(18.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
            .padding(16.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

            // ── Header row ────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("📊", fontSize = 18.sp)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Your Performance",
                    modifier = Modifier.weight(1f),
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 16.sp, color = theme.colors.textPrimary),
                )
                // Accuracy pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(accentColor.copy(alpha = 0.15f))
                        .padding(horizontal = 12.dp, vertical = 5.dp),
                ) {
                    Text(
                        text = "$pct%",
                        style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 15.sp, color = accentColor),
                    )
                }
            }

            // ── Stats row ─────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                StatChip(label = "Correct", value = "${accuracy.totalCorrect}/${accuracy.totalQuestions}", color = GoodGreen)
                StatChip(label = "Last Score", value = "${accuracy.lastScore}%", color = accentColor)
                StatChip(label = "Attempts", value = "${accuracy.totalAttempts}", color = theme.colors.accentPrimary)
            }

            // ── Progress bar ──────────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(theme.colors.bgSecondary),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth((pct / 100f).coerceIn(0f, 1f))
                            .height(6.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(accentColor),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("0%", style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 9.sp, color = theme.colors.textSecond))
                    Text("60% weak", style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 9.sp, color = WeakRed.copy(alpha = 0.7f)))
                    Text("70% ok", style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 9.sp, color = ImprovingYellow.copy(alpha = 0.7f)))
                    Text("100%", style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 9.sp, color = theme.colors.textSecond))
                }
            }

            // ── Status banner ─────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(statusColor.copy(alpha = 0.1f))
                    .border(1.dp, statusColor.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(statusIcon, fontSize = 16.sp)
                    Text(
                        text = statusText,
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = statusColor,
                        ),
                    )
                }
            }
        }
    }
}

@Composable
private fun StatChip(label: String, value: String, color: Color) {
    val theme = LocalAppTheme.current
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = color),
        )
        Text(
            text = label,
            style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = theme.colors.textSecond),
        )
    }
}
