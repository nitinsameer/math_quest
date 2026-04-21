package com.nishaantech.mathwiz.ai

import com.nishaantech.mathwiz.data.model.QuizQuestion

/**
 * Intelligent Hint System - Provides step-by-step hints using rule-based AI
 * Analyzes question patterns and generates contextual hints without giving away the answer
 */
object HintGenerator {

    data class Hint(
        val level: Int,           // 1 = gentle nudge, 2 = more help, 3 = almost there
        val text: String,
        val visual: String? = null // Optional emoji or visual aid
    )

    /**
     * Generate progressive hints for a question
     * Returns 3 hints of increasing helpfulness
     */
    fun generateHints(question: QuizQuestion): List<Hint> {
        val questionText = question.question.lowercase()
        
        return when {
            // Addition
            questionText.contains("+") || questionText.contains("add") || 
            questionText.contains("total") || questionText.contains("altogether") -> {
                generateAdditionHints(question)
            }
            
            // Subtraction
            questionText.contains("-") || questionText.contains("subtract") || 
            questionText.contains("left") || questionText.contains("remaining") ||
            questionText.contains("difference") -> {
                generateSubtractionHints(question)
            }
            
            // Multiplication
            questionText.contains("×") || questionText.contains("*") || 
            questionText.contains("multiply") || questionText.contains("times") ||
            questionText.contains("each") && questionText.contains("total") -> {
                generateMultiplicationHints(question)
            }
            
            // Division
            questionText.contains("÷") || questionText.contains("/") || 
            questionText.contains("divide") || questionText.contains("share") ||
            questionText.contains("equally") -> {
                generateDivisionHints(question)
            }
            
            // Fractions
            questionText.contains("/") && !questionText.contains("÷") -> {
                generateFractionHints(question)
            }
            
            // Place Value
            questionText.contains("digit") || questionText.contains("place value") -> {
                generatePlaceValueHints(question)
            }
            
            // Comparison
            questionText.contains("greater") || questionText.contains("smaller") ||
            questionText.contains("largest") || questionText.contains("biggest") -> {
                generateComparisonHints(question)
            }
            
            // Time
            questionText.contains("time") || questionText.contains("hour") ||
            questionText.contains("minute") || questionText.contains("o'clock") -> {
                generateTimeHints(question)
            }
            
            // Money
            questionText.contains("₹") || questionText.contains("rupee") ||
            questionText.contains("cost") || questionText.contains("price") -> {
                generateMoneyHints(question)
            }
            
            // Geometry
            questionText.contains("perimeter") || questionText.contains("area") ||
            questionText.contains("square") || questionText.contains("rectangle") -> {
                generateGeometryHints(question)
            }
            
            else -> generateGenericHints(question)
        }
    }

    // ── Addition Hints ────────────────────────────────────────────────────

