
package com.example.myportfolio.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

@Composable
fun AppNavigation(
    navigationState: AppNavigationState,
    modifier: Modifier = Modifier,
    content: @Composable (AppRoute) -> Unit
) {
    NavDisplay(
        backStack = navigationState.backStack,
        modifier = modifier,
        onBack = {
            navigationState.goBack()
        },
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


            // Admin article pages

            entry<AppRoute.AdminArticles> {
                content(AppRoute.AdminArticles)
            }

            entry<AppRoute.AdminArticleDetail> { route ->
                content(route)
            }

            entry<AppRoute.AdminArticleCreate> {
                content(AppRoute.AdminArticleCreate)
            }

            entry<AppRoute.AdminArticleEdit> { route ->
                content(route)
            }


            // Admin project pages

            entry<AppRoute.AdminProjects> {
                content(AppRoute.AdminProjects)
            }

            entry<AppRoute.AdminProjectDetail> { route ->
                content(route)
            }

            entry<AppRoute.AdminProjectCreate> {
                content(AppRoute.AdminProjectCreate)
            }

            entry<AppRoute.AdminProjectEdit> { route ->
                content(route)
            }
        }
    )
}
