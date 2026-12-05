
package com.example.myportfolio.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val AppNavigationSavedStateConfiguration =
    SavedStateConfiguration {
        serializersModule = SerializersModule {
            polymorphic(NavKey::class) {
                subclass(
                    AppRoute.Home::class,
                    AppRoute.Home.serializer()
                )
                subclass(
                    AppRoute.Articles::class,
                    AppRoute.Articles.serializer()
                )
                subclass(
                    AppRoute.ArticleDetail::class,
                    AppRoute.ArticleDetail.serializer()
                )
                subclass(
                    AppRoute.Projects::class,
                    AppRoute.Projects.serializer()
                )
                subclass(
                    AppRoute.ProjectDetail::class,
                    AppRoute.ProjectDetail.serializer()
                )
                subclass(
                    AppRoute.Admin::class,
                    AppRoute.Admin.serializer()
                )
                subclass(
                    AppRoute.AdminArticles::class,
                    AppRoute.AdminArticles.serializer()
                )
                subclass(
                    AppRoute.AdminArticleDetail::class,
                    AppRoute.AdminArticleDetail.serializer()
                )
                subclass(
                    AppRoute.AdminArticleCreate::class,
                    AppRoute.AdminArticleCreate.serializer()
                )
                subclass(
                    AppRoute.AdminArticleEdit::class,
                    AppRoute.AdminArticleEdit.serializer()
                )
                subclass(
                    AppRoute.AdminProjects::class,
                    AppRoute.AdminProjects.serializer()
                )
                subclass(
                    AppRoute.AdminProjectDetail::class,
                    AppRoute.AdminProjectDetail.serializer()
                )
                subclass(
                    AppRoute.AdminProjectCreate::class,
                    AppRoute.AdminProjectCreate.serializer()
                )
                subclass(
                    AppRoute.AdminProjectEdit::class,
                    AppRoute.AdminProjectEdit.serializer()
                )
            }
        }
    }

class AppNavigationState(
    val backStack: NavBackStack<NavKey>
) {
    val currentRoute: AppRoute
        get() = backStack.lastOrNull() as? AppRoute
            ?: AppRoute.Home

    fun navigate(route: AppRoute) {
        backStack.add(route)
    }

    fun navigateToRoot(route: AppRoute) {
        backStack.clear()
        backStack.add(route)
    }

    fun goBack() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }

    val canGoBack: Boolean
        get() = backStack.size > 1
}

@Composable
fun rememberAppNavigationState(): AppNavigationState {
    val backStack = rememberNavBackStack(
        AppNavigationSavedStateConfiguration,
        AppRoute.Home
    )

    return remember(backStack) {
        AppNavigationState(backStack)
    }
}
