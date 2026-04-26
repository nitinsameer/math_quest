package com.nishaantech.mathwiz.ai

/**
 * Demo file showing how to use the AI features
 * This file can be used for testing or as a reference
 */
object AIFeaturesDemo {

    /**
     * Demo 1: Generate questions for different chapters
     */
    fun demoQuestionGeneration() {
        println("=== DEMO: Question Generation ===\n")

        // Generate addition questions
        println("--- Addition (Easy) ---")
        val addQuestion = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.EASY)
        println("Question: ${addQuestion.question}")
        println("Correct Answer: ${addQuestion.correctAnswer}")
        println("All Options: ${addQuestion.options}")
        println()

        // Generate multiplication word problem
        println("--- Multiplication Word Problem (Medium) ---")
        val mulQuestion = QuestionGenerator.generateMultiplicationWordProblem(QuestionGenerator.Difficulty.MEDIUM)
        println("Question: ${mulQuestion.question}")
        println("Correct Answer: ${mulQuestion.correctAnswer}")
        println("All Options: ${mulQuestion.options}")
        println()

        // Generate geometry question
        println("--- Geometry (Hard) ---")
        val geoQuestion = QuestionGenerator.generateArea(QuestionGenerator.Difficulty.HARD)
        println("Question: ${geoQuestion.question}")
        println("Correct Answer: ${geoQuestion.correctAnswer}")
        println("All Options: ${geoQuestion.options}")
        println()

