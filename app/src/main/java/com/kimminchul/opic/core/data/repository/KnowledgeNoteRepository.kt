package com.kimminchul.opic.core.data.repository

import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.data.db.KnowledgeNoteDao
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import kotlinx.coroutines.flow.Flow

class KnowledgeNoteRepository(private val dao: KnowledgeNoteDao) {
    fun observeAll(): Flow<List<KnowledgeNote>> = dao.observeAll()
    fun observeById(id: Long): Flow<KnowledgeNote?> = dao.observeById(id)
    fun count(): Flow<Int> = dao.count()

    suspend fun add(item: KnowledgeNote, now: Long): Long =
        dao.insert(item.copy(source = ContentSource.USER, createdAt = now, updatedAt = now))

    suspend fun update(item: KnowledgeNote, now: Long) =
        dao.update(item.copy(isEdited = true, updatedAt = now))

    suspend fun delete(item: KnowledgeNote) = dao.delete(item)
}
