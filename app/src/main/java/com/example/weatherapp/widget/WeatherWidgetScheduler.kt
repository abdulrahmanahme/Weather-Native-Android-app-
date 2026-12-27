package com.example.weatherapp.widget

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.weatherapp.presentation.widget.WeatherWidgetWorker
import java.util.concurrent.TimeUnit

object WeatherWidgetScheduler {

    private const val WORK_NAME = "weather_widget_periodic"

    fun schedule(
        context: Context,
        latitude: Double = 30.0444,
        longitude: Double = 31.2357,
        city: String = "Cairo"
    ) {
        val inputData = workDataOf(
            WeatherWidgetWorker.KEY_LATITUDE to latitude,
            WeatherWidgetWorker.KEY_LONGITUDE to longitude,
            WeatherWidgetWorker.KEY_CITY to city
        )

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        // Fetch weather immediately.
        val immediateWork =
            OneTimeWorkRequestBuilder<WeatherWidgetWorker>()
                .setInputData(inputData)
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "weather_widget_initial",
            ExistingWorkPolicy.REPLACE,
            immediateWork
        )

        // Refresh periodically.
        val periodicWork =
            PeriodicWorkRequestBuilder<WeatherWidgetWorker>(
                30,
                TimeUnit.MINUTES
            )
                .setInputData(inputData)
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            periodicWork
        )
    }
}