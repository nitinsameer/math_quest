package com.nishaantech.mathwiz.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "quiz_questions",
    foreignKeys = [ForeignKey(
        entity = QuizSetEntity::class,
        parentColumns = ["id"],
        childColumns = ["setId"],
        onDelete = ForeignKey.CASCADE,
    )],
    indices = [Index("setId")],
)
data class QuizQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val setId: Long,
    val question: String,
    val correctAnswer: String,
    val options: String,   // JSON array stored as string
    val hints: String = "[]", // JSON array of hint strings
)
