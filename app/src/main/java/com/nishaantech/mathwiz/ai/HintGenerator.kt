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
     * Generate progressive hints for a question.
     * Uses question's own hints if available, otherwise falls back to rule-based generation.
     * Returns 3 hints of increasing helpfulness.
     */
    fun generateHints(question: QuizQuestion): List<Hint> {
        // Use embedded hints from the question if present
        if (question.hints.isNotEmpty()) {
            return question.hints.mapIndexed { index, text ->
                Hint(level = index + 1, text = text, visual = hintEmoji(index))
            }.take(3)
        }
        // Fall back to rule-based generation
        return generateRuleBasedHints(question)
    }

    private fun hintEmoji(index: Int) = when (index) {
        0 -> "💡"
        1 -> "🔍"
        else -> "🎯"
    }

    private fun generateRuleBasedHints(question: QuizQuestion): List<Hint> {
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
            questionText.contains("÷") || questionText.contains("divide") || 
            questionText.contains("share") || questionText.contains("equally") -> {
                generateDivisionHints(question)
            }
            
            // Fractions
            questionText.contains("fraction") || questionText.contains("half") ||
            questionText.contains("quarter") || questionText.contains("simplify") -> {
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

            // English — grammar / parts of speech
            questionText.contains("noun") || questionText.contains("verb") ||
            questionText.contains("adjective") || questionText.contains("pronoun") ||
            questionText.contains("adverb") || questionText.contains("tense") ||
            questionText.contains("plural") || questionText.contains("article") -> {
                generateEnglishGrammarHints(question)
            }

            // GK — capitals / countries / science
            questionText.contains("capital") || questionText.contains("country") ||
            questionText.contains("planet") || questionText.contains("invented") ||
            questionText.contains("discovered") -> {
                generateGKHints(question)
            }

            // EVS — environment / health
            questionText.contains("plant") || questionText.contains("animal") ||
            questionText.contains("oxygen") || questionText.contains("pollution") ||
            questionText.contains("vitamin") || questionText.contains("disease") -> {
                generateEVSHints(question)
            }

            // Hindi
            questionText.contains("संज्ञा") || questionText.contains("सर्वनाम") ||
            questionText.contains("क्रिया") || questionText.contains("वर्णमाला") ||
            questionText.contains("काल") -> {
                generateHindiHints(question)
            }

            // Computer
            questionText.contains("computer") || questionText.contains("internet") ||
            questionText.contains("software") || questionText.contains("hardware") ||
            questionText.contains("full form") -> {
                generateComputerHints(question)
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

    // ── English Grammar Hints ─────────────────────────────────────────────

    private fun generateEnglishGrammarHints(question: QuizQuestion): List<Hint> {
        val q = question.question.lowercase()
        return when {
            q.contains("plural") -> listOf(
                Hint(1, "Think about how we make words mean 'more than one'.", "📝"),
                Hint(2, "Most words just add -s. Words ending in -x, -ch, -sh add -es.", "🔤"),
                Hint(3, "Some words change completely: child→children, mouse→mice, man→men.", "💡"),
            )
            q.contains("tense") || q.contains("past") || q.contains("present") || q.contains("future") -> listOf(
                Hint(1, "Think about WHEN the action happens — past, now, or future.", "⏰"),
                Hint(2, "Past tense often ends in -ed (regular) or changes form (irregular).", "📖"),
                Hint(3, "Future uses 'will'. Present continuous uses 'is/am/are + -ing'.", "💡"),
            )
            q.contains("article") -> listOf(
                Hint(1, "Articles are 'a', 'an', and 'the'.", "📌"),
                Hint(2, "Use 'an' before vowel sounds (a, e, i, o, u). Use 'a' before consonant sounds.", "🔤"),
                Hint(3, "Trick: say it aloud — 'an apple' sounds right, 'a apple' doesn't.", "💡"),
            )
            else -> listOf(
                Hint(1, "Think about the role of the word in the sentence.", "📖"),
                Hint(2, "Nouns = names, Verbs = actions, Adjectives = describe nouns.", "🔤"),
                Hint(3, "Read the sentence and ask: what is this word doing?", "💡"),
            )
        }
    }

    // ── GK Hints ──────────────────────────────────────────────────────────

    private fun generateGKHints(question: QuizQuestion): List<Hint> {
        val q = question.question.lowercase()
        return when {
            q.contains("capital") -> listOf(
                Hint(1, "A capital city is where the government of a country is located.", "🏛️"),
                Hint(2, "Think about which city is the most important/official city of that country.", "🌍"),
                Hint(3, "Eliminate options that are famous cities but not capitals (e.g. Mumbai is not India's capital).", "💡"),
            )
            q.contains("planet") -> listOf(
                Hint(1, "Our solar system has 8 planets orbiting the Sun.", "🌌"),
                Hint(2, "Order from Sun: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.", "🔭"),
                Hint(3, "Use the mnemonic: My Very Educated Mother Just Served Us Nachos.", "💡"),
            )
            q.contains("invented") || q.contains("discovered") -> listOf(
                Hint(1, "Think about the time period and field of the invention.", "🔬"),
                Hint(2, "Eliminate options that are from a different era or field.", "🧪"),
                Hint(3, "Famous inventors: Edison=bulb, Bell=telephone, Wright Brothers=airplane.", "💡"),
            )
            else -> listOf(
                Hint(1, "Think about what you know about this topic from your studies.", "📚"),
                Hint(2, "Eliminate the options that are clearly wrong first.", "❌"),
                Hint(3, "Use process of elimination to narrow down to the right answer.", "💡"),
            )
        }
    }

    // ── EVS Hints ─────────────────────────────────────────────────────────

    private fun generateEVSHints(question: QuizQuestion): List<Hint> {
        val q = question.question.lowercase()
        return when {
            q.contains("plant") || q.contains("photosynthesis") -> listOf(
                Hint(1, "Plants make their own food using sunlight, water, and air.", "🌱"),
                Hint(2, "The green part of plants (chlorophyll) captures sunlight.", "☀️"),
                Hint(3, "Roots absorb water, leaves make food, stems transport nutrients.", "💡"),
            )
            q.contains("vitamin") || q.contains("disease") || q.contains("health") -> listOf(
                Hint(1, "Think about which vitamin or nutrient is associated with this.", "🏥"),
                Hint(2, "Vitamin C = scurvy, Vitamin D = rickets, Iron = anemia.", "💊"),
                Hint(3, "Diseases caused by bacteria (typhoid), virus (cold), protozoa (malaria).", "💡"),
            )
            q.contains("pollution") || q.contains("environment") -> listOf(
                Hint(1, "Think about what causes harm to air, water, or soil.", "🌍"),
                Hint(2, "Renewable = solar, wind, water. Non-renewable = coal, petrol.", "♻️"),
                Hint(3, "3 R's: Reduce, Reuse, Recycle to protect the environment.", "💡"),
            )
            else -> listOf(
                Hint(1, "Think about living things and their environment.", "🌿"),
                Hint(2, "Consider the relationship between plants, animals, and nature.", "🔗"),
                Hint(3, "Use what you know about science and nature to find the answer.", "💡"),
            )
        }
    }

    // ── Hindi Hints ───────────────────────────────────────────────────────

    private fun generateHindiHints(question: QuizQuestion): List<Hint> {
        val q = question.question
        return when {
            q.contains("संज्ञा") -> listOf(
                Hint(1, "संज्ञा = किसी व्यक्ति, स्थान, वस्तु या भाव का नाम।", "📝"),
                Hint(2, "राम, दिल्ली, किताब — ये सब संज्ञा हैं।", "🔤"),
                Hint(3, "जो शब्द किसी का नाम बताए, वह संज्ञा है।", "💡"),
            )
            q.contains("काल") -> listOf(
                Hint(1, "काल = क्रिया के होने का समय।", "⏰"),
                Hint(2, "तीन काल: भूत (हुआ), वर्तमान (हो रहा है), भविष्य (होगा)।", "📖"),
                Hint(3, "'खाता है' = वर्तमान, 'खाया' = भूत, 'खाएगा' = भविष्य।", "💡"),
            )
            q.contains("वर्णमाला") || q.contains("स्वर") || q.contains("व्यंजन") -> listOf(
                Hint(1, "हिंदी वर्णमाला में 11 स्वर और 33 व्यंजन होते हैं।", "अ"),
                Hint(2, "स्वर = अ, आ, इ, ई, उ, ऊ, ए, ऐ, ओ, औ, अं।", "🔤"),
                Hint(3, "व्यंजन = क, ख, ग... (33 व्यंजन, 4 संयुक्त व्यंजन)।", "💡"),
            )
            else -> listOf(
                Hint(1, "प्रश्न को ध्यान से पढ़ें और सोचें।", "📖"),
                Hint(2, "व्याकरण के नियमों को याद करें।", "🔤"),
                Hint(3, "गलत विकल्पों को हटाकर सही उत्तर खोजें।", "💡"),
            )
        }
    }

    // ── Computer Hints ────────────────────────────────────────────────────

    private fun generateComputerHints(question: QuizQuestion): List<Hint> {
        val q = question.question.lowercase()
        return when {
            q.contains("full form") -> listOf(
                Hint(1, "Think about what each letter in the abbreviation stands for.", "💻"),
                Hint(2, "Common full forms: CPU=Central Processing Unit, RAM=Random Access Memory.", "🔤"),
                Hint(3, "HTTP=HyperText Transfer Protocol, HTML=HyperText Markup Language.", "💡"),
            )
            q.contains("input") || q.contains("output") -> listOf(
                Hint(1, "Input devices send data INTO the computer. Output devices show results.", "⌨️"),
                Hint(2, "Input: keyboard, mouse, scanner. Output: monitor, printer, speaker.", "🖥️"),
                Hint(3, "Ask: does this device give information TO the computer or FROM it?", "💡"),
            )
            q.contains("software") || q.contains("hardware") -> listOf(
                Hint(1, "Hardware = physical parts you can touch. Software = programs you run.", "🖥️"),
                Hint(2, "Hardware: monitor, keyboard, CPU. Software: Windows, MS Word, games.", "💾"),
                Hint(3, "If you can touch it, it's hardware. If it's a program, it's software.", "💡"),
            )
            else -> listOf(
                Hint(1, "Think about what you know about computers and technology.", "💻"),
                Hint(2, "Consider the function or purpose of what's being asked.", "🔍"),
                Hint(3, "Eliminate clearly wrong options and choose the most logical answer.", "💡"),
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
