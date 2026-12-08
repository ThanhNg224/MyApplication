package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.model.LocationResponse
import com.example.myapplication.data.source.local.LocationLocalDataSourceImpl
import com.example.myapplication.data.source.remote.LocationRemoteDataSource
import com.example.myapplication.domain.model.Result
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class LocationRepositoryImplTest {
    @Test
    fun blankAddressIsNotCachedAndNextValidLookupIsTrimmedAndCached() = runBlocking {
        val cache = LocationLocalDataSourceImpl()
        val replies = ArrayDeque(
            listOf(LocationResponse("  ", "Vietnam", "success"), LocationResponse(" Hà Nội ", " Vietnam ", "success"))
        )
        val repository = repository(cache) { replies.removeFirst() }

        assertTrue(repository.getCity() is Result.Error)
        assertNull(cache.getCachedLocation())
        assertEquals(Result.Success("Hà Nội"), repository.getCity())
        assertEquals("Vietnam", cache.getCachedLocation()?.country)
        assertEquals(Result.Success("Hà Nội"), repository.getCity())
    }

    @Test
    fun networkErrorStillUsesTheResultContract() = runBlocking {
        val failure = IOException("offline")
        val repository = repository { throw failure }

        assertSame(failure, (repository.getCity() as Result.Error).exception)
    }

    @Test
    fun cancellationPropagatesInsteadOfBecomingAnErrorResult() {
        val cancellation = CancellationException("cancelled")
        val repository = repository { throw cancellation }

        val thrown = assertThrows(CancellationException::class.java) {
            runBlocking { repository.getCity() }
        }
        assertSame(cancellation, thrown)
    }

    private fun repository(
        cache: LocationLocalDataSourceImpl = LocationLocalDataSourceImpl(),
        fetch: suspend () -> LocationResponse
    ) = LocationRepositoryImpl(
        remoteDataSource = object : LocationRemoteDataSource {
            override suspend fun fetchLocation(): LocationResponse = fetch()
        },
        localDataSource = cache,
        ioDispatcher = Dispatchers.Unconfined
    )
}
