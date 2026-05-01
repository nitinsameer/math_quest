package com.nishaantech.mathwiz.ui.theme

// ═══════════════════════════════════════════════════════════════════════════════
// CENTRALIZED CONSTANTS FOR HARDCODED VALUES
// ═══════════════════════════════════════════════════════════════════════════════

// SCORE THRESHOLDS
object ScoreThresholds {
    const val EXCELLENT = 90          // 3 stars, celebration emoji
    const val GOOD = 70               // Great job message
    const val ACCEPTABLE = 60         // 2 stars
    const val FAIR = 50               // Good effort, play sound, complete daily challenge
    const val POOR = 30               // 1 star
    const val WEAK_TOPIC = 60         // Topics below 60% accuracy are weak
}

// ANIMATION DURATIONS (milliseconds)
object AnimationDurations {
    const val BADGE_DISPLAY = 3200L   // How long badge toast shows
    const val BADGE_HIDE = 200L       // Delay before hiding badge
    const val SLIDE_IN = 380          // Slide in animation
    const val SLIDE_OUT = 280         // Slide out animation
    const val FADE_IN = 220           // Fade in animation
    const val FADE_OUT = 150          // Fade out animation
    const val QUESTION_DISPLAY = 500  // Question appears
    const val ANSWER_FEEDBACK = 1000  // Answer feedback shows
    const val NEXT_QUESTION = 1500    // Delay before next question
    const val CARD_ENTRANCE = 300     // Card slide up entrance
    const val STAGGER_DELAY = 100     // Stagger delay between items
    const val STAGGER_DELAY_SMALL = 50 // Small stagger delay
    const val STAGGER_DELAY_MEDIUM = 70 // Medium stagger delay
    const val STAGGER_DELAY_LARGE = 80  // Large stagger delay
    const val PULSE_ANIMATION = 600   // Pulse animation duration
    const val INFINITE_ANIMATION = 900 // Infinite animation duration
}

// ANIMATION DELAYS (milliseconds)
object AnimationDelays {
    const val HEADER_ENTRANCE = 0L
    const val STREAK_CARD = 100L
    const val DAILY_CHALLENGE_CARD = 100L
    const val SCOREBOARD_CARD = 0L
    const val BADGE_PREVIEW = 200L
    const val WEAK_TOPICS = 0L
    const val CHAPTER_SHELF = 0L
    const val STAGGER_ITEM_1 = 0L
    const val STAGGER_ITEM_2 = 60L
    const val STAGGER_ITEM_3 = 120L
    const val STAGGER_ITEM_4 = 180L
}

// WEAK TOPICS CONFIGURATION
object WeakTopicsConfig {
    const val ACCURACY_THRESHOLD = 60  // Below 60% is weak
    const val ITEMS_TO_SHOW = 3        // Show top 3 weak topics
}

// STREAK CONFIGURATION
object StreakConfig {
    const val MILESTONE_3_DAYS = 3
    const val MILESTONE_7_DAYS = 7
    const val MILESTONE_14_DAYS = 14
    const val MILESTONE_30_DAYS = 30
}

// HINT CONFIGURATION
object HintConfig {
    const val MAX_HINTS = 3
    const val HINT_LABEL_FORMAT = "Hint %d/3"
}

// EMOJI SIZES (sp)
object EmojiSizes {
    const val LARGE = 80              // Result screen emoji
    const val XLARGE = 40             // Badge icon
    const val MEDIUM = 32             // Subject icon, AI icon
    const val SMALL = 28              // Trophy, various icons
    const val XSMALL = 24             // Timer, small icons
    const val TINY = 20               // Streak icon, small decorations
}

// PADDING & SPACING (dp)
object Spacing {
    const val EXTRA_SMALL = 2
    const val SMALL = 4
    const val MEDIUM = 6
    const val LARGE = 8
    const val EXTRA_LARGE = 10
    const val HUGE = 12
    const val MASSIVE = 14
    const val GIANT = 16
    const val COLOSSAL = 20
    const val EXTREME = 24
    const val ULTRA = 32
}

// CORNER RADIUS (dp)
object CornerRadius {
    const val SMALL = 10
    const val MEDIUM = 12
    const val LARGE = 14
    const val EXTRA_LARGE = 16
    const val HUGE = 20
    const val MASSIVE = 22
    const val GIANT = 24
    const val CIRCLE = 30
}

