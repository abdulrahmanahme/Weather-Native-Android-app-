package com.example.weatherapp.presentation.weather


interface WeatherContract {

    interface View {
        fun onWeatherUpdated(state: WeatherUiState)
    }

    interface Presenter {
        fun loadWeather(
            latitude: Double,
            longitude: Double,
            city: String
        )
    }
}