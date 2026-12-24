package com.example.weatherapp.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class WeatherPresenter @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel(), WeatherContract.Presenter {

    private val _uiState =
        MutableStateFlow<WeatherUiState>(
            WeatherUiState.Loading
        )

    val uiState: StateFlow<WeatherUiState> =
        _uiState.asStateFlow()

    override fun loadWeather(
        latitude: Double,
        longitude: Double,
        city: String
    ) {

        viewModelScope.launch {

            _uiState.value = WeatherUiState.Loading

            try {
                val weather = repository.getWeather(
                    latitude = latitude,
                    longitude = longitude,
                    city = city
                )

                _uiState.value =
                    WeatherUiState.Success(weather)

            } catch (e: Exception) {

                _uiState.value = WeatherUiState.Error(
                    e.message ?: "Something went wrong"
                )
            }
        }
    }
}