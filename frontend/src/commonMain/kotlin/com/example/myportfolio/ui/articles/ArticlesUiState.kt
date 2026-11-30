
package com.example.myportfolio.ui.articles

import com.example.myportfolio.data.model.Article

data class ArticlesUiState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
