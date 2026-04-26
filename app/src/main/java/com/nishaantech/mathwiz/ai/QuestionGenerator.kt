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

    // ── Length ────────────────────────────────────────────────────────────

    fun generateLengthProblem(difficulty: Difficulty): QuizQuestion {
        val questions = when (difficulty) {
            Difficulty.EASY -> listOf(
                { val cm = Random.nextInt(1, 10) * 100; QuizQuestion("$cm cm = ___ m?", "${cm/100}", listOf("${cm/100}", "${cm/10}", "${cm*10}", "${cm/1000}").shuffled()) },
                { val m = Random.nextInt(2, 8); QuizQuestion("$m m = ___ cm?", "${m*100}", listOf("${m*100}", "${m*10}", "${m*1000}", "${m+100}").shuffled()) },
            )
            Difficulty.MEDIUM -> listOf(
                { val a = Random.nextInt(2, 6); val b = Random.nextInt(1, 5); val ans = a + b; QuizQuestion("${a}m + ${b}m = ?", "${ans}m", listOf("${ans}m","${ans+1}m","${ans-1}m","${ans+2}m").shuffled()) },
                { val total = Random.nextInt(5, 15); val used = Random.nextInt(1, total); QuizQuestion("Rope is ${total}m. Used ${used}m. Left?", "${total-used}m", listOf("${total-used}m","${total+used}m","${used}m","${total}m").shuffled()) },
            )
            Difficulty.HARD -> listOf(
                { val km = Random.nextInt(2, 8); QuizQuestion("$km km = ___ m?", "${km*1000}", listOf("${km*1000}","${km*100}","${km*10}","${km+1000}").shuffled()) },
                { val m = Random.nextInt(1500, 5000); QuizQuestion("${m}m = ___ km ___ m?", "${m/1000} km ${m%1000} m", listOf("${m/1000} km ${m%1000} m","${m/100} km ${m%100} m","${m} km","${m/1000+1} km").shuffled()) },
            )
        }
        return questions.random()()
    }

    fun generateWeightProblem(difficulty: Difficulty): QuizQuestion {
        val questions = when (difficulty) {
            Difficulty.EASY -> listOf(
                { val kg = Random.nextInt(1, 6); QuizQuestion("$kg kg = ___ g?", "${kg*1000}", listOf("${kg*1000}","${kg*100}","${kg+1000}","${kg*10}").shuffled()) },
                { val a = Random.nextInt(2, 8); val b = Random.nextInt(1, 5); QuizQuestion("${a}kg + ${b}kg = ?", "${a+b}kg", listOf("${a+b}kg","${a+b+1}kg","${a+b-1}kg","${a*b}kg").shuffled()) },
            )
            Difficulty.MEDIUM -> listOf(
                { val total = Random.nextInt(10, 20); val used = Random.nextInt(3, total); QuizQuestion("Bag has ${total}kg. Removed ${used}kg. Left?", "${total-used}kg", listOf("${total-used}kg","${total+used}kg","${used}kg","${total}kg").shuffled()) },
                { val g = Random.nextInt(1, 5) * 500; QuizQuestion("${g}g = ___ kg ___ g?", "${g/1000} kg ${g%1000} g", listOf("${g/1000} kg ${g%1000} g","${g/100} kg","${g} kg","${g/1000+1} kg").shuffled()) },
            )
            Difficulty.HARD -> listOf(
                { val a = Random.nextInt(2, 6); val b = Random.nextInt(200, 800); val c = Random.nextInt(1, 4); val d = Random.nextInt(100, 600); val totalG = a*1000+b+c*1000+d; QuizQuestion("${a}kg ${b}g + ${c}kg ${d}g = ?", "${totalG/1000}kg ${totalG%1000}g", listOf("${totalG/1000}kg ${totalG%1000}g","${a+c}kg ${b+d}g","${totalG}g","${a+c+1}kg").shuffled()) },
            )
        }
        return questions.random()()
    }

    // ── Subject-level mixed generators ────────────────────────────────────

    fun generateMathQuestion(difficulty: Difficulty): QuizQuestion {
        val generators = listOf(
            { generateAddition(difficulty) },
            { generateSubtraction(difficulty) },
            { generateMultiplication(difficulty) },
            { generateDivision(difficulty) },
            { generateFractionOfNumber(difficulty) },
            { generatePlaceValue(difficulty) },
            { generateMoneyProblem(difficulty) },
            { generatePerimeter(difficulty) },
        )
        return generators.random()()
    }

    fun generateEnglishQuestion(difficulty: Difficulty): QuizQuestion {
        val easy = listOf(
            QuizQuestion("Which is a NOUN?", "Book", listOf("Book","Run","Happy","Quickly").shuffled()),
            QuizQuestion("Which is a VERB?", "Jump", listOf("Jump","Table","Beautiful","Slowly").shuffled()),
            QuizQuestion("Which is an ADJECTIVE?", "Beautiful", listOf("Beautiful","Run","Book","Quickly").shuffled()),
            QuizQuestion("Plural of 'cat'?", "Cats", listOf("Cats","Cates","Caties","Catses").shuffled()),
            QuizQuestion("Plural of 'box'?", "Boxes", listOf("Boxes","Boxs","Boxies","Boxen").shuffled()),
            QuizQuestion("Opposite of 'hot'?", "Cold", listOf("Cold","Warm","Cool","Heat").shuffled()),
            QuizQuestion("Opposite of 'big'?", "Small", listOf("Small","Large","Huge","Tiny").shuffled()),
            QuizQuestion("Which article: ___ apple?", "An", listOf("An","A","The","No article").shuffled()),
            QuizQuestion("Which article: ___ book?", "A", listOf("A","An","The","No article").shuffled()),
            QuizQuestion("Past tense of 'go'?", "Went", listOf("Went","Goed","Gone","Going").shuffled()),
            QuizQuestion("Past tense of 'eat'?", "Ate", listOf("Ate","Eated","Eaten","Eating").shuffled()),
            QuizQuestion("Which is a PRONOUN?", "She", listOf("She","Book","Run","Happy").shuffled()),
        )
        val medium = listOf(
            QuizQuestion("Plural of 'child'?", "Children", listOf("Children","Childs","Childes","Childrens").shuffled()),
            QuizQuestion("Plural of 'mouse'?", "Mice", listOf("Mice","Mouses","Mices","Mousies").shuffled()),
            QuizQuestion("Comparative form of 'big'?", "Bigger", listOf("Bigger","Biggest","More big","Most big").shuffled()),
            QuizQuestion("Superlative form of 'good'?", "Best", listOf("Best","Better","Goodest","More good").shuffled()),
            QuizQuestion("Which is PRESENT CONTINUOUS?", "I am reading", listOf("I am reading","I read","I will read","I have read").shuffled()),
            QuizQuestion("Which is PAST CONTINUOUS?", "I was reading", listOf("I was reading","I read","I am reading","I will read").shuffled()),
            QuizQuestion("Opposite of 'strong'?", "Weak", listOf("Weak","Powerful","Mighty","Tough").shuffled()),
            QuizQuestion("Synonym of 'happy'?", "Joyful", listOf("Joyful","Sad","Angry","Tired").shuffled()),
        )
        val hard = listOf(
            QuizQuestion("Which is PRESENT PERFECT?", "I have eaten", listOf("I have eaten","I eat","I ate","I am eating").shuffled()),
            QuizQuestion("Which is PAST PERFECT?", "I had finished", listOf("I had finished","I finish","I finished","I am finishing").shuffled()),
            QuizQuestion("Convert to passive: She writes a letter.", "A letter is written by her", listOf("A letter is written by her","A letter was written","She is writing","Letter written").shuffled()),
            QuizQuestion("Which is a GERUND?", "Swimming is fun", listOf("Swimming is fun","I swim","Swam yesterday","Will swim").shuffled()),
            QuizQuestion("Plural of 'ox'?", "Oxen", listOf("Oxen","Oxes","Oxs","Oxies").shuffled()),
            QuizQuestion("Plural of 'crisis'?", "Crises", listOf("Crises","Crisises","Crisis","Crisies").shuffled()),
        )
        return when (difficulty) {
            Difficulty.EASY -> easy.random()
            Difficulty.MEDIUM -> (easy + medium).random()
            Difficulty.HARD -> (medium + hard).random()
        }
    }

    fun generateGKQuestion(difficulty: Difficulty): QuizQuestion {
        val easy = listOf(
            QuizQuestion("What is the capital of India?", "New Delhi", listOf("New Delhi","Mumbai","Kolkata","Chennai").shuffled()),
            QuizQuestion("What is India's national bird?", "Peacock", listOf("Peacock","Parrot","Eagle","Sparrow").shuffled()),
            QuizQuestion("What is India's national animal?", "Tiger", listOf("Tiger","Lion","Elephant","Leopard").shuffled()),
            QuizQuestion("How many continents are there?", "7", listOf("7","5","6","8").shuffled()),
            QuizQuestion("Which is the largest continent?", "Asia", listOf("Asia","Africa","Europe","North America").shuffled()),
            QuizQuestion("Which is the largest ocean?", "Pacific Ocean", listOf("Pacific Ocean","Atlantic Ocean","Indian Ocean","Arctic Ocean").shuffled()),
            QuizQuestion("What is the capital of England?", "London", listOf("London","Paris","Berlin","Rome").shuffled()),
            QuizQuestion("Which planet is the 'Red Planet'?", "Mars", listOf("Mars","Venus","Jupiter","Saturn").shuffled()),
            QuizQuestion("How many planets in our solar system?", "8", listOf("8","9","7","10").shuffled()),
            QuizQuestion("Who invented the telephone?", "Alexander Graham Bell", listOf("Alexander Graham Bell","Thomas Edison","Nikola Tesla","Marconi").shuffled()),
        )
        val medium = listOf(
            QuizQuestion("How many states in India?", "28", listOf("28","29","27","30").shuffled()),
            QuizQuestion("Which is the largest planet?", "Jupiter", listOf("Jupiter","Saturn","Earth","Mars").shuffled()),
            QuizQuestion("Who invented the light bulb?", "Thomas Edison", listOf("Thomas Edison","Nikola Tesla","Benjamin Franklin","Bell").shuffled()),
            QuizQuestion("What is the capital of France?", "Paris", listOf("Paris","London","Berlin","Madrid").shuffled()),
            QuizQuestion("What is the capital of Japan?", "Tokyo", listOf("Tokyo","Osaka","Kyoto","Hiroshima").shuffled()),
            QuizQuestion("Who discovered gravity?", "Isaac Newton", listOf("Isaac Newton","Albert Einstein","Galileo","Kepler").shuffled()),
            QuizQuestion("What is the speed of light?", "300,000 km/s", listOf("300,000 km/s","150,000 km/s","500,000 km/s","200,000 km/s").shuffled()),
        )
        val hard = listOf(
            QuizQuestion("What is the powerhouse of the cell?", "Mitochondria", listOf("Mitochondria","Nucleus","Ribosome","Chloroplast").shuffled()),
            QuizQuestion("Who developed the theory of relativity?", "Albert Einstein", listOf("Albert Einstein","Isaac Newton","Stephen Hawking","Niels Bohr").shuffled()),
            QuizQuestion("What is the chemical formula for water?", "H2O", listOf("H2O","CO2","O2","H2O2").shuffled()),
            QuizQuestion("What is the atomic number of carbon?", "6", listOf("6","12","8","14").shuffled()),
            QuizQuestion("Who invented the periodic table?", "Dmitri Mendeleev", listOf("Dmitri Mendeleev","Antoine Lavoisier","John Dalton","Rutherford").shuffled()),
        )
        return when (difficulty) {
            Difficulty.EASY -> easy.random()
            Difficulty.MEDIUM -> (easy + medium).random()
            Difficulty.HARD -> (medium + hard).random()
        }
    }

    fun generateEVSQuestion(difficulty: Difficulty): QuizQuestion {
        val easy = listOf(
            QuizQuestion("What do plants need to make food?", "Sunlight, water, air", listOf("Sunlight, water, air","Only water","Only sunlight","Only soil").shuffled()),
            QuizQuestion("Which part of plant takes in water?", "Roots", listOf("Roots","Leaves","Stem","Flowers").shuffled()),
            QuizQuestion("Animals that eat only plants are called?", "Herbivores", listOf("Herbivores","Carnivores","Omnivores","Insectivores").shuffled()),
            QuizQuestion("Which bird cannot fly?", "Ostrich", listOf("Ostrich","Sparrow","Parrot","Crow").shuffled()),
            QuizQuestion("Which gas do we need to breathe?", "Oxygen", listOf("Oxygen","Carbon dioxide","Nitrogen","Hydrogen").shuffled()),
            QuizQuestion("Which is a renewable resource?", "Solar energy", listOf("Solar energy","Coal","Petrol","Natural gas").shuffled()),
            QuizQuestion("How many times should we brush daily?", "Twice", listOf("Twice","Once","Thrice","Never").shuffled()),
            QuizQuestion("Which vitamin do we get from sunlight?", "Vitamin D", listOf("Vitamin D","Vitamin A","Vitamin C","Vitamin B").shuffled()),
        )
        val medium = listOf(
            QuizQuestion("What is the process by which plants make food?", "Photosynthesis", listOf("Photosynthesis","Respiration","Digestion","Absorption").shuffled()),
            QuizQuestion("What is the percentage of oxygen in air?", "21%", listOf("21%","78%","1%","50%").shuffled()),
            QuizQuestion("What is the percentage of nitrogen in air?", "78%", listOf("78%","21%","1%","50%").shuffled()),
            QuizQuestion("What causes global warming?", "Greenhouse gases", listOf("Greenhouse gases","Trees","Rain","Wind").shuffled()),
            QuizQuestion("What is the three R's of environment?", "Reduce, Reuse, Recycle", listOf("Reduce, Reuse, Recycle","Run, Rest, Relax","Read, Write, Remember","Rain, River, Road").shuffled()),
            QuizQuestion("Which disease is caused by mosquito bite?", "Malaria", listOf("Malaria","Cold","Cough","Headache").shuffled()),
        )
        val hard = listOf(
            QuizQuestion("What is the Kyoto Protocol?", "Agreement to reduce greenhouse gases", listOf("Agreement to reduce greenhouse gases","Water treaty","Forest protection law","Wildlife protection act").shuffled()),
            QuizQuestion("What is biomagnification?", "Increase of toxins in food chain", listOf("Increase of toxins in food chain","Decrease of toxins","Food production","Food storage").shuffled()),
            QuizQuestion("What is the main cause of ozone depletion?", "CFCs", listOf("CFCs","Oxygen","Nitrogen","Water vapor").shuffled()),
            QuizQuestion("What is the full form of AIDS?", "Acquired Immuno Deficiency Syndrome", listOf("Acquired Immuno Deficiency Syndrome","Automatic Immune Disease Syndrome","Active Immune Deficiency System","Advanced Immune Disease Syndrome").shuffled()),
        )
        return when (difficulty) {
            Difficulty.EASY -> easy.random()
            Difficulty.MEDIUM -> (easy + medium).random()
            Difficulty.HARD -> (medium + hard).random()
        }
    }

    fun generateHindiQuestion(difficulty: Difficulty): QuizQuestion {
        val easy = listOf(
            QuizQuestion("हिंदी वर्णमाला में कितने स्वर होते हैं?", "11", listOf("11","10","12","13").shuffled()),
            QuizQuestion("हिंदी वर्णमाला में कितने व्यंजन होते हैं?", "33", listOf("33","35","30","40").shuffled()),
            QuizQuestion("'अ' क्या है?", "स्वर", listOf("स्वर","व्यंजन","मात्रा","संयुक्त अक्षर").shuffled()),
            QuizQuestion("'क' क्या है?", "व्यंजन", listOf("व्यंजन","स्वर","मात्रा","संयुक्त अक्षर").shuffled()),
            QuizQuestion("'राम' क्या है?", "संज्ञा", listOf("संज्ञा","सर्वनाम","विशेषण","क्रिया").shuffled()),
            QuizQuestion("'मैं' क्या है?", "सर्वनाम", listOf("सर्वनाम","संज्ञा","विशेषण","क्रिया").shuffled()),
            QuizQuestion("'अच्छा' क्या है?", "विशेषण", listOf("विशेषण","संज्ञा","सर्वनाम","क्रिया").shuffled()),
            QuizQuestion("'खाना' क्या है?", "क्रिया", listOf("क्रिया","संज्ञा","सर्वनाम","विशेषण").shuffled()),
        )
        val medium = listOf(
            QuizQuestion("संज्ञा के कितने भेद होते हैं?", "3", listOf("3","2","4","5").shuffled()),
            QuizQuestion("'राम' किस प्रकार की संज्ञा है?", "व्यक्तिवाचक", listOf("व्यक्तिवाचक","जातिवाचक","भाववाचक","समूहवाचक").shuffled()),
            QuizQuestion("काल के कितने भेद होते हैं?", "3", listOf("3","2","4","5").shuffled()),
            QuizQuestion("'राम खाता है' किस काल का वाक्य है?", "वर्तमान काल", listOf("वर्तमान काल","भूतकाल","भविष्यत काल","सभी").shuffled()),
            QuizQuestion("वाक्य के कितने अंग होते हैं?", "2", listOf("2","3","4","5").shuffled()),
            QuizQuestion("लिंग के कितने भेद होते हैं?", "2", listOf("2","3","4","1").shuffled()),
        )
        val hard = listOf(
            QuizQuestion("कारक के कितने भेद होते हैं?", "8", listOf("8","6","7","9").shuffled()),
            QuizQuestion("कर्ता कारक की विभक्ति क्या है?", "ने", listOf("ने","को","से","का").shuffled()),
            QuizQuestion("स्पर्श व्यंजन कितने होते हैं?", "25", listOf("25","20","30","33").shuffled()),
            QuizQuestion("'क्ष' किन व्यंजनों से बना है?", "क् + ष", listOf("क् + ष","क् + श","ख् + ष","क् + स").shuffled()),
        )
        return when (difficulty) {
            Difficulty.EASY -> easy.random()
            Difficulty.MEDIUM -> (easy + medium).random()
            Difficulty.HARD -> (medium + hard).random()
        }
    }

    fun generateComputerQuestion(difficulty: Difficulty): QuizQuestion {
        val easy = listOf(
            QuizQuestion("What is a computer?", "Electronic machine", listOf("Electronic machine","Toy","Book","Pen").shuffled()),
            QuizQuestion("Which is an input device?", "Keyboard", listOf("Keyboard","Monitor","Printer","Speaker").shuffled()),
            QuizQuestion("Which is an output device?", "Monitor", listOf("Monitor","Keyboard","Mouse","Scanner").shuffled()),
            QuizQuestion("What is the brain of computer?", "CPU", listOf("CPU","Monitor","Keyboard","Mouse").shuffled()),
            QuizQuestion("What is the full form of CPU?", "Central Processing Unit", listOf("Central Processing Unit","Computer Personal Unit","Central Program Unit","Computer Processing Unit").shuffled()),
            QuizQuestion("What is Internet?", "Network of networks", listOf("Network of networks","Single computer","Software","Hardware").shuffled()),
            QuizQuestion("What is email?", "Electronic mail", listOf("Electronic mail","Hardware","Software","Operating system").shuffled()),
            QuizQuestion("What is WWW?", "World Wide Web", listOf("World Wide Web","World Web Wide","Wide World Web","Web World Wide").shuffled()),
        )
        val medium = listOf(
            QuizQuestion("What is the full form of RAM?", "Random Access Memory", listOf("Random Access Memory","Read Access Memory","Random Application Memory","Read Application Memory").shuffled()),
            QuizQuestion("What is the full form of ROM?", "Read Only Memory", listOf("Read Only Memory","Random Only Memory","Read Open Memory","Random Open Memory").shuffled()),
            QuizQuestion("What is the full form of HTTP?", "HyperText Transfer Protocol", listOf("HyperText Transfer Protocol","HyperText Transmission Protocol","HighText Transfer Protocol","HighText Transmission Protocol").shuffled()),
            QuizQuestion("What is cloud computing?", "Storing data on internet", listOf("Storing data on internet","Storing data on computer","Deleting data","Creating data").shuffled()),
            QuizQuestion("How many bits in 1 byte?", "8", listOf("8","4","16","32").shuffled()),
            QuizQuestion("What is 1024 bytes called?", "1 Kilobyte", listOf("1 Kilobyte","1 Megabyte","1 Gigabyte","1 Terabyte").shuffled()),
        )
        val hard = listOf(
            QuizQuestion("What is the full form of HTML?", "HyperText Markup Language", listOf("HyperText Markup Language","HyperText Machine Language","HighText Markup Language","HighText Machine Language").shuffled()),
            QuizQuestion("What is encryption?", "Converting data to secret code", listOf("Converting data to secret code","Deleting data","Copying data","Moving data").shuffled()),
            QuizQuestion("What is the full form of SQL?", "Structured Query Language", listOf("Structured Query Language","Standard Query Language","Structured Question Language","Standard Question Language").shuffled()),
            QuizQuestion("What is IoT?", "Internet of Things", listOf("Internet of Things","Internet of Technology","Internal of Things","Internal of Technology").shuffled()),
            QuizQuestion("What is AI?", "Artificial Intelligence", listOf("Artificial Intelligence","Automatic Intelligence","Advanced Intelligence","Applied Intelligence").shuffled()),
        )
        return when (difficulty) {
            Difficulty.EASY -> easy.random()
            Difficulty.MEDIUM -> (easy + medium).random()
            Difficulty.HARD -> (medium + hard).random()
        }
    }

    // ── generateQuestionSet ───────────────────────────────────────────────

    /**
     * Generate a mixed set of questions for a subject (Grade 2 level).
     * Supports all 6 subjects: Mathematics, English Grammar, General Knowledge,
     * Environmental Studies, Hindi Grammar, Computer
     */
    fun generateQuestionSet(chapterId: String, difficulty: Difficulty, count: Int = 10): List<QuizQuestion> {
        val questions = mutableListOf<QuizQuestion>()
        repeat(count) {
            val question = when (chapterId) {
                // ── Mathematics ───────────────────────────────────────────
                "add"    -> if (Random.nextBoolean()) generateAddition(difficulty) else generateAdditionWordProblem(difficulty)
                "sub"    -> if (Random.nextBoolean()) generateSubtraction(difficulty) else generateSubtractionWordProblem(difficulty)
                "mul"    -> if (Random.nextBoolean()) generateMultiplication(difficulty) else generateMultiplicationWordProblem(difficulty)
                "div"    -> if (Random.nextBoolean()) generateDivision(difficulty) else generateDivisionWordProblem(difficulty)
                "frac"   -> generateFractionOfNumber(difficulty)
                "num"    -> if (Random.nextBoolean()) generatePlaceValue(difficulty) else generateComparison(difficulty)
                "time"   -> generateTimeAddition(difficulty)
                "money"  -> generateMoneyProblem(difficulty)
                "shp", "shapes" -> if (Random.nextBoolean()) generatePerimeter(difficulty) else generateArea(difficulty)
                "len"    -> generateLengthProblem(difficulty)
                "wgt"    -> generateWeightProblem(difficulty)
                // ── Subject-level generators ──────────────────────────────
                "Mathematics"           -> generateMathQuestion(difficulty)
                "English Grammar"       -> generateEnglishQuestion(difficulty)
                "General Knowledge"     -> generateGKQuestion(difficulty)
                "Environmental Studies" -> generateEVSQuestion(difficulty)
                "Hindi Grammar"         -> generateHindiQuestion(difficulty)
                "Computer"              -> generateComputerQuestion(difficulty)
                else -> generateMathQuestion(difficulty)
            }
            questions.add(question)
        }
        return questions
    }
}
