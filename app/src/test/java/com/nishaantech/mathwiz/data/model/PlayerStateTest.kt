package com.nishaantech.mathwiz.data.model

import org.junit.Assert.*
import org.junit.Test

class PlayerStateTest {

    // ── level ─────────────────────────────────────────────────────────────────

    @Test
    fun `level is 1 when totalXp is 0`() {
        assertEquals(1, PlayerState(totalXp = 0).level)
    }

    @Test
    fun `level is 1 when totalXp is 99`() {
        assertEquals(1, PlayerState(totalXp = 99).level)
    }

    @Test
    fun `level is 2 when totalXp is 100`() {
        assertEquals(2, PlayerState(totalXp = 100).level)
    }

    @Test
    fun `level is 2 when totalXp is 199`() {
        assertEquals(2, PlayerState(totalXp = 199).level)
    }

    @Test
    fun `level is 11 when totalXp is 1000`() {
        assertEquals(11, PlayerState(totalXp = 1000).level)
    }

    // ── overallPct ────────────────────────────────────────────────────────────

    @Test
    fun `overallPct is 0 when no questions answered`() {
        assertEquals(0, PlayerState().overallPct)
    }

    @Test
    fun `overallPct is 100 when all correct`() {
        val state = PlayerState(totalCorrect = 10, totalQuestions = 10)
        assertEquals(100, state.overallPct)
    }

    @Test
    fun `overallPct is 50 when half correct`() {
        val state = PlayerState(totalCorrect = 5, totalQuestions = 10)
        assertEquals(50, state.overallPct)
    }

    @Test
    fun `overallPct rounds down`() {
        val state = PlayerState(totalCorrect = 1, totalQuestions = 3)
        assertEquals(33, state.overallPct)
    }

    // ── withSetCompleted ──────────────────────────────────────────────────────

    @Test
    fun `withSetCompleted increments totalSets on first completion`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertEquals(1, result.totalSets)
    }

    @Test
    fun `withSetCompleted does not increment totalSets on replay`() {
        val initial = PlayerState().withSetCompleted("add", 0, score = 60, correct = 6)
        val replayed = initial.withSetCompleted("add", 0, score = 70, correct = 7)
        assertEquals(1, replayed.totalSets)
    }

    @Test
    fun `withSetCompleted adds XP equal to score on first attempt`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertEquals(80, result.totalXp)
    }

    @Test
    fun `withSetCompleted adds only improvement XP on replay`() {
        val initial = PlayerState().withSetCompleted("add", 0, score = 60, correct = 6)
        val improved = initial.withSetCompleted("add", 0, score = 80, correct = 8)
        // First attempt: +60 XP, improvement: +20 XP → total 80
        assertEquals(80, improved.totalXp)
    }

    @Test
    fun `withSetCompleted adds no XP when score does not improve`() {
        val initial = PlayerState().withSetCompleted("add", 0, score = 80, correct = 8)
        val noImprovement = initial.withSetCompleted("add", 0, score = 70, correct = 7)
        assertEquals(80, noImprovement.totalXp)
    }

    @Test
    fun `withSetCompleted accumulates totalCorrect`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertEquals(8, result.totalCorrect)
    }

    @Test
    fun `withSetCompleted always adds 10 to totalQuestions`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertEquals(10, result.totalQuestions)
    }

    @Test
    fun `withSetCompleted marks set as done`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertTrue(result.chapterProgress["add"]!![0].done)
    }

    @Test
    fun `withSetCompleted stores bestScore`() {
        val state = PlayerState()
        val result = state.withSetCompleted("add", 0, score = 80, correct = 8)
        assertEquals(80, result.chapterProgress["add"]!![0].bestScore)
    }

    @Test
    fun `withSetCompleted keeps higher bestScore on replay`() {
        val initial = PlayerState().withSetCompleted("add", 0, score = 80, correct = 8)
        val lower = initial.withSetCompleted("add", 0, score = 60, correct = 6)
        assertEquals(80, lower.chapterProgress["add"]!![0].bestScore)
    }

    @Test
    fun `withSetCompleted updates bestScore when improved`() {
        val initial = PlayerState().withSetCompleted("add", 0, score = 60, correct = 6)
        val improved = initial.withSetCompleted("add", 0, score = 90, correct = 9)
        assertEquals(90, improved.chapterProgress["add"]!![0].bestScore)
    }

    @Test
    fun `withSetCompleted handles multiple chapters independently`() {
        val state = PlayerState()
            .withSetCompleted("add", 0, score = 80, correct = 8)
            .withSetCompleted("sub", 0, score = 70, correct = 7)
        assertEquals(2, state.totalSets)
        assertTrue(state.chapterProgress["add"]!![0].done)
        assertTrue(state.chapterProgress["sub"]!![0].done)
    }

    @Test
    fun `withSetCompleted handles multiple sets in same chapter`() {
        val state = PlayerState()
            .withSetCompleted("add", 0, score = 80, correct = 8)
            .withSetCompleted("add", 1, score = 70, correct = 7)
        assertEquals(2, state.totalSets)
        assertTrue(state.chapterProgress["add"]!![0].done)
        assertTrue(state.chapterProgress["add"]!![1].done)
    }

    // ── withStreakUpdated ─────────────────────────────────────────────────────

    @Test
    fun `withStreakUpdated starts streak at 1 on first play`() {
        val state = PlayerState()
        val (updated, isNewDay) = state.withStreakUpdated()
        assertEquals(1, updated.streak)
        assertTrue(isNewDay)
    }

    @Test
    fun `withStreakUpdated does not change streak if already played today`() {
        val today = streakDateKey()
        val state = PlayerState(streak = 3, lastPlayDate = today)
        val (updated, isNewDay) = state.withStreakUpdated()
        assertEquals(3, updated.streak)
        assertFalse(isNewDay)
    }

    @Test
    fun `withStreakUpdated increments streak when played yesterday`() {
        val yesterday = streakYesterdayKey()
        val state = PlayerState(streak = 5, lastPlayDate = yesterday)
        val (updated, isNewDay) = state.withStreakUpdated()
        assertEquals(6, updated.streak)
        assertTrue(isNewDay)
    }

    @Test
    fun `withStreakUpdated resets streak to 1 when gap in play`() {
        val state = PlayerState(streak = 10, lastPlayDate = "2020-1-1")
        val (updated, isNewDay) = state.withStreakUpdated()
        assertEquals(1, updated.streak)
        assertTrue(isNewDay)
    }

    @Test
    fun `withStreakUpdated updates longestStreak when new streak exceeds it`() {
        val yesterday = streakYesterdayKey()
        val state = PlayerState(streak = 9, lastPlayDate = yesterday, longestStreak = 9)
        val (updated, _) = state.withStreakUpdated()
        assertEquals(10, updated.longestStreak)
    }

    @Test
    fun `withStreakUpdated does not reduce longestStreak`() {
        val state = PlayerState(streak = 0, lastPlayDate = "2020-1-1", longestStreak = 30)
        val (updated, _) = state.withStreakUpdated()
        assertEquals(30, updated.longestStreak)
    }

    // ── getSetProgress ────────────────────────────────────────────────────────

    @Test
    fun `getSetProgress returns null for unknown chapter`() {
        assertNull(PlayerState().getSetProgress("unknown", 0))
    }

    @Test
    fun `getSetProgress returns correct progress after completion`() {
        val state = PlayerState().withSetCompleted("add", 0, score = 80, correct = 8)
        val progress = state.getSetProgress("add", 0)
        assertNotNull(progress)
        assertEquals(80, progress!!.bestScore)
        assertTrue(progress.done)
    }
}
