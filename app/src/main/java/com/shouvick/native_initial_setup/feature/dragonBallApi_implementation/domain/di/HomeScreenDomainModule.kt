package com.shouvick.native_initial_setup.feature.homeScreen.domain.di

import com.shouvick.native_initial_setup.feature.homeScreen.data.network.DragonBallApiService
import com.shouvick.native_initial_setup.feature.homeScreen.data.repoImpl.DragonBallRepoImpl
import com.shouvick.native_initial_setup.feature.homeScreen.domain.repo.DragonBallRepository
import com.shouvick.native_initial_setup.feature.homeScreen.domain.usecases.GetAllDragonBallDataUseCases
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