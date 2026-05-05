package com.nishaantech.mathwiz.data

import androidx.compose.ui.graphics.Color
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.Subject

/**
 * Comprehensive Badge System - Complete with 114 badges
 *
 * Badge unlock rules:
 *  - FIRST_STEPS        : Complete 1 set in subject with >0% accuracy (instant gratification!)
 *  - CHAPTER_COMPLETION : requiredMinSets sets done AND requiredAccuracy % accuracy
 *  - SUBJECT_MASTERY    : requiredSetsPercentage % of all chapters completed
 *  - LEVEL_MILESTONE    : requiredLevel reached
 *  - STREAK_ACHIEVEMENT : requiredStreak consecutive days
 *  - ACCURACY_EXPERT    : requiredAccuracy % in any chapter (over requiredMinSets sets)
 *  - PERFECT_SCORE      : 100% accuracy in any chapter (over requiredMinSets sets)
 *
 * Total Badges: 114
 *  - First Steps: 7 (one per subject)
 *  - Chapter Badges: 83 (Math:11, Computer:8, English:13, EVS:21, GK:15, Hindi:6, Reasoning:9)
 *  - Mastery Badges: 7 (one per subject)
 *  - Level Badges: 5
 *  - Streak Badges: 4
 *  - Accuracy Badges: 3
 *  - Daily Challenge Badges: 5
 */
object BadgeDefinitions {

