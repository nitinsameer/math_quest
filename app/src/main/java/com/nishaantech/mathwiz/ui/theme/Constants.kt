package com.nishaantech.mathwiz.ui.theme

// ═══════════════════════════════════════════════════════════════════════════════
// CENTRALIZED CONSTANTS — single source of truth for every magic number
// Target audience: children aged 3–8 years
// ═══════════════════════════════════════════════════════════════════════════════

// ── FONT SIZES (sp) ───────────────────────────────────────────────────────────
// All sizes are calibrated for early readers aged 3–8.
// Absolute minimum for any user-facing text is 13sp.
// Interactive content (questions, options) starts at 22sp.
object FontSizes {
    // Decorative / metadata — use sparingly, never for primary content
    const val MICRO          = 13   // Badge category labels, day-dot letters
    const val CAPTION        = 14   // Supporting metadata, day labels
    const val BODY_SMALL     = 15   // Card subtitles, taglines, fine print
    const val BODY           = 16   // Standard body, chip text, section labels
    const val BODY_LARGE     = 18   // Primary supporting text, button labels
    const val SUBHEADER      = 20   // Card titles, option text minimum
    const val CARD_TITLE     = 22   // Subject names, quiz option text
    const val SECTION_TITLE  = 24   // Screen section headings, DC page title
    const val SCREEN_TITLE   = 28   // Page titles, quiz question text
    const val HERO           = 30   // Result messages ("Outstanding!")
    const val HERO_LARGE     = 34   // Home header player name
    const val STAT_VALUE     = 26   // Score numbers, stat card values
    const val RESULT_EMOJI   = 80   // Result screen celebration emoji

    // ── Legacy aliases — kept for backward compat with DailyChallengeScreen ──
    // These map old names to the new kids-appropriate values above.
    // Migrate usages to the semantic names above over time.
    const val FONT_SIZE_SMALL            = BODY_SMALL     // was 12 → now 15
    const val FONT_SIZE_LABEL            = BODY           // was 14 → now 16
    const val FONT_SIZE_SECTION_HEADER   = SECTION_TITLE  // was 16 → now 24
    const val FONT_SIZE_DIFFICULTY_LABEL = BODY           // was 13 → now 16
    const val FONT_SIZE_QUESTION         = SCREEN_TITLE   // was 15 → now 28
    const val FONT_SIZE_CARD_TAGLINE     = BODY_SMALL     // was 12 → now 15
    const val FONT_SIZE_SET_NAME         = BODY           // was 14 → now 16
}

// ── LINE HEIGHTS (sp) ─────────────────────────────────────────────────────────
// Line height = font size × 1.4 minimum for early readers.
// Always set lineHeight on any text that can wrap to multiple lines.
object LineHeight {
    const val MICRO          = 20   // for FontSizes.MICRO (13sp)
    const val CAPTION        = 22   // for FontSizes.CAPTION (14sp)
    const val BODY_SMALL     = 23   // for FontSizes.BODY_SMALL (15sp)
    const val BODY           = 24   // for FontSizes.BODY (16sp)
    const val BODY_LARGE     = 28   // for FontSizes.BODY_LARGE (18sp)
    const val SUBHEADER      = 30   // for FontSizes.SUBHEADER (20sp)
    const val CARD_TITLE     = 32   // for FontSizes.CARD_TITLE (22sp)
    const val SECTION_TITLE  = 34   // for FontSizes.SECTION_TITLE (24sp)
    const val SCREEN_TITLE   = 38   // for FontSizes.SCREEN_TITLE (28sp)
    const val HERO           = 40   // for FontSizes.HERO (30sp)
    const val HERO_LARGE     = 44   // for FontSizes.HERO_LARGE (34sp)
    const val STAT_VALUE     = 36   // for FontSizes.STAT_VALUE (26sp)
}

