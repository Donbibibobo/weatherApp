package com.recurt.feature.weather.presentation

import com.recurt.feature.weather.domain.model.City
import com.recurt.feature.weather.domain.model.WeatherInfo


data class WeatherState(
    val weatherInfo: WeatherInfo? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val availableCities: List<City> = emptyList(),
    val selectedCity: City? = null,
    val isCityDropdownExpanded: Boolean = false
)