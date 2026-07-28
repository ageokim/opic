package com.kimminchul.opic.core.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.kimminchul.opic.core.common.model.ContentSource

@Entity(
    tableName = "Expression",
    indices = [
        Index(value = ["seedId"], unique = true),
        Index(value = ["topic"]),
    ],
)
data class Expression(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val seedId: String? = null,
    val english: String,
    val korean: String,
    val topic: String? = null,
    val note: String? = null,
    val exampleSentences: List<String> = emptyList(),
    // SRS 상태 — 지금 정의만, 실제 사용은 P6(SRS 플래시카드).
    val srsDueAt: Long? = null,
    val srsIntervalDays: Int = 0,
    val srsEase: Double = 2.5,
    val srsRepetition: Int = 0,
    val srsLapses: Int = 0,
    val source: ContentSource = ContentSource.USER,
    val isEdited: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
)
