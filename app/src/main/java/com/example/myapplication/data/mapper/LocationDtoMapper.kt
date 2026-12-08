package com.example.myapplication.data.mapper

import com.example.myapplication.data.remote.model.LocationResponse
import com.example.myapplication.domain.model.Location

object LocationDtoMapper {

    fun mapToDomain(response: LocationResponse): Location? {
        val city = response.city?.trim()?.takeIf { it.isNotEmpty() } ?: return null
        val country = response.country?.trim()?.takeIf { it.isNotEmpty() } ?: return null
        return Location(city = city, country = country)
    }
}

