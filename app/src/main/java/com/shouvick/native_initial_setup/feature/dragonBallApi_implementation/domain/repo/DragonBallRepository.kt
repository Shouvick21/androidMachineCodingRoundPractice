package com.shouvick.native_initial_setup.feature.homeScreen.domain.repo

import com.shouvick.native_initial_setup.feature.homeScreen.data.models.AllItem
import com.shouvick.native_initial_setup.feature.homeScreen.data.models.Character

interface DragonBallRepository {
    suspend fun getAllDragonBallData() : AllItem

}