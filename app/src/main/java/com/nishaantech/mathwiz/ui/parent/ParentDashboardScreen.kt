package com.nishaantech.mathwiz.ui.parent

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.SubjectColors
import kotlinx.coroutines.delay

/**
 * Parent Dashboard Screen
 * 
 * Shows comprehensive analytics for parents:
 * - Overall performance stats
 * - Subject-wise breakdown
 * - Weak areas identification
 * - Progress tracking
 * - Time spent (future)
 * - Recommendations
 */
@Composable
fun ParentDashboardScreen(
    onBackClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()
    var showResetDialog by remember { mutableStateOf(false) }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    "Reset Progress?",
                    style = KidsTextStyles.buttonPrimary.copy(color = theme.colors.textPrimary),
                )
            },
            text = {
                Text(
                    "This will erase all quiz scores, XP, and badges. This cannot be undone.",
                    style = KidsTextStyles.bodySecondary.copy(color = theme.colors.textSecond),
                )
            },
            confirmButton = {
                TextButton(onClick = { playerVm.resetProgress(); showResetDialog = false }) {
                    Text(
                        "Reset",
                        style = KidsTextStyles.bodyPrimary.copy(color = Color(0xFFEF4444)),
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(
                        "Cancel",
                        style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary),
                    )
                }
            },
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
    ) {
        // Sticky header
        ParentDashboardHeader(
            playerName = playerState.playerName,
            onBackClick = onBackClick,
        )

        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(20.dp))

            // Overall Performance Summary
            OverallPerformanceCard(playerState)

            Spacer(Modifier.height(16.dp))

            // Weak Areas Alert (if any)
            val weakTopics = playerState.getWeakTopics()
            if (weakTopics.isNotEmpty()) {
                WeakAreasCard(weakTopics)
                Spacer(Modifier.height(16.dp))
            }

            // Subject-wise Performance
            SubjectPerformanceSection(playerState)

            Spacer(Modifier.height(16.dp))

            // Learning Insights
            LearningInsightsCard(playerState)

            Spacer(Modifier.height(16.dp))

            // Reset All Progress
            ResetProgressCard(onResetClick = { showResetDialog = true })

            Spacer(Modifier.height(32.dp))
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun ParentDashboardHeader(
    playerName: String,
    onBackClick: () -> Unit,
) {
    val theme = LocalAppTheme.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(theme.colors.bgHero)
            .padding(horizontal = 20.dp, vertical = 20.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            // Title (centered, no back button)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Parent Dashboard",
                    style = KidsTextStyles.screenTitle.copy(color = Color.White),
                )
                Text(
                    text = "${playerName.ifBlank { "Child" }}'s Progress",
                    style = KidsTextStyles.microLabel.copy(color = Color.White.copy(alpha = 0.85f)),
                )
            }
        }
    }
}

// ── Overall Performance Card ──────────────────────────────────────────────────

