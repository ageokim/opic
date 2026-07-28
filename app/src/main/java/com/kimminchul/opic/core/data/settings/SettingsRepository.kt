package com.kimminchul.opic.core.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** 앱 전역에 하나만 존재하는 DataStore. */
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/** 일반 설정(민감하지 않은 값)을 Preferences DataStore로 저장. API 키 암호화는 P3. */
class SettingsRepository(private val dataStore: DataStore<Preferences>) {

    val selectedTopics: Flow<Set<String>> =
        dataStore.data.map { it[Keys.SELECTED_TOPICS] ?: emptySet() }

    val appliedSeedVersion: Flow<Int> =
        dataStore.data.map { it[Keys.APPLIED_SEED_VERSION] ?: 0 }

    suspend fun setSelectedTopics(value: Set<String>) =
        dataStore.edit { it[Keys.SELECTED_TOPICS] = value }

    /**
     * 토글은 반드시 edit 트랜스폼 안에서 최신 저장값을 기준으로 수행한다.
     * StateFlow 스냅샷 기반 read-modify-write는 연속 탭 시 유실되는 레이스가 있다.
     */
    suspend fun toggleTopic(topic: String) =
        dataStore.edit { prefs ->
            val current = prefs[Keys.SELECTED_TOPICS] ?: emptySet()
            prefs[Keys.SELECTED_TOPICS] =
                if (topic in current) current - topic else current + topic
        }

    suspend fun setAppliedSeedVersion(value: Int) =
        dataStore.edit { it[Keys.APPLIED_SEED_VERSION] = value }

    private object Keys {
        val SELECTED_TOPICS = stringSetPreferencesKey("selected_topics")
        val APPLIED_SEED_VERSION = intPreferencesKey("applied_seed_version")
    }
}
