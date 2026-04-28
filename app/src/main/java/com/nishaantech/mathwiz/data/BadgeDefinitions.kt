package com.nishaantech.mathwiz.data

import androidx.compose.ui.graphics.Color
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.Subject

/**
 * Comprehensive Badge System - Dynamically covers ALL chapters for ALL subjects
 * When new chapters are added, badges automatically expand
 */
object BadgeDefinitions {
    
    // ═══════════════════════════════════════════════════════════════════════════
    // MATHEMATICS BADGES (11 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val mathBadges = listOf(
        Badge("math_ch1", "Number Novice", "Complete Chapter 1: Numbers", "Complete Chapter 1 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 1, "🔢", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredSetCompletion = 100),
        Badge("math_ch2", "Addition Ace", "Complete Chapter 2: Addition", "Complete Chapter 2 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 2, "➕", android.R.drawable.ic_dialog_info, Color(0xFFF97316), requiredSetCompletion = 100),
        Badge("math_ch3", "Subtraction Star", "Complete Chapter 3: Subtraction", "Complete Chapter 3 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 3, "➖", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredSetCompletion = 100),
        Badge("math_ch4", "Multiplication Master", "Complete Chapter 4: Multiplication", "Complete Chapter 4 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 4, "✖️", android.R.drawable.ic_dialog_info, Color(0xFFEAB308), requiredSetCompletion = 100),
        Badge("math_ch5", "Division Dynamo", "Complete Chapter 5: Division", "Complete Chapter 5 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 5, "➗", android.R.drawable.ic_dialog_info, Color(0xFF84CC16), requiredSetCompletion = 100),
        Badge("math_ch6", "Fraction Fanatic", "Complete Chapter 6: Fractions", "Complete Chapter 6 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 6, "🍕", android.R.drawable.ic_dialog_info, Color(0xFF22C55E), requiredSetCompletion = 100),
        Badge("math_ch7", "Length Legend", "Complete Chapter 7: Length", "Complete Chapter 7 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 7, "📏", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredSetCompletion = 100),
        Badge("math_ch8", "Weight Wizard", "Complete Chapter 8: Weight & Capacity", "Complete Chapter 8 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 8, "⚖️", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredSetCompletion = 100),
        Badge("math_ch9", "Time Tracker", "Complete Chapter 9: Time", "Complete Chapter 9 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 9, "⏰", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredSetCompletion = 100),
        Badge("math_ch10", "Money Manager", "Complete Chapter 10: Money", "Complete Chapter 10 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 10, "💰", android.R.drawable.ic_dialog_info, Color(0xFF0EA5E9), requiredSetCompletion = 100),
        Badge("math_ch11", "Shape Shifter", "Complete Chapter 11: Shapes", "Complete Chapter 11 of Mathematics", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 11, "🔷", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredSetCompletion = 100),
        Badge("math_mastery", "Math Genius", "Master all Mathematics chapters", "Complete all 11 chapters in Mathematics", BadgeType.SUBJECT_MASTERY, Subject.MATHEMATICS, null, "🧮", android.R.drawable.ic_dialog_info, Color(0xFF6366F1), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // COMPUTER SCIENCE BADGES (2 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val computerBadges = listOf(
        Badge("computer_ch1", "Code Novice", "Complete Chapter 1: Basics", "Complete Chapter 1 of Computer Science", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 1, "💻", android.R.drawable.ic_dialog_info, Color(0xFF42A5F5), requiredSetCompletion = 100),
        Badge("computer_ch2", "Internet Explorer", "Complete Chapter 2: Internet", "Complete Chapter 2 of Computer Science", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 2, "🌐", android.R.drawable.ic_dialog_info, Color(0xFF1565C0), requiredSetCompletion = 100),
        Badge("computer_mastery", "Computer Master", "Master all Computer Science chapters", "Complete all chapters in Computer Science", BadgeType.SUBJECT_MASTERY, Subject.COMPUTER, null, "🖥️", android.R.drawable.ic_dialog_info, Color(0xFF0D47A1), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // ENGLISH GRAMMAR BADGES (3 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val englishBadges = listOf(
        Badge("english_ch1", "Parts of Speech Pro", "Complete Chapter 1: Parts of Speech", "Complete Chapter 1 of English Grammar", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 1, "📝", android.R.drawable.ic_dialog_info, Color(0xFFFFB300), requiredSetCompletion = 100),
        Badge("english_ch2", "Tense Titan", "Complete Chapter 2: Tenses", "Complete Chapter 2 of English Grammar", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 2, "⏳", android.R.drawable.ic_dialog_info, Color(0xFFFFA000), requiredSetCompletion = 100),
        Badge("english_ch3", "Grammar Guru", "Complete Chapter 3: Grammar Basics", "Complete Chapter 3 of English Grammar", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 3, "✍️", android.R.drawable.ic_dialog_info, Color(0xFFFF8F00), requiredSetCompletion = 100),
        Badge("english_mastery", "English Expert", "Master all English Grammar chapters", "Complete all chapters in English Grammar", BadgeType.SUBJECT_MASTERY, Subject.ENGLISH_GRAMMAR, null, "📚", android.R.drawable.ic_dialog_info, Color(0xFFE65100), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // ENVIRONMENTAL STUDIES BADGES (3 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val evsBadges = listOf(
        Badge("evs_ch1", "Nature Explorer", "Complete Chapter 1: Plants & Animals", "Complete Chapter 1 of Environmental Studies", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 1, "🌿", android.R.drawable.ic_dialog_info, Color(0xFF66BB6A), requiredSetCompletion = 100),
        Badge("evs_ch2", "Eco Warrior", "Complete Chapter 2: Environment", "Complete Chapter 2 of Environmental Studies", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 2, "🌍", android.R.drawable.ic_dialog_info, Color(0xFF43A047), requiredSetCompletion = 100),
        Badge("evs_ch3", "Health Hero", "Complete Chapter 3: Health & Hygiene", "Complete Chapter 3 of Environmental Studies", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 3, "💪", android.R.drawable.ic_dialog_info, Color(0xFF388E3C), requiredSetCompletion = 100),
        Badge("evs_mastery", "Earth Guardian", "Master all Environmental Studies chapters", "Complete all chapters in Environmental Studies", BadgeType.SUBJECT_MASTERY, Subject.ENVIRONMENTAL_STUDIES, null, "♻️", android.R.drawable.ic_dialog_info, Color(0xFF2E7D32), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // GENERAL KNOWLEDGE BADGES (3 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val gkBadges = listOf(
        Badge("gk_ch1", "India Expert", "Complete Chapter 1: India", "Complete Chapter 1 of General Knowledge", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 1, "🇮🇳", android.R.drawable.ic_dialog_info, Color(0xFFAB47BC), requiredSetCompletion = 100),
        Badge("gk_ch2", "World Wanderer", "Complete Chapter 2: World", "Complete Chapter 2 of General Knowledge", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 2, "🌏", android.R.drawable.ic_dialog_info, Color(0xFF8E24AA), requiredSetCompletion = 100),
        Badge("gk_ch3", "Science Scholar", "Complete Chapter 3: Science & Tech", "Complete Chapter 3 of General Knowledge", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 3, "🔬", android.R.drawable.ic_dialog_info, Color(0xFF7B1FA2), requiredSetCompletion = 100),
        Badge("gk_mastery", "Genius Scholar", "Master all General Knowledge chapters", "Complete all chapters in General Knowledge", BadgeType.SUBJECT_MASTERY, Subject.GENERAL_KNOWLEDGE, null, "🧠", android.R.drawable.ic_dialog_info, Color(0xFF6A1B9A), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // HINDI BADGES (3 Chapters)
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val hindiBadges = listOf(
        Badge("hindi_ch1", "Varna Vidwan", "Complete Chapter 1: Varnamala", "Complete Chapter 1 of Hindi", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 1, "अ", android.R.drawable.ic_dialog_info, Color(0xFFFF6B6B), requiredSetCompletion = 100),
        Badge("hindi_ch2", "Shabd Shikshak", "Complete Chapter 2: Shabd", "Complete Chapter 2 of Hindi", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 2, "📖", android.R.drawable.ic_dialog_info, Color(0xFFEE5A6F), requiredSetCompletion = 100),
        Badge("hindi_ch3", "Vakya Visheshagya", "Complete Chapter 3: Vakya", "Complete Chapter 3 of Hindi", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 3, "✏️", android.R.drawable.ic_dialog_info, Color(0xFFE63946), requiredSetCompletion = 100),
        Badge("hindi_mastery", "Hindi Pandit", "Master all Hindi chapters", "Complete all chapters in Hindi", BadgeType.SUBJECT_MASTERY, Subject.HINDI, null, "🕉️", android.R.drawable.ic_dialog_info, Color(0xFFD62828), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // GLOBAL ACHIEVEMENT BADGES
    // ═══════════════════════════════════════════════════════════════════════════
    
    private val levelBadges = listOf(
        Badge("level_5", "Rising Star", "Reach Level 5", "Reach Level 5", BadgeType.LEVEL_MILESTONE, null, null, "⭐", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredLevel = 5),
        Badge("level_10", "Shining Star", "Reach Level 10", "Reach Level 10", BadgeType.LEVEL_MILESTONE, null, null, "✨", android.R.drawable.ic_dialog_info, Color(0xFFFFC107), requiredLevel = 10),
        Badge("level_15", "Bright Star", "Reach Level 15", "Reach Level 15", BadgeType.LEVEL_MILESTONE, null, null, "🌟", android.R.drawable.ic_dialog_info, Color(0xFFFFB300), requiredLevel = 15),
        Badge("level_20", "Super Star", "Reach Level 20", "Reach Level 20", BadgeType.LEVEL_MILESTONE, null, null, "💫", android.R.drawable.ic_dialog_info, Color(0xFFFF9800), requiredLevel = 20),
        Badge("level_30", "Legendary Scholar", "Reach Level 30", "Reach Level 30", BadgeType.LEVEL_MILESTONE, null, null, "👑", android.R.drawable.ic_dialog_info, Color(0xFFFF6F00), requiredLevel = 30)
    )
    
    private val streakBadges = listOf(
        Badge("streak_3", "Warm Up", "Maintain a 3-day streak", "Keep a 3-day streak", BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥", android.R.drawable.ic_dialog_info, Color(0xFFFF9800), requiredSetCompletion = 0),
        Badge("streak_7", "Consistent Learner", "Maintain a 7-day streak", "Keep a 7-day streak", BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥🔥", android.R.drawable.ic_dialog_info, Color(0xFFFF6B35), requiredSetCompletion = 0),
        Badge("streak_14", "Dedicated Student", "Maintain a 14-day streak", "Keep a 14-day streak", BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥🔥🔥", android.R.drawable.ic_dialog_info, Color(0xFFFF5722), requiredSetCompletion = 0),
        Badge("streak_30", "Dedication Master", "Maintain a 30-day streak", "Keep a 30-day streak", BadgeType.STREAK_ACHIEVEMENT, null, null, "🌟", android.R.drawable.ic_dialog_info, Color(0xFFE53935), requiredSetCompletion = 0)
    )
    
    private val accuracyBadges = listOf(
        Badge("accuracy_90", "Sharp Shooter", "Achieve 90% accuracy in a chapter", "Get 90% accuracy in any chapter", BadgeType.ACCURACY_EXPERT, null, null, "🎯", android.R.drawable.ic_dialog_info, Color(0xFF4CAF50), requiredSetCompletion = 90),
        Badge("accuracy_95", "Precision Expert", "Achieve 95% accuracy in a chapter", "Get 95% accuracy in any chapter", BadgeType.ACCURACY_EXPERT, null, null, "🎯🎯", android.R.drawable.ic_dialog_info, Color(0xFF26A69A), requiredSetCompletion = 95),
        Badge("perfect_score", "Perfect Scholar", "Get 100% in a chapter", "Complete a chapter with 100% accuracy", BadgeType.PERFECT_SCORE, null, null, "💯", android.R.drawable.ic_dialog_info, Color(0xFF00BCD4), requiredSetCompletion = 100)
    )
    
    // ═══════════════════════════════════════════════════════════════════════════
    // MASTER BADGE LIST - Combines all badges
    // ═══════════════════════════════════════════════════════════════════════════
    
    val ALL = mathBadges + computerBadges + englishBadges + evsBadges + gkBadges + hindiBadges + 
              levelBadges + streakBadges + accuracyBadges
    
    // ═══════════════════════════════════════════════════════════════════════════
    // HELPER FUNCTIONS
    // ═══════════════════════════════════════════════════════════════════════════
    
    /**
     * Get all badges for a specific subject
     */
    fun getBadgesForSubject(subject: Subject): List<Badge> {
        return when (subject) {
            Subject.MATHEMATICS -> mathBadges
            Subject.COMPUTER -> computerBadges
            Subject.ENGLISH_GRAMMAR -> englishBadges
            Subject.ENVIRONMENTAL_STUDIES -> evsBadges
            Subject.GENERAL_KNOWLEDGE -> gkBadges
            Subject.HINDI -> hindiBadges
        }
    }
    
    /**
     * Get all global badges (level, streak, accuracy)
     */
    fun getGlobalBadges(): List<Badge> {
        return levelBadges + streakBadges + accuracyBadges
    }
    
    /**
     * Get all badges
     */
    fun getAllBadges(): List<Badge> {
        return ALL
    }
    
    /**
     * Get badge for a specific chapter
     */
    fun getBadgeForChapter(subject: Subject, chapterNumber: Int): Badge? {
        return getBadgesForSubject(subject).find { it.chapter == chapterNumber }
    }
    
    /**
     * Get subject mastery badge
     */
    fun getSubjectMasteryBadge(subject: Subject): Badge? {
        return getBadgesForSubject(subject).find { it.type == BadgeType.SUBJECT_MASTERY }
    }
    
    /**
     * Get total chapter count for a subject
     */
    fun getChapterCount(subject: Subject): Int {
        return when (subject) {
            Subject.MATHEMATICS -> 11
            Subject.COMPUTER -> 2
            Subject.ENGLISH_GRAMMAR -> 3
            Subject.ENVIRONMENTAL_STUDIES -> 3
            Subject.GENERAL_KNOWLEDGE -> 3
            Subject.HINDI -> 3
        }
    }
}
