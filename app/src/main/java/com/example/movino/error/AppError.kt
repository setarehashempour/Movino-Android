package com.example.movino.error

sealed class ErrorType(val message: String) {
    object NetworkError : ErrorType("Network Error")
    object ServerError : ErrorType("Server Error")
    object NotFound : ErrorType("Not Found")
    object Unauthorized : ErrorType("Authentication Failed")
    class CustomError(message: String) : ErrorType(message)
}

fun getErrorType(e: Exception): ErrorType {
    val errorMessage = e.message ?: ""

    return when {
        errorMessage.contains("timeout", true) ||
                errorMessage.contains("network", true) ||
                errorMessage.contains("internet", true) ->
            ErrorType.NetworkError

        errorMessage.contains("server", true) ||
                errorMessage.contains("500", true) ||
                errorMessage.contains("503", true) ->
            ErrorType.ServerError

        errorMessage.contains("404", true) ||
                errorMessage.contains("not found", true) ->
            ErrorType.NotFound

        errorMessage.contains("401", true) ||
                errorMessage.contains("unauthorized", true) ->
            ErrorType.Unauthorized

        else -> ErrorType.CustomError(errorMessage)
    }
}