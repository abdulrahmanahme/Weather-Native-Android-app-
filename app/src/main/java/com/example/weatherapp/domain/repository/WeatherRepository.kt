package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.City
import com.google.android.gms.awareness.state.Weather

interface WeatherRepository {

    suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        city: String
    ): Weather

    suspend fun searchCities(
        query: String
    ): List<City>
}