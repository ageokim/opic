package com.kimminchul.opic.core.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kimminchul.opic.core.data.entity.Expression
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import com.kimminchul.opic.core.data.entity.Question

/**
 * 앱 로컬 DB. P1은 3개 엔티티만. 이후 단계에서 엔티티를 추가할 때는 version을 올리고
 * @Database(autoMigrations = [...])에 @AutoMigration을 더한다. fallbackToDestructiveMigration은 쓰지 않는다.
 * 스키마는 app/schemas/에 export되며 git에 커밋한다.
 */
@Database(
    entities = [Question::class, Expression::class, KnowledgeNote::class],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class OpicDatabase : RoomDatabase() {
    abstract fun questionDao(): QuestionDao
    abstract fun expressionDao(): ExpressionDao
    abstract fun knowledgeNoteDao(): KnowledgeNoteDao
}
