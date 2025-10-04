package com.recurt.feature.weather.data.repository

import com.recurt.core.common.util.Resource
import com.recurt.feature.weather.data.mapper.toWeatherInfo
import com.recurt.feature.weather.data.remote.api.WeatherApi
import com.recurt.feature.weather.domain.model.WeatherInfo
import com.recurt.feature.weather.domain.repository.WeatherRepository

class WeatherRepositoryImpl(
    private val api: WeatherApi
): WeatherRepository {

    override suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo> {
        return try {
            Resource.Success(
                data = api.getWeatherData(
                    lat = lat,
                    long = long
                ).toWeatherInfo()
            )
        } catch(e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }
}