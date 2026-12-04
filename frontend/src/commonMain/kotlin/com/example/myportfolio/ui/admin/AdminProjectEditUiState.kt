
package com.example.myportfolio.ui.admin

data class AdminProjectEditUiState(
    val projectId: Int? = null,
    val title: String = "",
    val description: String = "",
    val url: String = "",
    val isLoading: Boolean = false,
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val isUpdated: Boolean = false
)
