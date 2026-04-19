package com.nishaantech.mathwiz.data.model

data class QuizQuestion(
    val question: String,
    val correctAnswer: String,
    val options: List<String>,  // always 4, shuffled, includes correctAnswer
)

enum class QuizLevel { BEGINNER, PRO }
