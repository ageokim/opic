package com.kimminchul.opic.core.data.repository

import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.data.db.ExpressionDao
import com.kimminchul.opic.core.data.entity.Expression
import kotlinx.coroutines.flow.Flow

class ExpressionRepository(private val dao: ExpressionDao) {
    fun observeAll(): Flow<List<Expression>> = dao.observeAll()
    fun observeById(id: Long): Flow<Expression?> = dao.observeById(id)
    fun count(): Flow<Int> = dao.count()

    /** 사용자 생성 표현 추가. */
    suspend fun add(item: Expression, now: Long): Long =
        dao.insert(item.copy(source = ContentSource.USER, createdAt = now, updatedAt = now))

    /** 사용자 편집. 시드 행이라도 편집하면 isEdited=true가 되어 이후 시드 갱신에도 보존된다. */
    suspend fun update(item: Expression, now: Long) =
        dao.update(item.copy(isEdited = true, updatedAt = now))

    suspend fun delete(item: Expression) = dao.delete(item)
}
