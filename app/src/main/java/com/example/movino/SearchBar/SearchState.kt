package com.example.movino.SearchBar

import android.graphics.Movie

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Typing : SearchUiState()  // کاربر در حال تایپ است (کمتر از ۳ کاراکتر)
    object Loading : SearchUiState()
    data class Success(val movies: List<Movie>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}