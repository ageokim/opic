package com.kimminchul.opic.core.data.seed

import android.content.Context
import android.util.Log
import androidx.room.withTransaction
import com.kimminchul.opic.core.common.model.ContentSource
import com.kimminchul.opic.core.common.model.QuestionType
import com.kimminchul.opic.core.data.db.OpicDatabase
import com.kimminchul.opic.core.data.entity.Expression
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import com.kimminchul.opic.core.data.entity.Question
import com.kimminchul.opic.core.data.settings.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

/**
 * 앱 최초 실행 / 시드 버전 상승 시 assets/seed/seed.json 을 DB로 머지한다.
 * 규칙(docs/Architecture.md §5.3):
 *  - seedId 미존재 → INSERT (source=SEED)
 *  - 존재 + isEdited=false → 시드 필드 UPDATE (id·createdAt·SRS 보존)
 *  - 존재 + isEdited=true → SKIP (사용자 편집 보존)
 *  - source=USER 행은 절대 건드리지 않음, 사라진 seedId도 삭제하지 않음
 * 전체를 단일 트랜잭션으로 처리하고, 커밋 후에만 appliedSeedVersion을 올린다.
 */
class SeedImporter(
    private val context: Context,
    private val db: OpicDatabase,
    private val settings: SettingsRepository,
) {
    suspend fun importIfNeeded(now: Long = System.currentTimeMillis()) {
        // 어떤 실패든 앱 시작을 죽이면 안 된다 — 로그만 남기고 다음 실행에서 재시도.
        runCatching { doImport(now) }
            .onFailure { Log.e(TAG, "시드 임포트 실패 — 다음 실행에서 재시도", it) }
    }

    private suspend fun doImport(now: Long) {
        val applied = settings.appliedSeedVersion.first()
        val root = readSeed()
        if (root.seedVersion <= applied) return

        db.withTransaction {
            val questionDao = db.questionDao()
            val expressionDao = db.expressionDao()
            val noteDao = db.knowledgeNoteDao()

            for (q in root.questions) {
                val existing = questionDao.findBySeedId(q.seedId)
                if (existing == null) {
                    questionDao.insert(
                        Question(
                            seedId = q.seedId,
                            type = parseType(q.type),
                            topic = q.topic,
                            text = q.text,
                            textKo = q.textKo,
                            difficulty = q.difficulty,
                            comboGroup = q.comboGroup,
                            source = ContentSource.SEED,
                            isEdited = false,
                            createdAt = now,
                            updatedAt = now,
                        ),
                    )
                } else if (!existing.isEdited) {
                    questionDao.update(
                        existing.copy(
                            type = parseType(q.type),
                            topic = q.topic,
                            text = q.text,
                            textKo = q.textKo,
                            difficulty = q.difficulty,
                            comboGroup = q.comboGroup,
                            updatedAt = now,
                        ),
                    )
                }
            }

            for (e in root.expressions) {
                val existing = expressionDao.findBySeedId(e.seedId)
                if (existing == null) {
                    expressionDao.insert(
                        Expression(
                            seedId = e.seedId,
                            english = e.english,
                            korean = e.korean,
                            topic = e.topic,
                            note = e.note,
                            exampleSentences = e.examples,
                            source = ContentSource.SEED,
                            isEdited = false,
                            createdAt = now,
                            updatedAt = now,
                        ),
                    )
                } else if (!existing.isEdited) {
                    // SRS 상태(srs*)와 id·createdAt은 보존하고 시드 콘텐츠 필드만 갱신.
                    expressionDao.update(
                        existing.copy(
                            english = e.english,
                            korean = e.korean,
                            topic = e.topic,
                            note = e.note,
                            exampleSentences = e.examples,
                            updatedAt = now,
                        ),
                    )
                }
            }

            for (n in root.knowledgeNotes) {
                val existing = noteDao.findBySeedId(n.seedId)
                if (existing == null) {
                    noteDao.insert(
                        KnowledgeNote(
                            seedId = n.seedId,
                            title = n.title,
                            bodyMarkdown = n.bodyMarkdown,
                            tags = n.tags,
                            sourceBook = n.sourceBook,
                            source = ContentSource.SEED,
                            isEdited = false,
                            createdAt = now,
                            updatedAt = now,
                        ),
                    )
                } else if (!existing.isEdited) {
                    noteDao.update(
                        existing.copy(
                            title = n.title,
                            bodyMarkdown = n.bodyMarkdown,
                            tags = n.tags,
                            sourceBook = n.sourceBook,
                            updatedAt = now,
                        ),
                    )
                }
            }
        }

        settings.setAppliedSeedVersion(root.seedVersion)
        Log.i(TAG, "시드 임포트 완료: v${root.seedVersion} (문제 ${root.questions.size}, 표현 ${root.expressions.size}, 노트 ${root.knowledgeNotes.size})")
    }

    private suspend fun readSeed(): SeedRoot =
        withContext(Dispatchers.IO) {
            context.assets.open(SEED_PATH).bufferedReader().use { reader ->
                json.decodeFromString(reader.readText())
            }
        }

    /** 알 수 없는 유형은 돌발로 폴백해 임포트가 끊기지 않게 한다. */
    private fun parseType(raw: String): QuestionType =
        runCatching { QuestionType.valueOf(raw) }.getOrElse {
            Log.w(TAG, "알 수 없는 QuestionType='$raw' → UNEXPECTED 폴백")
            QuestionType.UNEXPECTED
        }

    private companion object {
        const val TAG = "SeedImporter"
        const val SEED_PATH = "seed/seed.json"
        val json = Json { ignoreUnknownKeys = true }
    }
}
