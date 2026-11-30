
package com.example.myportfolio

import androidx.compose.runtime.DisposableEffect
import com.example.myportfolio.ui.projects.ProjectsUiState
import com.example.myportfolio.ui.projects.ProjectViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import com.example.myportfolio.ui.articles.ArticlesUiState
import kotlinx.browser.document
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myportfolio.ui.articles.ArticleViewModel
import com.example.myportfolio.data.AppContainer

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

    val appContainer = remember {
        AppContainer()
    }

    DisposableEffect(appContainer) {
        onDispose {
            appContainer.close()
        }
    }

    val articleViewModel: ArticleViewModel = viewModel {
        ArticleViewModel(repository = appContainer.articleRepository)
    }
    val articlesUiState by articleViewModel.uiState.collectAsState()

    val projectViewModel: ProjectViewModel = viewModel {
        ProjectViewModel(repository = appContainer.projectRepository)
    }
    val projectsUiState by projectViewModel.uiState.collectAsState()

    var refreshKey by remember {
        mutableStateOf(0)
    }

    LaunchedEffect(selectedPage, refreshKey) {
        when (selectedPage) {
            "Articles" -> articleViewModel.loadArticles()
            "Projects" -> projectViewModel.loadProjects()
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "MyPortfolio",
                style = MaterialTheme.typography.headlineLarge
            )

            Text("A personal space for projects, writing, and ideas.")

            RowNavigation(
                onHome = { selectedPage = "Home" },
                onArticles = { selectedPage = "Articles" },
                onProjects = { selectedPage = "Projects" },
                onAdmin = { selectedPage = "Admin" }
            )

            when (selectedPage) {
                "Home" -> {
                    Text("Welcome! Your personal homepage starts here.")
                }

                "Articles" -> {
                    ArticlesPage(
                        uiState = articlesUiState,
                        onRetry = { refreshKey++ }
                    )
                }

                "Projects" -> {
                    ProjectsPage(
                        uiState = projectsUiState,
                        onRetry = { refreshKey++ }
                    )                
                }

                "Admin" -> {
                    Text("Admin UI placeholder. Authentication will be added later.")
                }
            }
        }
    }
}

@Composable
private fun ArticlesPage(
    uiState: ArticlesUiState,
    onRetry: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Articles",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            uiState.isLoading -> {
                Text("Loading articles...")
            }

            uiState.errorMessage != null -> {
                Text("Failed to load articles: ${uiState.errorMessage}")

                Button(onClick = onRetry) {
                    Text("Retry")
                }
            }

            uiState.articles.isEmpty() -> {
                Text("No articles available.")
            }

            else -> {
                uiState.articles.forEach { article ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            article.title,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(article.summary)

                        Text(
                            "Published: ${article.publishedAt}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}


@Composable
private fun ProjectsPage(
    uiState: ProjectsUiState,
    onRetry: () -> Unit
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


@Composable
private fun RowNavigation(
    onHome: () -> Unit,
    onArticles: () -> Unit,
    onProjects: () -> Unit,
    onAdmin: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onHome) {
            Text("Home")
        }

        Button(onClick = onArticles) {
            Text("Articles")
        }

        Button(onClick = onProjects) {
            Text("Projects")
        }

        Button(onClick = onAdmin) {
            Text("Admin")
        }
    }
}
