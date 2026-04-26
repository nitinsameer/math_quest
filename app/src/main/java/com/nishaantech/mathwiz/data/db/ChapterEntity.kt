package com.nishaantech.mathwiz.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapters")
data class ChapterEntity(
    @PrimaryKey val id: String,
    val subject: String,
    val chapterNumber: Int,
    val icon: String,
    val name: String,
    val subtitle: String,
    val colorHex: Long,
    val backgroundColorHex: Long,
)
