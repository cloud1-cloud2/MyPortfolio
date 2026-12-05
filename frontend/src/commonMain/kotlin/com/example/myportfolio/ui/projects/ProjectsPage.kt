
package com.example.myportfolio.ui.projects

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
fun ProjectsPage(
    uiState: ProjectsUiState,
    onRetry: () -> Unit,
    onProjectClick: (String) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Projects",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                Text("Loading projects...")
            }

            uiState.errorMessage != null -> {
                Text("Failed to load projects: ${uiState.errorMessage}")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.projects.isEmpty() -> {
                Text("No projects available.")
            }

            else -> {
                uiState.projects.forEach { project ->
                    Column(
                        modifier = Modifier.clickable {
                            onProjectClick(project.slug)
                        },
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            project.title,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(project.description)

                        project.url?.let { url ->
                            Text("URL: $url")
                        }
                    }
                }
            }
        }
    }
}
