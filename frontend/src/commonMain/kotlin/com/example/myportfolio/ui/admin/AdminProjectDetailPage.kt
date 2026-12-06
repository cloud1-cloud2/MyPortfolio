
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.LocalListDetailSceneScope

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdminProjectDetailPage(
    uiState: AdminProjectDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit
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
                    text = "Loading project...",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            uiState.errorMessage != null -> {
                Text(
                    text = "Unable to load project",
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

            uiState.project != null -> {
                val project = uiState.project

                // The project title is the only page-level heading.
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                HorizontalDivider()

                Text(
                    text = "DESCRIPTION",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "PROJECT URL",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = project.url ?: "No URL provided",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text("ID: ${project.id}")

                if (!isInAdaptiveScene) {
                    OutlinedButton(onClick = onBack) {
                        Text("Back to Projects")
                    }
                }
            }
        }

        if (uiState.project == null && !isInAdaptiveScene) {
            OutlinedButton(onClick = onBack) {
                Text("Back to Projects")
            }
        }
    }
}
