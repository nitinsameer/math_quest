package com.nishaantech.mathwiz.data

import org.junit.Assert.*
import org.junit.Test

class XpLevelConfigTest {

    @Test
    fun `getLevel returns correct level for 0 XP`() {
        assertEquals(1, XpLevelConfig.getLevel(0))
    }

    @Test
    fun `getLevel returns correct level for 50 XP`() {
        assertEquals(2, XpLevelConfig.getLevel(50))
    }

    @Test
    fun `getLevel returns correct level for 500 XP`() {
        assertEquals(6, XpLevelConfig.getLevel(500))
    }

    @Test
    fun `getLevel returns correct level for 1000 XP`() {
        assertEquals(8, XpLevelConfig.getLevel(1000))
    }

    @Test
    fun `getLevel returns correct level for max XP`() {
        val maxXp = 100000
        val level = XpLevelConfig.getLevel(maxXp)
        assertTrue(level >= 1)
    }

    @Test
    fun `getXpForLevel returns 0 for level 1`() {
        assertEquals(0, XpLevelConfig.getXpForLevel(1))
    }

    @Test
    fun `getXpForLevel returns 100 for level 2`() {
        assertEquals(100, XpLevelConfig.getXpForLevel(2))
    }

    @Test
    fun `getXpForLevel increases with level`() {
        val xpLevel2 = XpLevelConfig.getXpForLevel(2)
        val xpLevel3 = XpLevelConfig.getXpForLevel(3)
        val xpLevel4 = XpLevelConfig.getXpForLevel(4)
        
        assertTrue(xpLevel3 > xpLevel2)
        assertTrue(xpLevel4 > xpLevel3)
    }

    @Test
    fun `getXpToNextLevel returns correct XP needed`() {
        val currentXp = 50
        val currentLevel = XpLevelConfig.getLevel(currentXp)
        val xpForNext = XpLevelConfig.getXpToNextLevel(currentXp)
        
        assertTrue(xpForNext > 0)
        assertEquals(
            XpLevelConfig.getXpForLevel(currentLevel + 1) - currentXp,
            xpForNext
        )
    }

    @Test
    fun `getProgressToNextLevel returns value between 0 and 1`() {
        val progress = XpLevelConfig.getProgressToNextLevel(150)
        assertTrue(progress >= 0f)
        assertTrue(progress <= 1f)
    }

    @Test
    fun `getProgressToNextLevel returns 0 at level start`() {
        val progress = XpLevelConfig.getProgressToNextLevel(50)
        assertEquals(0f, progress, 0.01f)
    }

    @Test
    fun `level progression is consistent`() {
        for (level in 1..10) {
            val xpForLevel = XpLevelConfig.getXpForLevel(level)
            val calculatedLevel = XpLevelConfig.getLevel(xpForLevel)
            assertEquals(level, calculatedLevel)
        }
    }

    @Test
    fun `negative XP returns level 1`() {
        assertEquals(1, XpLevelConfig.getLevel(-100))
    }

    @Test
    fun `getXpForLevel with invalid level returns 0`() {
        assertEquals(0, XpLevelConfig.getXpForLevel(0))
        assertEquals(0, XpLevelConfig.getXpForLevel(-1))
    }
}
