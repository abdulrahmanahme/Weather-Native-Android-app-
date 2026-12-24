import com.example.weatherapp.data.dao.CityDto
import com.example.weatherapp.data.dao.WeatherResponseDto
import com.example.weatherapp.domain.model.City
import com.example.weatherapp.domain.model.DailyForecast
import com.example.weatherapp.domain.model.HourlyForecast
import com.example.weatherapp.domain.model.Weather

fun WeatherResponseDto.toDomain(city: String): Weather {

    return Weather(
        city = city,
        temperature = current.temperature_2m,
        feelsLike = current.apparent_temperature,
        humidity = current.relative_humidity_2m,
        windSpeed = current.wind_speed_10m,
        weatherCode = current.weather_code,

        hourlyForecast = hourly.time.indices.map { index ->
            HourlyForecast(
                time = hourly.time[index],
                temperature = hourly.temperature_2m[index],
                weatherCode = hourly.weather_code[index]
            )
        },

        dailyForecast = daily.time.indices.map { index ->
            DailyForecast(
                date = daily.time[index],
                maxTemperature = daily.temperature_2m_max[index],
                minTemperature = daily.temperature_2m_min[index],
                weatherCode = daily.weather_code[index]
            )
        }
    )
}

fun CityDto.toDomain(): City {
    return City(
        id = id,
        name = name,
        country = country.orEmpty(),
        latitude = latitude,
        longitude = longitude
    )
}