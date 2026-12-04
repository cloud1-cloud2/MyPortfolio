package com.example.myportfolio.ui.admin

data class AdminProjectCreateUiState(
    val title: String = "",
    val description: String = "",
    val url: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val isCreated: Boolean = false
)