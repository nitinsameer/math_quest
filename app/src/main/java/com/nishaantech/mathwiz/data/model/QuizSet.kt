package com.nishaantech.mathwiz.data.model

data class QuizSet(
    val setNumber: Int,           // 1–4
    val level: QuizLevel,         // BEGINNER for sets 1–2, PRO for sets 3–4
    val questions: List<QuizQuestion>,  // 10 questions
)