        // Generate a complete question set
        println("--- Complete Question Set (Addition Chapter) ---")
        val questionSet = QuestionGenerator.generateQuestionSet(
            chapterId = "add",
            difficulty = QuestionGenerator.Difficulty.MEDIUM,
            count = 5
        )
        questionSet.forEachIndexed { index, question ->
            println("${index + 1}. ${question.question}")
            println("   Answer: ${question.correctAnswer}")
        }
        println()
    }

    /**
     * Demo 2: Generate hints for different question types
     */
    fun demoHintGeneration() {
        println("=== DEMO: Hint Generation ===\n")

        // Demo 1: Addition hints
        println("--- Addition Question ---")
        val addQuestion = QuestionGenerator.generateAddition(QuestionGenerator.Difficulty.EASY)
        println("Question: ${addQuestion.question}")
        println("Correct Answer: ${addQuestion.correctAnswer}")
        println()
        
        val addHints = HintGenerator.generateHints(addQuestion)
        addHints.forEach { hint ->
            println("Hint ${hint.level}: ${hint.visual ?: ""} ${hint.text}")
        }
        println()

        // Demo 2: Division hints
        println("--- Division Question ---")
        val divQuestion = QuestionGenerator.generateDivisionWordProblem(QuestionGenerator.Difficulty.MEDIUM)
        println("Question: ${divQuestion.question}")
        println("Correct Answer: ${divQuestion.correctAnswer}")
        println()
        
        val divHints = HintGenerator.generateHints(divQuestion)
        divHints.forEach { hint ->
            println("Hint ${hint.level}: ${hint.visual ?: ""} ${hint.text}")
        }
        println()

        // Demo 3: Geometry hints
        println("--- Geometry Question ---")
        val geoQuestion = QuestionGenerator.generatePerimeter(QuestionGenerator.Difficulty.HARD)
        println("Question: ${geoQuestion.question}")
        println("Correct Answer: ${geoQuestion.correctAnswer}")
        println()
        
        val geoHints = HintGenerator.generateHints(geoQuestion)
        geoHints.forEach { hint ->
            println("Hint ${hint.level}: ${hint.visual ?: ""} ${hint.text}")
        }
        println()
    }

    /**
     * Demo 3: Simulate a practice session
     */
    fun demoPracticeSession() {
        println("=== DEMO: Practice Session ===\n")

        val chapterId = "mul"
        val difficulty = QuestionGenerator.Difficulty.MEDIUM
        val questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 3)

        var correctCount = 0

        questions.forEachIndexed { index, question ->
            println("Question ${index + 1}/${questions.size}")
            println(question.question)
            println()
            
            question.options.forEachIndexed { optIndex, option ->
                println("${('A' + optIndex)}. $option")
            }
            println()

            // Simulate student selecting an answer (randomly for demo)
            val selectedAnswer = question.options.random()
            val isCorrect = selectedAnswer == question.correctAnswer

            if (isCorrect) {
                println("✓ Correct! The answer is ${question.correctAnswer}")
                correctCount++
            } else {
                println("✗ Wrong. You selected: $selectedAnswer")
                println("The correct answer is: ${question.correctAnswer}")
                println()
                println("💡 Here's a hint:")
                val hint = HintGenerator.getHint(question, 1)
                println("   ${hint?.text}")
            }
            println()
            println("---")
            println()
        }

        val score = (correctCount * 100) / questions.size
        println("Final Score: $correctCount/${questions.size} ($score%)")
        println()
    }

    /**
     * Demo 4: Show all question types for a chapter
     */
    fun demoAllQuestionTypes() {
        println("=== DEMO: All Question Types ===\n")

        val chapters = mapOf(
            "add" to "Addition",
            "sub" to "Subtraction",
            "mul" to "Multiplication",
            "div" to "Division",
            "frac" to "Fractions",
            "num" to "Numbers",
            "time" to "Time",
            "money" to "Money",
            "shapes" to "Shapes"
        )

        chapters.forEach { (id, name) ->
            println("--- $name ---")
            val question = QuestionGenerator.generateQuestionSet(id, QuestionGenerator.Difficulty.MEDIUM, 1).first()
            println("Sample: ${question.question}")
            println("Answer: ${question.correctAnswer}")
            println()
        }
    }

    /**
     * Demo 5: Adaptive difficulty based on performance
     */
    fun demoAdaptiveDifficulty() {
        println("=== DEMO: Adaptive Difficulty ===\n")

        // Simulate student performance
        val performances = listOf(
            Pair("Beginner", 45),
            Pair("Intermediate", 75),
            Pair("Advanced", 92)
        )

        performances.forEach { (level, score) ->
            println("Student Level: $level (Score: $score%)")
            
            val difficulty = when {
                score >= 85 -> QuestionGenerator.Difficulty.HARD
                score >= 65 -> QuestionGenerator.Difficulty.MEDIUM
                else -> QuestionGenerator.Difficulty.EASY
            }
            
            println("Recommended Difficulty: $difficulty")
            
            val question = QuestionGenerator.generateAddition(difficulty)
            println("Sample Question: ${question.question}")
            println()
        }
    }

    /**
     * Run all demos
     */
    fun runAllDemos() {
        demoQuestionGeneration()
        println("\n" + "=".repeat(50) + "\n")
        
        demoHintGeneration()
        println("\n" + "=".repeat(50) + "\n")
        
        demoPracticeSession()
        println("\n" + "=".repeat(50) + "\n")
        
        demoAllQuestionTypes()
        println("\n" + "=".repeat(50) + "\n")
        
        demoAdaptiveDifficulty()
    }
}

/**
 * Usage Examples:
 * 
 * // In your Activity or ViewModel
 * fun testAIFeatures() {
 *     // Run all demos
 *     AIFeaturesDemo.runAllDemos()
 *     
 *     // Or run individual demos
 *     AIFeaturesDemo.demoQuestionGeneration()
 *     AIFeaturesDemo.demoHintGeneration()
 * }
 * 
 * // Generate questions for your quiz
 * val questions = QuestionGenerator.generateQuestionSet(
 *     chapterId = "add",
 *     difficulty = QuestionGenerator.Difficulty.MEDIUM,
 *     count = 10
 * )
 * 
 * // Get hints for a question
 * val hints = HintGenerator.generateHints(currentQuestion)
 * val firstHint = HintGenerator.getHint(currentQuestion, level = 1)
 */
