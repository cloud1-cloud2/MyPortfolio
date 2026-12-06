
package com.example.myportfolio.ui.admin

import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.collect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminLoginPage(
    uiState: AuthUiState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit
) {
    val passwordFieldState = rememberTextFieldState(
        initialText = uiState.password
    )

    // Send password changes from the secure field to the ViewModel.
    LaunchedEffect(passwordFieldState) {
        snapshotFlow {
            passwordFieldState.text.toString()
        }.collect { password ->
            onPasswordChange(password)
        }
    }

    // Keep the secure field synchronized with external ViewModel changes.
    LaunchedEffect(uiState.password) {
        if (passwordFieldState.text.toString() != uiState.password) {
            passwordFieldState.setTextAndPlaceCursorAtEnd(
                uiState.password
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Admin Login",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = uiState.username,
            onValueChange = onUsernameChange,
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth(),
            label = {
                Text("Username")
            },
            singleLine = true,
            enabled = !uiState.isLoading
        )

        OutlinedSecureTextField(
            state = passwordFieldState,
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth(),
            label = {
                Text("Password")
            },
            enabled = !uiState.isLoading
        )

        uiState.errorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = onLogin,
            enabled = !uiState.isLoading,
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(4.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("Login")
            }
        }
    }
}
