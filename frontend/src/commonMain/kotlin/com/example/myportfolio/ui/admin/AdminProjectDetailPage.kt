
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminProjectDetailPage(
    uiState: AdminProjectDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Project Details",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                Text("Loading project details...")
            }

            uiState.errorMessage != null -> {
                Text("Failed to load project: ${uiState.errorMessage}")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.project != null -> {
                val project = uiState.project

                Text(
                    project.title,
                    style = MaterialTheme.typography.headlineSmall
                )

                Text("ID: ${project.id}")

                Text(
                    "Description",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(project.description)

                Text(
                    "Project URL",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(project.url ?: "No URL provided")
            }
        }

        Button(onClick = onBack) {
            Text("Back to Projects")
        }
    }
}
