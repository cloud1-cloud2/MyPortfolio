
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.model.ArticleUpdateRequest
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminArticleEditViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminArticleEditUiState())
    val uiState: StateFlow<AdminArticleEditUiState> =
        _uiState.asStateFlow()

    fun loadArticle(id: Long) {
        viewModelScope.launch {
            _uiState.value = AdminArticleEditUiState(
                articleId = id,
                isLoading = true
            )

            try {
                when (val result = repository.getAdminArticle(id)) {
                    is ApiResult.Success -> {
                        val article = result.data

                        _uiState.value = _uiState.value.copy(
                            title = article.title,
                            slug = article.slug,
                            summary = article.summary,
                            content = article.content,
                            isLoading = false,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Failed to load article."
                )
            }
        }
    }

    fun updateTitle(value: String) {
        _uiState.value = _uiState.value.copy(
            title = value,
            errorMessage = null,
            isUpdated = false
        )
    }

    fun updateSlug(value: String) {
        _uiState.value = _uiState.value.copy(
            slug = value,
            errorMessage = null,
            isUpdated = false
        )
    }

    fun updateSummary(value: String) {
        _uiState.value = _uiState.value.copy(
            summary = value,
            errorMessage = null,
            isUpdated = false
        )
    }

    fun updateContent(value: String) {
        _uiState.value = _uiState.value.copy(
            content = value,
            errorMessage = null,
            isUpdated = false
        )
    }

    fun updateArticle() {
        val currentState = _uiState.value
        val articleId = currentState.articleId ?: return

        if (currentState.isLoading || currentState.isSubmitting) return

        if (
            currentState.title.isBlank() ||
            currentState.slug.isBlank() ||
            currentState.summary.isBlank() ||
            currentState.content.isBlank()
        ) {
            _uiState.value = currentState.copy(
                errorMessage = "Please fill in all fields."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isSubmitting = true,
                errorMessage = null,
                isUpdated = false
            )

            try {
                val request = ArticleUpdateRequest(
                    title = currentState.title.trim(),
                    slug = currentState.slug.trim(),
                    summary = currentState.summary.trim(),
                    content = currentState.content.trim()
                )

                when (
                    val result = repository.updateAdminArticle(
                        id = articleId,
                        request = request
                    )
                ) {
                    is ApiResult.Success -> {
                        val article = result.data

                        _uiState.value = _uiState.value.copy(
                            title = article.title,
                            slug = article.slug,
                            summary = article.summary,
                            content = article.content,
                            isUpdated = true,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message ?: "Failed to update article."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false
                )
            }
        }
    }
}
