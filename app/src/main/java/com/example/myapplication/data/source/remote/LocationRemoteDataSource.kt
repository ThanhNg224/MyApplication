package com.example.myapplication.data.source.remote

import com.example.myapplication.data.remote.model.LocationResponse

interface LocationRemoteDataSource {
    suspend fun fetchLocation(): LocationResponse
}

