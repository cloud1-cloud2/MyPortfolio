
package com.example.myportfolio.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportfolio.data.model.ArticleCreateRequest
import com.example.myportfolio.data.remote.ApiResult
import com.example.myportfolio.data.repository.ArticleRepository
import com.example.myportfolio.ui.common.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminArticleCreateViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AdminArticleCreateUiState()
    )

    val uiState: StateFlow<AdminArticleCreateUiState> =
        _uiState.asStateFlow()

    fun updateTitle(value: String) {
        _uiState.value = _uiState.value.copy(
            title = value,
            errorMessage = null
        )
    }

    fun updateSlug(value: String) {
        _uiState.value = _uiState.value.copy(
            slug = value,
            errorMessage = null
        )
    }

    fun updateSummary(value: String) {
        _uiState.value = _uiState.value.copy(
            summary = value,
            errorMessage = null
        )
    }

    fun updateContent(value: String) {
        _uiState.value = _uiState.value.copy(
            content = value,
            errorMessage = null
        )
    }

    fun createArticle() {
        val currentState = _uiState.value

        if (currentState.isSubmitting) return

        // Validate required fields.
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
                isCreated = false
            )

            try {
                val request = ArticleCreateRequest(
                    title = currentState.title.trim(),
                    slug = currentState.slug.trim(),
                    summary = currentState.summary.trim(),
                    content = currentState.content.trim()
                )

                when (
                    val result = repository.createAdminArticle(request)
                ) {
                    is ApiResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isCreated = true,
                            errorMessage = null
                        )
                    }

                    is ApiResult.Failure -> {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = result.error.toMessage()
                        )
                    }
                }
            } finally {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false
                )
            }
        }
    }
}
