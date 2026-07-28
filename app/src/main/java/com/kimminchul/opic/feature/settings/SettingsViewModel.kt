package com.kimminchul.opic.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kimminchul.opic.core.data.settings.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val settings: SettingsRepository) : ViewModel() {

    val selectedTopics: StateFlow<Set<String>> =
        settings.selectedTopics
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    val appliedSeedVersion: StateFlow<Int> =
        settings.appliedSeedVersion
            .map { it }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun toggleTopic(topic: String) {
        viewModelScope.launch { settings.toggleTopic(topic) }
    }
}
