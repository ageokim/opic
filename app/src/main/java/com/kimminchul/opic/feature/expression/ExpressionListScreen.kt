package com.kimminchul.opic.feature.expression

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kimminchul.opic.di.AppViewModelProvider

@Composable
fun ExpressionListScreen(
    onOpen: (Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ExpressionListViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val ui by viewModel.uiState.collectAsStateWithLifecycle()
    // 텍스트 필드 값은 로컬 상태로 즉시 반영 (StateFlow 왕복 지연으로 인한 글자 유실 방지).
    var query by rememberSaveable { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it; viewModel.onQueryChange(it) },
            label = { Text("표현 검색") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = ui.topicFilter == null,
                    onClick = { viewModel.onTopicChange(null) },
                    label = { Text("전체") },
                )
            }
            items(ui.topics) { topic ->
                FilterChip(
                    selected = ui.topicFilter == topic,
                    onClick = { viewModel.onTopicChange(topic) },
                    label = { Text(topic) },
                )
            }
        }

        if (ui.items.isEmpty()) {
            EmptyHint()
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 12.dp),
            ) {
                items(ui.items, key = { it.id }) { e ->
                    Card(
                        onClick = { onOpen(e.id) },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(e.english, style = MaterialTheme.typography.titleMedium)
                            Text(
                                e.korean,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyHint() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
    ) {
        Text(
            "표현이 없습니다.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
