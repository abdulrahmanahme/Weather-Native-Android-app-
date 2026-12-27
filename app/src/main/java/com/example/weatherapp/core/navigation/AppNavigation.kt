package com.example.weatherapp.core.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.weatherapp.presentation.search.SearchScreen
import com.example.weatherapp.presentation.weather.WeatherScreen
import com.example.weatherapp.widget.WeatherWidgetScheduler

private const val WEATHER_ROUTE =
    "weather/{latitude}/{longitude}/{city}"

private const val SEARCH_ROUTE = "search"

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "weather/30.0444/31.2357/Cairo"
    ) {

        // Weather Screen
        composable(
            route = WEATHER_ROUTE,
            arguments = listOf(
                navArgument("latitude") {
                    type = NavType.FloatType
                },
                navArgument("longitude") {
                    type = NavType.FloatType
                },
                navArgument("city") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val latitude = backStackEntry.arguments
                ?.getFloat("latitude")?.toDouble() ?: 30.0444

            val longitude = backStackEntry.arguments
                ?.getFloat("longitude")?.toDouble() ?: 31.2357

            val city = backStackEntry.arguments
                ?.getString("city") ?: "Cairo"

            WeatherScreen(
                latitude = latitude,
                longitude = longitude,
                cityName = city,
                onSearchClick = {
                    navController.navigate(SEARCH_ROUTE)
                }
            )
        }

        // Search Screen
        composable(
            route = SEARCH_ROUTE
        ) {

            val context = LocalContext.current

            SearchScreen(
                onCitySelected = { selectedCity ->

                    WeatherWidgetScheduler.schedule(
                        context = context,
                        latitude = selectedCity.latitude,
                        longitude = selectedCity.longitude,
                        city = selectedCity.name
                    )

                    val route =
                        "weather/${selectedCity.latitude}/${selectedCity.longitude}/${Uri.encode(selectedCity.name)}"

                    navController.navigate(route) {
                        popUpTo(SEARCH_ROUTE) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}
