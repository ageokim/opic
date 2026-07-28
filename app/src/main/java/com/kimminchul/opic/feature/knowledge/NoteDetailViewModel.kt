package com.kimminchul.opic.feature.knowledge

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.kimminchul.opic.core.data.entity.KnowledgeNote
import com.kimminchul.opic.core.data.repository.KnowledgeNoteRepository
import com.kimminchul.opic.navigation.NoteDetailRoute
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class NoteDetailViewModel(
    savedStateHandle: SavedStateHandle,
    repo: KnowledgeNoteRepository,
) : ViewModel() {
    private val id: Long = savedStateHandle.toRoute<NoteDetailRoute>().id

    val note: StateFlow<KnowledgeNote?> =
        repo.observeById(id)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
