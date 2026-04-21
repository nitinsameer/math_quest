package com.nishaantech.mathwiz.ai

import com.nishaantech.mathwiz.data.model.QuizQuestion
import kotlin.random.Random

/**
 * Smart Question Generator - Generates unlimited practice questions algorithmically
 * No hardcoded questions needed, all generated on-the-fly based on difficulty level
 */
object QuestionGenerator {

    enum class Difficulty { EASY, MEDIUM, HARD }

    // ── Addition ──────────────────────────────────────────────────────────

    fun generateAddition(difficulty: Difficulty): QuizQuestion {
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(5, 36), Random.nextInt(5, 36))
            Difficulty.MEDIUM -> Pair(Random.nextInt(50, 201), Random.nextInt(50, 201))
            Difficulty.HARD -> Pair(Random.nextInt(100, 501), Random.nextInt(100, 501))
        }
        val answer = a + b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 20)
        return QuizQuestion(
            question = "$a + $b = ?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    fun generateAdditionWordProblem(difficulty: Difficulty): QuizQuestion {
        val templates = listOf(
            Triple("marbles", "friend gives", "now"),
            Triple("stickers", "bought", "total"),
            Triple("books", "received", "altogether"),
            Triple("coins", "found", "now has")
        )
        val (item, action, ending) = templates.random()
        
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(10, 51), Random.nextInt(10, 51))
            Difficulty.MEDIUM -> Pair(Random.nextInt(50, 151), Random.nextInt(50, 151))
            Difficulty.HARD -> Pair(Random.nextInt(100, 301), Random.nextInt(100, 301))
        }
        val answer = a + b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 15)
        
        return QuizQuestion(
            question = "Ravi has $a $item. His $action $b more. How many does he have $ending?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    // ── Subtraction ───────────────────────────────────────────────────────

    fun generateSubtraction(difficulty: Difficulty): QuizQuestion {
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> {
                val larger = Random.nextInt(20, 51)
                val smaller = Random.nextInt(5, larger)
                Pair(larger, smaller)
            }
            Difficulty.MEDIUM -> {
                val larger = Random.nextInt(60, 201)
                val smaller = Random.nextInt(20, larger)
                Pair(larger, smaller)
            }
            Difficulty.HARD -> {
                val larger = Random.nextInt(200, 1001)
                val smaller = Random.nextInt(100, larger)
                Pair(larger, smaller)
            }
        }
        val answer = a - b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 15)
        return QuizQuestion(
            question = "$a - $b = ?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    fun generateSubtractionWordProblem(difficulty: Difficulty): QuizQuestion {
        val templates = listOf(
            Triple("apples", "ate", "left"),
            Triple("rupees", "spent", "remaining"),
            Triple("pages", "read", "still to read"),
            Triple("students", "went home", "stayed")
        )
        val (item, action, ending) = templates.random()
        
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> {
                val larger = Random.nextInt(20, 61)
                val smaller = Random.nextInt(10, larger)
                Pair(larger, smaller)
            }
            Difficulty.MEDIUM -> {
                val larger = Random.nextInt(60, 201)
                val smaller = Random.nextInt(30, larger)
                Pair(larger, smaller)
            }
            Difficulty.HARD -> {
                val larger = Random.nextInt(200, 1001)
                val smaller = Random.nextInt(100, larger)
                Pair(larger, smaller)
            }
        }
        val answer = a - b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 20)
        
        return QuizQuestion(
            question = "There were $a $item. Someone $action $b. How many are $ending?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    // ── Multiplication ────────────────────────────────────────────────────

    fun generateMultiplication(difficulty: Difficulty): QuizQuestion {
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(2, 6), Random.nextInt(2, 11))
            Difficulty.MEDIUM -> Pair(Random.nextInt(6, 10), Random.nextInt(4, 13))
            Difficulty.HARD -> Pair(Random.nextInt(7, 13), Random.nextInt(7, 13))
        }
        val answer = a * b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 10)
        return QuizQuestion(
            question = "$a × $b = ?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    fun generateMultiplicationWordProblem(difficulty: Difficulty): QuizQuestion {
        val templates = listOf(
            Triple("boxes", "pencils in each", "total pencils"),
            Triple("bags", "apples in each", "total apples"),
            Triple("rows", "chairs in each", "total chairs"),
            Triple("packets", "biscuits in each", "total biscuits")
        )
        val (container, item, result) = templates.random()
        
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(2, 6), Random.nextInt(3, 11))
            Difficulty.MEDIUM -> Pair(Random.nextInt(5, 11), Random.nextInt(6, 13))
            Difficulty.HARD -> Pair(Random.nextInt(8, 16), Random.nextInt(8, 16))
        }
        val answer = a * b
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 12)
        
        return QuizQuestion(
            question = "There are $a $container with $b $item. How many $result?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    // ── Division ──────────────────────────────────────────────────────────

    fun generateDivision(difficulty: Difficulty): QuizQuestion {
        val divisor = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(2, 6)
            Difficulty.MEDIUM -> Random.nextInt(4, 9)
            Difficulty.HARD -> Random.nextInt(6, 13)
        }
        val quotient = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(2, 11)
            Difficulty.MEDIUM -> Random.nextInt(5, 13)
            Difficulty.HARD -> Random.nextInt(8, 16)
        }
        val dividend = divisor * quotient
        val wrongAnswers = generateWrongAnswers(quotient, 3, variance = 5)
        
        return QuizQuestion(
            question = "$dividend ÷ $divisor = ?",
            correctAnswer = "$quotient",
            options = (listOf("$quotient") + wrongAnswers).shuffled()
        )
    }

    fun generateDivisionWordProblem(difficulty: Difficulty): QuizQuestion {
        val templates = listOf(
            Triple("sweets", "friends", "each gets"),
            Triple("rupees", "people", "each receives"),
            Triple("books", "shelves", "per shelf"),
            Triple("marbles", "bags", "in each bag")
        )
        val (item, divider, result) = templates.random()
        
        val divisor = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(2, 6)
            Difficulty.MEDIUM -> Random.nextInt(4, 9)
            Difficulty.HARD -> Random.nextInt(6, 11)
        }
        val quotient = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(3, 11)
            Difficulty.MEDIUM -> Random.nextInt(6, 16)
            Difficulty.HARD -> Random.nextInt(10, 21)
        }
        val dividend = divisor * quotient
        val wrongAnswers = generateWrongAnswers(quotient, 3, variance = 5)
        
        return QuizQuestion(
            question = "Share $dividend $item equally among $divisor $divider. How many does $result?",
            correctAnswer = "$quotient",
            options = (listOf("$quotient") + wrongAnswers).shuffled()
        )
    }

    // ── Fractions ─────────────────────────────────────────────────────────

    fun generateFractionOfNumber(difficulty: Difficulty): QuizQuestion {
        val fractions = when (difficulty) {
            Difficulty.EASY -> listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4))
            Difficulty.MEDIUM -> listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(2, 3), Pair(3, 4))
            Difficulty.HARD -> listOf(Pair(2, 3), Pair(3, 4), Pair(2, 5), Pair(3, 5), Pair(4, 5))
        }
        val (numerator, denominator) = fractions.random()
        
        val multiplier = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(2, 7)
            Difficulty.MEDIUM -> Random.nextInt(3, 9)
            Difficulty.HARD -> Random.nextInt(4, 11)
        }
        val number = denominator * multiplier
        val answer = (number * numerator) / denominator
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 5)
        
        return QuizQuestion(
            question = "$numerator/$denominator of $number = ?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    // ── Numbers & Place Value ─────────────────────────────────────────────

    fun generatePlaceValue(difficulty: Difficulty): QuizQuestion {
        val number = when (difficulty) {
            Difficulty.EASY -> Random.nextInt(100, 1000)
            Difficulty.MEDIUM -> Random.nextInt(100, 1000)
            Difficulty.HARD -> Random.nextInt(1000, 10000)
        }
        
        val places = listOf("ones", "tens", "hundreds")
        val place = if (difficulty == Difficulty.HARD && number >= 1000) {
            listOf("ones", "tens", "hundreds", "thousands").random()
        } else {
            places.random()
        }
        
        val answer = when (place) {
            "ones" -> number % 10
            "tens" -> (number / 10) % 10
            "hundreds" -> (number / 100) % 10
            "thousands" -> (number / 1000) % 10
            else -> 0
        }
        
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 3)
        
        return QuizQuestion(
            question = "What is the $place digit in $number?",
            correctAnswer = "$answer",
            options = (listOf("$answer") + wrongAnswers).shuffled()
        )
    }

    fun generateComparison(difficulty: Difficulty): QuizQuestion {
        val (a, b) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(10, 100), Random.nextInt(10, 100))
            Difficulty.MEDIUM -> Pair(Random.nextInt(100, 1000), Random.nextInt(100, 1000))
            Difficulty.HARD -> Pair(Random.nextInt(1000, 10000), Random.nextInt(1000, 10000))
        }
        
        val answer = if (a > b) "$a" else "$b"
        val wrongAnswer = if (a > b) "$b" else "$a"
        val otherWrongs = generateWrongAnswers(a.coerceAtLeast(b), 2, variance = 50)
        
        return QuizQuestion(
            question = "Which is GREATER: $a or $b?",
            correctAnswer = answer,
            options = (listOf(answer, wrongAnswer) + otherWrongs).shuffled()
        )
    }

    // ── Time ──────────────────────────────────────────────────────────────

    fun generateTimeAddition(difficulty: Difficulty): QuizQuestion {
        val startHour = Random.nextInt(1, 12)
        val startMin = Random.nextInt(0, 60)
        
        val (addHours, addMins) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(1, 3), Random.nextInt(0, 31) * 15)
            Difficulty.MEDIUM -> Pair(Random.nextInt(1, 5), Random.nextInt(10, 46))
            Difficulty.HARD -> Pair(Random.nextInt(2, 7), Random.nextInt(15, 56))
        }
        
        val totalMins = startMin + addMins
        val endMin = totalMins % 60
        val carryHour = totalMins / 60
        val endHour = ((startHour + addHours + carryHour - 1) % 12) + 1
        
        val answer = String.format("%d:%02d", endHour, endMin)
        val wrongAnswers = listOf(
            String.format("%d:%02d", (endHour % 12) + 1, endMin),
            String.format("%d:%02d", endHour, (endMin + 10) % 60),
            String.format("%d:%02d", (endHour + 1) % 12 + 1, endMin)
        )
        
        return QuizQuestion(
            question = "Start time: $startHour:${String.format("%02d", startMin)}. Add $addHours h $addMins min. End time?",
            correctAnswer = answer,
            options = (listOf(answer) + wrongAnswers).shuffled()
        )
    }

    // ── Money ─────────────────────────────────────────────────────────────

    fun generateMoneyProblem(difficulty: Difficulty): QuizQuestion {
        val items = listOf("pen", "book", "toy", "snack", "eraser")
        val item = items.random()
        
        val (price, quantity) = when (difficulty) {
            Difficulty.EASY -> Pair(Random.nextInt(5, 21), Random.nextInt(2, 6))
            Difficulty.MEDIUM -> Pair(Random.nextInt(15, 51), Random.nextInt(3, 8))
            Difficulty.HARD -> Pair(Random.nextInt(40, 101), Random.nextInt(5, 13))
        }
        
        val answer = price * quantity
        val wrongAnswers = generateWrongAnswers(answer, 3, variance = 20)
        
        return QuizQuestion(
            question = "A $item costs ₹$price. Buy $quantity. Total cost?",
            correctAnswer = "₹$answer",
            options = (listOf("₹$answer") + wrongAnswers.map { "₹$it" }).shuffled()
        )
    }

    // ── Geometry ──────────────────────────────────────────────────────────

    fun generatePerimeter(difficulty: Difficulty): QuizQuestion {
        val isSquare = Random.nextBoolean()
        
        return if (isSquare) {
            val side = when (difficulty) {
                Difficulty.EASY -> Random.nextInt(5, 16)
                Difficulty.MEDIUM -> Random.nextInt(10, 26)
                Difficulty.HARD -> Random.nextInt(15, 41)
            }
            val answer = side * 4
            val wrongAnswers = generateWrongAnswers(answer, 3, variance = 10)
            
            QuizQuestion(
                question = "Perimeter of a square with side $side cm?",
                correctAnswer = "$answer cm",
                options = (listOf("$answer cm") + wrongAnswers.map { "$it cm" }).shuffled()
            )
        } else {
            val length = when (difficulty) {
                Difficulty.EASY -> Random.nextInt(6, 16)
                Difficulty.MEDIUM -> Random.nextInt(10, 26)
                Difficulty.HARD -> Random.nextInt(15, 41)
            }
            val width = Random.nextInt((length * 0.4).toInt(), (length * 0.8).toInt())
            val answer = 2 * (length + width)
            val wrongAnswers = generateWrongAnswers(answer, 3, variance = 10)
            
            QuizQuestion(
                question = "Perimeter of rectangle $length cm × $width cm?",
                correctAnswer = "$answer cm",
                options = (listOf("$answer cm") + wrongAnswers.map { "$it cm" }).shuffled()
            )
        }
    }

    fun generateArea(difficulty: Difficulty): QuizQuestion {
        val isSquare = Random.nextBoolean()
        
        return if (isSquare) {
            val side = when (difficulty) {
                Difficulty.EASY -> Random.nextInt(4, 11)
                Difficulty.MEDIUM -> Random.nextInt(8, 16)
                Difficulty.HARD -> Random.nextInt(12, 21)
            }
            val answer = side * side
            val wrongAnswers = generateWrongAnswers(answer, 3, variance = 15)
            
            QuizQuestion(
                question = "Area of square with side $side cm?",
                correctAnswer = "$answer sq cm",
                options = (listOf("$answer sq cm") + wrongAnswers.map { "$it sq cm" }).shuffled()
            )
        } else {
            val length = when (difficulty) {
                Difficulty.EASY -> Random.nextInt(5, 13)
                Difficulty.MEDIUM -> Random.nextInt(8, 18)
                Difficulty.HARD -> Random.nextInt(12, 26)
            }
            val width = Random.nextInt((length * 0.5).toInt(), (length * 0.9).toInt())
            val answer = length * width
            val wrongAnswers = generateWrongAnswers(answer, 3, variance = 20)
            
            QuizQuestion(
                question = "Area of rectangle $length cm × $width cm?",
                correctAnswer = "$answer sq cm",
                options = (listOf("$answer sq cm") + wrongAnswers.map { "$it sq cm" }).shuffled()
            )
        }
    }

    // ── Helper Functions ──────────────────────────────────────────────────

    /**
     * Generate plausible wrong answers that are close to the correct answer
     */
    private fun generateWrongAnswers(correctAnswer: Int, count: Int, variance: Int): List<String> {
        val wrongs = mutableSetOf<Int>()
        val attempts = count * 10 // Prevent infinite loop
        var attemptCount = 0
        
        while (wrongs.size < count && attemptCount < attempts) {
            attemptCount++
            val offset = Random.nextInt(-variance, variance + 1)
            val wrong = (correctAnswer + offset).coerceAtLeast(0)
            if (wrong != correctAnswer && wrong !in wrongs) {
                wrongs.add(wrong)
            }
        }
        
        // If we couldn't generate enough, add some fallbacks
        while (wrongs.size < count) {
            wrongs.add((correctAnswer + Random.nextInt(1, variance + 1)).coerceAtLeast(0))
        }
        
        return wrongs.take(count).map { it.toString() }
    }

    /**
     * Generate a mixed set of questions for a chapter
     */
    fun generateQuestionSet(chapterId: String, difficulty: Difficulty, count: Int = 10): List<QuizQuestion> {
        val questions = mutableListOf<QuizQuestion>()
        
        repeat(count) {
            val question = when (chapterId) {
                "add" -> if (Random.nextBoolean()) generateAddition(difficulty) else generateAdditionWordProblem(difficulty)
                "sub" -> if (Random.nextBoolean()) generateSubtraction(difficulty) else generateSubtractionWordProblem(difficulty)
                "mul" -> if (Random.nextBoolean()) generateMultiplication(difficulty) else generateMultiplicationWordProblem(difficulty)
                "div" -> if (Random.nextBoolean()) generateDivision(difficulty) else generateDivisionWordProblem(difficulty)
                "frac" -> generateFractionOfNumber(difficulty)
                "num" -> if (Random.nextBoolean()) generatePlaceValue(difficulty) else generateComparison(difficulty)
                "time" -> generateTimeAddition(difficulty)
                "mon" -> generateMoneyProblem(difficulty)
                "shp" -> if (Random.nextBoolean()) generatePerimeter(difficulty) else generateArea(difficulty)
                else -> generateAddition(difficulty) // Fallback
            }
            questions.add(question)
        }
        
        return questions
    }
}
