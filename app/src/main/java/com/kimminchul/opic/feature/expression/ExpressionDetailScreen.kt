package com.kimminchul.opic.feature.expression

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
fun ExpressionDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: ExpressionDetailViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val expression by viewModel.expression.collectAsStateWithLifecycle()
    val e = expression

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (e == null) {
            Text("불러오는 중…", color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            Text(e.english, style = MaterialTheme.typography.headlineSmall)
            Text(e.korean, style = MaterialTheme.typography.titleMedium)
            e.topic?.let { LabeledText("주제", it) }
            e.note?.takeIf { it.isNotBlank() }?.let { LabeledText("메모", it) }
            if (e.exampleSentences.isNotEmpty()) {
                Text("예문", style = MaterialTheme.typography.labelLarge)
                e.exampleSentences.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
            }
        }
    }
}

@Composable
private fun LabeledText(label: String, value: String) {
    Column {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
