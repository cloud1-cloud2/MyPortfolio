
package com.example.myportfolio.ui.projects

import com.example.myportfolio.data.model.Project

data class ProjectDetailUiState(
    val project: Project? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
