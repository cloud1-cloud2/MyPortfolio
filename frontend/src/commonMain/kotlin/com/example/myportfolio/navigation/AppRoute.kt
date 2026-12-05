
package com.example.myportfolio.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {

    // Public pages

    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Articles : AppRoute

    @Serializable
    data class ArticleDetail(
        val slug: String
    ) : AppRoute

    @Serializable
    data object Projects : AppRoute

    @Serializable
    data class ProjectDetail(
        val slug: String
    ) : AppRoute


    // Admin entry

    @Serializable
    data object Admin : AppRoute


    // Admin article pages

    @Serializable
    data object AdminArticles : AppRoute

    @Serializable
    data class AdminArticleDetail(
        val articleId: Long
    ) : AppRoute

    @Serializable
    data object AdminArticleCreate : AppRoute

    @Serializable
    data class AdminArticleEdit(
        val articleId: Long
    ) : AppRoute


    // Admin project pages

    @Serializable
    data object AdminProjects : AppRoute

    @Serializable
    data class AdminProjectDetail(
        val projectId: Int
    ) : AppRoute

    @Serializable
    data object AdminProjectCreate : AppRoute

    @Serializable
    data class AdminProjectEdit(
        val projectId: Int
    ) : AppRoute
}
