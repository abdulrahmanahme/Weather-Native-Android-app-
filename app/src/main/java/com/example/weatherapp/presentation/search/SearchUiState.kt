package com.example.weatherapp.presentation.search
import com.example.weatherapp.domain.model.City

sealed interface SearchUiState {

    data object Idle : SearchUiState

    data object Loading : SearchUiState

    data class Success(
        val cities: List<City>
    ) : SearchUiState

    data object Empty : SearchUiState

    data class Error(
        val message: String
    ) : SearchUiState
}
