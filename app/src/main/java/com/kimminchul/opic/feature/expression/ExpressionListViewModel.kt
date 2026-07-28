package com.kimminchul.opic.feature.expression

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kimminchul.opic.core.data.entity.Expression
import com.kimminchul.opic.core.data.repository.ExpressionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class ExpressionListUiState(
    val items: List<Expression> = emptyList(),
    val query: String = "",
    val topicFilter: String? = null,
    val topics: List<String> = emptyList(),
)

class ExpressionListViewModel(repo: ExpressionRepository) : ViewModel() {
    private val query = MutableStateFlow("")
    private val topicFilter = MutableStateFlow<String?>(null)

    val uiState: StateFlow<ExpressionListUiState> =
        combine(repo.observeAll(), query, topicFilter) { all, q, topic ->
            val filtered = all.filter { e ->
                (topic == null || e.topic == topic) &&
                    (q.isBlank() || e.english.contains(q, ignoreCase = true) ||
                        e.korean.contains(q, ignoreCase = true))
            }
            val topics = all.mapNotNull { it.topic }.distinct().sorted()
            ExpressionListUiState(filtered, q, topic, topics)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExpressionListUiState())

    fun onQueryChange(value: String) { query.value = value }
    fun onTopicChange(value: String?) { topicFilter.value = value }
}
