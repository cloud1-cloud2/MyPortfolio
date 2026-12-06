
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.LocalListDetailSceneScope

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdminArticleDetailPage(
    uiState: AdminArticleDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    val isInAdaptiveScene = LocalListDetailSceneScope.current != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(28.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        when {
            uiState.isLoading -> {
                Text(
                    text = "Loading article...",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            uiState.errorMessage != null -> {
                Text(
                    text = "Unable to load article",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = uiState.errorMessage,
                    color = MaterialTheme.colorScheme.error
                )

                OutlinedButton(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.article != null -> {
                val article = uiState.article

                // The article title is the only page-level heading.
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = article.status,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 7.dp
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                Text(
                    text = article.summary,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                HorizontalDivider()

                Text(
                    text = "CONTENT",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = article.content,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                HorizontalDivider()

                Text("ID: ${article.id}")
                Text("Slug: ${article.slug}")
                Text("Published: ${article.publishedAt ?: "Not published"}")
                Text("Created: ${article.createdAt}")
                Text("Updated: ${article.updatedAt}")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!isInAdaptiveScene) {
                        OutlinedButton(onClick = onBack) {
                            Text("Back to Articles")
                        }
                    }
                }
            }
        }

        if (uiState.article == null && !isInAdaptiveScene) {
            OutlinedButton(onClick = onBack) {
                Text("Back to Articles")
            }
        }
    }
}
