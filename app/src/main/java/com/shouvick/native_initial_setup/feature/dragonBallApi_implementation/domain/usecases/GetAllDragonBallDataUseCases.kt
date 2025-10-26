package com.shouvick.native_initial_setup.feature.homeScreen.domain.usecases

import com.shouvick.native_initial_setup.feature.homeScreen.data.models.AllItem
import com.shouvick.native_initial_setup.feature.homeScreen.data.models.Character
import com.shouvick.native_initial_setup.feature.homeScreen.domain.repo.DragonBallRepository

class GetAllDragonBallDataUseCases(
    private val dragonBallRepository: DragonBallRepository
) {
     suspend operator fun invoke() : AllItem{
        return dragonBallRepository.getAllDragonBallData()
    }

}