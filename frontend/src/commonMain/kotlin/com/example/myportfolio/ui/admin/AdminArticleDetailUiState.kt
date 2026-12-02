
package com.example.myportfolio.ui.admin

import com.example.myportfolio.data.model.AdminArticle

data class AdminArticleDetailUiState(
    val article: AdminArticle? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
