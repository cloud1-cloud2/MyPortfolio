
package com.example.myportfolio.ui.projects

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
fun ProjectDetailPage(
    uiState: ProjectDetailUiState,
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
            Text("Back to projects")
        }

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
                Text("Loading project...")
            }

            uiState.errorMessage != null -> {
                Text(
                    "Failed to load project: ${uiState.errorMessage}",
                    color = MaterialTheme.colorScheme.error
                )

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.project == null -> {
                Text("Project not found.")
            }

            else -> {
                val project = uiState.project

                Text(
                    project.title,
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    project.description,
                    style = MaterialTheme.typography.bodyLarge
                )

                project.url?.let {
                    Text(
                        "Project URL: $it",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
