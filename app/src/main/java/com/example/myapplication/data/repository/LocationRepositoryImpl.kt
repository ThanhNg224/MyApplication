package com.example.myapplication.data.repository

import com.example.myapplication.data.mapper.LocationDtoMapper
import com.example.myapplication.data.source.local.LocationLocalDataSource
import com.example.myapplication.data.source.remote.LocationRemoteDataSource
import com.example.myapplication.di.IoDispatcher
import com.example.myapplication.domain.model.Result
import com.example.myapplication.domain.repository.LocationRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    private val remoteDataSource: LocationRemoteDataSource,
    private val localDataSource: LocationLocalDataSource,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : LocationRepository {

    override suspend fun getCity(): Result<String> = withContext(ioDispatcher) {
        return@withContext try {
            // Cache-first logic: check local cache first
            val cachedLocation = localDataSource.getCachedLocation()
            if (cachedLocation != null) {
                return@withContext Result.Success(cachedLocation.city)
            }

            // If no cache, fetch from remote
            val response = remoteDataSource.fetchLocation()
            val location = LocationDtoMapper.mapToDomain(response)

            if (location != null) {
                // Save to local cache
                localDataSource.saveLocation(location)
                Result.Success(location.city)
            } else {
                Result.Error(Exception("City not found"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}

