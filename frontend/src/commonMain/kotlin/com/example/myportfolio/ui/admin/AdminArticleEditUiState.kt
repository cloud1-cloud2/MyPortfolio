
package com.example.myportfolio.ui.admin

data class AdminArticleEditUiState(
    val articleId: Long? = null,
    val title: String = "",
    val slug: String = "",
    val summary: String = "",
    val content: String = "",
    val isLoading: Boolean = false,
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val isUpdated: Boolean = false
)