// ── LETTER SPACING (sp) ───────────────────────────────────────────────────────
object LetterSpacing {
    const val NONE         = 0f
    const val TIGHT        = 0.1f
    const val NORMAL       = 0.3f
    const val WIDE         = 0.5f
    const val CAPS_LABEL   = 1.5f   // All-caps section labels (SUBJECTS, DAILY, etc.)
    const val CAPS_BADGE   = 1.0f   // Badge category label
}

// ── EMOJI SIZES (sp) ──────────────────────────────────────────────────────────
object EmojiSizes {
    const val RESULT_HERO  = 80   // Result screen celebration emoji
    const val BADGE_ICON   = 40   // Badge toast icon
    const val SUBJECT_ICON = 32   // Subject card icon
    const val CARD_ICON    = 28   // General card icon
    const val INLINE       = 24   // Inline with text
    const val SMALL        = 20   // Nav bar, small decorations
    const val TINY         = 16   // Chip icons, micro decorations
    const val MEDIUM       = 32   // kept for legacy usage in DailyChallengeScreen
    const val LARGE        = 80   // kept for legacy usage
    const val XLARGE       = 40   // kept for legacy usage
    const val XSMALL       = 24   // kept for legacy usage
}

// ── TOUCH TARGETS (dp) ────────────────────────────────────────────────────────
// Kids need larger touch targets than adults.
// Minimum 48dp for any tappable element in a kids app.
object TouchTargets {
    const val MIN      = 48   // Absolute minimum for kids (Material recommends 44dp for adults)
    const val STANDARD = 52   // Standard interactive element
    const val LARGE    = 56   // Primary action buttons
    const val NAV_ITEM = 48   // Bottom nav items
}

// ── BUTTON HEIGHTS (dp) ───────────────────────────────────────────────────────
object ButtonHeights {
    const val SMALL       = 48   // Secondary actions (was 40 — raised to meet touch target)
    const val MEDIUM      = 52   // Standard buttons
    const val LARGE       = 56   // Primary CTA buttons
    const val EXTRA_LARGE = 60   // Hero CTA (onboarding, result screen)
}

// ── AVATAR / IMAGE SIZES (dp) ─────────────────────────────────────────────────
object AvatarSizes {
    const val SMALL  = 56   // Inline avatar
    const val MEDIUM = 70   // Profile hero avatar inner circle
    const val LARGE  = 80   // Profile hero avatar outer ring
    const val XLARGE = 96   // Large profile display
}

// ── PROGRESS BAR HEIGHTS (dp) ────────────────────────────────────────────────
object ProgressBarHeight {
    const val THIN   = 6    // Subject card progress bar (was 5 — raised for visibility)
    const val NORMAL = 8    // Quiz progress bar
    const val THICK  = 10   // Chapter detail progress
}

// ── BOTTOM NAV CLEARANCE (dp) ────────────────────────────────────────────────
// Extra bottom padding so content isn't hidden behind the bottom nav bar.
object BottomNavClearance {
    const val STANDARD = 80
    const val SAFE     = 100
}

// ── CONTENT PADDING (dp) ─────────────────────────────────────────────────────
object ContentPadding {
    const val SCREEN_HORIZONTAL      = 16   // Standard screen edge padding
    const val SCREEN_TOP             = 20   // Standard screen top padding
    const val SECTION_TOP            = 12   // Space before a new section
    const val CARD_INTERNAL          = 16   // Padding inside a card
    const val CARD_INTERNAL_LARGE    = 24   // Padding inside a prominent card
    const val CHIP_HORIZONTAL        = 10   // Chip/pill horizontal padding
    const val CHIP_VERTICAL          = 5    // Chip/pill vertical padding
}

// ── PADDING & SPACING (dp) ───────────────────────────────────────────────────
object Spacing {
    const val EXTRA_SMALL = 2
    const val SMALL       = 4
    const val MEDIUM      = 6
    const val LARGE       = 8
    const val EXTRA_LARGE = 10
    const val HUGE        = 12
    const val MASSIVE     = 14
    const val GIANT       = 16
    const val COLOSSAL    = 20
    const val EXTREME     = 24
    const val ULTRA       = 32
}

