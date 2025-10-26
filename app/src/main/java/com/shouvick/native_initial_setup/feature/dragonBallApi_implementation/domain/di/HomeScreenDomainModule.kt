package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.di

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.network.DragonBallApiService
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.repoImpl.DragonBallRepoImpl
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.repo.DragonBallRepository
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.usecases.GetAllDragonBallDataUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object HomeScreenDomainModule {

    @Provides
    @Singleton
    fun provideDragonBallRepository(dragonBallApiService: DragonBallApiService) : DragonBallRepository{
        return DragonBallRepoImpl(dragonBallApiService)
    }

    @Provides
    @Singleton
    fun provideGetAllDragonBallDataUseCase(dragonBallRepository: DragonBallRepository) : GetAllDragonBallDataUseCases{
        return GetAllDragonBallDataUseCases(dragonBallRepository)
    }
}