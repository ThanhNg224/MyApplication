package com.example.myapplication.data.mapper

import com.example.myapplication.data.remote.model.LocationResponse
import com.example.myapplication.domain.model.Location

object LocationDtoMapper {

    fun mapToDomain(response: LocationResponse): Location? {
        return if (response.city != null && response.country != null) {
            Location(
                city = response.city,
                country = response.country
            )
        } else {
            null
        }
    }
}

