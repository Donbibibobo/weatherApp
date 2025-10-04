package com.recurt.weather

import android.app.Application
import com.recurt.core.common.di.locationModule
import com.recurt.feature.weather.di.weatherModule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

@ExperimentalCoroutinesApi
class WeatherApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@WeatherApp)
            modules(
                locationModule,
                weatherModule
            )
        }
    }
}