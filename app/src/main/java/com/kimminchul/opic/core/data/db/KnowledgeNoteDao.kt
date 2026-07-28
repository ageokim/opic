package com.kimminchul.opic.core.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import kotlinx.coroutines.flow.Flow

@Dao
interface KnowledgeNoteDao {
    @Query("SELECT * FROM KnowledgeNote ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<KnowledgeNote>>

    @Query("SELECT * FROM KnowledgeNote WHERE id = :id")
    fun observeById(id: Long): Flow<KnowledgeNote?>

    @Query("SELECT * FROM KnowledgeNote WHERE seedId = :seedId LIMIT 1")
    suspend fun findBySeedId(seedId: String): KnowledgeNote?

    @Query("SELECT COUNT(*) FROM KnowledgeNote")
    fun count(): Flow<Int>

    @Insert
    suspend fun insert(item: KnowledgeNote): Long

    @Update
    suspend fun update(item: KnowledgeNote)

    @Delete
    suspend fun delete(item: KnowledgeNote)
}
