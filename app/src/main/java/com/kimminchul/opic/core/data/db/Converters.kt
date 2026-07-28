package com.kimminchul.opic.core.data.db

import androidx.room.TypeConverter
import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.common.model.QuestionType
import kotlinx.serialization.json.Json

/** Room 타입 컨버터. 리스트는 JSON 문자열로, enum은 name 문자열로 저장한다. */
class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String = json.encodeToString(value)

    @TypeConverter
    fun toStringList(value: String): List<String> =
        if (value.isBlank()) emptyList() else json.decodeFromString(value)

    @TypeConverter
    fun fromQuestionType(value: QuestionType): String = value.name

    // 읽기 경로 폴백: 미래 버전에서 enum 이름이 바뀌어도 기존 DB 행을 읽다 죽지 않게 한다.
    @TypeConverter
    fun toQuestionType(value: String): QuestionType =
        runCatching { QuestionType.valueOf(value) }.getOrElse { QuestionType.UNEXPECTED }

    @TypeConverter
    fun fromContentSource(value: ContentSource): String = value.name

    @TypeConverter
    fun toContentSource(value: String): ContentSource =
        runCatching { ContentSource.valueOf(value) }.getOrElse { ContentSource.USER }

    private companion object {
        val json = Json { ignoreUnknownKeys = true }
    }
}