// ── CORNER RADIUS (dp) ───────────────────────────────────────────────────────
object CornerRadius {
    const val SMALL       = 10
    const val MEDIUM      = 12
    const val LARGE       = 14
    const val EXTRA_LARGE = 16
    const val HUGE        = 20
    const val MASSIVE     = 22
    const val GIANT       = 24
    const val CIRCLE      = 30
}

// ── SHADOW ELEVATION (dp) ────────────────────────────────────────────────────
object Elevation {
    const val SMALL       = 2
    const val MEDIUM      = 3
    const val LARGE       = 4
    const val EXTRA_LARGE = 6
    const val HUGE        = 8
    const val MASSIVE     = 12
}

// ── BORDER WIDTH (dp) ────────────────────────────────────────────────────────
object BorderWidth {
    const val THIN        = 1
    const val MEDIUM      = 1.5f
    const val THICK       = 2
    const val EXTRA_THICK = 3
}

// ── OPACITY / ALPHA VALUES ────────────────────────────────────────────────────
object Opacity {
    const val DISABLED         = 0.35f
    const val SECONDARY        = 0.4f
    const val TERTIARY         = 0.5f
    const val SEMI_TRANSPARENT = 0.6f
    const val MOSTLY_OPAQUE    = 0.85f
    const val FULL             = 1f
    // Text on colored backgrounds
    const val TEXT_ON_HERO     = 0.85f   // Secondary text on hero gradient
    const val TEXT_SUBTITLE    = 0.75f   // Subtitle text on hero
    const val TEXT_MUTED       = 0.55f   // Muted/hint text
    const val TEXT_FINE_PRINT  = 0.40f   // Fine print, required-field markers
    const val TEXT_PLACEHOLDER = 0.35f   // Input placeholder text
}

// ── SCALE VALUES ─────────────────────────────────────────────────────────────
object ScaleValues {
    const val PRESSED    = 0.97f
    const val HOVER      = 1.05f
    const val PULSE_MIN  = 1f
    const val PULSE_MAX  = 1.08f
    const val PULSE_LARGE = 1.1f
}

// ── ROTATION VALUES (degrees) ────────────────────────────────────────────────
object RotationValues {
    const val FLAME_MIN = -6f
    const val FLAME_MAX = 6f
    const val WOBBLE_MIN = -4f
    const val WOBBLE_MAX = 4f
}

// ── TRANSLATION VALUES (dp) ──────────────────────────────────────────────────
object TranslationValues {
    const val SMALL  = 20
    const val MEDIUM = 40
    const val LARGE  = 60
}

// ── ICON SIZES (dp) ──────────────────────────────────────────────────────────
object IconSizes {
    const val SMALL       = 20
    const val MEDIUM      = 22
    const val LARGE       = 24
    const val EXTRA_LARGE = 26
    const val HUGE        = 28
    const val MASSIVE     = 30
    const val GIANT       = 32
    const val COLOSSAL    = 34
    const val EXTREME     = 36
}

// ── CARD SIZES (dp) ──────────────────────────────────────────────────────────
object CardSizes {
    const val ICON_CONTAINER       = 48   // Subject icon box (was 44 — raised for kids)
    const val ICON_CONTAINER_LARGE = 60   // Large icon box
    const val STAT_CARD_HEIGHT     = 100
    const val SUBJECT_ICON_BOX     = 56   // Subject card icon container
}

// ── INPUT FIELD HEIGHTS (dp) ─────────────────────────────────────────────────
object InputHeights {
    const val SMALL  = 48
    const val MEDIUM = 54
    const val LARGE  = 60
}

