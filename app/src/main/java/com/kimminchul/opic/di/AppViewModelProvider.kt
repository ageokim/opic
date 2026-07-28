package com.kimminchul.opic.di

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kimminchul.opic.OpicApplication
import com.kimminchul.opic.feature.expression.ExpressionDetailViewModel
import com.kimminchul.opic.feature.expression.ExpressionListViewModel
import com.kimminchul.opic.feature.home.HomeViewModel
import com.kimminchul.opic.feature.knowledge.KnowledgeListViewModel
import com.kimminchul.opic.feature.knowledge.NoteDetailViewModel
import com.kimminchul.opic.feature.settings.SettingsViewModel

/** CreationExtras에서 Application을 꺼내 컨테이너에 접근. */
fun CreationExtras.opicApplication(): OpicApplication =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as OpicApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(opicApplication().container) }
        initializer { ExpressionListViewModel(opicApplication().container.expressionRepository) }
        initializer {
            ExpressionDetailViewModel(
                createSavedStateHandle(),
                opicApplication().container.expressionRepository,
            )
        }
        initializer { KnowledgeListViewModel(opicApplication().container.knowledgeNoteRepository) }
        initializer {
            NoteDetailViewModel(
                createSavedStateHandle(),
                opicApplication().container.knowledgeNoteRepository,
            )
        }
        initializer { SettingsViewModel(opicApplication().container.settingsRepository) }
    }
}