    // ═══════════════════════════════════════════════════════════════════════════
    // FIRST STEPS BADGES - Instant gratification for trying! (7 badges)
    // Unlock: Complete ANY 1 set in the subject with >0% accuracy
    // ═══════════════════════════════════════════════════════════════════════════
    private val firstStepsBadges = listOf(
        Badge("first_math",     "Math Explorer",    "Complete your first Math set",     "Try your first Math quiz!",     BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS,           null, "🎓", android.R.drawable.ic_dialog_info, Color(0xFFFF6B6B), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_computer", "Tech Starter",     "Complete your first Computer set", "Try your first Computer quiz!", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER,              null, "💻", android.R.drawable.ic_dialog_info, Color(0xFF4ECDC4), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_english",  "Word Wizard",      "Complete your first English set",  "Try your first English quiz!",  BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR,       null, "📚", android.R.drawable.ic_dialog_info, Color(0xFFFFBE0B), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_evs",      "Nature Newbie",    "Complete your first EVS set",      "Try your first EVS quiz!",      BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, null, "🌱", android.R.drawable.ic_dialog_info, Color(0xFF95E1D3), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_gk",       "Knowledge Seeker", "Complete your first GK set",       "Try your first GK quiz!",       BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE,     null, "🧠", android.R.drawable.ic_dialog_info, Color(0xFFAA96DA), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_hindi",    "Hindi Hero",       "Complete your first Hindi set",    "Try your first Hindi quiz!",    BadgeType.CHAPTER_COMPLETION, Subject.HINDI,                 null, "🕉️", android.R.drawable.ic_dialog_info, Color(0xFFFCABB6), requiredMinSets = 1, requiredAccuracy = 1),
        Badge("first_reasoning","Logic Learner",    "Complete your first Reasoning set","Try your first Reasoning quiz!",BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING,     null, "🧩", android.R.drawable.ic_dialog_info, Color(0xFFC9ADA7), requiredMinSets = 1, requiredAccuracy = 1)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // MATHEMATICS BADGES (11 chapter + 1 mastery = 12 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val mathBadges = listOf(
        Badge("math_ch1",  "Number Novice",      "Complete Numbers chapter",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 1,  "🔢", android.R.drawable.ic_dialog_info, Color(0xFF6C35DE), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch2",  "Addition Ace",       "Complete Addition chapter",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 2,  "➕", android.R.drawable.ic_dialog_info, Color(0xFF22C55E), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch3",  "Subtraction Star",   "Complete Subtraction chapter",  "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 3,  "➖", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch4",  "Multiplication Pro", "Complete Multiplication chapter","Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 4,  "✖️", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch5",  "Division Expert",    "Complete Division chapter",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 5,  "➗", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch6",  "Fraction Master",    "Complete Fractions chapter",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 6,  "🍕", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch7",  "Length Learner",     "Complete Length chapter",       "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 7,  "📏", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch8",  "Weight Wizard",      "Complete Weight chapter",       "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 8,  "⚖️", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch9",  "Time Tracker",       "Complete Time chapter",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 9,  "🕐", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch10", "Money Manager",      "Complete Money chapter",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 10, "💰", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_ch11", "Shape Scholar",      "Complete Shapes chapter",       "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.MATHEMATICS, 11, "🔷", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("math_mastery", "Math Master",     "Master Mathematics",            "Complete 70% of Math chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.MATHEMATICS, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // COMPUTER BADGES (8 chapter + 1 mastery = 9 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val computerBadges = listOf(
        Badge("comp_ch1", "Computer Basics",    "Complete Intro to Computers",   "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 1, "💻", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch2", "Hardware Hero",      "Complete Parts of Computer",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 2, "🖥️", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch3", "Input Expert",       "Complete Input Devices",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 3, "⌨️", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch4", "Output Ace",         "Complete Output Devices",       "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 4, "🖨️", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch5", "Software Star",      "Complete Software",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 5, "📀", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch6", "Internet Pro",       "Complete Internet",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 6, "🌐", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch7", "Paint Master",       "Complete MS Paint",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 7, "🎨", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_ch8", "Safety Scholar",     "Complete Computer Safety",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.COMPUTER, 8, "🔒", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("comp_mastery", "Tech Master",    "Master Computer",               "Complete 70% of Computer chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.COMPUTER, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // ENGLISH BADGES (13 chapter + 1 mastery = 14 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val englishBadges = listOf(
        Badge("eng_ch1",  "Sentence Builder",   "Complete Sentences",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 1,  "📝", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch2",  "Noun Navigator",     "Complete Nouns",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 2,  "👤", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch3",  "Article Ace",        "Complete Articles",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 3,  "📰", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch4",  "Pronoun Pro",        "Complete Pronouns",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 4,  "👥", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch5",  "Adjective Artist",   "Complete Adjectives",           "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 5,  "🎨", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch6",  "Verb Victor",        "Complete Verbs",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 6,  "⚡", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch7",  "Adverb Expert",      "Complete Adverbs",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 7,  "🚀", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch8",  "Preposition Master", "Complete Prepositions",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 8,  "📍", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch9",  "Conjunction King",   "Complete Conjunctions",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 9,  "🔗", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch10", "Tense Tracker",      "Complete Tenses",               "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 10, "⏰", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch11", "Punctuation Pro",    "Complete Punctuation",          "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 11, "❗", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch12", "Singular-Plural Star","Complete Singular-Plural",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 12, "1️⃣", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_ch13", "Comprehension Champ","Complete Comprehension",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENGLISH_GRAMMAR, 13, "📖", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("eng_mastery", "Grammar Master",  "Master English Grammar",        "Complete 70% of English chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.ENGLISH_GRAMMAR, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // EVS BADGES (21 chapter + 1 mastery = 22 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val evsBadges = listOf(
        Badge("evs_ch1",  "Self Aware",         "Complete About Me",             "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 1,  "👦", android.R.drawable.ic_dialog_info, Color(0xFF059669), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch2",  "Family Friend",      "Complete My Family",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 2,  "👨‍👩‍👧‍👦", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch3",  "Home Helper",        "Complete My Home",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 3,  "🏠", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch4",  "School Star",        "Complete My School",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 4,  "🏫", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch5",  "Food Expert",        "Complete Food",                 "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 5,  "🍎", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch6",  "Water Warrior",      "Complete Water",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 6,  "💧", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch7",  "Air Ambassador",     "Complete Air",                  "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 7,  "💨", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch8",  "Plant Protector",    "Complete Plants",               "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 8,  "🌱", android.R.drawable.ic_dialog_info, Color(0xFF22C55E), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch9",  "Animal Advocate",    "Complete Animals",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 9,  "🐾", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch10", "Bird Buddy",         "Complete Birds",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 10, "🦜", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch11", "Season Sage",        "Complete Seasons",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 11, "🌦️", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch12", "Weather Watcher",    "Complete Weather",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 12, "☀️", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch13", "Transport Tracker",  "Complete Transport",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 13, "🚗", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch14", "Communication Pro",  "Complete Communication",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 14, "📞", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch15", "Festival Fan",       "Complete Festivals",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 15, "🎉", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch16", "Clothing Connoisseur","Complete Clothing",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 16, "👕", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch17", "Shelter Scholar",    "Complete Shelter",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 17, "🏘️", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch18", "Health Hero",        "Complete Health & Hygiene",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 18, "🧼", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch19", "Safety Star",        "Complete Safety",               "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 19, "🦺", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch20", "Earth Enthusiast",   "Complete Earth & Space",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 20, "🌍", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_ch21", "Environment Expert",  "Complete Environment",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.ENVIRONMENTAL_STUDIES, 21, "♻️", android.R.drawable.ic_dialog_info, Color(0xFF22C55E), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("evs_mastery", "EVS Master",      "Master EVS",                    "Complete 70% of EVS chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.ENVIRONMENTAL_STUDIES, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // GK BADGES (15 chapter + 1 mastery = 16 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val gkBadges = listOf(
        Badge("gk_ch1",  "India Lover",         "Complete I Love My India",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 1,  "🇮🇳", android.R.drawable.ic_dialog_info, Color(0xFFFF9933), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch2",  "Monument Master",     "Complete Famous Monuments",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 2,  "🕌", android.R.drawable.ic_dialog_info, Color(0xFFE91E63), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch3",  "Freedom Fighter",     "Complete Independence Day",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 3,  "🎆", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch4",  "Detective",           "Complete Something Missing",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 4,  "🔍", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch5",  "Good Neighbor",       "Complete Good Neighbours",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 5,  "🤝", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch6",  "Riddle Solver",       "Complete Guess My Name",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 6,  "❓", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch7",  "Animal Expert",       "Complete Land Animals",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 7,  "🦁", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch8",  "Plant Pro",           "Complete Plants That Help",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 8,  "🌱", android.R.drawable.ic_dialog_info, Color(0xFF22C55E), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch9",  "Dental Defender",     "Complete A Bright Smile",       "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 9,  "😁", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch10", "Bicycle Boss",        "Complete I Love My Bicycle",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 10, "🚲", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch11", "Habit Hero",          "Complete Good Habits",          "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 11, "⭐", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch12", "Superfood Star",      "Complete Superfoods",           "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 12, "🥗", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch13", "Water Wizard",        "Complete Water Animals",        "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 13, "🐠", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch14", "Happiness Helper",    "Complete Being Happy",          "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 14, "😊", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_ch15", "Movie Master",        "Complete Animated Movies",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.GENERAL_KNOWLEDGE, 15, "🎬", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("gk_mastery", "GK Master",        "Master General Knowledge",      "Complete 70% of GK chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.GENERAL_KNOWLEDGE, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // HINDI BADGES (6 chapter + 1 mastery = 7 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val hindiBadges = listOf(
        Badge("hindi_ch1", "Varna Vidwan",      "Complete Varnamala",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 1, "अ", android.R.drawable.ic_dialog_info, Color(0xFFFF6B35), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_ch2", "Shabd Shikshak",    "Complete Shabd",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 2, "📝", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_ch3", "Vakya Vishesh",     "Complete Vakya",                "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 3, "💬", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_ch4", "Naam Nipun",        "Complete Naming Words",         "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 4, "📛", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_ch5", "Ling Gyani",        "Complete Gender",               "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 5, "👦", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_ch6", "Vachan Vidya",      "Complete Singular-Plural",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.HINDI, 6, "1️⃣", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("hindi_mastery", "Hindi Master",  "Master Hindi",                  "Complete 70% of Hindi chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.HINDI, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // REASONING BADGES (9 chapter + 1 mastery = 10 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val reasoningBadges = listOf(
        Badge("reason_ch1", "Pattern Pro",      "Complete Patterns & Sequences", "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 1, "🔢", android.R.drawable.ic_dialog_info, Color(0xFF8B5CF6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch2", "Analogy Ace",      "Complete Analogies",            "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 2, "🔗", android.R.drawable.ic_dialog_info, Color(0xFF3B82F6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch3", "Classification King","Complete Classification",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 3, "📊", android.R.drawable.ic_dialog_info, Color(0xFF10B981), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch4", "Code Cracker",     "Complete Coding-Decoding",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 4, "🔐", android.R.drawable.ic_dialog_info, Color(0xFFF59E0B), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch5", "Direction Detective","Complete Direction Sense",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 5, "🧭", android.R.drawable.ic_dialog_info, Color(0xFFEC4899), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch6", "Series Solver",    "Complete Series Completion",    "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 6, "🔁", android.R.drawable.ic_dialog_info, Color(0xFF06B6D4), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch7", "Simple Thinker",   "Complete Simple Reasoning",     "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 7, "🧠", android.R.drawable.ic_dialog_info, Color(0xFF14B8A6), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch8", "Relation Expert",  "Complete Blood Relations",      "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 8, "👨‍👩‍👧", android.R.drawable.ic_dialog_info, Color(0xFFFBBF24), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_ch9", "Puzzle Master",    "Complete Puzzles",              "Complete 2 sets with 60%+ accuracy", BadgeType.CHAPTER_COMPLETION, Subject.LOGICAL_REASONING, 9, "🧩", android.R.drawable.ic_dialog_info, Color(0xFFEF4444), requiredMinSets = 2, requiredAccuracy = 60),
        Badge("reason_mastery", "Logic Master", "Master Logical Reasoning",      "Complete 70% of Reasoning chapters with 70%+ accuracy", BadgeType.SUBJECT_MASTERY, Subject.LOGICAL_REASONING, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredSetsPercentage = 70, requiredAccuracy = 70)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // LEVEL MILESTONE BADGES (5 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val levelBadges = listOf(
        Badge("level_5",  "Rising Star",       "Reach Level 5",  "Reach Level 5 (350 XP)",   BadgeType.LEVEL_MILESTONE, null, null, "🏆", android.R.drawable.ic_dialog_info, Color(0xFFFF9800), requiredLevel = 5),
        Badge("level_10", "Dedicated Learner", "Reach Level 10", "Reach Level 10 (1,350 XP)",BadgeType.LEVEL_MILESTONE, null, null, "🎯", android.R.drawable.ic_dialog_info, Color(0xFF2196F3), requiredLevel = 10),
        Badge("level_15", "Knowledge Seeker",  "Reach Level 15", "Reach Level 15 (2,975 XP)",BadgeType.LEVEL_MILESTONE, null, null, "🌟", android.R.drawable.ic_dialog_info, Color(0xFF9C27B0), requiredLevel = 15),
        Badge("level_20", "Master Scholar",    "Reach Level 20", "Reach Level 20 (5,225 XP)",BadgeType.LEVEL_MILESTONE, null, null, "👑", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredLevel = 20),
        Badge("level_25", "Legendary Wizard",  "Reach Level 25", "Reach Level 25 (8,100 XP)",BadgeType.LEVEL_MILESTONE, null, null, "💎", android.R.drawable.ic_dialog_info, Color(0xFF00BCD4), requiredLevel = 25)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // STREAK BADGES (4 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val streakBadges = listOf(
        Badge("streak_3",  "Warm Up",          "Maintain a 3-day streak",  "Play 3 days in a row",  BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥",    android.R.drawable.ic_dialog_info, Color(0xFFFF9800), requiredStreak = 3),
        Badge("streak_7",  "Consistent Learner","Maintain a 7-day streak", "Play 7 days in a row",  BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥🔥",  android.R.drawable.ic_dialog_info, Color(0xFFFF6B35), requiredStreak = 7),
        Badge("streak_14", "Dedicated Student", "Maintain a 14-day streak","Play 14 days in a row", BadgeType.STREAK_ACHIEVEMENT, null, null, "🔥🔥🔥",android.R.drawable.ic_dialog_info, Color(0xFFFF5722), requiredStreak = 14),
        Badge("streak_30", "Dedication Master", "Maintain a 30-day streak","Play 30 days in a row", BadgeType.STREAK_ACHIEVEMENT, null, null, "🌟",    android.R.drawable.ic_dialog_info, Color(0xFFE53935), requiredStreak = 30)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // ACCURACY BADGES (3 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val accuracyBadges = listOf(
        Badge("accuracy_90", "Sharp Shooter",  "Achieve 90% accuracy", "Score 90%+ in any chapter (min 2 sets)", BadgeType.ACCURACY_EXPERT, null, null, "🎯",   android.R.drawable.ic_dialog_info, Color(0xFF4CAF50), requiredAccuracy = 90, requiredMinSets = 2),
        Badge("accuracy_95", "Precision Expert","Achieve 95% accuracy","Score 95%+ in any chapter (min 2 sets)", BadgeType.ACCURACY_EXPERT, null, null, "🎯🎯", android.R.drawable.ic_dialog_info, Color(0xFF26A69A), requiredAccuracy = 95, requiredMinSets = 2),
        Badge("perfect_score","Perfect Scholar","Get 100% in a chapter","Score 100% in any chapter (min 2 sets)", BadgeType.PERFECT_SCORE,   null, null, "💯",   android.R.drawable.ic_dialog_info, Color(0xFF00BCD4), requiredAccuracy = 100, requiredMinSets = 2)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // DAILY CHALLENGE BADGES (5 badges)
    // ═══════════════════════════════════════════════════════════════════════════
    private val dailyChallengeBadges = listOf(
        Badge("daily_warrior",   "Daily Warrior",   "Complete 1 Daily Challenge",  "Complete your first Daily Challenge",       BadgeType.CHAPTER_COMPLETION, null, null, "🗓️", android.R.drawable.ic_dialog_info, Color(0xFFFF6B6B), requiredDailyChallenges = 1),
        Badge("weekly_champion", "Weekly Champion", "Complete 7 Daily Challenges", "Complete Daily Challenge 7 times",          BadgeType.CHAPTER_COMPLETION, null, null, "📆", android.R.drawable.ic_dialog_info, Color(0xFFFF9800), requiredDailyChallenges = 7),
        Badge("monthly_master",  "Monthly Master",  "Complete 30 Daily Challenges","Complete Daily Challenge 30 times",         BadgeType.CHAPTER_COMPLETION, null, null, "📅", android.R.drawable.ic_dialog_info, Color(0xFF4CAF50), requiredDailyChallenges = 30),
        Badge("perfect_day",     "Perfect Day",     "Score 90%+ in Daily Challenge","Score 90%+ in any Daily Challenge",        BadgeType.PERFECT_SCORE,      null, null, "✨", android.R.drawable.ic_dialog_info, Color(0xFFFFD700), requiredAccuracy = 90),
        Badge("unstoppable",     "Unstoppable",     "7-day Daily Challenge streak", "Complete Daily Challenge 7 days in a row", BadgeType.STREAK_ACHIEVEMENT, null, null, "🚀", android.R.drawable.ic_dialog_info, Color(0xFF6366F1), requiredStreak = 7)
    )

    // ═══════════════════════════════════════════════════════════════════════════
    // MASTER LIST - Total: 114 badges
    // 7 First Steps + 83 Chapter + 7 Mastery + 5 Level + 4 Streak + 3 Accuracy + 5 Daily = 114
    // ═══════════════════════════════════════════════════════════════════════════
    val ALL = firstStepsBadges + 
              mathBadges + computerBadges + englishBadges + evsBadges + gkBadges + hindiBadges + reasoningBadges +
              levelBadges + streakBadges + accuracyBadges + dailyChallengeBadges

    // ═══════════════════════════════════════════════════════════════════════════
    // HELPER FUNCTIONS
    // ═══════════════════════════════════════════════════════════════════════════

    fun getAllBadges(): List<Badge> = ALL

    fun getFirstStepsBadges(): List<Badge> = firstStepsBadges

    fun getGlobalBadges(): List<Badge> = levelBadges + streakBadges + accuracyBadges + dailyChallengeBadges

    /**
     * Get badges for a specific subject (includes First Steps + Chapter + Mastery badges)
     */
    fun getBadgesForSubject(subject: Subject): List<Badge> {
        val subjectBadges = when (subject) {
            Subject.MATHEMATICS -> mathBadges
            Subject.COMPUTER -> computerBadges
            Subject.ENGLISH_GRAMMAR -> englishBadges
            Subject.ENVIRONMENTAL_STUDIES -> evsBadges
            Subject.GENERAL_KNOWLEDGE -> gkBadges
            Subject.HINDI -> hindiBadges
            Subject.LOGICAL_REASONING -> reasoningBadges
        }
        val firstStepBadge = firstStepsBadges.filter { it.subject == subject }
        return firstStepBadge + subjectBadges
    }

    /**
     * Get the number of chapters for a given subject
     */
    fun getChapterCount(subject: Subject): Int = when (subject) {
        Subject.MATHEMATICS -> 11
        Subject.COMPUTER -> 8
        Subject.ENGLISH_GRAMMAR -> 13
        Subject.ENVIRONMENTAL_STUDIES -> 21
        Subject.GENERAL_KNOWLEDGE -> 15
        Subject.HINDI -> 6
        Subject.LOGICAL_REASONING -> 9
    }
}