@Composable
private fun OverallPerformanceCard(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    val cardAlpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        cardAlpha.animateTo(1f, tween(400))
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = cardAlpha.value }
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(20.dp))
            .padding(20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("📊", fontSize = 24.sp)
            Text(
                text = "Overall Performance",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        }

        Spacer(Modifier.height(16.dp))

        // Stats grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            StatBox(
                icon = "📚",
                value = playerState.totalSets,
                label = "Sets\nCompleted",
                color = theme.colors.accentPrimary,
                modifier = Modifier.weight(1f),
            )
            StatBox(
                icon = "✅",
                value = playerState.totalCorrect,
                label = "Correct\nAnswers",
                color = Color(0xFF22C55E),
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            StatBox(
                icon = "❓",
                value = playerState.totalQuestions,
                label = "Total\nQuestions",
                color = Color(0xFF3B82F6),
                modifier = Modifier.weight(1f),
            )
            StatBox(
                icon = "🎯",
                value = playerState.overallPct,
                label = "Accuracy\nRate",
                color = Color(0xFFF59E0B),
                suffix = "%",
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.height(16.dp))

        // XP and Level
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            StatBox(
                icon = "⭐",
                value = playerState.totalXp,
                label = "Total XP",
                color = Color(0xFFEAB308),
                modifier = Modifier.weight(1f),
            )
            StatBox(
                icon = "🚀",
                value = playerState.level,
                label = "Level",
                color = Color(0xFF8B5CF6),
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun StatBox(
    icon: String,
    value: Int,
    label: String,
    color: Color,
    modifier: Modifier = Modifier,
    suffix: String = "",
) {
    val theme = LocalAppTheme.current
    val animatedValue by animateIntAsState(
        targetValue = value,
        animationSpec = tween(800, easing = FastOutSlowInEasing),
        label = "stat_$label",
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(theme.colors.bgSecondary)
            .border(1.5.dp, theme.colors.border, RoundedCornerShape(16.dp))
            .padding(vertical = 16.dp, horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(icon, fontSize = 28.sp)
        Text(
            text = "$animatedValue$suffix",
            style = KidsTextStyles.cardTitle.copy(color = color),
        )
        Text(
            text = label,
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
                textAlign = TextAlign.Center,
            ),
        )
    }
}

// ── Weak Areas Card ───────────────────────────────────────────────────────────

@Composable
private fun WeakAreasCard(weakTopics: List<Pair<String, Int>>) {
    val theme = LocalAppTheme.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFFEF3C7))
            .border(2.dp, Color(0xFFF59E0B), RoundedCornerShape(20.dp))
            .padding(20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("⚠️", fontSize = 24.sp)
            Text(
                text = "Needs Practice",
                style = KidsTextStyles.sectionTitle.copy(color = Color(0xFFD97706)),
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "These topics need more attention:",
            style = KidsTextStyles.bodySecondary.copy(color = Color(0xFF92400E)),
        )

        Spacer(Modifier.height(12.dp))

        weakTopics.take(5).forEach { (chapterId, accuracy) ->
            WeakTopicRow(chapterId, accuracy)
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun WeakTopicRow(chapterId: String, accuracy: Int) {
    val theme = LocalAppTheme.current
    val context = androidx.compose.ui.platform.LocalContext.current
    
    // ✅ FIX #37: Get chapter name dynamically from QuizRepository instead of hardcoded mapping
    // This ensures chapter names always match the JSON source of truth
    var chapterDisplayName by remember { mutableStateOf(chapterId) }
    
    LaunchedEffect(chapterId) {
        try {
            // Get all chapters from repository
            val quizRepository = com.nishaantech.mathwiz.data.QuizRepository(context)
            val allChapters = quizRepository.getAllChapters()
            
            // Find the chapter with matching ID
            val chapter = allChapters.find { it.id == chapterId }
            if (chapter != null) {
                chapterDisplayName = chapter.name
            } else {
                // Fallback if chapter not found
                chapterDisplayName = getChapterDisplayNameFallback(chapterId)
            }
        } catch (e: Exception) {
            // Fallback to hardcoded mapping if repository lookup fails
            com.nishaantech.mathwiz.util.Logger.warning("WeakTopicRow", "Failed to load chapter name for $chapterId: ${e.message}")
            chapterDisplayName = getChapterDisplayNameFallback(chapterId)
        }
    }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Chapter name - use bodySecondary for consistency, but truncate if needed
        Text(
            text = chapterDisplayName,
            style = KidsTextStyles.bodySecondary.copy(color = Color(0xFF78350F)),
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        
        // Accuracy percentage - use microLabel for secondary info
        Text(
            text = "$accuracy%",
            style = KidsTextStyles.microLabel.copy(
                color = Color(0xFFD97706),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        )
    }
}

/**
 * ✅ FIX #37: Fallback mapping for chapter names
 * Used when QuizRepository lookup fails or for performance optimization
 * This is the single source of truth for chapter name mappings
 */
private fun getChapterDisplayNameFallback(chapterId: String): String {
    return when (chapterId) {
        // Math chapters
        "num" -> "Numbers up to 1000"
        "add" -> "Addition"
        "sub" -> "Subtraction"
        "mul" -> "Multiplication"
        "div" -> "Division"
        "frac" -> "Fractions"
        "len" -> "Length"
        "wgt" -> "Weight and Capacity"
        "time" -> "Time"
        "money" -> "Money"
        "shapes" -> "Shapes and Patterns"
        
        // English chapters (all 13 chapters)
        "eng_sentences" -> "Sentences"
        "eng_nouns" -> "Nouns"
        "eng_articles" -> "Articles"
        "eng_pronouns" -> "Pronouns"
        "eng_adjectives" -> "Adjectives"
        "eng_verbs" -> "Verbs"
        "eng_adverbs" -> "Adverbs"
        "eng_prepositions" -> "Prepositions"
        "eng_conjunctions" -> "Conjunctions"
        "eng_punctuations" -> "Punctuations"
        "eng_vocabulary" -> "Vocabulary"
        "eng_composition" -> "Composition"
        "eng_comprehension" -> "Comprehension"
        
        // Computer chapters
        "comp_ch01" -> "Introduction to Computers"
        "comp_ch02" -> "Computer Hardware"
        "comp_ch03" -> "Computer Software"
        "comp_ch04" -> "Operating Systems"
        "comp_ch05" -> "Networks & Internet"
        
        // Environmental Studies chapters
        "evs_about_me" -> "About Me"
        "evs_my_family" -> "My Family"
        "evs_fun_with_family" -> "Fun With The Family"
        "evs_growing_up" -> "Growing Up"
        "evs_body_works" -> "How Our Body Works"
        "evs_food_we_eat" -> "Food We Eat"
        "evs_need_water" -> "We All Need Water"
        "evs_houses" -> "Houses We Live In"
        
        // General Knowledge chapters
        "gk_ch1" -> "I Love My India"
        "gk_ch2" -> "Famous Indian Monuments"
        "gk_ch3" -> "Independence Day"
        "gk_ch4" -> "Something Missing"
        "gk_ch5" -> "Good Neighbours"
        "gk_ch6" -> "Guess My Name"
        "gk_ch7" -> "Land Animals"
        "gk_ch8" -> "Plants That Help Us"
        "gk_ch9" -> "A Bright Smile"
        "gk_ch10" -> "I Love My Bicycle"
        "gk_ch11" -> "Good Habits"
        "gk_ch12" -> "Superfoods"
        "gk_ch13" -> "Water Animals"
        "gk_ch14" -> "Being Happy"
        "gk_ch15" -> "Animated Movies"
        
        // Hindi chapters
        "hindi_varna" -> "वर्णमाला (Varnamala)"
        "hindi_shabd" -> "शब्द (Shabd)"
        "hindi_vakya" -> "वाक्य (Vakya)"
        "hindi_naming_words" -> "नाम बाले शब्द (Naming Words)"
        "hindi_gender" -> "लड़का-लड़की (Gender)"
        "hindi_singular_plural" -> "एक-अनेक (Singular-Plural)"
        
        // Logical Reasoning chapters
        "lr_ch01" -> "Patterns and Sequences"
        "lr_ch02" -> "Analogies"
        "lr_ch03" -> "Classification"
        "lr_ch04" -> "Coding-Decoding"
        "lr_ch05" -> "Direction Sense"
        "lr_ch06" -> "Series Completion"
        "lr_ch07" -> "Simple Reasoning"
        "lr_ch08" -> "Blood Relations"
        "lr_ch09" -> "Puzzles"
        
        // Fallback
        else -> chapterId
    }
}

// ── Subject Performance Section ───────────────────────────────────────────────

@Composable
private fun SubjectPerformanceSection(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("📖", fontSize = 20.sp)
            Text(
                text = "Subject-wise Performance",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        }

        // Get all subjects with their performance
        val subjectPerformance = getSubjectPerformance(playerState)

        subjectPerformance.forEach { (subject, stats) ->
            SubjectPerformanceCard(subject, stats)
        }
    }
}

data class SubjectStats(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val accuracy: Int,
    val chaptersAttempted: Int,
    val weakChapters: List<String>,
)

@Composable
private fun getSubjectPerformance(playerState: PlayerState): Map<String, SubjectStats> {
    val subjectMap = mutableMapOf<String, SubjectStats>()

    // Group chapters by subject
    playerState.chapterAccuracy.forEach { (chapterId, accuracy) ->
        val subject = when {
            chapterId.startsWith("math_") -> "Mathematics"
            chapterId.startsWith("eng_") -> "English Grammar"
            chapterId.startsWith("hindi_") -> "Hindi Grammar"
            chapterId.startsWith("comp_") -> "Computer"
            chapterId.startsWith("evs_") -> "Environmental Studies"
            chapterId.startsWith("gk_") -> "General Knowledge"
            chapterId.startsWith("lr_") -> "Logical Reasoning"
            else -> "Other"
        }

        val current = subjectMap[subject] ?: SubjectStats(0, 0, 0, 0, emptyList())
        val weakChapters = if (accuracy.isWeakTopic) {
            current.weakChapters + chapterId
        } else {
            current.weakChapters
        }

        subjectMap[subject] = SubjectStats(
            totalQuestions = current.totalQuestions + accuracy.totalQuestions,
            correctAnswers = current.correctAnswers + accuracy.totalCorrect,
            accuracy = if (current.totalQuestions + accuracy.totalQuestions > 0) {
                ((current.correctAnswers + accuracy.totalCorrect) * 100) /
                        (current.totalQuestions + accuracy.totalQuestions)
            } else 0,
            chaptersAttempted = current.chaptersAttempted + 1,
            weakChapters = weakChapters,
        )
    }

    return subjectMap
}

@Composable
private fun SubjectPerformanceCard(subject: String, stats: SubjectStats) {
    val theme = LocalAppTheme.current
    val subjectMeta = SubjectColors.byName[subject]
    val icon = subjectMeta?.icon ?: "📚"
    val color = subjectMeta?.color ?: theme.colors.accentPrimary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        // Subject header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(icon, fontSize = 28.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subject,
                    style = KidsTextStyles.cardTitle.copy(color = theme.colors.textPrimary),
                )
                Text(
                    text = "${stats.chaptersAttempted} chapters attempted",
                    style = KidsTextStyles.microLabel.copy(color = theme.colors.textSecond),
                )
            }
            // Accuracy badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(color.copy(alpha = 0.15f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            ) {
                Text(
                    text = "${stats.accuracy}%",
                    style = KidsTextStyles.cardTitle.copy(color = color),
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Stats row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            MiniStatBox(
                label = "Questions",
                value = "${stats.totalQuestions}",
                modifier = Modifier.weight(1f),
            )
            MiniStatBox(
                label = "Correct",
                value = "${stats.correctAnswers}",
                modifier = Modifier.weight(1f),
            )
            MiniStatBox(
                label = "Weak",
                value = "${stats.weakChapters.size}",
                modifier = Modifier.weight(1f),
            )
        }

        // Weak chapters alert
        if (stats.weakChapters.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFFEF3C7))
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("⚠️", fontSize = 16.sp)
                Text(
                    text = "${stats.weakChapters.size} chapter${if (stats.weakChapters.size > 1) "s" else ""} need${if (stats.weakChapters.size == 1) "s" else ""} practice",
                    style = KidsTextStyles.microLabel.copy(color = Color(0xFF92400E)),
                )
            }
        }
    }
}

