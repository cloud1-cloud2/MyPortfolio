
package com.example.myportfolio.ui.admin

import com.example.myportfolio.data.model.Project

data class AdminProjectsUiState(
    val projects: List<Project> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    // ID of the project currently being deleted.
    val deletingProjectId: Int? = null,

    // Error message when deletion fails.
    val deleteErrorMessage: String? = null
)
