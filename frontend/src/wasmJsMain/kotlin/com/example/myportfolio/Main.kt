
package com.example.myportfolio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myportfolio.data.AppContainer
import com.example.myportfolio.data.remote.BrowserSessionTokenStorage
import com.example.myportfolio.navigation.AppNavigation
import com.example.myportfolio.navigation.AppRoute
import com.example.myportfolio.navigation.BrowserNavigation
import com.example.myportfolio.navigation.rememberAppNavigationState
import com.example.myportfolio.ui.admin.AdminArticleCreatePage
import com.example.myportfolio.ui.admin.AdminArticleCreateViewModel
import com.example.myportfolio.ui.admin.AdminArticleDetailPage
import com.example.myportfolio.ui.admin.AdminArticleDetailViewModel
import com.example.myportfolio.ui.admin.AdminArticleEditPage
import com.example.myportfolio.ui.admin.AdminArticleEditViewModel
import com.example.myportfolio.ui.admin.AdminArticlesPage
import com.example.myportfolio.ui.admin.AdminArticlesViewModel
import com.example.myportfolio.ui.admin.AdminLoginPage
import com.example.myportfolio.ui.admin.AdminProjectCreatePage
import com.example.myportfolio.ui.admin.AdminProjectCreateViewModel
import com.example.myportfolio.ui.admin.AdminProjectDetailPage
import com.example.myportfolio.ui.admin.AdminProjectDetailViewModel
import com.example.myportfolio.ui.admin.AdminProjectEditPage
import com.example.myportfolio.ui.admin.AdminProjectEditViewModel
import com.example.myportfolio.ui.admin.AdminProjectsPage
import com.example.myportfolio.ui.admin.AdminProjectsViewModel
import com.example.myportfolio.ui.admin.AuthViewModel
import com.example.myportfolio.ui.articles.ArticleDetailPage
import com.example.myportfolio.ui.articles.ArticleDetailViewModel
import com.example.myportfolio.ui.articles.ArticleViewModel
import com.example.myportfolio.ui.articles.ArticlesPage
import com.example.myportfolio.ui.common.AdaptiveAppNavigation
import com.example.myportfolio.ui.common.AppNavigationItem
import com.example.myportfolio.ui.common.PortfolioNavigationActions
import com.example.myportfolio.ui.common.PortfolioNavigationHeader
import com.example.myportfolio.ui.home.FeaturedArticlesSection
import com.example.myportfolio.ui.home.FeaturedProjectsSection
import com.example.myportfolio.ui.home.HeroSection
import com.example.myportfolio.ui.projects.ProjectDetailPage
import com.example.myportfolio.ui.projects.ProjectDetailViewModel
import com.example.myportfolio.ui.projects.ProjectViewModel
import com.example.myportfolio.ui.projects.ProjectsPage
import com.example.myportfolio.ui.theme.MyPortfolioTheme
import com.example.myportfolio.ui.theme.ThemeMode
import com.example.myportfolio.ui.theme.rememberBrowserThemeSettings
import kotlinx.browser.document

@OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)
fun main() {
    val body = document.body ?: return

    ComposeViewport(body) {
        val themeSettings = rememberBrowserThemeSettings()

        MyPortfolioTheme(
            themeMode = themeSettings.mode,
            systemDarkTheme = themeSettings.systemDarkTheme
        ) {
            PortfolioApp(
                themeMode = themeSettings.mode,
                onThemeModeChange = themeSettings.onModeChange
            )
        }
    }
}

