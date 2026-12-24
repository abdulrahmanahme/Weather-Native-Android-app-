package com.example.weatherapp.data.repository

import com.example.weatherapp.data.remote.GeocodingApi
import com.example.weatherapp.data.remote.WeatherApi
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.repository.WeatherRepository
import jakarta.inject.Inject
import toDomain

class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val geocodingApi: GeocodingApi
) : WeatherRepository {

    override suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        city: String
    ): Weather {

        val response = weatherApi.getWeather(
            latitude = latitude,
            longitude = longitude
        )

        return response.toDomain(city)
    }

    override suspend fun searchCities(
        query: String
    ): List<City> {

        return geocodingApi.searchCities(query)
            .results
            .orEmpty()
            .map { it.toDomain() }
    }
}