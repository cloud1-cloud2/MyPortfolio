
package com.example.myportfolio.ui.articles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ArticleDetailPage(
    uiState: ArticleDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Button(onClick = onBack) {
            Text("Back to articles")
        }

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
                Text("Loading article...")
            }

            uiState.errorMessage != null -> {
                Text(
                    "Failed to load article: ${uiState.errorMessage}",
                    color = MaterialTheme.colorScheme.error
                )

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.article == null -> {
                Text("Article not found.")
            }

            else -> {
                val article = uiState.article

                Text(
                    article.title,
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    article.summary,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    article.content,
                    style = MaterialTheme.typography.bodyLarge
                )

                article.publishedAt?.let {
                    Text(
                        "Published: $it",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Text(
                    "Last updated: ${article.updatedAt}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
