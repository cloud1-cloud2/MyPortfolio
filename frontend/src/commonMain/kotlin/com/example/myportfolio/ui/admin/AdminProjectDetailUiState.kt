
package com.example.myportfolio.ui.admin

import com.example.myportfolio.data.model.Project

data class AdminProjectDetailUiState(
    val project: Project? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
