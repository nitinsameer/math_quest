package com.nishaantech.mathwiz.data.model

data class Chapter(
    val id: String,
    val subject: String,                // e.g. "Mathematics"
    val icon: String,                   // emoji
    val name: String,
    val subtitle: String,
    val colorHex: Long,                 // e.g. 0xFF6C35DE
    val backgroundColorHex: Long,
    val sets: List<QuizSet>,            // exactly 4 sets
)
