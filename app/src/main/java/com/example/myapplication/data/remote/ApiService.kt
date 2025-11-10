package com.example.myapplication.data.remote

import com.example.myapplication.data.remote.model.LocationResponse
import retrofit2.http.GET

interface ApiService {
    @GET("json")
    suspend fun getLocation(): LocationResponse
}

