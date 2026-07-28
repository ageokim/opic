package com.kimminchul.opic.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kimminchul.opic.core.common.model.SurveyTopics
import com.kimminchul.opic.di.AppViewModelProvider

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val selected by viewModel.selectedTopics.collectAsStateWithLifecycle()
    val seedVersion by viewModel.appliedSeedVersion.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("설정", style = MaterialTheme.typography.headlineMedium)
        Text(
            "서베이 주제",
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            "실제 시험에서 고른 주제를 선택하면 연습에서 해당 주제 위주로 보여줍니다.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SurveyTopics.ALL.forEach { topic ->
                FilterChip(
                    selected = topic in selected,
                    onClick = { viewModel.toggleTopic(topic) },
                    label = { Text(topic) },
                )
            }
        }

        Text(
            "적용된 시드 버전: v$seedVersion",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
