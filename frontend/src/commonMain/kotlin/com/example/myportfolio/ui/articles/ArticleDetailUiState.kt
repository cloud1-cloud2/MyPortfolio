
package com.example.myportfolio.ui.articles

import com.example.myportfolio.data.model.ArticleDetail

data class ArticleDetailUiState(
    val article: ArticleDetail? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
