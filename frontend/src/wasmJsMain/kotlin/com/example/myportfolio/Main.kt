package com.example.myportfolio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        MaterialTheme {
            PortfolioApp()
        }
    }
}

@Composable
private fun PortfolioApp() {
    var selectedPage by remember { mutableStateOf("Home") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("MyPortfolio", style = MaterialTheme.typography.headlineLarge)
            Text("A personal space for projects, writing, and ideas.")
            RowNavigation(
                onHome = { selectedPage = "Home" },
                onArticles = { selectedPage = "Articles" },
                onProjects = { selectedPage = "Projects" },
                onAdmin = { selectedPage = "Admin" }
            )
            when (selectedPage) {
                "Home" -> Text("Welcome! Your personal homepage starts here.")
                "Articles" -> Text("Articles will be loaded from the Ktor API in Phase 2.")
                "Projects" -> Text("Your portfolio projects will appear here.")
                "Admin" -> Text("Admin UI placeholder. Authentication will be added later.")
            }
        }
    }
}

@Composable
private fun RowNavigation(
    onHome: () -> Unit,
    onArticles: () -> Unit,
    onProjects: () -> Unit,
    onAdmin: () -> Unit
) {
    androidx.compose.foundation.layout.Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onHome) { Text("Home") }
        Button(onClick = onArticles) { Text("Articles") }
        Button(onClick = onProjects) { Text("Projects") }
        Button(onClick = onAdmin) { Text("Admin") }
    }
}
