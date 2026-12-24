package com.example.weatherapp.data.dao

data class GeocodingResponseDto(
    val results: List<CityDto>?
)

data class CityDto(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?
)