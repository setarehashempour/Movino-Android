package com.example.movino.error

data class SnackbarState(
    val isShowing: Boolean = false,
    val message: String = "",
    val errorType: ErrorType? = null,
    val retryAction: (() -> Unit)? = null
)