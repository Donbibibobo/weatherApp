package com.recurt.feature.weather.domain.repository

import com.recurt.feature.weather.domain.model.City
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    suspend fun getAvailableCities(): Flow<List<City>>
}