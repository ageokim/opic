package com.kimminchul.opic.core.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.kimminchul.opic.core.common.model.ContentSource

@Entity(
    tableName = "KnowledgeNote",
    indices = [Index(value = ["seedId"], unique = true)],
)
data class KnowledgeNote(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val seedId: String? = null,
    val title: String,
    val bodyMarkdown: String,
    val tags: List<String> = emptyList(),
    val sourceBook: String? = null,
    val source: ContentSource = ContentSource.USER,
    val isEdited: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
)
