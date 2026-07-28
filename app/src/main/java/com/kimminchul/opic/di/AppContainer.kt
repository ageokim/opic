package com.kimminchul.opic.di

import android.content.Context
import androidx.room.Room
import com.kimminchul.opic.core.data.db.OpicDatabase
import com.kimminchul.opic.core.data.repository.ExpressionRepository
import com.kimminchul.opic.core.data.repository.KnowledgeNoteRepository
import com.kimminchul.opic.core.data.repository.QuestionRepository
import com.kimminchul.opic.core.data.seed.SeedImporter
import com.kimminchul.opic.core.data.settings.SettingsRepository
import com.kimminchul.opic.core.data.settings.dataStore

/** 수동 DI 컨테이너. Hilt 대신 OpicApplication이 이 컨테이너를 보유한다(docs/Architecture.md §4). */
interface AppContainer {
    val questionRepository: QuestionRepository
    val expressionRepository: ExpressionRepository
    val knowledgeNoteRepository: KnowledgeNoteRepository
    val settingsRepository: SettingsRepository
    val seedImporter: SeedImporter
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val db: OpicDatabase by lazy {
        Room.databaseBuilder(context, OpicDatabase::class.java, "opic.db").build()
    }

    override val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(context.dataStore)
    }

    override val questionRepository: QuestionRepository by lazy {
        QuestionRepository(db.questionDao())
    }

    override val expressionRepository: ExpressionRepository by lazy {
        ExpressionRepository(db.expressionDao())
    }

    override val knowledgeNoteRepository: KnowledgeNoteRepository by lazy {
        KnowledgeNoteRepository(db.knowledgeNoteDao())
    }

    override val seedImporter: SeedImporter by lazy {
        SeedImporter(context, db, settingsRepository)
    }
}
