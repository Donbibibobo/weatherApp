package com.recurt.core.common.location

import android.location.Location

interface LocationTracker {
    suspend fun getCurrentLocation(): Location?
}