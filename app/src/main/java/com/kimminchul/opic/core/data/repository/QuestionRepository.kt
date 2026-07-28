package com.kimminchul.opic.core.data.repository

import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.common.model.QuestionType
import com.kimminchul.opic.core.data.db.QuestionDao
import com.kimminchul.opic.core.data.entity.Question
import kotlinx.coroutines.flow.Flow

class QuestionRepository(private val dao: QuestionDao) {
    fun observeAll(): Flow<List<Question>> = dao.observeAll()
    fun observeByFilter(topic: String?, type: QuestionType?): Flow<List<Question>> =
        dao.observeByFilter(topic, type)
    fun observeById(id: Long): Flow<Question?> = dao.observeById(id)
    fun count(): Flow<Int> = dao.count()

    suspend fun add(item: Question, now: Long): Long =
        dao.insert(item.copy(source = ContentSource.USER, createdAt = now, updatedAt = now))

    suspend fun update(item: Question, now: Long) =
        dao.update(item.copy(isEdited = true, updatedAt = now))

    suspend fun delete(item: Question) = dao.delete(item)
}
