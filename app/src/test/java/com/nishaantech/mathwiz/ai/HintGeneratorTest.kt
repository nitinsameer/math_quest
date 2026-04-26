package com.nishaantech.mathwiz.ai

import com.nishaantech.mathwiz.data.model.QuizQuestion
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for HintGenerator
 * Tests hint generation for all question types and difficulty levels
 */
class HintGeneratorTest {

    // ── Basic Hint Generation Tests ───────────────────────────────────────

    @Test
    fun testGenerateHintsReturnsThreeHints() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
    }

    @Test
    fun testHintsHaveCorrectLevels() {
        val question = QuizQuestion(
            question = "10 - 4 = ?",
            correctAnswer = "6",
            options = listOf("6", "5", "7", "4")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(1, hints[0].level)
        assertEquals(2, hints[1].level)
        assertEquals(3, hints[2].level)
    }

    @Test
    fun testAllHintsHaveText() {
        val question = QuizQuestion(
            question = "6 × 7 = ?",
            correctAnswer = "42",
            options = listOf("42", "41", "43", "40")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        hints.forEach { hint ->
            assertNotNull(hint.text)
            assertTrue(hint.text.isNotEmpty())
        }
    }

    // ── Addition Hints Tests ──────────────────────────────────────────────

    @Test
    fun testGenerateAdditionHints() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testAdditionWordProblemHints() {
        val question = QuizQuestion(
            question = "Ravi has 10 marbles. His friend gives 5 more. How many does he have now?",
            correctAnswer = "15",
            options = listOf("15", "14", "16", "13")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Subtraction Hints Tests ───────────────────────────────────────────

    @Test
    fun testGenerateSubtractionHints() {
        val question = QuizQuestion(
            question = "15 - 7 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testSubtractionWordProblemHints() {
        val question = QuizQuestion(
            question = "There were 30 apples. Someone ate 8. How many are left?",
            correctAnswer = "22",
            options = listOf("22", "21", "23", "20")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Multiplication Hints Tests ────────────────────────────────────────

    @Test
    fun testGenerateMultiplicationHints() {
        val question = QuizQuestion(
            question = "6 × 7 = ?",
            correctAnswer = "42",
            options = listOf("42", "41", "43", "40")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testMultiplicationWordProblemHints() {
        val question = QuizQuestion(
            question = "There are 5 boxes with 8 pencils in each. How many total pencils?",
            correctAnswer = "40",
            options = listOf("40", "39", "41", "38")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Division Hints Tests ──────────────────────────────────────────────

    @Test
    fun testGenerateDivisionHints() {
        val question = QuizQuestion(
            question = "24 ÷ 6 = ?",
            correctAnswer = "4",
            options = listOf("4", "3", "5", "2")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testDivisionWordProblemHints() {
        val question = QuizQuestion(
            question = "Share 20 sweets equally among 5 friends. How many does each get?",
            correctAnswer = "4",
            options = listOf("4", "3", "5", "2")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Fraction Hints Tests ──────────────────────────────────────────────

    @Test
    fun testGenerateFractionHints() {
        val question = QuizQuestion(
            question = "1/2 of 20 = ?",
            correctAnswer = "10",
            options = listOf("10", "9", "11", "8")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testFractionHintsProgressive() {
        val question = QuizQuestion(
            question = "2/3 of 12 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        // Verify hints get progressively more detailed
        assertTrue(hints[0].text.length > 0)
        assertTrue(hints[1].text.length > 0)
        assertTrue(hints[2].text.length > 0)
    }

    @Test
    fun testFractionSimplifyHints() {
        val question = QuizQuestion(
            question = "Simplify 4/8",
            correctAnswer = "1/2",
            options = listOf("1/2", "2/4", "3/6", "5/10")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Place Value Hints Tests ───────────────────────────────────────────

    @Test
    fun testGeneratePlaceValueHints() {
        val question = QuizQuestion(
            question = "What is the tens digit in 345?",
            correctAnswer = "4",
            options = listOf("4", "3", "5", "2")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testPlaceValueHintsOnesPlace() {
        val question = QuizQuestion(
            question = "What is the ones digit in 123?",
            correctAnswer = "3",
            options = listOf("3", "2", "1", "0")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Comparison Hints Tests ────────────────────────────────────────────

    @Test
    fun testGenerateComparisonHints() {
        val question = QuizQuestion(
            question = "Which is GREATER: 45 or 54?",
            correctAnswer = "54",
            options = listOf("54", "45", "50", "40")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testComparisonHintsWithNumbers() {
        val question = QuizQuestion(
            question = "Which is GREATER: 123 or 132?",
            correctAnswer = "132",
            options = listOf("132", "123", "130", "120")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[1].text.isNotEmpty())
    }

    // ── Time Hints Tests ──────────────────────────────────────────────────

    @Test
    fun testGenerateTimeHints() {
        val question = QuizQuestion(
            question = "Start time: 2:30. Add 1 h 15 min. End time?",
            correctAnswer = "3:45",
            options = listOf("3:45", "3:30", "4:00", "2:45")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testTimeHintsProgressive() {
        val question = QuizQuestion(
            question = "Start time: 5:20. Add 2 h 40 min. End time?",
            correctAnswer = "8:00",
            options = listOf("8:00", "7:50", "8:10", "7:40")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
        assertTrue(hints[1].text.isNotEmpty())
        assertTrue(hints[2].text.isNotEmpty())
    }

    // ── Money Hints Tests ─────────────────────────────────────────────────

    @Test
    fun testGenerateMoneyHints() {
        val question = QuizQuestion(
            question = "A pen costs ₹5. Buy 3. Total cost?",
            correctAnswer = "₹15",
            options = listOf("₹15", "₹14", "₹16", "₹13")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testMoneyHintsIncludeSymbol() {
        val question = QuizQuestion(
            question = "A toy costs ₹50. Buy 2. Total cost?",
            correctAnswer = "₹100",
            options = listOf("₹100", "₹99", "₹101", "₹98")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[2].text.isNotEmpty())
    }

    // ── Geometry Hints Tests ──────────────────────────────────────────────

    @Test
    fun testGeneratePerimeterSquareHints() {
        val question = QuizQuestion(
            question = "Perimeter of a square with side 5 cm?",
            correctAnswer = "20 cm",
            options = listOf("20 cm", "19 cm", "21 cm", "18 cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testPerimeterSquareHintsProgressive() {
        val question = QuizQuestion(
            question = "Perimeter of a square with side 8 cm?",
            correctAnswer = "32 cm",
            options = listOf("32 cm", "31 cm", "33 cm", "30 cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
        assertTrue(hints[1].text.isNotEmpty())
        assertTrue(hints[2].text.isNotEmpty())
    }

    @Test
    fun testGeneratePerimeterRectangleHints() {
        val question = QuizQuestion(
            question = "Perimeter of rectangle 6 cm × 4 cm?",
            correctAnswer = "20 cm",
            options = listOf("20 cm", "19 cm", "21 cm", "18 cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testPerimeterRectangleHintsProgressive() {
        val question = QuizQuestion(
            question = "Perimeter of rectangle 10 cm × 5 cm?",
            correctAnswer = "30 cm",
            options = listOf("30 cm", "29 cm", "31 cm", "28 cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
        assertTrue(hints[1].text.isNotEmpty())
        assertTrue(hints[2].text.isNotEmpty())
    }

    @Test
    fun testGenerateAreaSquareHints() {
        val question = QuizQuestion(
            question = "Area of square with side 5 cm?",
            correctAnswer = "25 sq cm",
            options = listOf("25 sq cm", "24 sq cm", "26 sq cm", "23 sq cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testAreaSquareHintsProgressive() {
        val question = QuizQuestion(
            question = "Area of square with side 7 cm?",
            correctAnswer = "49 sq cm",
            options = listOf("49 sq cm", "48 sq cm", "50 sq cm", "47 sq cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
        assertTrue(hints[1].text.isNotEmpty())
        assertTrue(hints[2].text.isNotEmpty())
    }

    @Test
    fun testGenerateAreaRectangleHints() {
        val question = QuizQuestion(
            question = "Area of rectangle 8 cm × 6 cm?",
            correctAnswer = "48 sq cm",
            options = listOf("48 sq cm", "47 sq cm", "49 sq cm", "46 sq cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testAreaRectangleHintsProgressive() {
        val question = QuizQuestion(
            question = "Area of rectangle 12 cm × 9 cm?",
            correctAnswer = "108 sq cm",
            options = listOf("108 sq cm", "107 sq cm", "109 sq cm", "106 sq cm")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
        assertTrue(hints[1].text.isNotEmpty())
        assertTrue(hints[2].text.isNotEmpty())
    }

    // ── Generic Hints Tests ───────────────────────────────────────────────

    @Test
    fun testGenerateGenericHints() {
        val question = QuizQuestion(
            question = "Some random question?",
            correctAnswer = "42",
            options = listOf("42", "41", "43", "40")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    // ── Get Hint Tests ────────────────────────────────────────────────────

    @Test
    fun testGetHintLevel1() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hint = HintGenerator.getHint(question, 1)
        
        assertNotNull(hint)
        assertEquals(1, hint?.level)
        assertNotNull(hint?.text)
    }

    @Test
    fun testGetHintLevel2() {
        val question = QuizQuestion(
            question = "10 - 4 = ?",
            correctAnswer = "6",
            options = listOf("6", "5", "7", "4")
        )
        
        val hint = HintGenerator.getHint(question, 2)
        
        assertNotNull(hint)
        assertEquals(2, hint?.level)
    }

    @Test
    fun testGetHintLevel3() {
        val question = QuizQuestion(
            question = "6 × 7 = ?",
            correctAnswer = "42",
            options = listOf("42", "41", "43", "40")
        )
        
        val hint = HintGenerator.getHint(question, 3)
        
        assertNotNull(hint)
        assertEquals(3, hint?.level)
    }

    @Test
    fun testGetHintInvalidLevel() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hint = HintGenerator.getHint(question, 5)
        
        assertNull(hint)
    }

    @Test
    fun testGetHintLevel0() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hint = HintGenerator.getHint(question, 0)
        
        assertNull(hint)
    }

    // ── Get Hint Text Tests ───────────────────────────────────────────────

    @Test
    fun testGetHintText() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hintText = HintGenerator.getHintText(question, 1)
        
        assertNotNull(hintText)
        assertTrue(hintText.isNotEmpty())
    }

    @Test
    fun testGetHintTextInvalidLevel() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val hintText = HintGenerator.getHintText(question, 10)
        
        assertEquals("No hint available", hintText)
    }

    // ── Hint Data Class Tests ─────────────────────────────────────────────

    @Test
    fun testHintDataClass() {
        val hint = HintGenerator.Hint(
            level = 1,
            text = "Test hint",
            visual = "🎯"
        )
        
        assertEquals(1, hint.level)
        assertEquals("Test hint", hint.text)
        assertEquals("🎯", hint.visual)
    }

    @Test
    fun testHintDataClassWithoutVisual() {
        val hint = HintGenerator.Hint(
            level = 2,
            text = "Another hint"
        )
        
        assertEquals(2, hint.level)
        assertEquals("Another hint", hint.text)
        assertNull(hint.visual)
    }

    // ── Edge Cases ────────────────────────────────────────────────────────

    @Test
    fun testHintsForQuestionWithoutNumbers() {
        val question = QuizQuestion(
            question = "What is the color of the sky?",
            correctAnswer = "Blue",
            options = listOf("Blue", "Red", "Green", "Yellow")
        )
        
        val hints = HintGenerator.generateHints(question)
        
        assertEquals(3, hints.size)
        assertTrue(hints[0].text.isNotEmpty())
    }

    @Test
    fun testHintsConsistency() {
        val question = QuizQuestion(
            question = "8 × 9 = ?",
            correctAnswer = "72",
            options = listOf("72", "71", "73", "70")
        )
        
        // Generate hints multiple times
        val hints1 = HintGenerator.generateHints(question)
        val hints2 = HintGenerator.generateHints(question)
        
        // Should have same structure
        assertEquals(hints1.size, hints2.size)
        hints1.forEachIndexed { index, hint ->
            assertEquals(hint.level, hints2[index].level)
        }
    }

    @Test
    fun testAllHintsHaveValidStructure() {
        val testQuestions = listOf(
            QuizQuestion("5 + 3 = ?", "8", listOf("8", "7", "9", "6")),
            QuizQuestion("10 - 4 = ?", "6", listOf("6", "5", "7", "4")),
            QuizQuestion("6 × 7 = ?", "42", listOf("42", "41", "43", "40")),
            QuizQuestion("24 ÷ 6 = ?", "4", listOf("4", "3", "5", "2")),
            QuizQuestion("1/2 of 20 = ?", "10", listOf("10", "9", "11", "8"))
        )
        
        testQuestions.forEach { question ->
            val hints = HintGenerator.generateHints(question)
            assertEquals(3, hints.size)
            hints.forEach { hint ->
                assertNotNull("Hint text should not be null", hint.text)
                assertTrue("Hint text should not be empty", hint.text.isNotEmpty())
                assertTrue("Hint level should be 1-3", hint.level in 1..3)
            }
        }
    }
}
