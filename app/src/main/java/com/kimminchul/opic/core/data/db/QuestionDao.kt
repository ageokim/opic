package com.kimminchul.opic.core.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.kimminchul.opic.core.common.model.QuestionType
import com.kimminchul.opic.core.data.entity.Question
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {
    @Query("SELECT * FROM Question ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<Question>>

    @Query(
        "SELECT * FROM Question " +
            "WHERE (:topic IS NULL OR topic = :topic) " +
            "AND (:type IS NULL OR type = :type) " +
            "ORDER BY updatedAt DESC",
    )
    fun observeByFilter(topic: String?, type: QuestionType?): Flow<List<Question>>

    @Query("SELECT * FROM Question WHERE id = :id")
    fun observeById(id: Long): Flow<Question?>

    @Query("SELECT * FROM Question WHERE seedId = :seedId LIMIT 1")
    suspend fun findBySeedId(seedId: String): Question?

    @Query("SELECT COUNT(*) FROM Question")
    fun count(): Flow<Int>

    @Insert
    suspend fun insert(item: Question): Long

    @Update
    suspend fun update(item: Question)

    @Delete
    suspend fun delete(item: Question)
}
