package com.kimminchul.opic.feature.knowledge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import com.kimminchul.opic.core.data.repository.KnowledgeNoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class KnowledgeListUiState(
    val items: List<KnowledgeNote> = emptyList(),
    val query: String = "",
)

class KnowledgeListViewModel(repo: KnowledgeNoteRepository) : ViewModel() {
    private val query = MutableStateFlow("")

    val uiState: StateFlow<KnowledgeListUiState> =
        combine(repo.observeAll(), query) { all, q ->
            val filtered = all.filter { n ->
                q.isBlank() ||
                    n.title.contains(q, ignoreCase = true) ||
                    n.bodyMarkdown.contains(q, ignoreCase = true) ||
                    n.tags.any { it.contains(q, ignoreCase = true) }
            }
            KnowledgeListUiState(filtered, q)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), KnowledgeListUiState())

    fun onQueryChange(value: String) { query.value = value }
}
