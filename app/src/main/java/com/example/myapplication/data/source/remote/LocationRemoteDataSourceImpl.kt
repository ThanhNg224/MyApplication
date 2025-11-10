package com.example.myapplication.data.source.remote

import com.example.myapplication.data.remote.ApiService
import com.example.myapplication.data.remote.model.LocationResponse
import javax.inject.Inject

class LocationRemoteDataSourceImpl @Inject constructor(
    private val apiService: ApiService
) : LocationRemoteDataSource {

    override suspend fun fetchLocation(): LocationResponse {
        return apiService.getLocation()
    }
}

