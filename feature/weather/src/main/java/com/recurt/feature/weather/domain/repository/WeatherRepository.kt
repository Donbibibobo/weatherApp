package com.recurt.feature.weather.domain.repository

import com.recurt.core.common.util.Resource
import com.recurt.feature.weather.domain.model.WeatherInfo

interface WeatherRepository {
    suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo>
}