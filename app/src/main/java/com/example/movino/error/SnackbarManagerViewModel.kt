package com.example.movino.error

import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class SnackbarManager {

    private val _snackbarState = mutableStateOf(SnackbarState())
    val snackbarState = _snackbarState

    private val _retryChannel = Channel<() -> Unit>()
    val retryFlow = _retryChannel.receiveAsFlow()

    fun showError(errorType: ErrorType, retryAction: (() -> Unit)? = null) {
        _snackbarState.value = SnackbarState(
            isShowing = true,
            message = errorType.message,
            errorType = errorType,
            retryAction = retryAction
        )
    }

    fun dismissSnackbar() {
        _snackbarState.value = SnackbarState()
    }

    fun triggerRetry() {
        _snackbarState.value.retryAction?.invoke()
        dismissSnackbar()
    }

}