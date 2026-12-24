package com.example.weatherapp.data.remote

import com.example.weatherapp.data.dao.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current")
        current: String =
            "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m",
        @Query("hourly")
        hourly: String =
            "temperature_2m,weather_code",
        @Query("daily")
        daily: String =
            "weather_code,temperature_2m_max,temperature_2m_min",
        @Query("timezone") timezone: String = "auto",
        @Query("forecast_days") days: Int = 7
    ): WeatherResponseDto
}