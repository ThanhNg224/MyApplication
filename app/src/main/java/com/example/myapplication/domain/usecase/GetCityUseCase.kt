package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.Result
import com.example.myapplication.domain.repository.LocationRepository
import javax.inject.Inject

class GetCityUseCase @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke(): Result<String> {
        return repository.getCity()
    }
}

