package com.kimminchul.opic.core.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.common.model.QuestionType

@Entity(
    tableName = "Question",
    indices = [
        Index(value = ["seedId"], unique = true),
        Index(value = ["topic"]),
        Index(value = ["type"]),
    ],
)
data class Question(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val seedId: String? = null,
    val type: QuestionType,
    val topic: String,
    val text: String,
    val textKo: String? = null,
    val difficulty: Int = 3,
    val comboGroup: String? = null,
    val source: ContentSource = ContentSource.USER,
    val isEdited: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
)
