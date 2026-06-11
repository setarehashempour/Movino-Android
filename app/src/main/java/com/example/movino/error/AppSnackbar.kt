package com.example.movino.error

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun MySnackbar(
    snackbarState: SnackbarState,
    onDismiss: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarState) {
        if (snackbarState.isShowing) {
            val result = snackbarHostState.showSnackbar(
                message = snackbarState.message,
                actionLabel = if (snackbarState.retryAction != null) "Retry" else null
            )
            when {
                result == SnackbarResult.ActionPerformed -> {
                    onRetry()
                }

                else -> {
                    onDismiss()
                }
            }
        }
    }

    SnackbarHost(
        hostState = snackbarHostState,
        modifier = modifier
    )
}