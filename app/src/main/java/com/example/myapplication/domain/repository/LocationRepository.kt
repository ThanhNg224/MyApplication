package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.Result

interface LocationRepository {
    suspend fun getCity(): Result<String>
}

