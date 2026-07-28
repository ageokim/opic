package com.kimminchul.opic.core.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kimminchul.opic.core.data.entity.Expression
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpressionDao {
    @Query("SELECT * FROM Expression ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<Expression>>

    @Query("SELECT * FROM Expression WHERE id = :id")
    fun observeById(id: Long): Flow<Expression?>

    @Query("SELECT * FROM Expression WHERE seedId = :seedId LIMIT 1")
    suspend fun findBySeedId(seedId: String): Expression?

    @Query("SELECT COUNT(*) FROM Expression")
    fun count(): Flow<Int>

    @Insert
    suspend fun insert(item: Expression): Long

    @Update
    suspend fun update(item: Expression)

    @Delete
    suspend fun delete(item: Expression)
}
