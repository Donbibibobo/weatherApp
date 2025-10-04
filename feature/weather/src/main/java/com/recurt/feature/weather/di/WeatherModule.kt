package com.recurt.feature.weather.di

import com.recurt.feature.weather.data.remote.api.WeatherApi
import com.recurt.feature.weather.data.repository.CityRepositoryImpl
import com.recurt.feature.weather.data.repository.WeatherRepositoryImpl
import com.recurt.feature.weather.domain.repository.CityRepository
import com.recurt.feature.weather.domain.repository.WeatherRepository
import com.recurt.feature.weather.presentation.WeatherViewModel
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

val weatherModule = module {
    // Network
    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    single<WeatherApi> {
        Retrofit.Builder()
            .baseUrl(WeatherApi.BASE_URL)
            .client(get())
            .addConverterFactory(MoshiConverterFactory.create(get()))
            .build()
            .create(WeatherApi::class.java)
    }

    single<WeatherRepository> {
        WeatherRepositoryImpl(api = get())
    }

    single<CityRepository> {
        CityRepositoryImpl(locationTracker = get())
    }

    viewModel {
        WeatherViewModel(
            repository = get(),
            cityRepository = get()
        )
    }
}