@Composable
private fun MiniStatBox(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(theme.colors.bgSecondary)
            .padding(vertical = 8.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = value,
            style = KidsTextStyles.caption.copy(color = theme.colors.textPrimary),
        )
        Text(
            text = label,
            style = KidsTextStyles.microLabel.copy(color = theme.colors.textSecond),
        )
    }
}

// ── Learning Insights Card ────────────────────────────────────────────────────

@Composable
private fun LearningInsightsCard(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(20.dp))
            .padding(20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("💡", fontSize = 24.sp)
            Text(
                text = "Learning Insights",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        }

        Spacer(Modifier.height(16.dp))

        // Insights
        InsightRow(
            icon = "🔥",
            title = "Current Streak",
            value = "${playerState.streak} days",
            subtitle = "Longest: ${playerState.longestStreak} days",
        )

        Spacer(Modifier.height(12.dp))

        InsightRow(
            icon = "🏆",
            title = "Badges Earned",
            value = "${playerState.unlockedBadges.size}",
            subtitle = "Keep learning to unlock more!",
        )

        Spacer(Modifier.height(12.dp))

        InsightRow(
            icon = "📈",
            title = "Progress Level",
            value = "Level ${playerState.level}",
            subtitle = "${playerState.totalXp} XP earned",
        )
    }
}

