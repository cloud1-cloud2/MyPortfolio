
package com.example.myportfolio.ui.projects

import com.example.myportfolio.data.model.Project

data class ProjectsUiState(
    val projects: List<Project> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