    private fun generateAdditionHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val a = numbers[0]
            val b = numbers[1]
            listOf(
                Hint(1, "Think about combining $a and $b together.", "➕"),
                Hint(2, "Start with $a, then count up by $b. What do you get?", "🔢"),
                Hint(3, "Break it down: $a + ${b/10*10} = ${a + b/10*10}, then add ${b%10} more.", "💡")
            )
        } else {
            listOf(
                Hint(1, "Look for the numbers you need to add together.", "👀"),
                Hint(2, "Addition means combining or putting together.", "➕"),
                Hint(3, "Add the numbers step by step, starting from the smallest.", "📊")
            )
        }
    }

    // ── Subtraction Hints ─────────────────────────────────────────────────

    private fun generateSubtractionHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val a = numbers[0]
            val b = numbers[1]
            listOf(
                Hint(1, "You're taking away $b from $a. What's left?", "➖"),
                Hint(2, "Start with $a and count backwards by $b.", "⬅️"),
                Hint(3, "Think: $a - ${b/10*10} = ${a - b/10*10}, then subtract ${b%10} more.", "💡")
            )
        } else {
            listOf(
                Hint(1, "Find the larger number and the smaller number.", "🔍"),
                Hint(2, "Subtraction means taking away or finding the difference.", "➖"),
                Hint(3, "Take away the smaller number from the larger one.", "📉")
            )
        }
    }

    // ── Multiplication Hints ──────────────────────────────────────────────

    private fun generateMultiplicationHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val a = numbers[0]
            val b = numbers[1]
            val isWordProblem = question.question.contains("each") || 
                               question.question.contains("groups")
            
            if (isWordProblem) {
                listOf(
                    Hint(1, "You have $a groups with $b in each group.", "📦"),
                    Hint(2, "Multiply: $a × $b. Think of your times tables!", "✖️"),
                    Hint(3, "Or add $b repeatedly $a times: ${List(minOf(a, 5)) { "$b" }.joinToString(" + ")}${if (a > 5) "..." else ""}", "➕")
                )
            } else {
                listOf(
                    Hint(1, "Use your times tables: $a × $b = ?", "✖️"),
                    Hint(2, "Think: $a groups of $b, or $b groups of $a.", "🔢"),
                    Hint(3, "Break it down: $a × ${b/2} = ${a * (b/2)}, then double it!", "💡")
                )
            }
        } else {
            listOf(
                Hint(1, "Look for the numbers to multiply.", "👀"),
                Hint(2, "Multiplication is repeated addition.", "✖️"),
                Hint(3, "Use your times tables to find the answer.", "📚")
            )
        }
    }

    // ── Division Hints ────────────────────────────────────────────────────

    private fun generateDivisionHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val dividend = numbers[0]
            val divisor = numbers[1]
            listOf(
                Hint(1, "You're sharing $dividend equally into $divisor groups.", "➗"),
                Hint(2, "Think: $divisor × ? = $dividend. What number fits?", "🤔"),
                Hint(3, "Use your times tables backwards: If $divisor × ${dividend/divisor} = $dividend, then $dividend ÷ $divisor = ${dividend/divisor}", "💡")
            )
        } else {
            listOf(
                Hint(1, "Find the number being divided and what it's divided by.", "🔍"),
                Hint(2, "Division is sharing equally or grouping.", "➗"),
                Hint(3, "Think of multiplication backwards to solve division.", "🔄")
            )
        }
    }

    // ── Fraction Hints ────────────────────────────────────────────────────

    private fun generateFractionHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (question.question.contains("of") && numbers.size >= 3) {
            val numerator = numbers[0]
            val denominator = numbers[1]
            val whole = numbers[2]
            listOf(
                Hint(1, "First, find 1/$denominator of $whole by dividing.", "🍕"),
                Hint(2, "$whole ÷ $denominator = ${whole/denominator}. That's one part.", "➗"),
                Hint(3, "Now multiply by $numerator: ${whole/denominator} × $numerator = ${(whole/denominator) * numerator}", "✖️")
            )
        } else if (question.question.contains("simplify")) {
            listOf(
                Hint(1, "Find a number that divides both top and bottom.", "🔍"),
                Hint(2, "Look for common factors of the numerator and denominator.", "🔢"),
                Hint(3, "Divide both numbers by their greatest common factor.", "➗")
            )
        } else {
            listOf(
                Hint(1, "The bottom number tells you how many equal parts.", "📊"),
                Hint(2, "The top number tells you how many parts to take.", "🎯"),
                Hint(3, "Divide the whole by the bottom, then multiply by the top.", "💡")
            )
        }
    }

    // ── Place Value Hints ─────────────────────────────────────────────────

    private fun generatePlaceValueHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.isNotEmpty()) {
            val number = numbers[0]
            val place = when {
                question.question.contains("ones") -> "ones"
                question.question.contains("tens") -> "tens"
                question.question.contains("hundreds") -> "hundreds"
                question.question.contains("thousands") -> "thousands"
                else -> "digit"
            }
            
            listOf(
                Hint(1, "Look at the number $number and find the $place place.", "🔍"),
                Hint(2, "Remember: ones is the last digit, tens is second from right, hundreds is third.", "📍"),
                Hint(3, "In $number, count from the right: ${number.toString().reversed().mapIndexed { i, c -> 
                    when(i) {
                        0 -> "$c (ones)"
                        1 -> "$c (tens)"
                        2 -> "$c (hundreds)"
                        else -> "$c"
                    }
                }.reversed().joinToString(", ")}", "💡")
            )
        } else {
            listOf(
                Hint(1, "Identify which place value you're looking for.", "👀"),
                Hint(2, "Count positions from right to left: ones, tens, hundreds.", "➡️"),
                Hint(3, "The rightmost digit is always the ones place.", "📌")
            )
        }
    }

    // ── Comparison Hints ──────────────────────────────────────────────────

    private fun generateComparisonHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val a = numbers[0]
            val b = numbers[1]
            listOf(
                Hint(1, "Compare $a and $b. Which has more?", "⚖️"),
                Hint(2, "Look at the digits from left to right. Which is bigger?", "👀"),
                Hint(3, "Start comparing from the leftmost digit: ${a.toString()[0]} vs ${b.toString()[0]}", "🔢")
            )
        } else {
            listOf(
                Hint(1, "Find the numbers you need to compare.", "🔍"),
                Hint(2, "Compare digits starting from the left.", "➡️"),
                Hint(3, "The number with more digits is usually larger.", "📏")
            )
        }
    }

    // ── Time Hints ────────────────────────────────────────────────────────

    private fun generateTimeHints(question: QuizQuestion): List<Hint> {
        return listOf(
            Hint(1, "Break the time into hours and minutes separately.", "🕐"),
            Hint(2, "Add/subtract minutes first. If you get 60+ minutes, convert to hours.", "⏰"),
            Hint(3, "Remember: 60 minutes = 1 hour. Carry over when needed.", "💡")
        )
    }

    // ── Money Hints ───────────────────────────────────────────────────────

    private fun generateMoneyHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return if (numbers.size >= 2) {
            val price = numbers[0]
            val quantity = numbers[1]
            listOf(
                Hint(1, "Find the price of one item and how many you're buying.", "💰"),
                Hint(2, "Multiply the price (₹$price) by the quantity ($quantity).", "✖️"),
                Hint(3, "Calculate: ₹$price × $quantity = ₹${price * quantity}", "💡")
            )
        } else {
            listOf(
                Hint(1, "Identify the prices and quantities in the problem.", "🔍"),
                Hint(2, "Use multiplication or addition to find the total.", "➕"),
                Hint(3, "Don't forget to include the ₹ symbol in your answer!", "💵")
            )
        }
    }

    // ── Geometry Hints ────────────────────────────────────────────────────

    private fun generateGeometryHints(question: QuizQuestion): List<Hint> {
        val numbers = extractNumbers(question.question)
        
        return when {
            question.question.contains("perimeter") -> {
                if (question.question.contains("square") && numbers.isNotEmpty()) {
                    val side = numbers[0]
                    listOf(
                        Hint(1, "Perimeter means the distance around the shape.", "📐"),
                        Hint(2, "A square has 4 equal sides. Add all 4 sides.", "🔲"),
                        Hint(3, "Formula: 4 × side = 4 × $side = ${4 * side} cm", "💡")
                    )
                } else if (question.question.contains("rectangle") && numbers.size >= 2) {
                    val length = numbers[0]
                    val width = numbers[1]
                    listOf(
                        Hint(1, "Perimeter = add all sides of the rectangle.", "📏"),
                        Hint(2, "Rectangle has 2 lengths and 2 widths.", "▭"),
                        Hint(3, "Formula: 2×($length + $width) = 2×${length + width} = ${2 * (length + width)} cm", "💡")
                    )
                } else {
                    listOf(
                        Hint(1, "Perimeter is the total distance around the shape.", "🔄"),
                        Hint(2, "Add up all the sides.", "➕"),
                        Hint(3, "For squares: 4×side. For rectangles: 2×(length+width)", "📐")
                    )
                }
            }
            
            question.question.contains("area") -> {
                if (question.question.contains("square") && numbers.isNotEmpty()) {
                    val side = numbers[0]
                    listOf(
                        Hint(1, "Area means the space inside the shape.", "📦"),
                        Hint(2, "For a square: multiply side by itself.", "🔲"),
                        Hint(3, "Formula: side × side = $side × $side = ${side * side} sq cm", "💡")
                    )
                } else if (question.question.contains("rectangle") && numbers.size >= 2) {
                    val length = numbers[0]
                    val width = numbers[1]
                    listOf(
                        Hint(1, "Area is the space inside the rectangle.", "📦"),
                        Hint(2, "Multiply length by width.", "▭"),
                        Hint(3, "Formula: length × width = $length × $width = ${length * width} sq cm", "💡")
                    )
                } else {
                    listOf(
                        Hint(1, "Area measures the space inside a shape.", "📦"),
                        Hint(2, "For rectangles: length × width.", "✖️"),
                        Hint(3, "For squares: side × side.", "🔲")
                    )
                }
            }
            
            else -> listOf(
                Hint(1, "Identify the shape and what you need to find.", "🔍"),
                Hint(2, "Use the correct formula for that shape.", "📐"),
                Hint(3, "Remember your geometry formulas!", "📚")
            )
        }
    }

    // ── Generic Hints ─────────────────────────────────────────────────────

    private fun generateGenericHints(question: QuizQuestion): List<Hint> {
        return listOf(
            Hint(1, "Read the question carefully and identify what it's asking.", "📖"),
            Hint(2, "Look for key numbers and operations in the problem.", "🔍"),
            Hint(3, "Break the problem into smaller steps and solve one at a time.", "🪜")
        )
    }

    // ── Helper Functions ──────────────────────────────────────────────────

    /**
     * Extract all numbers from a question string
     */
    private fun extractNumbers(text: String): List<Int> {
        val regex = """\d+""".toRegex()
        return regex.findAll(text)
            .map { it.value.toInt() }
            .toList()
    }

    /**
     * Get a single hint by level (1, 2, or 3)
     */
    fun getHint(question: QuizQuestion, level: Int): Hint? {
        val hints = generateHints(question)
        return hints.getOrNull(level - 1)
    }

    /**
     * Get hint text for display
     */
    fun getHintText(question: QuizQuestion, level: Int): String {
        val hint = getHint(question, level)
        return hint?.let { "${it.visual ?: ""} ${it.text}".trim() } ?: "No hint available"
    }
}
