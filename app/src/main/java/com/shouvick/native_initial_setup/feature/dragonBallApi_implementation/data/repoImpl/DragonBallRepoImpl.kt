package com.shouvick.native_initial_setup.feature.homeScreen.data.repoImpl

import com.shouvick.native_initial_setup.feature.homeScreen.data.models.AllItem
import com.shouvick.native_initial_setup.feature.homeScreen.data.models.Character
import com.shouvick.native_initial_setup.feature.homeScreen.data.network.DragonBallApiService
import com.shouvick.native_initial_setup.feature.homeScreen.domain.repo.DragonBallRepository

class DragonBallRepoImpl(
    private val dragonBallApiService: DragonBallApiService
) : DragonBallRepository {
    override suspend fun getAllDragonBallData(): AllItem {
        return dragonBallApiService.getAllDragonBallData()
    }
}