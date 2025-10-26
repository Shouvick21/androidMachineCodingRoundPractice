package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.repo

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models.AllItem

interface DragonBallRepository {
    suspend fun getAllDragonBallData() : AllItem

}