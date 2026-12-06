
package com.example.myportfolio.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AppNavigation(
    navigationState: AppNavigationState,
    modifier: Modifier = Modifier,
    content: @Composable (AppRoute) -> Unit
) {
    // Let Material 3 Adaptive calculate the pane layout
    // from the actual window size.
    //
    // Compact window: single pane.
    // Expanded window: list + detail panes.
    val adminListDetailStrategy =
        rememberListDetailSceneStrategy<NavKey>()

    NavDisplay(
        backStack = navigationState.backStack,
        modifier = modifier,
        onBack = {
            navigationState.goBack()
        },
        sceneStrategies = listOf(adminListDetailStrategy),
        entryProvider = entryProvider {

            // Public pages

            entry<AppRoute.Home> {
                content(AppRoute.Home)
            }

            entry<AppRoute.Articles> {
                content(AppRoute.Articles)
            }

            entry<AppRoute.ArticleDetail> { route ->
                content(route)
            }

            entry<AppRoute.Projects> {
                content(AppRoute.Projects)
            }

            entry<AppRoute.ProjectDetail> { route ->
                content(route)
            }

            // Admin entry

            entry<AppRoute.Admin> {
                content(AppRoute.Admin)
            }

            // Admin article list

            entry<AppRoute.AdminArticles>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        AdaptiveDetailPlaceholder(
                            title = "Choose an article",
                            description = "Select an article from the list to see its details here."
                        )
                    }
                )
            ) {
                content(AppRoute.AdminArticles)
            }

            entry<AppRoute.AdminArticleDetail>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { route ->
                content(route)
            }

            // Article creation and editing

            entry<AppRoute.AdminArticleCreate> {
                content(AppRoute.AdminArticleCreate)
            }

            entry<AppRoute.AdminArticleEdit> { route ->
                content(route)
            }

            // Admin project list

            entry<AppRoute.AdminProjects>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        AdaptiveDetailPlaceholder(
                            title = "Choose a project",
                            description = "Select a project from the list to see its details here."
                        )
                    }
                )
            ) {
                content(AppRoute.AdminProjects)
            }

            entry<AppRoute.AdminProjectDetail>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { route ->
                content(route)
            }

            // Project creation and editing

            entry<AppRoute.AdminProjectCreate> {
                content(AppRoute.AdminProjectCreate)
            }

            entry<AppRoute.AdminProjectEdit> { route ->
                content(route)
            }
        }
    )
}

@Composable
private fun AdaptiveDetailPlaceholder(
    title: String,
    description: String
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "✦",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
