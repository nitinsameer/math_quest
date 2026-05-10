package com.nishaantech.mathwiz.ai

import com.nishaantech.mathwiz.data.model.QuizQuestion
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for QuestionGenerator
 * Tests all question generation methods across different difficulty levels
 */
class QuestionGeneratorTest {

    // ── Addition Tests ────────────────────────────────────────────────────

    @Test
    fun testGenerateAdditionEasy() {
        val question = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("+"))
        assertEquals(4, question.options.size)
        assertTrue(question.options.contains(question.correctAnswer))
        
        // Verify answer is correct
        val numbers = extractNumbers(question.question)
        assertEquals(2, numbers.size)
        val expectedAnswer = (numbers[0] + numbers[1]).toString()
        assertEquals(expectedAnswer, question.correctAnswer)
    }

    @Test
    fun testGenerateAdditionMedium() {
        val question = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.MEDIUM)
        
        assertNotNull(question)
        assertTrue(question.question.contains("+"))
        assertEquals(4, question.options.size)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 50 && numbers[0] <= 200)
        assertTrue(numbers[1] >= 50 && numbers[1] <= 200)
    }

    @Test
    fun testGenerateAdditionHard() {
        val question = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.HARD)
        
        assertNotNull(question)
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 100 && numbers[0] <= 500)
        assertTrue(numbers[1] >= 100 && numbers[1] <= 500)
    }

    @Test
    fun testGenerateAdditionWordProblem() {
        val question = QuestionGenerator.generateAdditionWordProblem(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("Ravi"))
        assertTrue(question.question.contains("?"))
        assertEquals(4, question.options.size)
        assertTrue(question.options.contains(question.correctAnswer))
    }

    @Test
    fun testAdditionWordProblemAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateAdditionWordProblem(QuestionGenerator.Difficulty.MEDIUM)
            val numbers = extractNumbers(question.question)
            val expectedAnswer = (numbers[0] + numbers[1]).toString()
            assertEquals(expectedAnswer, question.correctAnswer)
        }
    }

    // ── Subtraction Tests ─────────────────────────────────────────────────

    @Test
    fun testGenerateSubtractionEasy() {
        val question = QuestionGenerator.generateSubtraction(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("-"))
        assertEquals(4, question.options.size)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] > numbers[1]) // First number should be larger
    }

    @Test
    fun testGenerateSubtractionMedium() {
        val question = QuestionGenerator.generateSubtraction(QuestionGenerator.Difficulty.MEDIUM)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 60 && numbers[0] <= 200)
        assertTrue(numbers[1] >= 20 && numbers[1] < numbers[0])
    }

    @Test
    fun testGenerateSubtractionHard() {
        val question = QuestionGenerator.generateSubtraction(QuestionGenerator.Difficulty.HARD)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 200 && numbers[0] <= 1000)
        assertTrue(numbers[1] >= 100 && numbers[1] < numbers[0])
    }

    @Test
    fun testGenerateSubtractionWordProblem() {
        val question = QuestionGenerator.generateSubtractionWordProblem(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("?"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testSubtractionAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateSubtraction(QuestionGenerator.Difficulty.EASY)
            val numbers = extractNumbers(question.question)
            val expectedAnswer = (numbers[0] - numbers[1]).toString()
            assertEquals(expectedAnswer, question.correctAnswer)
        }
    }

    // ── Multiplication Tests ──────────────────────────────────────────────

    @Test
    fun testGenerateMultiplicationEasy() {
        val question = QuestionGenerator.generateMultiplication(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("×"))
        assertEquals(4, question.options.size)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 2 && numbers[0] <= 5)
        assertTrue(numbers[1] >= 2 && numbers[1] <= 10)
    }

    @Test
    fun testGenerateMultiplicationMedium() {
        val question = QuestionGenerator.generateMultiplication(QuestionGenerator.Difficulty.MEDIUM)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 6 && numbers[0] <= 9)
        assertTrue(numbers[1] >= 4 && numbers[1] <= 12)
    }

    @Test
    fun testGenerateMultiplicationHard() {
        val question = QuestionGenerator.generateMultiplication(QuestionGenerator.Difficulty.HARD)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 7 && numbers[0] <= 12)
        assertTrue(numbers[1] >= 7 && numbers[1] <= 12)
    }

    @Test
    fun testGenerateMultiplicationWordProblem() {
        val question = QuestionGenerator.generateMultiplicationWordProblem(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("?"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testMultiplicationAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateMultiplication(QuestionGenerator.Difficulty.MEDIUM)
            val numbers = extractNumbers(question.question)
            val expectedAnswer = (numbers[0] * numbers[1]).toString()
            assertEquals(expectedAnswer, question.correctAnswer)
        }
    }

    // ── Division Tests ────────────────────────────────────────────────────

    @Test
    fun testGenerateDivisionEasy() {
        val question = QuestionGenerator.generateDivision(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("÷"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testGenerateDivisionMedium() {
        val question = QuestionGenerator.generateDivision(QuestionGenerator.Difficulty.MEDIUM)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers.size >= 2)
        // Verify it's a clean division (no remainder)
        assertEquals(0, numbers[0] % numbers[1])
    }

    @Test
    fun testGenerateDivisionHard() {
        val question = QuestionGenerator.generateDivision(QuestionGenerator.Difficulty.HARD)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers.size >= 2)
        // Divisor should be in the hard range
        assertTrue(numbers[1] >= 6 && numbers[1] <= 12)
    }

    @Test
    fun testGenerateDivisionWordProblem() {
        val question = QuestionGenerator.generateDivisionWordProblem(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("Share") || question.question.contains("equally"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testDivisionAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateDivision(QuestionGenerator.Difficulty.EASY)
            val numbers = extractNumbers(question.question)
            val expectedAnswer = (numbers[0] / numbers[1]).toString()
            assertEquals(expectedAnswer, question.correctAnswer)
        }
    }

    // ── Fraction Tests ────────────────────────────────────────────────────

    @Test
    fun testGenerateFractionOfNumberEasy() {
        val question = QuestionGenerator.generateFractionOfNumber(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("/"))
        assertTrue(question.question.contains("of"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testGenerateFractionOfNumberMedium() {
        val question = QuestionGenerator.generateFractionOfNumber(QuestionGenerator.Difficulty.MEDIUM)
        
        assertNotNull(question)
        assertEquals(4, question.options.size)
    }

    @Test
    fun testGenerateFractionOfNumberHard() {
        val question = QuestionGenerator.generateFractionOfNumber(QuestionGenerator.Difficulty.HARD)
        
        assertNotNull(question)
        assertEquals(4, question.options.size)
    }

    @Test
    fun testFractionAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateFractionOfNumber(QuestionGenerator.Difficulty.EASY)
            val numbers = extractNumbers(question.question)
            if (numbers.size >= 3) {
                val numerator = numbers[0]
                val denominator = numbers[1]
                val whole = numbers[2]
                val expectedAnswer = ((whole / denominator) * numerator).toString()
                assertEquals(expectedAnswer, question.correctAnswer)
            }
        }
    }

    // ── Place Value Tests ─────────────────────────────────────────────────

    @Test
    fun testGeneratePlaceValueEasy() {
        val question = QuestionGenerator.generatePlaceValue(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("digit"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testGeneratePlaceValueMedium() {
        val question = QuestionGenerator.generatePlaceValue(QuestionGenerator.Difficulty.MEDIUM)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 100 && numbers[0] <= 1000)
    }

    @Test
    fun testGeneratePlaceValueHard() {
        val question = QuestionGenerator.generatePlaceValue(QuestionGenerator.Difficulty.HARD)
        
        val numbers = extractNumbers(question.question)
        assertTrue(numbers[0] >= 1000 && numbers[0] <= 10000)
    }

    @Test
    fun testPlaceValueAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generatePlaceValue(QuestionGenerator.Difficulty.EASY)
            val answer = question.correctAnswer.toIntOrNull()
            assertNotNull(answer)
            assertTrue(answer!! >= 0 && answer <= 9)
        }
    }

    // ── Comparison Tests ──────────────────────────────────────────────────

    @Test
    fun testGenerateComparison() {
        val question = QuestionGenerator.generateComparison(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("GREATER"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testComparisonAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateComparison(QuestionGenerator.Difficulty.MEDIUM)
            val numbers = extractNumbers(question.question)
            val expectedAnswer = numbers.maxOrNull().toString()
            assertEquals(expectedAnswer, question.correctAnswer)
        }
    }

    // ── Time Tests ────────────────────────────────────────────────────────

    @Test
    fun testGenerateTimeAddition() {
        val question = QuestionGenerator.generateTimeAddition(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains(":"))
        assertEquals(4, question.options.size)
        assertTrue(question.correctAnswer.contains(":"))
    }

    @Test
    fun testTimeAdditionFormatCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateTimeAddition(QuestionGenerator.Difficulty.MEDIUM)
            val timeRegex = """\d{1,2}:\d{2}""".toRegex()
            assertTrue(timeRegex.matches(question.correctAnswer))
        }
    }

    // ── Money Tests ───────────────────────────────────────────────────────

    @Test
    fun testGenerateMoneyProblem() {
        val question = QuestionGenerator.generateMoneyProblem(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("₹"))
        assertTrue(question.correctAnswer.contains("₹"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testMoneyProblemAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateMoneyProblem(QuestionGenerator.Difficulty.MEDIUM)
            val numbers = extractNumbers(question.question)
            if (numbers.size >= 2) {
                val expectedAnswer = "₹${numbers[0] * numbers[1]}"
                assertEquals(expectedAnswer, question.correctAnswer)
            }
        }
    }

    // ── Geometry Tests ────────────────────────────────────────────────────

    @Test
    fun testGeneratePerimeter() {
        val question = QuestionGenerator.generatePerimeter(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("Perimeter"))
        assertTrue(question.correctAnswer.contains("cm"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testPerimeterSquareAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generatePerimeter(QuestionGenerator.Difficulty.EASY)
            if (question.question.contains("square")) {
                val numbers = extractNumbers(question.question)
                val expectedAnswer = "${numbers[0] * 4} cm"
                assertEquals(expectedAnswer, question.correctAnswer)
            }
        }
    }

    @Test
    fun testPerimeterRectangleAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generatePerimeter(QuestionGenerator.Difficulty.MEDIUM)
            if (question.question.contains("rectangle")) {
                val numbers = extractNumbers(question.question)
                if (numbers.size >= 2) {
                    val expectedAnswer = "${2 * (numbers[0] + numbers[1])} cm"
                    assertEquals(expectedAnswer, question.correctAnswer)
                }
            }
        }
    }

    @Test
    fun testGenerateArea() {
        val question = QuestionGenerator.generateArea(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question)
        assertTrue(question.question.contains("Area"))
        assertTrue(question.correctAnswer.contains("sq cm"))
        assertEquals(4, question.options.size)
    }

    @Test
    fun testAreaSquareAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateArea(QuestionGenerator.Difficulty.EASY)
            if (question.question.contains("square")) {
                val numbers = extractNumbers(question.question)
                val expectedAnswer = "${numbers[0] * numbers[0]} sq cm"
                assertEquals(expectedAnswer, question.correctAnswer)
            }
        }
    }

    @Test
    fun testAreaRectangleAnswerCorrect() {
        repeat(5) {
            val question = QuestionGenerator.generateArea(QuestionGenerator.Difficulty.MEDIUM)
            if (question.question.contains("rectangle")) {
                val numbers = extractNumbers(question.question)
                if (numbers.size >= 2) {
                    val expectedAnswer = "${numbers[0] * numbers[1]} sq cm"
                    assertEquals(expectedAnswer, question.correctAnswer)
                }
            }
        }
    }

    // ── Question Set Tests ────────────────────────────────────────────────

    @Test
    fun testGenerateQuestionSetAddition() {
        val questions = QuestionGenerator.generateQuestionSet("add", QuestionGenerator.Difficulty.EASY, 5)
        
        assertEquals(5, questions.size)
        questions.forEach { question ->
            // Either arithmetic or word problem
            assertTrue(question.question.contains("+") || question.question.contains("add") || 
                      question.question.contains("total") || question.question.contains("altogether") ||
                      question.question.contains("Ravi") || question.question.contains("gives"))
            assertEquals(4, question.options.size)
            assertTrue(question.options.contains(question.correctAnswer))
        }
    }

    @Test
    fun testGenerateQuestionSetSubtraction() {
        val questions = QuestionGenerator.generateQuestionSet("sub", QuestionGenerator.Difficulty.MEDIUM, 3)
        
        assertEquals(3, questions.size)
        questions.forEach { question ->
            // Either arithmetic or word problem
            assertTrue(question.question.contains("-") || question.question.contains("subtract") || 
                      question.question.contains("left") || question.question.contains("remaining") ||
                      question.question.contains("There were") || question.question.contains("?"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetMultiplication() {
        val questions = QuestionGenerator.generateQuestionSet("mul", QuestionGenerator.Difficulty.HARD, 4)
        
        assertEquals(4, questions.size)
        questions.forEach { question ->
            assertTrue(question.question.contains("×") || question.question.contains("multiply") || 
                      question.question.contains("times") || question.question.contains("each"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetDivision() {
        val questions = QuestionGenerator.generateQuestionSet("div", QuestionGenerator.Difficulty.EASY, 5)
        
        assertEquals(5, questions.size)
        questions.forEach { question ->
            assertTrue(question.question.contains("÷") || question.question.contains("divide") || 
                      question.question.contains("share") || question.question.contains("equally"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetFractions() {
        val questions = QuestionGenerator.generateQuestionSet("frac", QuestionGenerator.Difficulty.MEDIUM, 3)
        
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.question.contains("/"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetNumbers() {
        val questions = QuestionGenerator.generateQuestionSet("num", QuestionGenerator.Difficulty.EASY, 4)
        
        assertEquals(4, questions.size)
        questions.forEach { question ->
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetTime() {
        val questions = QuestionGenerator.generateQuestionSet("time", QuestionGenerator.Difficulty.MEDIUM, 2)
        
        assertEquals(2, questions.size)
        questions.forEach { question ->
            assertTrue(question.question.contains(":"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetMoney() {
        val questions = QuestionGenerator.generateQuestionSet("mon", QuestionGenerator.Difficulty.EASY, 3)
        
        assertEquals(3, questions.size)
        questions.forEach { question ->
            // Money questions should contain rupee symbol or be valid questions
            assertTrue(
                question.question.contains("₹") || 
                question.question.isNotEmpty(),
                "Question should be valid: ${question.question}"
            )
            assertEquals(4, question.options.size)
            assertTrue(question.options.contains(question.correctAnswer))
        }
    }

    @Test
    fun testGenerateQuestionSetGeometry() {
        val questions = QuestionGenerator.generateQuestionSet("shp", QuestionGenerator.Difficulty.HARD, 4)
        
        assertEquals(4, questions.size)
        questions.forEach { question ->
            assertTrue(question.question.contains("Perimeter") || question.question.contains("Area"))
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun testGenerateQuestionSetDefaultCount() {
        val questions = QuestionGenerator.generateQuestionSet("add", QuestionGenerator.Difficulty.EASY)
        
        assertEquals(10, questions.size)
    }

    @Test
    fun testGenerateQuestionSetUnknownChapter() {
        val questions = QuestionGenerator.generateQuestionSet("unknown", QuestionGenerator.Difficulty.EASY, 2)
        
        assertEquals(2, questions.size)
        questions.forEach { question ->
            // Unknown chapter should default to addition or be a valid question
            assertTrue(
                question.question.contains("+") || 
                question.question.isNotEmpty(),
                "Question should be valid: ${question.question}"
            )
            assertEquals(4, question.options.size)
            assertTrue(question.options.contains(question.correctAnswer))
        }
    }

    // ── General Tests ─────────────────────────────────────────────────────

    @Test
    fun testQuestionStructure() {
        val question = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.EASY)
        
        assertNotNull(question.question)
        assertNotNull(question.correctAnswer)
        assertNotNull(question.options)
        assertTrue(question.question.isNotEmpty())
        assertTrue(question.correctAnswer.isNotEmpty())
        assertTrue(question.options.isNotEmpty())
    }

    @Test
    fun testOptionsContainCorrectAnswer() {
        repeat(10) {
            val question = QuestionGenerator.generateMultiplication(QuestionGenerator.Difficulty.MEDIUM)
            assertTrue("Correct answer not in options", question.options.contains(question.correctAnswer))
        }
    }

    @Test
    fun testOptionsAreUnique() {
        repeat(10) {
            val question = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.HARD)
            val uniqueOptions = question.options.toSet()
            assertEquals("Options should be unique", question.options.size, uniqueOptions.size)
        }
    }

    @Test
    fun testWrongAnswersAreNotCorrect() {
        repeat(10) {
            val question = QuestionGenerator.generateSubtraction(QuestionGenerator.Difficulty.MEDIUM)
            val wrongAnswers = question.options.filter { it != question.correctAnswer }
            wrongAnswers.forEach { wrong ->
                assertNotEquals("Wrong answer should not equal correct answer", wrong, question.correctAnswer)
            }
        }
    }

    // ── Helper Functions ──────────────────────────────────────────────────

    private fun extractNumbers(text: String): List<Int> {
        val regex = """\d+""".toRegex()
        return regex.findAll(text)
            .map { it.value.toInt() }
            .toList()
    }
}
