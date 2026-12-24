package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.City

interface WeatherRepository {

    suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        city: String
    ): com.example.weatherapp.domain.model.Weather

    suspend fun searchCities(
        query: String
    ): List<City>
}