package com.example.weatherapp.presentation.search

import com.example.weatherapp.domain.model.City
import kotlinx.coroutines.flow.StateFlow

interface SearchContract {

    interface View {
        fun onCitySelected(city: City)
    }

    interface Presenter {
        val uiState: StateFlow<SearchUiState>

        fun searchCities(query: String)
    }
}
