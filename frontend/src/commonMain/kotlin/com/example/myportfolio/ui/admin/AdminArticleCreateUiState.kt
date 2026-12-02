
package com.example.myportfolio.ui.admin

data class AdminArticleCreateUiState(
    val title: String = "",
    val slug: String = "",
    val summary: String = "",
    val content: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val isCreated: Boolean = false
)
