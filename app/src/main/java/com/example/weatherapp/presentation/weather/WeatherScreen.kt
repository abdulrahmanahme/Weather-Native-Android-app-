
package com.example.weatherapp.presentation.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.weatherapp.presentation.weather.components.CurrentWeatherCard
import com.example.weatherapp.presentation.components.HourlyForecast
import com.example.weatherapp.presentation.components.ErrorContent
import com.example.weatherapp.presentation.components.WeatherTopAppBar
import com.example.weatherapp.presentation.weather.components.DailyForecast

private const val DEFAULT_LATITUDE = 30.0444
private const val DEFAULT_LONGITUDE = 31.2357
private const val DEFAULT_CITY = "Cairo"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    latitude: Double,
    longitude: Double,
    cityName: String,
    onSearchClick: () -> Unit,
    presenter: WeatherPresenter = hiltViewModel()
) {
    val state by presenter.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(latitude, longitude, cityName) {
        presenter.loadWeather(
            latitude = latitude,
            longitude = longitude,
            city = cityName
        )
    }

    Scaffold(
        topBar = {
            WeatherTopAppBar(
                onSearchClick = onSearchClick
            )
        }
    ) { paddingValues ->

        when (val currentState = state) {

            is WeatherUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is WeatherUiState.Success -> {
                val weather = currentState.weather

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {

                    CurrentWeatherCard(
                        weather = weather
                    )

                    HourlyForecast(
                        forecasts = weather.hourlyForecast
                    )

                    DailyForecast(
                        forecasts = weather.dailyForecast
                    )
                }
            }

            is WeatherUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    ErrorContent(
                        message = currentState.message,
                        onRetry = {
                            presenter.loadWeather(
                                latitude = DEFAULT_LATITUDE,
                                longitude = DEFAULT_LONGITUDE,
                                city = DEFAULT_CITY
                            )
                        }
                    )
                }
            }
        }
    }
}
