
package com.example.weatherapp.presentation.weather.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapp.core.utils.WeatherCodeMapper
import com.example.weatherapp.domain.model.DailyForecast

@Composable
fun DailyWeatherItem(
    forecast: DailyForecast,
    modifier: Modifier = Modifier
) {
    val weatherInfo = WeatherCodeMapper.getWeatherDescription(
        forecast.weatherCode
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = forecast.date,
                style = MaterialTheme.typography.bodyLarge
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = weatherInfo.icon,
                    contentDescription = weatherInfo.description
                )

                Text(
                    text = weatherInfo.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Text(
                text = "${forecast.minTemperature.toInt()}° / ${forecast.maxTemperature.toInt()}°",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
