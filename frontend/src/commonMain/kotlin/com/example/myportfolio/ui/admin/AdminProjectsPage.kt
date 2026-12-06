package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.myportfolio.data.model.Project

@Composable
fun AdminProjectsPage(
    uiState: AdminProjectsUiState,
    onCreateClick: () -> Unit,
    onViewDetailsClick: (Int) -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onPublishClick: (Int) -> Unit,
    onUnpublishClick: (Int) -> Unit,
    onRetry: () -> Unit
) {
    var projectToDelete by remember {
        mutableStateOf<Project?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Manage Projects",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onCreateClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Project")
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

        uiState.publishErrorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }

        when {
            uiState.isLoading && uiState.projects.isEmpty() -> {
                CircularProgressIndicator()
            }

            uiState.projects.isEmpty() -> {
                Text("No projects found.")
            }

            else -> {
                uiState.projects.forEach { project ->
                    val isChangingPublishStatus =
                        uiState.changingPublishStatusProjectId == project.id

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = project.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("ID: ${project.id}")
                        Text("Description: ${project.description}")
                        Text("URL: ${project.url ?: "Not provided"}")
                        Text(
                            text = "Status: ${project.status}",
                            color = if (project.status == "PUBLISHED") {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.secondary
                            }
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onViewDetailsClick(project.id) },
                                enabled = !isChangingPublishStatus
                            ) {
                                Text("View Details")
                            }
                            OutlinedButton(
                                onClick = { onEditClick(project.id) },
                                enabled = !isChangingPublishStatus
                            ) {
                                Text("Edit")
                            }
                            OutlinedButton(
                                onClick = { projectToDelete = project },
                                enabled = uiState.deletingProjectId == null &&
                                    uiState.changingPublishStatusProjectId == null
                            ) {
                                Text(
                                    if (uiState.deletingProjectId == project.id) {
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
                            Button(
                                onClick = {
                                    if (project.status == "PUBLISHED") {
                                        onUnpublishClick(project.id)
                                    } else {
                                        onPublishClick(project.id)
                                    }
                                },
                                enabled = uiState.changingPublishStatusProjectId == null &&
                                    uiState.deletingProjectId == null
                            ) {
                                Text(
                                    when {
                                        isChangingPublishStatus -> "Processing..."
                                        project.status == "PUBLISHED" -> "Unpublish"
                                        else -> "Publish"
                                    }
                                )
                            }
                            if (isChangingPublishStatus) {
                                CircularProgressIndicator()
                            }
                        }
                    }
                    HorizontalDivider()
                }
            }
        }
    }

    projectToDelete?.let { project ->
        AlertDialog(
            onDismissRequest = { projectToDelete = null },
            title = { Text("Delete Project?") },
            text = {
                Text(
                    "Are you sure you want to delete \"${project.title}\"? " +
                        "This action cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteClick(project.id)
                        projectToDelete = null
                    },
                    enabled = uiState.deletingProjectId == null &&
                        uiState.changingPublishStatusProjectId == null
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { projectToDelete = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}
