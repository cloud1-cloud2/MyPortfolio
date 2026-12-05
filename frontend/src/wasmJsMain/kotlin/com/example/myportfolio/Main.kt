
package com.example.myportfolio

import com.example.myportfolio.ui.home.FeaturedArticlesSection
import com.example.myportfolio.ui.home.FeaturedProjectsSection
import androidx.compose.foundation.layout.FlowRow
import com.example.myportfolio.ui.home.HeroSection
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.myportfolio.ui.articles.ArticlesPage
import com.example.myportfolio.ui.articles.ArticleViewModel
import com.example.myportfolio.ui.articles.ArticlesUiState
import com.example.myportfolio.ui.articles.ArticleDetailViewModel
import com.example.myportfolio.ui.articles.ArticleDetailPage
import com.example.myportfolio.ui.projects.ProjectsPage
import com.example.myportfolio.ui.projects.ProjectViewModel
import com.example.myportfolio.ui.projects.ProjectsUiState
import com.example.myportfolio.ui.projects.ProjectDetailPage
import com.example.myportfolio.ui.projects.ProjectDetailViewModel
import com.example.myportfolio.ui.admin.AdminArticleDetailPage
import com.example.myportfolio.ui.admin.AdminArticlesPage
import com.example.myportfolio.ui.admin.AdminArticlesViewModel
import com.example.myportfolio.ui.admin.AdminArticleDetailUiState
import com.example.myportfolio.ui.admin.AdminArticleDetailViewModel
import com.example.myportfolio.ui.admin.AdminArticleCreateUiState
import com.example.myportfolio.ui.admin.AdminArticleCreateViewModel
import com.example.myportfolio.ui.admin.AdminArticleCreatePage
import com.example.myportfolio.ui.admin.AdminArticleEditUiState
import com.example.myportfolio.ui.admin.AdminArticleEditViewModel
import com.example.myportfolio.ui.admin.AdminArticleEditPage
import com.example.myportfolio.ui.admin.AdminLoginPage
import com.example.myportfolio.ui.admin.AuthViewModel
import com.example.myportfolio.ui.admin.AdminProjectsPage
import com.example.myportfolio.ui.admin.AdminProjectsViewModel
import com.example.myportfolio.ui.admin.AdminProjectDetailPage
import com.example.myportfolio.ui.admin.AdminProjectDetailViewModel
import com.example.myportfolio.ui.admin.AdminProjectCreatePage
import com.example.myportfolio.ui.admin.AdminProjectCreateViewModel
import com.example.myportfolio.ui.admin.AdminProjectEditPage
import com.example.myportfolio.ui.admin.AdminProjectEditViewModel
import kotlinx.browser.document

@OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)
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

    // Public article detail navigation state.
    var selectedArticleSlug by remember {
        mutableStateOf<String?>(null)
    }

    // Public project detail navigation state.
    var selectedProjectSlug by remember {
        mutableStateOf<String?>(null)
    }

    var projectDetailReturnPage by remember {
        mutableStateOf("Projects")
    }

    var articleDetailReturnPage by remember {
        mutableStateOf("Home")
    }

    // Admin article navigation state.
    var selectedAdminSection by remember {
        mutableStateOf("list")
    }

    var selectedAdminArticleId by remember {
        mutableStateOf<Long?>(null)
    }

    // Admin resource selection.
    var selectedAdminResource by remember {
        mutableStateOf("articles")
    }

    // Admin project navigation state.
    var selectedAdminProjectAction by remember {
        mutableStateOf<String?>(null)
    }

    var selectedAdminProjectId by remember {
        mutableStateOf<Int?>(null)
    }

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
    val adminArticlesUiState by adminArticlesViewModel.uiState.collectAsState()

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
    val adminProjectsUiState by adminProjectsViewModel.uiState.collectAsState()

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

    var refreshKey by remember {
        mutableStateOf(0)
    }

    // Load data when entering the corresponding page.
    LaunchedEffect(
        selectedPage,
        selectedArticleSlug,
        selectedProjectSlug,
        selectedAdminResource,
        selectedAdminSection,
        selectedAdminProjectAction,
        selectedAdminProjectId,
        authUiState.isLoggedIn,
        refreshKey,
        selectedAdminArticleId
    ) {
        when (selectedPage) {
            "Home" -> {
                projectViewModel.loadProjects()
                articleViewModel.loadArticles()
            }

            "Articles" -> {
                articleViewModel.loadArticles()
            }

            "ArticleDetail" -> {
                selectedArticleSlug?.let { slug ->
                    articleDetailViewModel.loadArticle(slug)
                }
            }

            "Projects" -> {
                projectViewModel.loadProjects()
            }

            "ProjectDetail" -> {
                selectedProjectSlug?.let { slug ->
                    projectDetailViewModel.loadProject(slug)
                }
            }

            "Admin" -> {
                if (authUiState.isLoggedIn) {
                    when (selectedAdminResource) {
                        "articles" -> {
                            when (selectedAdminSection) {
                                "list" -> {
                                    adminArticlesViewModel.loadArticles()
                                }

                                "detail" -> {
                                    selectedAdminArticleId?.let { id ->
                                        adminArticleDetailViewModel.loadArticle(id)
                                    }
                                }

                                "create" -> {
                                    // No data loading required.
                                }

                                "edit" -> {
                                    selectedAdminArticleId?.let { id ->
                                        adminArticleEditViewModel.loadArticle(id)
                                    }
                                }
                            }
                        }

                        "projects" -> {
                            when (selectedAdminProjectAction) {
                                null -> {
                                    adminProjectsViewModel.loadProjects()
                                }

                                "detail" -> {
                                    selectedAdminProjectId?.let { id ->
                                        adminProjectDetailViewModel.loadProject(id)
                                    }
                                }

                                "create" -> {
                                    // No data loading required.
                                }

                                "edit" -> {
                                    selectedAdminProjectId?.let { id ->
                                        adminProjectEditViewModel.loadProject(id)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Return to article list after successful update.
    LaunchedEffect(adminArticleEditUiState.isUpdated) {
        if (adminArticleEditUiState.isUpdated) {
            selectedAdminArticleId = null
            selectedAdminSection = "list"
            refreshKey++
        }
    }

    // Return to project list after successful creation.
    LaunchedEffect(adminProjectCreateUiState.isCreated) {
        if (adminProjectCreateUiState.isCreated) {
            selectedAdminProjectId = null
            selectedAdminProjectAction = null
            refreshKey++
        }
    }

    // Return to project list after successful update.
    LaunchedEffect(adminProjectEditUiState.isUpdated) {
        if (adminProjectEditUiState.isUpdated) {
            adminProjectEditViewModel.reset()
            selectedAdminProjectId = null
            selectedAdminProjectAction = null
            refreshKey++
        }
    }

    // Reset admin navigation after logout or session expiration.
    LaunchedEffect(authUiState.isLoggedIn) {
        if (!authUiState.isLoggedIn) {
            selectedAdminArticleId = null
            selectedAdminSection = "list"
            selectedAdminResource = "articles"
            selectedAdminProjectAction = null
            selectedAdminProjectId = null
            adminProjectCreateViewModel.reset()
            adminProjectEditViewModel.reset()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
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
                onHome = {
                    selectedPage = "Home"
                },
                onArticles = {
                    selectedPage = "Articles"
                },
                onProjects = {
                    selectedPage = "Projects"
                },
                onAdmin = {
                    selectedAdminArticleId = null
                    selectedAdminSection = "list"
                    selectedAdminResource = "articles"
                    selectedAdminProjectAction = null
                    selectedAdminProjectId = null
                    selectedPage = "Admin"
                }
            )

            when (selectedPage) {
                "Home" -> {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(32.dp)
                    ) {
                        HeroSection(
                            onProjectsClick = {
                                selectedPage = "Projects"
                            },
                            onArticlesClick = {
                                selectedPage = "Articles"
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
                                projectDetailReturnPage = "Home"
                                selectedProjectSlug = slug
                                selectedPage = "ProjectDetail"
                            },
                            onViewAllClick = {
                                selectedPage = "Projects"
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
                                articleDetailReturnPage = "Home"
                                selectedArticleSlug = slug
                                selectedPage = "ArticleDetail"
                            },
                            onViewAllClick = {
                                selectedPage = "Articles"
                            }
                        )
                    }
                }

                "Articles" -> {
                    ArticlesPage(
                        uiState = articlesUiState,
                        onRetry = {
                            refreshKey++
                        },
                    onArticleClick = { slug ->
                        articleDetailReturnPage = "Articles"
                        selectedArticleSlug = slug
                        selectedPage = "ArticleDetail"
                    }
                    )
                }

                "ArticleDetail" -> {
                    ArticleDetailPage(
                        uiState = articleDetailUiState,
                        onBack = {
                            selectedPage = articleDetailReturnPage
                        },
                        onRetry = {
                            refreshKey++
                        }
                    )
                }

                "Projects" -> {
                    ProjectsPage(
                        uiState = projectsUiState,
                        onRetry = {
                            refreshKey++
                        },
                        onProjectClick = { slug ->
                            projectDetailReturnPage = "Projects"
                            selectedProjectSlug = slug
                            selectedPage = "ProjectDetail"
                        }
                    )
                }

                "ProjectDetail" -> {
                    ProjectDetailPage(
                        uiState = projectDetailUiState,
                        onBack = {
                            selectedPage = projectDetailReturnPage
                        },
                        onRetry = {
                            refreshKey++
                        }
                    )
                }

                "Admin" -> {
                    if (authUiState.isLoggedIn) {
                        AdminResourceNavigation(
                            selectedResource = selectedAdminResource,
                            onArticles = {
                                selectedAdminResource = "articles"
                                selectedAdminSection = "list"
                                selectedAdminArticleId = null
                                selectedAdminProjectAction = null
                                selectedAdminProjectId = null
                            },
                            onProjects = {
                                selectedAdminResource = "projects"
                                selectedAdminProjectAction = null
                                selectedAdminProjectId = null
                            }
                        )

                        when (selectedAdminResource) {
                            "articles" -> {
                                when (selectedAdminSection) {
                                    "list" -> {
                                        AdminArticlesPage(
                                            uiState = adminArticlesUiState,
                                            onRetry = {
                                                refreshKey++
                                            },
                                            onCreateClick = {
                                                selectedAdminSection = "create"
                                            },
                                            onViewDetailsClick = { articleId ->
                                                selectedAdminArticleId = articleId
                                                selectedAdminSection = "detail"
                                            },
                                            onEditClick = { articleId ->
                                                selectedAdminArticleId = articleId
                                                selectedAdminSection = "edit"
                                            },
                                            onDeleteClick = { articleId ->
                                                adminArticlesViewModel.deleteArticle(articleId)
                                            },
                                            onPublishClick = { articleId ->
                                                adminArticlesViewModel.publishArticle(articleId)
                                            },
                                            onUnpublishClick = { articleId ->
                                                adminArticlesViewModel.unpublishArticle(articleId)
                                            },
                                            onLogout = {
                                                selectedAdminArticleId = null
                                                selectedAdminSection = "list"
                                                authViewModel.logout()
                                            }
                                        )
                                    }

                                    "detail" -> {
                                        AdminArticleDetailPage(
                                            uiState = adminArticleDetailUiState,
                                            onBack = {
                                                selectedAdminArticleId = null
                                                selectedAdminSection = "list"
                                            },
                                            onRetry = {
                                                refreshKey++
                                            },
                                            onEdit = {
                                                selectedAdminSection = "edit"
                                            }
                                        )
                                    }

                                    "create" -> {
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
                                                selectedAdminSection = "list"
                                                refreshKey++
                                            }
                                        )
                                    }

                                    "edit" -> {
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
                                                selectedAdminArticleId = null
                                                selectedAdminSection = "list"
                                            }
                                        )
                                    }
                                }
                            }

                            "projects" -> {
                                when (selectedAdminProjectAction) {
                                    null -> {
                                        AdminProjectsPage(
                                            uiState = adminProjectsUiState,
                                            onCreateClick = {
                                                adminProjectCreateViewModel.reset()
                                                selectedAdminProjectAction = "create"
                                                selectedAdminProjectId = null
                                            },
                                            onViewDetailsClick = { projectId ->
                                                selectedAdminProjectId = projectId
                                                selectedAdminProjectAction = "detail"
                                            },
                                            onEditClick = { projectId ->
                                                adminProjectEditViewModel.reset()
                                                selectedAdminProjectId = projectId
                                                selectedAdminProjectAction = "edit"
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
                                            },
                                            onLogout = {
                                                selectedAdminProjectAction = null
                                                selectedAdminProjectId = null
                                                authViewModel.logout()
                                            }
                                        )
                                    }

                                    "detail" -> {
                                        AdminProjectDetailPage(
                                            uiState = adminProjectDetailUiState,
                                            onBack = {
                                                selectedAdminProjectAction = null
                                                selectedAdminProjectId = null
                                            },
                                            onRetry = {
                                                refreshKey++
                                            }
                                        )
                                    }

                                    "create" -> {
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
                                                selectedAdminProjectAction = null
                                                selectedAdminProjectId = null
                                                refreshKey++
                                            }
                                        )
                                    }

                                    "edit" -> {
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
                                                selectedAdminProjectAction = null
                                                selectedAdminProjectId = null
                                                refreshKey++
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        AdminLoginPage(
                            uiState = authUiState,
                            onUsernameChange = authViewModel::updateUsername,
                            onPasswordChange = authViewModel::updatePassword,
                            onLogin = authViewModel::login
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminResourceNavigation(
    selectedResource: String,
    onArticles: () -> Unit,
    onProjects: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (selectedResource == "articles") {
            Button(onClick = onArticles) {
                Text("Manage Articles")
            }
        } else {
            OutlinedButton(onClick = onArticles) {
                Text("Manage Articles")
            }
        }

        if (selectedResource == "projects") {
            Button(onClick = onProjects) {
                Text("Manage Projects")
            }
        } else {
            OutlinedButton(onClick = onProjects) {
                Text("Manage Projects")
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
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
