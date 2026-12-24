
package com.example.weatherapp.presentation.weather.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.core.utils.WeatherCodeMapper
import com.example.weatherapp.domain.model.Weather

@Composable
fun CurrentWeatherCard(
    weather: Weather,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = weather.city,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            Icon(
                imageVector =    WeatherCodeMapper.getWeatherDescription(code = weather.weatherCode).icon,
                contentDescription = "Weather condition",
                modifier = Modifier.size(80.dp)
            )

            Text(
                text = "${weather.temperature.toInt()}°",
                fontSize = 64.sp,
                style = MaterialTheme.typography.displayLarge
            )

            Text(
                text = "Weather code: ${weather.weatherCode}",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                WeatherDetail(
                    title = "Feels like",
                    value = "${weather.feelsLike.toInt()}°"
                )

                WeatherDetail(
                    title = "Humidity",
                    value = "${weather.humidity}%"
                )

                WeatherDetail(
                    title = "Wind",
                    value = "${weather.windSpeed} km/h"
                )
            }
        }
    }
}

@Composable
private fun WeatherDetail(
    title: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
