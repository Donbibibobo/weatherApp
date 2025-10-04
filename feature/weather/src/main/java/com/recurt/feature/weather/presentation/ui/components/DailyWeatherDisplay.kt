package com.recurt.feature.weather.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.recurt.feature.weather.domain.model.WeatherData
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*

@Composable
fun DailyWeatherDisplay(
    weatherData: WeatherData,
    modifier: Modifier = Modifier,
    textColor: Color = Color.White
) {
    val formattedDay = remember(weatherData) {
        val today = LocalDateTime.now().dayOfWeek
        val targetDay = weatherData.time.dayOfWeek

        when {
            today == targetDay -> "Today"
            today.value + 1 == targetDay.value ||
                    (today.value == 7 && targetDay.value == 1) -> "Tomorrow"
            else -> weatherData.time.dayOfWeek.getDisplayName(
                java.time.format.TextStyle.SHORT,
                Locale.getDefault()
            )
        }
    }

    val formattedDate = remember(weatherData) {
        weatherData.time.format(DateTimeFormatter.ofPattern("MM/dd"))
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = formattedDay,
            color = textColor,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        )

        Text(
            text = formattedDate,
            color = Color.LightGray,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Image(
            painter = painterResource(id = weatherData.weatherType.iconRes),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${weatherData.temperatureCelsius.toInt()}°C",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}