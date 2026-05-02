package com.nishaantech.mathwiz.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.R

// ═══════════════════════════════════════════════════════════════════════════════
// FONT FAMILIES
// ═══════════════════════════════════════════════════════════════════════════════

// Display font — Baloo 2
// Playful, rounded, high x-height. Perfect for headings and display text.
// Supports: Normal, Medium, SemiBold, Bold, ExtraBold
val FredokaOneFontFamily = FontFamily(
    Font(R.font.baloo2_regular,   FontWeight.Normal),
    Font(R.font.baloo2_medium,    FontWeight.Medium),
    Font(R.font.baloo2_semibold,  FontWeight.SemiBold),
    Font(R.font.baloo2_bold,      FontWeight.Bold),
    Font(R.font.baloo2_extrabold, FontWeight.ExtraBold),
)

// Body font — Quicksand
// Geometric, rounded, excellent readability for early readers.
// Supports: Normal, Medium, SemiBold, Bold
// NOTE: Quicksand has NO ExtraBold or Black weight.
//       Both are mapped to Bold to prevent Android font synthesis artifacts.
val NunitoFontFamily = FontFamily(
    Font(R.font.quicksand_regular,  FontWeight.Normal),
    Font(R.font.quicksand_medium,   FontWeight.Medium),
    Font(R.font.quicksand_semibold, FontWeight.SemiBold),
    Font(R.font.quicksand_bold,     FontWeight.Bold),
    Font(R.font.quicksand_bold,     FontWeight.ExtraBold), // maps to Bold — no synthesis
    Font(R.font.quicksand_bold,     FontWeight.Black),     // maps to Bold — no synthesis
)

// ═══════════════════════════════════════════════════════════════════════════════
// KIDS TEXT STYLES
// Single source of truth for every text style in the app.
// Target audience: children aged 3–8 years.
//
// Usage in screens:
//   style = KidsTextStyles.questionText
//   style = KidsTextStyles.optionText
//   style = KidsTextStyles.bodySecondary
//
// Rules:
//   - Baloo 2 (FredokaOneFontFamily) for all display, heading, number, button text
//   - Quicksand (NunitoFontFamily) for all body, label, caption, supporting text
//   - Never use FontWeight.ExtraBold or Black with NunitoFontFamily in screens
//   - Never use fontSize below 13sp for any user-facing text
//   - Always set lineHeight on text that can wrap
// ═══════════════════════════════════════════════════════════════════════════════

object KidsTextStyles {

    // ── DISPLAY — Baloo 2 ─────────────────────────────────────────────────────

