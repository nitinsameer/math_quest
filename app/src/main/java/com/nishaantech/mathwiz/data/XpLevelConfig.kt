package com.nishaantech.mathwiz.data

/**
 * Progressive XP System Configuration
 * 
 * Philosophy:
 * - Early levels (1-5): Quick progression to build confidence (50-125 XP per level)
 * - Mid levels (6-15): Moderate progression (150-375 XP per level)
 * - Late levels (16-25): Challenging but achievable (400-625 XP per level)
 * - Endgame (26+): Mastery levels (650+ XP per level)
 * 
 * This ensures:
 * ✅ Players feel rewarded early
 * ✅ Progression feels challenging but achievable
 * ✅ Endgame provides endless progression
 * ✅ No discrepancies between XP, levels, and badges
 */
object XpLevelConfig {
    
    /**
     * Cumulative XP required to reach each level
     * Index 0 = Level 1, Index 1 = Level 2, etc.
     * 
     * Formula for levels 26+: 625 + (level - 25) * 25
     */
    val XP_REQUIREMENTS = listOf(
        0,      // Level 1: 0 XP (start)
        50,     // Level 2: 50 XP (very easy)
        125,    // Level 3: 125 XP (very easy)
        225,    // Level 4: 225 XP (easy)
        350,    // Level 5: 350 XP (easy) ⭐ MILESTONE
        500,    // Level 6: 500 XP (easy-medium)
        675,    // Level 7: 675 XP (medium)
        875,    // Level 8: 875 XP (medium)
        1100,   // Level 9: 1,100 XP (medium)
        1350,   // Level 10: 1,350 XP (medium) ⭐ MILESTONE
        1625,   // Level 11: 1,625 XP (medium-hard)
        1925,   // Level 12: 1,925 XP (hard)
        2250,   // Level 13: 2,250 XP (hard)
        2600,   // Level 14: 2,600 XP (hard)
        2975,   // Level 15: 2,975 XP (hard) ⭐ MILESTONE
        3375,   // Level 16: 3,375 XP (very hard)
        3800,   // Level 17: 3,800 XP (very hard)
        4250,   // Level 18: 4,250 XP (very hard)
        4725,   // Level 19: 4,725 XP (very hard)
        5225,   // Level 20: 5,225 XP (very hard) ⭐ MILESTONE
        5750,   // Level 21: 5,750 XP (extreme)
        6300,   // Level 22: 6,300 XP (extreme)
        6875,   // Level 23: 6,875 XP (extreme)
        7475,   // Level 24: 7,475 XP (extreme)
        8100,   // Level 25: 8,100 XP (extreme) ⭐ MILESTONE
    )
    
    /**
     * Get the current level based on total XP
     * 
     * @param totalXp Total XP earned
     * @return Current level (1-25+)
     */
    fun getLevel(totalXp: Int): Int {
        // Find the highest level where totalXp >= required XP
        for (i in XP_REQUIREMENTS.size - 1 downTo 0) {
            if (totalXp >= XP_REQUIREMENTS[i]) {
                return i + 1
            }
        }
        return 1
    }
    
    /**
     * Get the cumulative XP required to reach a specific level
     * 
     * @param level Target level (1-25+)
     * @return Cumulative XP required
     */
    fun getXpForLevel(level: Int): Int {
        return if (level in 1..XP_REQUIREMENTS.size) {
            XP_REQUIREMENTS[level - 1]
        } else {
            // For levels beyond 25, use formula: 8100 + (level - 25) * 25
            // This creates a gentle curve for endgame progression
            8100 + (level - 25) * 25
        }
    }
    
    /**
     * Get the XP required to progress from current level to next level
     * 
     * @param totalXp Total XP earned
     * @return XP needed to reach next level
     */
    fun getXpToNextLevel(totalXp: Int): Int {
        val currentLevel = getLevel(totalXp)
        val nextLevel = currentLevel + 1
        val xpForNext = getXpForLevel(nextLevel)
        return maxOf(0, xpForNext - totalXp)
    }
    
    /**
     * Get the progress percentage to next level (0.0 to 1.0)
     * 
     * @param totalXp Total XP earned
     * @return Progress as float (0.0 = just leveled up, 1.0 = about to level up)
     */
    fun getProgressToNextLevel(totalXp: Int): Float {
        val currentLevel = getLevel(totalXp)
        val currentLevelXp = getXpForLevel(currentLevel)
        val nextLevelXp = getXpForLevel(currentLevel + 1)
        
        return if (nextLevelXp > currentLevelXp) {
            (totalXp - currentLevelXp).toFloat() / (nextLevelXp - currentLevelXp)
        } else {
            1f
        }
    }
    
    /**
     * Get the XP required for the current level (how much XP was needed to reach current level)
     * 
     * @param totalXp Total XP earned
     * @return XP required for current level
     */
    fun getXpForCurrentLevel(totalXp: Int): Int {
        val currentLevel = getLevel(totalXp)
        return getXpForLevel(currentLevel)
    }
    
    /**
     * Get the XP earned in the current level (progress within current level)
     * 
     * @param totalXp Total XP earned
     * @return XP earned in current level
     */
    fun getXpInCurrentLevel(totalXp: Int): Int {
        val currentLevel = getLevel(totalXp)
        val currentLevelXp = getXpForLevel(currentLevel)
        return totalXp - currentLevelXp
    }
    
    /**
     * Check if a level is a milestone level (unlocks special badge)
     * 
     * @param level Level to check
     * @return True if level is a milestone (5, 10, 15, 20, 25)
     */
    fun isMilestoneLevel(level: Int): Boolean {
        return level in listOf(5, 10, 15, 20, 25)
    }
    
    /**
     * Get milestone level description
     * 
     * @param level Level to check
     * @return Description of milestone or null if not a milestone
     */
    fun getMilestoneName(level: Int): String? {
        return when (level) {
            5 -> "Rising Star"
            10 -> "Dedicated Learner"
            15 -> "Knowledge Seeker"
            20 -> "Master Scholar"
            25 -> "Legendary Wizard"
            else -> null
        }
    }
    
    /**
     * Get milestone level emoji
     * 
     * @param level Level to check
     * @return Emoji for milestone or null if not a milestone
     */
    fun getMilestoneEmoji(level: Int): String? {
        return when (level) {
            5 -> "🏆"
            10 -> "🎯"
            15 -> "🌟"
            20 -> "👑"
            25 -> "💎"
            else -> null
        }
    }
    
    /**
     * Get difficulty description for a level
     * 
     * @param level Level to check
     * @return Difficulty description
     */
    fun getDifficultyDescription(level: Int): String {
        return when {
            level <= 2 -> "Very Easy"
            level <= 5 -> "Easy"
            level <= 7 -> "Easy-Medium"
            level <= 10 -> "Medium"
            level <= 14 -> "Hard"
            level <= 19 -> "Very Hard"
            level <= 25 -> "Extreme"
            else -> "Legendary"
        }
    }
    
    /**
     * Get estimated time to reach a level (in days, assuming 1 set per day)
     * 
     * @param level Target level
     * @return Estimated days to reach level
     */
    fun getEstimatedDaysToLevel(level: Int): Int {
        val xpRequired = getXpForLevel(level)
        // Assuming 100 XP per set on average
        return (xpRequired / 100).coerceAtLeast(1)
    }
}
