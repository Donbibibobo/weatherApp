package com.recurt.feature.weather.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recurt.core.common.util.Resource
import com.recurt.feature.weather.domain.model.City
import com.recurt.feature.weather.domain.repository.CityRepository
import com.recurt.feature.weather.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository,
    private val cityRepository: CityRepository
): ViewModel() {

    var state by mutableStateOf(WeatherState())
        private set

    private val selectedCity = MutableStateFlow<City?>(null)

    init {
        loadAvailableCities()
        observeCityChange()
    }

    private fun loadAvailableCities() {
        viewModelScope.launch {
            cityRepository.getAvailableCities()
                .collect { cities ->
                    state = state.copy(
                        availableCities = cities
                    )

                    if (selectedCity.value == null && cities.isNotEmpty()) {
                        selectedCity.value = cities.first()
                    }
                }
        }
    }

    private fun observeCityChange() {
        viewModelScope.launch {
            selectedCity.collect { city ->
                city?.let {
                    state = state.copy(selectedCity = it)
                    loadWeatherForCity(it)
                }
            }
        }
    }

    private fun loadWeatherForCity(city: City) {
        viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                error = null
            )

            when(val result = repository.getWeatherData(city.latitude, city.longitude)) {
                is Resource.Success -> {
                    state = state.copy(
                        weatherInfo = result.data,
                        isLoading = false,
                        error = null
                    )
                }
                is Resource.Error -> {
                    state = state.copy(
                        weatherInfo = null,
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }
    }

    fun onCitySelected(city: City) {
        state = state.copy(isCityDropdownExpanded = false)
        selectedCity.value = city
    }

    fun toggleCityDropdown() {
        state = state.copy(
            isCityDropdownExpanded = !state.isCityDropdownExpanded
        )
    }

    fun onPermissionGranted() {
        viewModelScope.launch {
            val cities = cityRepository.getAvailableCities().first()
            state = state.copy(availableCities = cities)

            cities.firstOrNull { it is City.CurrentLocation }?.let {
                selectedCity.value = it
            }
        }
    }
}