// ── PLACEHOLDER OPACITY ──────────────────────────────────────────────────────
object PlaceholderOpacity {
    const val LOW    = 0.35f
    const val MEDIUM = 0.5f
    const val HIGH   = 0.6f
}

// ── FOCUS STATES ─────────────────────────────────────────────────────────────
object FocusStates {
    const val FOCUSED_CONTAINER_ALPHA   = 0.12f
    const val UNFOCUSED_CONTAINER_ALPHA = 0.08f
    const val UNFOCUSED_BORDER_ALPHA    = 0.25f
}

// ── ANIMATION DURATIONS (milliseconds) ───────────────────────────────────────
object AnimationDurations {
    const val BADGE_DISPLAY        = 3200L
    const val BADGE_HIDE           = 200L
    const val SLIDE_IN             = 380
    const val SLIDE_OUT            = 280
    const val FADE_IN              = 220
    const val FADE_OUT             = 150
    const val QUESTION_DISPLAY     = 500
    const val ANSWER_FEEDBACK      = 1000
    const val NEXT_QUESTION        = 1500
    const val CARD_ENTRANCE        = 300
    const val STAGGER_DELAY        = 100
    const val STAGGER_DELAY_SMALL  = 50
    const val STAGGER_DELAY_MEDIUM = 70
    const val STAGGER_DELAY_LARGE  = 80
    const val PULSE_ANIMATION      = 600
    const val INFINITE_ANIMATION   = 900
}

// ── ANIMATION DELAYS (milliseconds) ──────────────────────────────────────────
object AnimationDelays {
    const val HEADER_ENTRANCE      = 0L
    const val STREAK_CARD          = 100L
    const val DAILY_CHALLENGE_CARD = 100L
    const val SCOREBOARD_CARD      = 0L
    const val BADGE_PREVIEW        = 200L
    const val WEAK_TOPICS          = 0L
    const val CHAPTER_SHELF        = 0L
    const val STAGGER_ITEM_1       = 0L
    const val STAGGER_ITEM_2       = 60L
    const val STAGGER_ITEM_3       = 120L
    const val STAGGER_ITEM_4       = 180L
}

// ── SCORE THRESHOLDS ─────────────────────────────────────────────────────────
object ScoreThresholds {
    const val EXCELLENT  = 90
    const val GOOD       = 70
    const val ACCEPTABLE = 60
    const val FAIR       = 50
    const val POOR       = 30
    const val WEAK_TOPIC = 60
}

// ── STREAK CONFIGURATION ─────────────────────────────────────────────────────
object StreakConfig {
    const val MILESTONE_3_DAYS  = 3
    const val MILESTONE_7_DAYS  = 7
    const val MILESTONE_14_DAYS = 14
    const val MILESTONE_30_DAYS = 30
}

// ── HINT CONFIGURATION ───────────────────────────────────────────────────────
object HintConfig {
    const val MAX_HINTS         = 3
    const val HINT_LABEL_FORMAT = "Hint %d/3"
}

// ── WEAK TOPICS CONFIGURATION ────────────────────────────────────────────────
object WeakTopicsConfig {
    const val ACCURACY_THRESHOLD = 60
    const val ITEMS_TO_SHOW      = 3
}

// ── QUIZ CONFIGURATION ───────────────────────────────────────────────────────
object QuizConfig {
    const val QUESTIONS_PER_SET = 10
    const val DIFFICULTY_LEVELS = 3
}

// ── DAILY CHALLENGE CONFIGURATION ────────────────────────────────────────────
object DailyChallengeConfig {
    const val COMPLETION_SCORE_THRESHOLD = 50
    const val BONUS_XP_3_DAY             = 10
    const val BONUS_XP_7_DAY             = 20
    const val BONUS_XP_14_DAY            = 30
    const val BONUS_XP_30_DAY            = 50
}

// ── PROGRESS TRACKING ────────────────────────────────────────────────────────
object ProgressConfig {
    const val WEAK_TOPIC_THRESHOLD = 60
}
