package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.repoImpl

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models.AllItem
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.network.DragonBallApiService
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.repo.DragonBallRepository

class DragonBallRepoImpl(
    private val dragonBallApiService: DragonBallApiService
) : DragonBallRepository {
    override suspend fun getAllDragonBallData(): AllItem {
        return dragonBallApiService.getAllDragonBallData()
    }
}