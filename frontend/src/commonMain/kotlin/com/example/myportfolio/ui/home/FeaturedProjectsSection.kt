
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
import com.example.myportfolio.data.model.Project

@Composable
fun FeaturedProjectsSection(
    projects: List<Project>,
    isLoading: Boolean,
    errorMessage: String?,
    onRetry: () -> Unit,
    onProjectClick: (String) -> Unit,
    onViewAllClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Featured Projects",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            isLoading -> {
                Text("Loading projects...")
            }

            errorMessage != null -> {
                Text("Failed to load projects: $errorMessage")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            projects.isEmpty() -> {
                Text("No projects available yet.")
            }

            else -> {
                projects.take(3).forEach { project ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onProjectClick(project.slug)
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = project.title,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Text(
                                text = project.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "View details →",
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
            Text("View All Projects")
        }
    }
}
