package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.di

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.network.DragonBallApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object HomeScreenDataModule {

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit) : DragonBallApiService {
        return retrofit.create(DragonBallApiService::class.java)
    }
}