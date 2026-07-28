package com.kimminchul.opic.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kimminchul.opic.di.AppContainer
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val questionCount: Int = 0,
    val expressionCount: Int = 0,
    val noteCount: Int = 0,
    val selectedTopicCount: Int = 0,
)

class HomeViewModel(container: AppContainer) : ViewModel() {
    val uiState: StateFlow<HomeUiState> =
        combine(
            container.questionRepository.count(),
            container.expressionRepository.count(),
            container.knowledgeNoteRepository.count(),
            container.settingsRepository.selectedTopics,
        ) { q, e, n, topics ->
            HomeUiState(q, e, n, topics.size)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
