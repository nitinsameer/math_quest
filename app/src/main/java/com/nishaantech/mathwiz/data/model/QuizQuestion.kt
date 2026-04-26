package com.nishaantech.mathwiz.data.model

data class QuizQuestion(
    val question: String,
    val correctAnswer: String,
    val options: List<String>,  // always 4, shuffled, includes correctAnswer
    val hints: List<String> = emptyList(), // up to 3 progressive hints
)

enum class QuizLevel { BEGINNER, INTERMEDIATE, PRO }
