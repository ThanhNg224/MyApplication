package com.example.myapplication.data.source.local

import com.example.myapplication.domain.model.Location
import javax.inject.Inject

class LocationLocalDataSourceImpl @Inject constructor() : LocationLocalDataSource {

    private var cachedLocation: Location? = null

    override suspend fun saveLocation(location: Location) {
        cachedLocation = location
    }

    override suspend fun getCachedLocation(): Location? {
        return cachedLocation
    }

    override suspend fun clear() {
        cachedLocation = null
    }
}

