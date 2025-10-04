package com.recurt.feature.weather.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.recurt.feature.weather.presentation.WeatherState

@Composable
fun WeeklyWeatherForecast(
    state: WeatherState,
    modifier: Modifier = Modifier
) {
    state.weatherInfo?.weatherDataPerDay?.let { weatherDataMap ->
        val weeklyData = (0..6).mapNotNull { dayIndex ->
            weatherDataMap[dayIndex]?.let { dayData ->
                dayData.find { it.time.hour == 12 }
                    ?: dayData.find { it.time.hour == 13 }
                    ?: dayData.find { it.time.hour == 11 }
                    ?: dayData.getOrNull(dayData.size / 2)
            }
        }

        if (weeklyData.isNotEmpty()) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Weekly Forecast",
                    fontSize = 20.sp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(16.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(weeklyData) { weatherData ->
                        DailyWeatherDisplay(
                            weatherData = weatherData,
                            modifier = Modifier.width(80.dp)
                        )
                    }
                }
            }
        }
    }
}