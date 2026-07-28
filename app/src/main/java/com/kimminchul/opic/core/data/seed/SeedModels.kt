package com.kimminchul.opic.core.data.seed

import kotlinx.serialization.Serializable

/** assets/seed/seed.json 의 스키마. 각 항목은 seedId로 머지된다(docs/Architecture.md §5.3). */
@Serializable
data class SeedRoot(
    val seedVersion: Int,
    val questions: List<SeedQuestion> = emptyList(),
    val expressions: List<SeedExpression> = emptyList(),
    val knowledgeNotes: List<SeedNote> = emptyList(),
)

@Serializable
data class SeedQuestion(
    val seedId: String,
    val type: String,          // QuestionType.name
    val topic: String,
    val text: String,
    val textKo: String? = null,
    val difficulty: Int = 3,
    val comboGroup: String? = null,
)

@Serializable
data class SeedExpression(
    val seedId: String,
    val english: String,
    val korean: String,
    val topic: String? = null,
    val note: String? = null,
    val examples: List<String> = emptyList(),
)

@Serializable
data class SeedNote(
    val seedId: String,
    val title: String,
    val bodyMarkdown: String,
    val tags: List<String> = emptyList(),
    val sourceBook: String? = null,
)