// SHADOW ELEVATION (dp)
object Elevation {
    const val SMALL = 2
    const val MEDIUM = 3
    const val LARGE = 4
    const val EXTRA_LARGE = 6
    const val HUGE = 8
    const val MASSIVE = 12
}

// BORDER WIDTH (dp)
object BorderWidth {
    const val THIN = 1
    const val MEDIUM = 1.5f
    const val THICK = 2
    const val EXTRA_THICK = 3
}

// OPACITY/ALPHA VALUES
object Opacity {
    const val DISABLED = 0.35f
    const val SECONDARY = 0.4f
    const val TERTIARY = 0.5f
    const val SEMI_TRANSPARENT = 0.6f
    const val MOSTLY_OPAQUE = 0.85f
    const val FULL = 1f
}

// SCALE VALUES
object ScaleValues {
    const val PRESSED = 0.97f
    const val HOVER = 1.05f
    const val PULSE_MIN = 1f
    const val PULSE_MAX = 1.08f
    const val PULSE_LARGE = 1.1f
}

// ROTATION VALUES (degrees)
object RotationValues {
    const val FLAME_MIN = -6f
    const val FLAME_MAX = 6f
}

// TRANSLATION VALUES (dp)
object TranslationValues {
    const val SMALL = 20
    const val MEDIUM = 40
    const val LARGE = 60
}

// LETTER SPACING (sp)
object LetterSpacing {
    const val NORMAL = 0f
    const val SMALL = 0.3f
    const val MEDIUM = 0.5f
    const val LARGE = 1.5f
    const val EXTRA_LARGE = 2f
}

// LINE HEIGHT (sp)
object LineHeight {
    const val COMPACT = 18
    const val NORMAL = 20
    const val COMFORTABLE = 24
    const val SPACIOUS = 28
    const val EXTRA_SPACIOUS = 32
    const val HUGE = 36
    const val MASSIVE = 40
    const val GIANT = 48
}

// BUTTON HEIGHTS (dp)
object ButtonHeights {
    const val SMALL = 40
    const val MEDIUM = 44
    const val LARGE = 54
    const val EXTRA_LARGE = 56
}

// INPUT FIELD HEIGHTS (dp)
object InputHeights {
    const val SMALL = 44
    const val MEDIUM = 50
    const val LARGE = 56
}

// ICON SIZES (dp)
object IconSizes {
    const val SMALL = 20
    const val MEDIUM = 22
    const val LARGE = 24
    const val EXTRA_LARGE = 26
    const val HUGE = 28
    const val MASSIVE = 30
    const val GIANT = 32
    const val COLOSSAL = 34
    const val EXTREME = 36
}

// CARD SIZES (dp)
object CardSizes {
    const val ICON_CONTAINER = 44
    const val ICON_CONTAINER_LARGE = 56
    const val STAT_CARD_HEIGHT = 100
}

// PLACEHOLDER OPACITY
object PlaceholderOpacity {
    const val LOW = 0.35f
    const val MEDIUM = 0.5f
    const val HIGH = 0.6f
}

// FOCUS STATES
object FocusStates {
    const val FOCUSED_CONTAINER_ALPHA = 0.12f
    const val UNFOCUSED_CONTAINER_ALPHA = 0.08f
    const val UNFOCUSED_BORDER_ALPHA = 0.25f
}

// ANIMATION EASING
object AnimationEasing {
    // Use FastOutSlowInEasing for standard animations
    // Use Spring for bouncy animations
    // Use Linear for continuous animations
}

// QUIZ CONFIGURATION
object QuizConfig {
    const val QUESTIONS_PER_SET = 10
    const val DIFFICULTY_LEVELS = 3
}

// DAILY CHALLENGE CONFIGURATION
object DailyChallengeConfig {
    const val COMPLETION_SCORE_THRESHOLD = 50
    const val BONUS_XP_3_DAY = 10
    const val BONUS_XP_7_DAY = 20
    const val BONUS_XP_14_DAY = 30
    const val BONUS_XP_30_DAY = 50
}

// PROGRESS TRACKING
object ProgressConfig {
    const val WEAK_TOPIC_THRESHOLD = 60
}

// FONT SIZES (sp)
object FontSizes {
    const val FONT_SIZE_SMALL = 12
    const val FONT_SIZE_LABEL = 14
    const val FONT_SIZE_SECTION_HEADER = 16
    const val FONT_SIZE_DIFFICULTY_LABEL = 13
    const val FONT_SIZE_QUESTION = 15
    const val FONT_SIZE_CARD_TAGLINE = 12
    const val FONT_SIZE_SET_NAME = 14
}
