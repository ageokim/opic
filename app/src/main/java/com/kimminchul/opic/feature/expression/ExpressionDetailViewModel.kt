package com.kimminchul.opic.feature.expression

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.kimminchul.opic.core.data.entity.Expression
import com.kimminchul.opic.core.data.repository.ExpressionRepository
import com.kimminchul.opic.navigation.ExpressionDetailRoute
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ExpressionDetailViewModel(
    savedStateHandle: SavedStateHandle,
    repo: ExpressionRepository,
) : ViewModel() {
    private val id: Long = savedStateHandle.toRoute<ExpressionDetailRoute>().id

    val expression: StateFlow<Expression?> =
        repo.observeById(id)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
