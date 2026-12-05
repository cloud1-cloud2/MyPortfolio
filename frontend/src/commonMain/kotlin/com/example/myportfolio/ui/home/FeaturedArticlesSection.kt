
package com.example.myportfolio.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myportfolio.data.model.Article

@Composable
fun FeaturedArticlesSection(
    articles: List<Article>,
    isLoading: Boolean,
    errorMessage: String?,
    onRetry: () -> Unit,
    onArticleClick: (String) -> Unit,
    onViewAllClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Featured Articles",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            isLoading -> {
                Text("Loading articles...")
            }

            errorMessage != null -> {
                Text("Failed to load articles: $errorMessage")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            articles.isEmpty() -> {
                Text("No articles available yet.")
            }

            else -> {
                articles.take(3).forEach { article ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onArticleClick(article.slug)
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = article.title,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Text(
                                text = article.summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Published: ${article.publishedAt}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = "Read more →",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        OutlinedButton(
            onClick = onViewAllClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View All Articles")
        }
    }
}
