package com.example.weatherapp.widget

import androidx.datastore.preferences.core.stringPreferencesKey

object WeatherWidgetKeys {
    val city = stringPreferencesKey("widget_city")
    val temperature = stringPreferencesKey("widget_temperature")
    val description = stringPreferencesKey("widget_description")
    val humidity = stringPreferencesKey("widget_humidity")
    val windSpeed = stringPreferencesKey("widget_wind_speed")
}