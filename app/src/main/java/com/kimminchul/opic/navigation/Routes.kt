package com.kimminchul.opic.navigation

import kotlinx.serialization.Serializable

/** type-safe Navigation 라우트. 인자 있는 목적지는 data class, 없는 것은 data object. */
@Serializable
data object HomeRoute

@Serializable
data object ExpressionListRoute

@Serializable
data class ExpressionDetailRoute(val id: Long)

@Serializable
data object PracticeHubRoute

@Serializable
data object ScriptsRoute

@Serializable
data object KnowledgeListRoute

@Serializable
data class NoteDetailRoute(val id: Long)

@Serializable
data object SettingsRoute
