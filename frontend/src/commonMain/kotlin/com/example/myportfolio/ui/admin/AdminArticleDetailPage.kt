
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun AdminArticleDetailPage(
    uiState: AdminArticleDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onEdit: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Article Details",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                Text("Loading article details...")
            }

            uiState.errorMessage != null -> {
                Text("Failed to load article: ${uiState.errorMessage}")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.article != null -> {
                val article = uiState.article

                Text(
                    article.title,
                    style = MaterialTheme.typography.headlineSmall
                )

                Text("ID: ${article.id}")
                Text("Slug: ${article.slug}")
                Text("Summary: ${article.summary}")
                Text("Status: ${article.status}")

                Text(
                    "Content",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(article.content)

                Text("Published At: ${article.publishedAt ?: "Not published"}")
                Text("Created At: ${article.createdAt}")
                Text("Updated At: ${article.updatedAt}")

                Button(onClick = onEdit) {
                    Text("Edit Article")
                }
            }
        }

        Button(onClick = onBack) {
            Text("Back to Articles")
        }
    }
}
