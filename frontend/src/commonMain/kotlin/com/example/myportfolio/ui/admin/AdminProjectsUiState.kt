
package com.example.myportfolio.ui.admin

import com.example.myportfolio.data.model.Project

data class AdminProjectsUiState(
    val projects: List<Project> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    // ID of the project currently being deleted.
    val deletingProjectId: Int? = null,

    // Error message when deletion fails.
    val deleteErrorMessage: String? = null,

    // ID of the project currently being published or unpublished.
    val changingPublishStatusProjectId: Int? = null,

    // Error message when publishing or unpublishing fails.
    val publishErrorMessage: String? = null
)
