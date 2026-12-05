
package com.example.myportfolio.navigation

import androidx.compose.runtime.Composable
import com.github.terrakok.navigation3.browser.ChronologicalBrowserNavigation
import com.github.terrakok.navigation3.browser.buildBrowserHistoryFragment
import com.github.terrakok.navigation3.browser.getBrowserHistoryFragmentName
import com.github.terrakok.navigation3.browser.getBrowserHistoryFragmentParameters

@Composable
fun BrowserNavigation(
    navigationState: AppNavigationState
) {
    ChronologicalBrowserNavigation(
        backStack = navigationState.backStack,
        saveKey = { key ->
            (key as? AppRoute)?.toBrowserHistoryFragment()
        },
        restoreKey = { fragment ->
            val name = getBrowserHistoryFragmentName(fragment)
            val parameters =
                getBrowserHistoryFragmentParameters(fragment)

            when (name) {
                "home" -> AppRoute.Home

                "articles" -> AppRoute.Articles

                "article" -> {
                    parameters["slug"]?.let { slug ->
                        AppRoute.ArticleDetail(slug)
                    }
                }

                "projects" -> AppRoute.Projects

                "project" -> {
                    parameters["slug"]?.let { slug ->
                        AppRoute.ProjectDetail(slug)
                    }
                }

                "admin" -> AppRoute.Admin

                "admin-articles" -> AppRoute.AdminArticles

                "admin-article" -> {
                    parameters["id"]?.toLongOrNull()?.let { id ->
                        AppRoute.AdminArticleDetail(id)
                    }
                }

                "admin-article-create" -> {
                    AppRoute.AdminArticleCreate
                }

                "admin-article-edit" -> {
                    parameters["id"]?.toLongOrNull()?.let { id ->
                        AppRoute.AdminArticleEdit(id)
                    }
                }

                "admin-projects" -> AppRoute.AdminProjects

                "admin-project" -> {
                    parameters["id"]?.toIntOrNull()?.let { id ->
                        AppRoute.AdminProjectDetail(id)
                    }
                }

                "admin-project-create" -> {
                    AppRoute.AdminProjectCreate
                }

                "admin-project-edit" -> {
                    parameters["id"]?.toIntOrNull()?.let { id ->
                        AppRoute.AdminProjectEdit(id)
                    }
                }

                else -> null
            }
        }
    )
}

private fun AppRoute.toBrowserHistoryFragment(): String =
    when (this) {
        AppRoute.Home ->
            buildBrowserHistoryFragment("home")

        AppRoute.Articles ->
            buildBrowserHistoryFragment("articles")

        is AppRoute.ArticleDetail ->
            buildBrowserHistoryFragment(
                "article",
                mapOf("slug" to slug)
            )

        AppRoute.Projects ->
            buildBrowserHistoryFragment("projects")

        is AppRoute.ProjectDetail ->
            buildBrowserHistoryFragment(
                "project",
                mapOf("slug" to slug)
            )

        AppRoute.Admin ->
            buildBrowserHistoryFragment("admin")

        AppRoute.AdminArticles ->
            buildBrowserHistoryFragment("admin-articles")

        is AppRoute.AdminArticleDetail ->
            buildBrowserHistoryFragment(
                "admin-article",
                mapOf("id" to articleId.toString())
            )

        AppRoute.AdminArticleCreate ->
            buildBrowserHistoryFragment("admin-article-create")

        is AppRoute.AdminArticleEdit ->
            buildBrowserHistoryFragment(
                "admin-article-edit",
                mapOf("id" to articleId.toString())
            )

        AppRoute.AdminProjects ->
            buildBrowserHistoryFragment("admin-projects")

        is AppRoute.AdminProjectDetail ->
            buildBrowserHistoryFragment(
                "admin-project",
                mapOf("id" to projectId.toString())
            )

        AppRoute.AdminProjectCreate ->
            buildBrowserHistoryFragment("admin-project-create")

        is AppRoute.AdminProjectEdit ->
            buildBrowserHistoryFragment(
                "admin-project-edit",
                mapOf("id" to projectId.toString())
            )
    }
