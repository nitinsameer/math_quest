package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.PlayerState

object BadgeDefinitions {
    val ALL: List<Badge> = listOf(

        // ── First Steps ──────────────────────────────────────────────────────
        Badge("first_spell", "✨", "First Spell",
            "Complete your very first quiz set",
            0xFF6C35DE, 0xFFEDE7FF) { it.totalSets >= 1 },

        Badge("getting_started", "🌱", "Getting Started",
            "Complete 5 quiz sets",
            0xFF22C55E, 0xFFDCFCE7) { it.totalSets >= 5 },

        Badge("on_a_roll", "⚡", "On a Roll",
            "Complete 10 quiz sets",
            0xFFF59E0B, 0xFFFEF9C3) { it.totalSets >= 10 },

        // ── Accuracy ─────────────────────────────────────────────────────────
        Badge("sharp_mind", "🎯", "Sharp Mind",
            "Score 100% on any quiz set",
            0xFFEC4899, 0xFFFCE7F3) { st ->
            st.chapterProgress.values.any { ch -> ch.any { it.bestScore == 100 } }
        },

        Badge("perfectionist", "💎", "Perfectionist",
            "Score 100% on 5 different sets",
            0xFF3B82F6, 0xFFDBEAFE) { st ->
            st.chapterProgress.values.sumOf { ch -> ch.count { it.bestScore == 100 } } >= 5
        },

        Badge("wizard_master", "🧙", "Wizard Master",
            "Score 90%+ on 10 different sets",
            0xFF6C35DE, 0xFFEDE7FF) { st ->
            st.chapterProgress.values.sumOf { ch -> ch.count { it.bestScore >= 90 } } >= 10
        },

        // ── XP & Levels ──────────────────────────────────────────────────────
        Badge("xp_100", "⭐", "Star Collector",
            "Earn 100 XP",
            0xFFF59E0B, 0xFFFEF9C3) { it.totalXp >= 100 },

        Badge("xp_500", "🌟", "Rising Star",
            "Earn 500 XP",
            0xFFF59E0B, 0xFFFEF9C3) { it.totalXp >= 500 },

        Badge("xp_1000", "🏆", "XP Champion",
            "Earn 1000 XP",
            0xFFF59E0B, 0xFFFEF9C3) { it.totalXp >= 1000 },

        // ── Chapters ─────────────────────────────────────────────────────────
        Badge("chapter_explorer", "📚", "Chapter Explorer",
            "Start 5 different chapters",
            0xFF14B8A6, 0xFFCCFBF1) { it.chapterProgress.size >= 5 },

        Badge("chapter_master", "🗺️", "Chapter Master",
            "Complete all 4 sets in any chapter",
            0xFF14B8A6, 0xFFCCFBF1) { st ->
            st.chapterProgress.values.any { ch -> ch.count { it.done } == 4 }
        },

        Badge("all_chapters", "🌍", "World Conqueror",
            "Start all 11 chapters",
            0xFF14B8A6, 0xFFCCFBF1) { it.chapterProgress.size >= 11 },

        // ── Streak ───────────────────────────────────────────────────────────
        Badge("streak_3", "🔥", "On Fire",
            "Reach a 3-day streak",
            0xFFFF6B35, 0xFFFFF0EB) { it.longestStreak >= 3 },

        Badge("streak_7", "🌋", "Volcano",
            "Reach a 7-day streak",
            0xFFFF6B35, 0xFFFFF0EB) { it.longestStreak >= 7 },

        Badge("streak_30", "☀️", "Sunshine",
            "Reach a 30-day streak",
            0xFFFF6B35, 0xFFFFF0EB) { it.longestStreak >= 30 },

        // ── Correct Answers ──────────────────────────────────────────────────
        Badge("correct_50", "✅", "Half Century",
            "Get 50 correct answers total",
            0xFF22C55E, 0xFFDCFCE7) { it.totalCorrect >= 50 },

        Badge("correct_200", "🎖️", "Answer Machine",
            "Get 200 correct answers total",
            0xFF22C55E, 0xFFDCFCE7) { it.totalCorrect >= 200 },

        Badge("correct_500", "🦁", "Math Lion",
            "Get 500 correct answers total",
            0xFF22C55E, 0xFFDCFCE7) { it.totalCorrect >= 500 },

        // ── Special ──────────────────────────────────────────────────────────
        Badge("comeback_kid", "💪", "Comeback Kid",
            "Retry a set and improve your score",
            0xFFEF4444, 0xFFFEE2E2) { st ->
            st.chapterProgress.values.any { ch -> ch.any { it.improved } }
        },

        Badge("pro_unlocked", "🔥", "Pro Unlocked",
            "Complete a Pro set (Set 3 or 4)",
            0xFFF97316, 0xFFFEF3C7) { st ->
            st.chapterProgress.values.any { ch ->
                ch.getOrNull(2)?.done == true || ch.getOrNull(3)?.done == true
            }
        },

        Badge("grand_wizard", "👑", "Grand Wizard",
            "Complete all 44 sets in the app",
            0xFF6C35DE, 0xFFEDE7FF) { st ->
            st.chapterProgress.values.sumOf { ch -> ch.count { it.done } } >= 44
        },
    )
}
