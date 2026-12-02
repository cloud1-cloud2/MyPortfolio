
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myportfolio.data.model.AdminArticleSummary

@Composable
fun AdminArticlesPage(
    uiState: AdminArticlesUiState,
    onCreateClick: () -> Unit,
    onViewDetailsClick: (Long) -> Unit,
    onEditClick: (Long) -> Unit,
    onDeleteClick: (Long) -> Unit,
    onPublishClick: (Long) -> Unit,
    onUnpublishClick: (Long) -> Unit,
    onRetry: () -> Unit,
    onLogout: () -> Unit
) {
    var articleToDelete by remember {
        mutableStateOf<AdminArticleSummary?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Manage Articles",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onCreateClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Article")
        }

        uiState.errorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )

            OutlinedButton(onClick = onRetry) {
                Text("Retry")
            }
        }

        uiState.deleteErrorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }

        uiState.operationErrorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }

        uiState.operationSuccessMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (uiState.isLoading && uiState.articles.isEmpty()) {
            CircularProgressIndicator()
        } else if (uiState.articles.isEmpty()) {
            Text("No articles found.")
        } else {
            uiState.articles.forEach { article ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Slug: ${article.slug}")
                    Text("Status: ${article.status}")
                    Text("Summary: ${article.summary}")

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                onViewDetailsClick(article.id)
                            }
                        ) {
                            Text("View Details")
                        }

                        OutlinedButton(
                            onClick = {
                                onEditClick(article.id)
                            }
                        ) {
                            Text("Edit")
                        }

                        OutlinedButton(
                            onClick = {
                                articleToDelete = article
                            },
                            enabled = uiState.deletingArticleId == null
                        ) {
                            Text(
                                if (uiState.deletingArticleId == article.id) {
                                    "Deleting..."
                                } else {
                                    "Delete"
                                }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        when (article.status) {
                            "DRAFT" -> {
                                Button(
                                    onClick = {
                                        onPublishClick(article.id)
                                    },
                                    enabled = uiState.processingArticleId == null
                                ) {
                                    Text(
                                        if (uiState.processingArticleId == article.id) {
                                            "Publishing..."
                                        } else {
                                            "Publish"
                                        }
                                    )
                                }
                            }

                            "PUBLISHED" -> {
                                OutlinedButton(
                                    onClick = {
                                        onUnpublishClick(article.id)
                                    },
                                    enabled = uiState.processingArticleId == null
                                ) {
                                    Text(
                                        if (uiState.processingArticleId == article.id) {
                                            "Unpublishing..."
                                        } else {
                                            "Unpublish"
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()
            }
        }

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }

    articleToDelete?.let { article ->
        AlertDialog(
            onDismissRequest = {
                articleToDelete = null
            },
            title = {
                Text("Delete Article?")
            },
            text = {
                Text(
                    "Are you sure you want to delete \"${article.title}\"? " +
                        "This action cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteClick(article.id)
                        articleToDelete = null
                    },
                    enabled = uiState.deletingArticleId == null
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        articleToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}
