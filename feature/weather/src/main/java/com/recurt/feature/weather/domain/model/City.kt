package com.recurt.feature.weather.domain.model

sealed class City {
    abstract val name: String
    abstract val latitude: Double
    abstract val longitude: Double

    data object Taipei : City() {
        override val name = "台北"
        override val latitude = 25.0330
        override val longitude = 121.5654
    }

    data object NewYork : City() {
        override val name = "紐約"
        override val latitude = 40.7128
        override val longitude = -74.0060
    }

    data object Tokyo : City() {
        override val name = "東京"
        override val latitude = 35.6762
        override val longitude = 139.6503
    }

    data object London : City() {
        override val name = "倫敦"
        override val latitude = 51.5074
        override val longitude = -0.1278
    }

    data object Sydney : City() {
        override val name = "雪梨"
        override val latitude = -33.8688
        override val longitude = 151.2093
    }

    data class CurrentLocation(
        override val latitude: Double,
        override val longitude: Double
    ) : City() {
        override val name = "Your Location"
    }
}

val defaultCities = listOf(
    City.Taipei,
    City.NewYork,
    City.Tokyo,
    City.London,
    City.Sydney
)