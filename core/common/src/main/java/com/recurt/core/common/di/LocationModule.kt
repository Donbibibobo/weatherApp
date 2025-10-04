package com.recurt.core.common.di

import com.google.android.gms.location.LocationServices
import com.recurt.core.common.location.DefaultLocationTracker
import com.recurt.core.common.location.LocationTracker
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

@ExperimentalCoroutinesApi
val locationModule = module {
    single {
        LocationServices.getFusedLocationProviderClient(androidApplication())
    }

    single<LocationTracker> {
        DefaultLocationTracker(
            locationClient = get(),
            application = androidApplication()
        )
    }
}