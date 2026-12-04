
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminProjectEditPage(
    uiState: AdminProjectEditUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onUrlChange: (String) -> Unit,
    onUpdateClick: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Edit Project",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
                Text("Loading project...")
            }

            uiState.errorMessage != null &&
                uiState.title.isBlank() &&
                uiState.projectId != null -> {
                Text(
                    "Failed to load project: ${uiState.errorMessage}",
                    color = MaterialTheme.colorScheme.error
                )

                OutlinedButton(onClick = onBack) {
                    Text("Back to Projects")
                }
            }

            else -> {
                OutlinedTextField(
                    value = uiState.title,
                    onValueChange = onTitleChange,
                    label = { Text("Title *") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !uiState.isSubmitting
                )

                OutlinedTextField(
                    value = uiState.description,
                    onValueChange = onDescriptionChange,
                    label = { Text("Description *") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    enabled = !uiState.isSubmitting
                )

                OutlinedTextField(
                    value = uiState.url,
                    onValueChange = onUrlChange,
                    label = { Text("Project URL") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !uiState.isSubmitting
                )

                uiState.errorMessage?.let { message ->
                    Text(
                        message,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Button(
                    onClick = onUpdateClick,
                    enabled = !uiState.isSubmitting &&
                        !uiState.isLoading &&
                        uiState.projectId != null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (uiState.isSubmitting) {
                        CircularProgressIndicator()
                    } else {
                        Text("Update Project")
                    }
                }

                OutlinedButton(
                    onClick = onBack,
                    enabled = !uiState.isSubmitting,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Back to Projects")
                }
            }
        }
    }
}
