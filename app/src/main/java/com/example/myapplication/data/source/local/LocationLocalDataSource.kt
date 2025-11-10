package com.example.myapplication.data.source.local

import com.example.myapplication.domain.model.Location

interface LocationLocalDataSource {
    suspend fun saveLocation(location: Location)
    suspend fun getCachedLocation(): Location?
    suspend fun clear()
}

