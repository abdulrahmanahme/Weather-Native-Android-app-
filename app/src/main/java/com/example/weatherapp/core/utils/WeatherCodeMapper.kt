
package com.example.weatherapp.core.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.graphics.vector.ImageVector

data class WeatherDescription(
    val description: String,
    val icon: ImageVector
)

object WeatherCodeMapper {

    fun getWeatherDescription(code: Int): WeatherDescription {
        return when (code) {

            0 -> WeatherDescription("Clear sky", Icons.Default.WbSunny)

            1 -> WeatherDescription("Mainly clear", Icons.Default.WbSunny)

            2 -> WeatherDescription("Partly cloudy", Icons.Default.CloudQueue)

            3 -> WeatherDescription("Overcast", Icons.Default.Cloud)

            45, 48 -> WeatherDescription("Fog", Icons.Default.Cloud)

            51, 53, 55, 56, 57 ->
                WeatherDescription("Drizzle", Icons.Default.WaterDrop)

            61, 63, 65, 66, 67 ->
                WeatherDescription("Rain", Icons.Default.WaterDrop)

            71, 73, 75, 77, 85, 86 ->
                WeatherDescription("Snow", Icons.Default.AcUnit)

            80, 81, 82 ->
                WeatherDescription("Rain showers", Icons.Default.WaterDrop)

            95, 96, 99 ->
                WeatherDescription("Thunderstorm", Icons.Default.Thunderstorm)

            else -> WeatherDescription("Unknown", Icons.Default.Cloud)
        }
    }
}
