package com.example.myapplication.di

import com.example.myapplication.data.source.local.LocationLocalDataSource
import com.example.myapplication.data.source.local.LocationLocalDataSourceImpl
import com.example.myapplication.data.source.remote.LocationRemoteDataSource
import com.example.myapplication.data.source.remote.LocationRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {

    @Binds
    @Singleton
    abstract fun bindLocationRemoteDataSource(
        impl: LocationRemoteDataSourceImpl
    ): LocationRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindLocationLocalDataSource(
        impl: LocationLocalDataSourceImpl
    ): LocationLocalDataSource
}

