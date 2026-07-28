package com.kimminchul.opic.feature.knowledge

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kimminchul.opic.di.AppViewModelProvider

@Composable
fun NoteDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: NoteDetailViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val note by viewModel.note.collectAsStateWithLifecycle()
    val n = note

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (n == null) {
            Text("불러오는 중…", color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            Text(n.title, style = MaterialTheme.typography.headlineSmall)
            if (n.tags.isNotEmpty()) {
                Text(
                    n.tags.joinToString(" · ") { "#$it" },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            // P1은 마크다운을 평문으로 표시(렌더링은 P7).
            Text(n.bodyMarkdown, style = MaterialTheme.typography.bodyLarge)
            n.sourceBook?.let {
                Text(
                    "출처: $it",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