@Composable
private fun PortfolioApp(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    // Navigation 3 state.
    val navigationState = rememberAppNavigationState()
    val currentRoute = navigationState.currentRoute

    val activeAdminResource = currentRoute.adminResourceOrNull()

    val isAdminArea =
        currentRoute == AppRoute.Admin ||
            activeAdminResource != null

    // Shared application dependencies.
    val appContainer = remember {
        AppContainer(
            tokenStorage = BrowserSessionTokenStorage()
        )
    }

    DisposableEffect(appContainer) {
        onDispose {
            appContainer.close()
        }
    }

    // Public articles.
    val articleViewModel: ArticleViewModel = viewModel {
        ArticleViewModel(
            repository = appContainer.articleRepository
        )
    }
    val articlesUiState by articleViewModel.uiState.collectAsState()

    // Public article detail.
    val articleDetailViewModel: ArticleDetailViewModel = viewModel {
        ArticleDetailViewModel(
            repository = appContainer.articleRepository
        )
    }
    val articleDetailUiState by
        articleDetailViewModel.uiState.collectAsState()

    // Public projects.
    val projectViewModel: ProjectViewModel = viewModel {
        ProjectViewModel(
            repository = appContainer.projectRepository
        )
    }
    val projectsUiState by projectViewModel.uiState.collectAsState()

    // Public project detail.
    val projectDetailViewModel: ProjectDetailViewModel = viewModel {
        ProjectDetailViewModel(
            repository = appContainer.projectRepository
        )
    }
    val projectDetailUiState by
        projectDetailViewModel.uiState.collectAsState()

    // Admin articles.
    val adminArticlesViewModel: AdminArticlesViewModel = viewModel {
        AdminArticlesViewModel(
            repository = appContainer.articleRepository
        )
    }
    val adminArticlesUiState by
        adminArticlesViewModel.uiState.collectAsState()

    // Admin article detail.
    val adminArticleDetailViewModel: AdminArticleDetailViewModel = viewModel {
        AdminArticleDetailViewModel(
            repository = appContainer.articleRepository
        )
    }
    val adminArticleDetailUiState by
        adminArticleDetailViewModel.uiState.collectAsState()

    // Admin article creation.
    val adminArticleCreateViewModel: AdminArticleCreateViewModel = viewModel {
        AdminArticleCreateViewModel(
            repository = appContainer.articleRepository
        )
    }
    val adminArticleCreateUiState by
        adminArticleCreateViewModel.uiState.collectAsState()

    // Admin article editing.
    val adminArticleEditViewModel: AdminArticleEditViewModel = viewModel {
        AdminArticleEditViewModel(
            repository = appContainer.articleRepository
        )
    }
    val adminArticleEditUiState by
        adminArticleEditViewModel.uiState.collectAsState()

    // Admin projects.
    val adminProjectsViewModel: AdminProjectsViewModel = viewModel {
        AdminProjectsViewModel(
            repository = appContainer.projectRepository
        )
    }
    val adminProjectsUiState by
        adminProjectsViewModel.uiState.collectAsState()

    // Admin project detail.
    val adminProjectDetailViewModel: AdminProjectDetailViewModel = viewModel {
        AdminProjectDetailViewModel(
            repository = appContainer.projectRepository
        )
    }
    val adminProjectDetailUiState by
        adminProjectDetailViewModel.uiState.collectAsState()

    // Admin project creation.
    val adminProjectCreateViewModel: AdminProjectCreateViewModel = viewModel {
        AdminProjectCreateViewModel(
            repository = appContainer.projectRepository
        )
    }
    val adminProjectCreateUiState by
        adminProjectCreateViewModel.uiState.collectAsState()

    // Admin project editing.
    val adminProjectEditViewModel: AdminProjectEditViewModel = viewModel {
        AdminProjectEditViewModel(
            repository = appContainer.projectRepository
        )
    }
    val adminProjectEditUiState by
        adminProjectEditViewModel.uiState.collectAsState()

    // Authentication.
    val authViewModel: AuthViewModel = viewModel {
        AuthViewModel(
            authRepository = appContainer.authRepository,
            authEventManager = appContainer.authEventManager
        )
    }
    val authUiState by authViewModel.uiState.collectAsState()

    // Logout confirmation belongs to the application shell.
    var showLogoutConfirmation by remember {
        mutableStateOf(false)
    }

    // Public and Admin provide different items to the same adaptive container.
    val navigationItems = when {
        authUiState.isLoggedIn && activeAdminResource != null -> {
            listOf(
                AppNavigationItem(
                    key = "articles",
                    label = "Manage Articles",
                    icon = { Text("A") },
                    onClick = {
                        navigationState.navigateToRoot(
                            AppRoute.AdminArticles
                        )
                    }
                ),
                AppNavigationItem(
                    key = "projects",
                    label = "Manage Projects",
                    icon = { Text("P") },
                    onClick = {
                        navigationState.navigateToRoot(
                            AppRoute.AdminProjects
                        )
                    }
                ),
            )
        }

        !isAdminArea -> {
            listOf(
                AppNavigationItem(
                    key = "home",
                    label = "Home",
                    icon = { Text("⌂") },
                    onClick = {
                        navigationState.navigateToRoot(AppRoute.Home)
                    }
                ),
                AppNavigationItem(
                    key = "articles",
                    label = "Articles",
                    icon = { Text("A") },
                    onClick = {
                        navigationState.navigateToRoot(AppRoute.Articles)
                    }
                ),
                AppNavigationItem(
                    key = "projects",
                    label = "Projects",
                    icon = { Text("P") },
                    onClick = {
                        navigationState.navigateToRoot(AppRoute.Projects)
                    }
                )
            )
        }

        // Admin login and unauthenticated protected routes show no navigation.
        else -> emptyList()
    }

    // The selected item follows the current Navigation 3 route.
    val selectedNavigationKey = when {
        authUiState.isLoggedIn && activeAdminResource != null ->
            activeAdminResource

        !isAdminArea -> when (currentRoute) {
            AppRoute.Home -> "home"

            AppRoute.Articles,
            is AppRoute.ArticleDetail -> "articles"

            AppRoute.Projects,
            is AppRoute.ProjectDetail -> "projects"

            else -> null
        }

        else -> null
    }

    var refreshKey by remember {
        mutableStateOf(0)
    }

    // Load data according to the current Navigation 3 route.
    LaunchedEffect(
        currentRoute,
        refreshKey,
        authUiState.isLoggedIn
    ) {
        when (val route = currentRoute) {
            AppRoute.Home -> {
                projectViewModel.loadProjects()
                articleViewModel.loadArticles()
            }

            AppRoute.Articles -> {
                articleViewModel.loadArticles()
            }

            is AppRoute.ArticleDetail -> {
                articleDetailViewModel.loadArticle(route.slug)
            }

            AppRoute.Projects -> {
                projectViewModel.loadProjects()
            }

            is AppRoute.ProjectDetail -> {
                projectDetailViewModel.loadProject(route.slug)
            }

            AppRoute.Admin -> {
                // Login page. No content request is required.
            }

            AppRoute.AdminArticles -> {
                if (authUiState.isLoggedIn) {
                    adminArticlesViewModel.loadArticles()
                }
            }

            is AppRoute.AdminArticleDetail -> {
                if (authUiState.isLoggedIn) {
                    adminArticleDetailViewModel.loadArticle(route.articleId)
                }
            }

            AppRoute.AdminArticleCreate -> {
                // No initial data loading required.
            }

            is AppRoute.AdminArticleEdit -> {
                if (authUiState.isLoggedIn) {
                    adminArticleEditViewModel.loadArticle(
                        route.articleId
                    )
                }
            }

            AppRoute.AdminProjects -> {
                if (authUiState.isLoggedIn) {
                    adminProjectsViewModel.loadProjects()
                }
            }

            is AppRoute.AdminProjectDetail -> {
                if (authUiState.isLoggedIn) {
                    adminProjectDetailViewModel.loadProject(
                        route.projectId
                    )
                }
            }

            AppRoute.AdminProjectCreate -> {
                // No initial data loading required.
            }

            is AppRoute.AdminProjectEdit -> {
                if (authUiState.isLoggedIn) {
                    adminProjectEditViewModel.loadProject(
                        route.projectId
                    )
                }
            }
        }
    }

    // Move from the login entry to the article management page
    // after successful authentication.
    //
    // If authentication expires or the user logs out,
    // return to the Admin login entry.
    LaunchedEffect(
        authUiState.isLoggedIn,
        currentRoute
    ) {
        when {
            authUiState.isLoggedIn &&
                currentRoute == AppRoute.Admin -> {
                navigationState.navigateToRoot(
                    AppRoute.AdminArticles
                )
            }

            !authUiState.isLoggedIn &&
                currentRoute.adminResourceOrNull() != null -> {
                navigationState.navigateToRoot(
                    AppRoute.Admin
                )
            }
        }
    }

    // Return to the article list after a successful update.
    LaunchedEffect(adminArticleEditUiState.isUpdated) {
        if (adminArticleEditUiState.isUpdated) {
            navigationState.navigateToRoot(
                AppRoute.AdminArticles
            )
            refreshKey++
        }
    }

    // Return to the project list after successful creation.
    LaunchedEffect(adminProjectCreateUiState.isCreated) {
        if (adminProjectCreateUiState.isCreated) {
            adminProjectCreateViewModel.reset()

            navigationState.navigateToRoot(
                AppRoute.AdminProjects
            )
            refreshKey++
        }
    }

    // Return to the project list after a successful update.
    LaunchedEffect(adminProjectEditUiState.isUpdated) {
        if (adminProjectEditUiState.isUpdated) {
            adminProjectEditViewModel.reset()

            navigationState.navigateToRoot(
                AppRoute.AdminProjects
            )
            refreshKey++
        }
    }

    // Clear temporary project form state after logout.
    LaunchedEffect(authUiState.isLoggedIn) {
        if (!authUiState.isLoggedIn) {
            adminProjectCreateViewModel.reset()
            adminProjectEditViewModel.reset()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 1360.dp)
                    .fillMaxSize()
                    .padding(
                        horizontal = 24.dp,
                        vertical = 20.dp
                    )
            ) {
                // Synchronize Navigation 3 with browser history.
                BrowserNavigation(navigationState)

                // One adaptive navigation container for Public and Admin.
                AdaptiveAppNavigation(
                    items = navigationItems,
                    selectedKey = selectedNavigationKey,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .heightIn(min = 0.dp),
                    headerContent = {
                        PortfolioNavigationHeader(
                            onHome = {
                                navigationState.navigateToRoot(AppRoute.Home)
                            }
                        )
                    },
                    footerContent = {
                        PortfolioNavigationActions(
                            onAdmin = {
                                navigationState.navigateToRoot(AppRoute.Admin)
                            },
                            onSignOut = {
                                showLogoutConfirmation = true
                            },
                            isAdminMode = isAdminArea,
                            themeMode = themeMode,
                            onThemeModeChange = onThemeModeChange
                        )
                    }
                ) {
                    // Navigation 3 continues to own route selection and page rendering.
                    AppNavigation(
                        navigationState = navigationState,
                        modifier = Modifier
                            .fillMaxSize()
                            .heightIn(min = 0.dp)
                    ) { route ->

                        // Adaptive Admin list/detail panes own their scroll state.
                        // Do not wrap them in another verticalScroll here: a scrollable
                        // child measured by an outer verticalScroll receives an infinite
                        // max height and Compose throws at runtime.
                        val isAdminListDetailPane =
                            route == AppRoute.AdminArticles ||
                                route is AppRoute.AdminArticleDetail ||
                                route == AppRoute.AdminProjects ||
                                route is AppRoute.AdminProjectDetail

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .heightIn(min = 0.dp)
                                .then(
                                    if (isAdminListDetailPane) {
                                        Modifier
                                    } else {
                                        Modifier.verticalScroll(rememberScrollState())
                                    }
                                )
                                .padding(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            val adminResource = route.adminResourceOrNull()

                            // Protected Admin destinations show the login page
                            // when the current session is not authenticated.
                            if (
                                !authUiState.isLoggedIn &&
                                (route == AppRoute.Admin || adminResource != null)
                            ) {
                                AdminLoginPage(
                                    uiState = authUiState,
                                    onUsernameChange =
                                        authViewModel::updateUsername,
                                    onPasswordChange =
                                        authViewModel::updatePassword,
                                    onLogin =
                                        authViewModel::login
                                )
                            } else {
                                when (route) {

                                    // Home

                                    AppRoute.Home -> {
                                        Column(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalArrangement = Arrangement.spacedBy(32.dp)
                                        ) {
                                            HeroSection(
                                                onProjectsClick = {
                                                    navigationState.navigateToRoot(
                                                        AppRoute.Projects
                                                    )
                                                },
                                                onArticlesClick = {
                                                    navigationState.navigateToRoot(
                                                        AppRoute.Articles
                                                    )
                                                }
                                            )

                                            FeaturedProjectsSection(
                                                projects = projectsUiState.projects,
                                                isLoading = projectsUiState.isLoading,
                                                errorMessage = projectsUiState.errorMessage,
                                                onRetry = {
                                                    refreshKey++
                                                },
                                                onProjectClick = { slug ->
                                                    navigationState.navigate(
                                                        AppRoute.ProjectDetail(slug)
                                                    )
                                                },
                                                onViewAllClick = {
                                                    navigationState.navigateToRoot(
                                                        AppRoute.Projects
                                                    )
                                                }
                                            )

                                            FeaturedArticlesSection(
                                                articles = articlesUiState.articles,
                                                isLoading = articlesUiState.isLoading,
                                                errorMessage = articlesUiState.errorMessage,
                                                onRetry = {
                                                    refreshKey++
                                                },
                                                onArticleClick = { slug ->
                                                    navigationState.navigate(
                                                        AppRoute.ArticleDetail(slug)
                                                    )
                                                },
                                                onViewAllClick = {
                                                    navigationState.navigateToRoot(
                                                        AppRoute.Articles
                                                    )
                                                }
                                            )
                                        }
                                    }

                                    // Public articles

                                    AppRoute.Articles -> {
                                        ArticlesPage(
                                            uiState = articlesUiState,
                                            onRetry = {
                                                refreshKey++
                                            },
                                            onArticleClick = { slug ->
                                                navigationState.navigate(
                                                    AppRoute.ArticleDetail(slug)
                                                )
                                            }
                                        )
                                    }

                                    is AppRoute.ArticleDetail -> {
                                        ArticleDetailPage(
                                            uiState = articleDetailUiState,
                                            onBack = {
                                                navigationState.goBack()
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    // Public projects

                                    AppRoute.Projects -> {
                                        ProjectsPage(
                                            uiState = projectsUiState,
                                            onRetry = {
                                                refreshKey++
                                            },
                                            onProjectClick = { slug ->
                                                navigationState.navigate(
                                                    AppRoute.ProjectDetail(slug)
                                                )
                                            }
                                        )
                                    }

                                    is AppRoute.ProjectDetail -> {
                                        ProjectDetailPage(
                                            uiState = projectDetailUiState,
                                            onBack = {
                                                navigationState.goBack()
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    // Admin entry

                                    AppRoute.Admin -> {
                                        Text("Opening Admin...")
                                    }

                                    // Admin articles

                                    AppRoute.AdminArticles -> {
                                        AdminArticlesPage(
                                            uiState = adminArticlesUiState,
                                            onRetry = {
                                                refreshKey++
                                            },
                                            onCreateClick = {
                                                navigationState.navigate(
                                                    AppRoute.AdminArticleCreate
                                                )
                                            },
                                            onViewDetailsClick = { articleId ->
                                                navigationState.navigate(
                                                    AppRoute.AdminArticleDetail(articleId)
                                                )
                                            },
                                            onEditClick = { articleId ->
                                                navigationState.navigate(
                                                    AppRoute.AdminArticleEdit(articleId)
                                                )
                                            },
                                            onDeleteClick = { articleId ->
                                                adminArticlesViewModel.deleteArticle(articleId)
                                            },
                                            onPublishClick = { articleId ->
                                                adminArticlesViewModel.publishArticle(articleId)
                                            },
                                            onUnpublishClick = { articleId ->
                                                adminArticlesViewModel.unpublishArticle(articleId)
                                            }
                                        )
                                    }

                                    is AppRoute.AdminArticleDetail -> {
                                        AdminArticleDetailPage(
                                            uiState = adminArticleDetailUiState,
                                            onBack = {
                                                navigationState.goBack()
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    AppRoute.AdminArticleCreate -> {
                                        AdminArticleCreatePage(
                                            uiState = adminArticleCreateUiState,
                                            onTitleChange =
                                                adminArticleCreateViewModel::updateTitle,
                                            onSlugChange =
                                                adminArticleCreateViewModel::updateSlug,
                                            onSummaryChange =
                                                adminArticleCreateViewModel::updateSummary,
                                            onContentChange =
                                                adminArticleCreateViewModel::updateContent,
                                            onCreate =
                                                adminArticleCreateViewModel::createArticle,
                                            onBack = {
                                                navigationState.goBack()
                                                refreshKey++
                                            }
                                        )
                                    }

                                    is AppRoute.AdminArticleEdit -> {
                                        AdminArticleEditPage(
                                            uiState = adminArticleEditUiState,
                                            onTitleChange =
                                                adminArticleEditViewModel::updateTitle,
                                            onSlugChange =
                                                adminArticleEditViewModel::updateSlug,
                                            onSummaryChange =
                                                adminArticleEditViewModel::updateSummary,
                                            onContentChange =
                                                adminArticleEditViewModel::updateContent,
                                            onUpdate =
                                                adminArticleEditViewModel::updateArticle,
                                            onBack = {
                                                navigationState.goBack()
                                            }
                                        )
                                    }

                                    // Admin projects

                                    AppRoute.AdminProjects -> {
                                        AdminProjectsPage(
                                            uiState = adminProjectsUiState,
                                            onCreateClick = {
                                                adminProjectCreateViewModel.reset()
                                                navigationState.navigate(
                                                    AppRoute.AdminProjectCreate
                                                )
                                            },
                                            onViewDetailsClick = { projectId ->
                                                navigationState.navigate(
                                                    AppRoute.AdminProjectDetail(projectId)
                                                )
                                            },
                                            onEditClick = { projectId ->
                                                adminProjectEditViewModel.reset()
                                                navigationState.navigate(
                                                    AppRoute.AdminProjectEdit(projectId)
                                                )
                                            },
                                            onDeleteClick = { projectId ->
                                                adminProjectsViewModel.deleteProject(projectId)
                                            },
                                            onPublishClick = { projectId ->
                                                adminProjectsViewModel.publishProject(projectId)
                                            },
                                            onUnpublishClick = { projectId ->
                                                adminProjectsViewModel.unpublishProject(projectId)
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    is AppRoute.AdminProjectDetail -> {
                                        AdminProjectDetailPage(
                                            uiState = adminProjectDetailUiState,
                                            onBack = {
                                                navigationState.goBack()
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    AppRoute.AdminProjectCreate -> {
                                        AdminProjectCreatePage(
                                            uiState = adminProjectCreateUiState,
                                            onTitleChange =
                                                adminProjectCreateViewModel::updateTitle,
                                            onDescriptionChange =
                                                adminProjectCreateViewModel::updateDescription,
                                            onUrlChange =
                                                adminProjectCreateViewModel::updateUrl,
                                            onCreateClick =
                                                adminProjectCreateViewModel::createProject,
                                            onBack = {
                                                adminProjectCreateViewModel.reset()
                                                navigationState.goBack()
                                                refreshKey++
                                            }
                                        )
                                    }

                                    is AppRoute.AdminProjectEdit -> {
                                        AdminProjectEditPage(
                                            uiState = adminProjectEditUiState,
                                            onTitleChange =
                                                adminProjectEditViewModel::updateTitle,
                                            onDescriptionChange =
                                                adminProjectEditViewModel::updateDescription,
                                            onUrlChange =
                                                adminProjectEditViewModel::updateUrl,
                                            onUpdateClick =
                                                adminProjectEditViewModel::updateProject,
                                            onBack = {
                                                adminProjectEditViewModel.reset()
                                                navigationState.goBack()
                                                refreshKey++
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // End of AdaptiveAppNavigation.
            }

            // The dialog is outside the navigation container so it is not
            // recreated when the adaptive navigation layout changes.
            if (showLogoutConfirmation) {
                AlertDialog(
                    onDismissRequest = {
                        showLogoutConfirmation = false
                    },
                    title = {
                        Text("Sign out of Admin?")
                    },
                    text = {
                        Text("You will return to the Admin login screen.")
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showLogoutConfirmation = false
                                authViewModel.logout()
                            }
                        ) {
                            Text("Sign out")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showLogoutConfirmation = false
                            }
                        ) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}

private fun AppRoute.adminResourceOrNull(): String? =
    when (this) {
        AppRoute.AdminArticles,
        is AppRoute.AdminArticleDetail,
        AppRoute.AdminArticleCreate,
        is AppRoute.AdminArticleEdit -> "articles"

        AppRoute.AdminProjects,
        is AppRoute.AdminProjectDetail,
        AppRoute.AdminProjectCreate,
        is AppRoute.AdminProjectEdit -> "projects"

        else -> null
    }
