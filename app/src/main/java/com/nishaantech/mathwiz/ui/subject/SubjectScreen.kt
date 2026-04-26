package com.nishaantech.mathwiz.ui.subject

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.home.HomeViewModel
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import kotlinx.coroutines.delay

// Subject metadata: icon + accent color per subject name
private val subjectMeta = mapOf(
    "Mathematics"           to Pair("🔢", Color(0xFF6C35DE)),
    "English Grammar"       to Pair("📝", Color(0xFF10B981)),
    "General Knowledge"     to Pair("🌍", Color(0xFF0EA5E9)),
    "Environmental Studies" to Pair("🌱", Color(0xFF059669)),
    "Hindi Grammar"         to Pair("🇮🇳", Color(0xFFFF6B35)),
    "Computer"              to Pair("💻", Color(0xFF8B5CF6)),
)

@Composable
fun SubjectScreen(
    subjectName: String,
    onChapterClick: (String) -> Unit,
    onBack: () -> Unit,
    onPracticeClick: (subjectName: String) -> Unit = {},
    viewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp
        )
    ),
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()

    val decodedSubject = subjectName.replace("|", "/")
    val chapters = viewModel.chapters.filter { it.subject == decodedSubject }
    val (subjectIcon, accentColor) = subjectMeta[decodedSubject] ?: Pair("📚", theme.colors.accentPrimary)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(theme.colors.bgHero)
                .padding(start = 16.dp, end = 16.dp, top = 52.dp, bottom = 20.dp),
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(theme.colors.btnText.copy(alpha = 0.2f))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onBack,
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = "‹ Back",
                            style = TextStyle(
                                fontFamily = NunitoFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                color = theme.colors.btnText,
                            ),
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(text = subjectIcon, fontSize = 36.sp)
                    Column {
                        Text(
                            text = decodedSubject,
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = 26.sp,
                                color = theme.colors.btnText,
                            ),
                        )
                        Text(
                            text = "${chapters.size} chapters",
                            style = TextStyle(
                                fontFamily = NunitoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = theme.colors.btnText.copy(alpha = 0.8f),
                            ),
                        )
                    }
                }
            }
        }

        // Chapter list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // AI Practice card at the top
            item {
                AIPracticeCard(
                    subjectName = decodedSubject,
                    accentColor = accentColor,
                    onPracticeClick = onPracticeClick,
                )
            }
            itemsIndexed(chapters) { index, chapter ->
                ChapterCard(
                    chapter = chapter,
                    playerState = playerState,
                    accentColor = accentColor,
                    onChapterClick = onChapterClick,
                    index = index,
                )
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
private fun AIPracticeCard(
    subjectName: String,
    accentColor: Color,
    onPracticeClick: (String) -> Unit,
) {
    val theme = LocalAppTheme.current
    val interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(20.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.2f))
            .clip(RoundedCornerShape(20.dp))
            .background(
                androidx.compose.ui.graphics.Brush.horizontalGradient(
                    listOf(theme.colors.accentPrimary, theme.colors.accentPrimary.copy(alpha = 0.75f))
                )
            )
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.foundation.LocalIndication.current,
                onClick = { onPracticeClick(subjectName) },
            )
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text("🤖", fontSize = 34.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "AI Practice Mode",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = theme.colors.btnText),
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "Unlimited Grade 2 questions • 3 difficulty levels",
                    style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = theme.colors.btnText.copy(alpha = 0.85f)),
                )
            }
            Text(
                text = "›",
                style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 26.sp, color = theme.colors.btnText),
            )
        }
    }
}

@Composable
private fun ChapterCard(
    chapter: Chapter,
    playerState: PlayerState,
    accentColor: Color,
    onChapterClick: (String) -> Unit,
    index: Int,
) {
    val theme = LocalAppTheme.current
    val setsCompleted = playerState.chapterProgress[chapter.id]?.count { it.done } ?: 0
    val totalSets = chapter.sets.size.coerceAtLeast(1)
    val isWeak = playerState.chapterAccuracy[chapter.id]?.isWeakTopic == true
    val accuracy = playerState.chapterAccuracy[chapter.id]?.accuracyPercentage

    val cardAlpha = remember { Animatable(0f) }
    val cardOffset = remember { Animatable(40f) }
    LaunchedEffect(Unit) {
        delay((index * 70).toLong())
        cardAlpha.animateTo(1f, tween(280))
        cardOffset.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(120),
        label = "scale",
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { scaleX = scale; scaleY = scale; alpha = cardAlpha.value; translationY = cardOffset.value }
            .shadow(3.dp, RoundedCornerShape(18.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(18.dp))
            .background(theme.colors.bgCard)
            .border(
                width = if (setsCompleted > 0) 2.dp else 1.dp,
                color = if (setsCompleted > 0) theme.colors.accentPrimary.copy(alpha = 0.5f) else theme.colors.bgSecondary,
                shape = RoundedCornerShape(18.dp),
            )
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = { onChapterClick(chapter.id) },
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(theme.colors.accentPrimary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = chapter.icon, fontSize = 28.sp)
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = chapter.name,
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 16.sp,
                            color = theme.colors.textPrimary,
                        ),
                    )
                    if (isWeak) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFFEF4444).copy(alpha = 0.12f))
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                        ) {
                            Text(
                                text = "⚠️ ${accuracy}%",
                                style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFEF4444)),
                            )
                        }
                    }
                }
                Spacer(Modifier.height(2.dp))
                Text(
                    text = chapter.subtitle,
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = theme.colors.textSecond,
                    ),
                )
                Spacer(Modifier.height(6.dp))
                // Stars
                Text(
                    text = "★".repeat(setsCompleted) + "☆".repeat((totalSets - setsCompleted).coerceAtLeast(0)),
                    style = TextStyle(fontSize = 13.sp, letterSpacing = 2.sp, color = Color(0xFFF59E0B)),
                )
                if (setsCompleted > 0) {
                    Spacer(Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(theme.colors.bgSecondary),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(setsCompleted.toFloat() / totalSets)
                                .height(4.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (isWeak) Color(0xFFEF4444) else theme.colors.accentPrimary),
                        )
                    }
                }
            }

            // Arrow
            Text(
                text = "›",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 24.sp,
                    color = theme.colors.textSecond,
                ),
            )
        }
    }
}
