package com.example.myportfolio.ui.articles

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ArticlesPage(
    uiState: ArticlesUiState,
    onRetry: () -> Unit,
    onArticleClick: (String) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Articles",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                Text("Loading articles...")
            }

            uiState.errorMessage != null -> {
                Text("Failed to load articles: ${uiState.errorMessage}")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.articles.isEmpty() -> {
                Text("No articles available.")
            }

            else -> {
                uiState.articles.forEach { article ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            article.title,
                            modifier = Modifier.clickable {
                                onArticleClick(article.slug)
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(article.summary)

                        Text(
                            "Published: ${article.publishedAt}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}