@Composable
private fun InsightRow(
    icon: String,
    title: String,
    value: String,
    subtitle: String,
) {
    val theme = LocalAppTheme.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(theme.colors.bgSecondary)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(icon, fontSize = 32.sp)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = KidsTextStyles.microLabel.copy(color = theme.colors.textSecond),
            )
            Text(
                text = value,
                style = KidsTextStyles.cardTitle.copy(color = theme.colors.textPrimary),
            )
            Text(
                text = subtitle,
                style = KidsTextStyles.microLabel.copy(color = theme.colors.textSecond),
            )
        }
    }
}

// ── Reset Progress Card ───────────────────────────────────────────────────────

@Composable
private fun ResetProgressCard(onResetClick: () -> Unit) {
    val theme = LocalAppTheme.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFFEE2E2))
            .border(2.dp, Color(0xFFEF4444), RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onResetClick,
            )
            .padding(20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("🗑️", fontSize = 28.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Reset All Progress",
                    style = KidsTextStyles.sectionTitle.copy(color = Color(0xFFDC2626)),
                )
                Text(
                    text = "Clear all scores, XP, and badges",
                    style = KidsTextStyles.microLabel.copy(color = Color(0xFF991B1B)),
                )
            }
            Text(
                text = "›",
                style = KidsTextStyles.buttonPrimary.copy(color = Color(0xFFDC2626)),
            )
        }
    }
}