    /** Home header player name: "Hi Arjun! 👋" */
    val heroName = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.HERO_LARGE.sp,   // 34sp
        lineHeight = LineHeight.HERO_LARGE.sp,  // 44sp
    )

    /** Result screen message: "Outstanding!", "Great job!" */
    val resultMessage = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.HERO.sp,         // 30sp
        lineHeight = LineHeight.HERO.sp,        // 40sp
        textAlign  = TextAlign.Center,
    )

    /** Quiz question text — primary reading content */
    val questionText = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.SCREEN_TITLE.sp, // 28sp
        lineHeight = LineHeight.SCREEN_TITLE.sp,// 38sp
        textAlign  = TextAlign.Center,
    )

    /** Page / screen title: "📊 My Progress", "🎯 Daily Challenge" */
    val screenTitle = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.SCREEN_TITLE.sp, // 28sp
        lineHeight = LineHeight.SCREEN_TITLE.sp,// 38sp
    )

    /** Stat / score values: "42", "87%" */
    val statValue = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.STAT_VALUE.sp,   // 26sp
        lineHeight = LineHeight.STAT_VALUE.sp,  // 36sp
    )

    /** Section heading: "MIXED SUBJECTS", scoreboard title */
    val sectionTitle = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.SECTION_TITLE.sp,// 24sp
        lineHeight = LineHeight.SECTION_TITLE.sp,// 34sp
    )

    /** Quiz answer option buttons */
    val optionText = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.CARD_TITLE.sp,   // 22sp
        lineHeight = LineHeight.CARD_TITLE.sp,  // 32sp
    )

    /** Subject / chapter name on cards */
    val cardTitle = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.CARD_TITLE.sp,   // 22sp
        lineHeight = LineHeight.CARD_TITLE.sp,  // 32sp
    )

    /** Primary button text: "Start Challenge 🚀", "Next Question →" */
    val buttonPrimary = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.SUBHEADER.sp,    // 20sp
        lineHeight = LineHeight.SUBHEADER.sp,   // 30sp
    )

    /** Secondary button / outlined button text */
    val buttonSecondary = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_LARGE.sp,   // 18sp
        lineHeight = LineHeight.BODY_LARGE.sp,  // 28sp
    )

    /** Quiz top bar: "Set 1", score pill */
    val quizTopBar = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_LARGE.sp,   // 18sp
        lineHeight = LineHeight.BODY_LARGE.sp,  // 28sp
    )

    /** Badge name, small card heading */
    val badgeName = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_LARGE.sp,   // 18sp
        lineHeight = LineHeight.BODY_LARGE.sp,  // 28sp
    )

    /** Streak count number: "7" */
    val streakCount = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.CARD_TITLE.sp,   // 22sp
        lineHeight = LineHeight.CARD_TITLE.sp,  // 32sp
    )

    /** Timer arc countdown number */
    val timerNumber = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.BODY_LARGE.sp,   // 18sp
        lineHeight = LineHeight.BODY_LARGE.sp,  // 28sp
    )

    // ── BODY — Quicksand ──────────────────────────────────────────────────────

    /** Primary body text — readable by early readers */
    val bodyPrimary = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.BODY_LARGE.sp,   // 18sp
        lineHeight = LineHeight.BODY_LARGE.sp,  // 28sp
    )

    /** Standard body / chip text */
    val bodySecondary = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY.sp,         // 16sp
        lineHeight = LineHeight.BODY.sp,        // 24sp
    )

    /** Chip / pill label: "⭐ 240 XP", "Lv 3" */
    val chipText = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.BODY.sp,         // 16sp
        lineHeight = LineHeight.BODY.sp,        // 24sp
    )

    /** Card subtitle: "3 chapters  •  12 sets" */
    val cardSubtitle = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** Welcome / greeting subtitle: "Welcome back, sweetie!" */
    val greeting = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** All-caps section label: "SUBJECTS", "MY SCOREBOARD" */
    val sectionLabel = TextStyle(
        fontFamily    = NunitoFontFamily,
        fontWeight    = FontWeight.Bold,
        fontSize      = FontSizes.BODY.sp,      // 16sp
        lineHeight    = LineHeight.BODY.sp,     // 24sp
        letterSpacing = LetterSpacing.CAPS_LABEL.sp,
    )

    /** Quiz subtitle: "Question 3 of 10" */
    val quizSubtitle = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = FontSizes.BODY.sp,         // 16sp
        lineHeight = LineHeight.BODY.sp,        // 24sp
    )

    /** Streak motivational label: "Play today to start your streak!" */
    val streakLabel = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** Progress row subtitle: "2/4 sets · avg 85%" */
    val progressSubtitle = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** Caption / metadata — minimum readable size */
    val caption = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.CAPTION.sp,      // 14sp
        lineHeight = LineHeight.CAPTION.sp,     // 22sp
    )

    /** Day-dot labels: M T W T F S S */
    val dayDotLabel = TextStyle(
        fontFamily    = NunitoFontFamily,
        fontWeight    = FontWeight.Bold,
        fontSize      = FontSizes.CAPTION.sp,   // 14sp
        lineHeight    = LineHeight.CAPTION.sp,  // 22sp
        letterSpacing = LetterSpacing.NORMAL.sp,
    )

    /** Micro label — decorative only, never primary content */
    val microLabel = TextStyle(
        fontFamily    = NunitoFontFamily,
        fontWeight    = FontWeight.Bold,
        fontSize      = FontSizes.MICRO.sp,     // 13sp
        lineHeight    = LineHeight.MICRO.sp,    // 20sp
        letterSpacing = LetterSpacing.CAPS_BADGE.sp,
    )

    /** Badge category label: "BADGE UNLOCKED" */
    val badgeCategory = TextStyle(
        fontFamily    = NunitoFontFamily,
        fontWeight    = FontWeight.Bold,
        fontSize      = FontSizes.MICRO.sp,     // 13sp
        lineHeight    = LineHeight.MICRO.sp,    // 20sp
        letterSpacing = LetterSpacing.CAPS_BADGE.sp,
    )

    /** Badge description text */
    val badgeDescription = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** Fine print / legal text (parental consent, required markers) */
    val finePrint = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.BODY_SMALL.sp,   // 15sp
        lineHeight = LineHeight.BODY_SMALL.sp,  // 23sp
    )

    /** Theme chip label */
    val themeChipLabel = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.CAPTION.sp,      // 14sp
        lineHeight = LineHeight.CAPTION.sp,     // 22sp
        textAlign  = TextAlign.Center,
    )

    /** Score tile label below the number */
    val scoreTileLabel = TextStyle(
        fontFamily = NunitoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = FontSizes.CAPTION.sp,      // 14sp
        lineHeight = LineHeight.CAPTION.sp,     // 22sp
        textAlign  = TextAlign.Center,
    )
}

// ═══════════════════════════════════════════════════════════════════════════════
// MATERIAL TYPOGRAPHY — used by MathWizThemeProvider
// Aligned with KidsTextStyles above.
// ═══════════════════════════════════════════════════════════════════════════════

val MathWizTypography = Typography(
    displayLarge   = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Bold,     fontSize = 48.sp, lineHeight = 58.sp),
    displayMedium  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Bold,     fontSize = 40.sp, lineHeight = 50.sp),
    displaySmall   = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Bold,     fontSize = 34.sp, lineHeight = 44.sp),
    headlineLarge  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 30.sp, lineHeight = 40.sp),
    headlineMedium = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 28.sp, lineHeight = 38.sp),
    headlineSmall  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 24.sp, lineHeight = 34.sp),
    titleLarge     = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 32.sp),
    titleMedium    = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, lineHeight = 30.sp),
    titleSmall     = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 28.sp),
    bodyLarge      = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.Bold,     fontSize = 18.sp, lineHeight = 28.sp),
    bodyMedium     = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 24.sp),
    bodySmall      = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 23.sp),
    labelLarge     = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.Bold,     fontSize = 16.sp, lineHeight = 24.sp),
    labelMedium    = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.Bold,     fontSize = 14.sp, lineHeight = 22.sp),
    labelSmall     = TextStyle(fontFamily = NunitoFontFamily,     fontWeight = FontWeight.SemiBold, fontSize = 13.sp, lineHeight = 20.sp),
)
