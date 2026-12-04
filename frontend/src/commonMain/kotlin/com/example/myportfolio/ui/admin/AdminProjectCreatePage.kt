package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminProjectCreatePage(
    uiState: AdminProjectCreateUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onUrlChange: (String) -> Unit,
    onCreateClick: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Create Project",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = uiState.title,
            onValueChange = onTitleChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Title") },
            singleLine = true,
            enabled = !uiState.isSubmitting
        )

        OutlinedTextField(
            value = uiState.description,
            onValueChange = onDescriptionChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Description") },
            minLines = 4,
            enabled = !uiState.isSubmitting
        )

        OutlinedTextField(
            value = uiState.url,
            onValueChange = onUrlChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Project URL (Optional)") },
            singleLine = true,
            enabled = !uiState.isSubmitting
        )

        if (uiState.errorMessage != null) {
            Text(
                text = uiState.errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (uiState.isCreated) {
            Text(
                text = "Project created successfully.",
                color = MaterialTheme.colorScheme.primary
            )
        }

        Button(
            onClick = onCreateClick,
            enabled = !uiState.isSubmitting && !uiState.isCreated
        ) {
            Text(
                if (uiState.isSubmitting) {
                    "Creating..."
                } else {
                    "Create Project"
                }
            )
        }

        Button(
            onClick = onBack,
            enabled = !uiState.isSubmitting
        ) {
            Text("Back to Projects")
        }
    }
}