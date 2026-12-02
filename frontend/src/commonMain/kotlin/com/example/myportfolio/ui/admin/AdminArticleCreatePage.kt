
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminArticleCreatePage(
    uiState: AdminArticleCreateUiState,
    onTitleChange: (String) -> Unit,
    onSlugChange: (String) -> Unit,
    onSummaryChange: (String) -> Unit,
    onContentChange: (String) -> Unit,
    onCreate: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Create Article",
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
            value = uiState.slug,
            onValueChange = onSlugChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Slug") },
            singleLine = true,
            enabled = !uiState.isSubmitting
        )

        OutlinedTextField(
            value = uiState.summary,
            onValueChange = onSummaryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Summary") },
            minLines = 2,
            enabled = !uiState.isSubmitting
        )

        OutlinedTextField(
            value = uiState.content,
            onValueChange = onContentChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 200.dp),
            label = { Text("Content") },
            minLines = 8,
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
                text = "Article created successfully!",
                color = MaterialTheme.colorScheme.primary
            )
        }

        Button(
            onClick = onCreate,
            enabled = !uiState.isSubmitting,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (uiState.isSubmitting) {
                    "Creating..."
                } else {
                    "Create Article"
                }
            )
        }

        Button(
            onClick = onBack,
            enabled = !uiState.isSubmitting,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Articles")
        }
    }
}
