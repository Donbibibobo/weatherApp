package com.recurt.feature.weather.data.repository

import com.recurt.core.common.location.LocationTracker
import com.recurt.feature.weather.domain.model.City
import com.recurt.feature.weather.domain.model.defaultCities
import com.recurt.feature.weather.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CityRepositoryImpl(
    private val locationTracker: LocationTracker
) : CityRepository {

    override suspend fun getAvailableCities(): Flow<List<City>> = flow {
        val currentLocation = locationTracker.getCurrentLocation()

        val cities = if (currentLocation != null) {
            listOf(
                City.CurrentLocation(
                    latitude = currentLocation.latitude,
                    longitude = currentLocation.longitude
                )
            ) + defaultCities
        } else {
            defaultCities
        }

        emit(cities)
    }
}