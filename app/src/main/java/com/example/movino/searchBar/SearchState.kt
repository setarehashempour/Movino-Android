package com.example.movino.searchBar

import android.graphics.Movie

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Typing : SearchUiState()
    object Loading : SearchUiState()
    data class Success(val movies: List<Movie>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}