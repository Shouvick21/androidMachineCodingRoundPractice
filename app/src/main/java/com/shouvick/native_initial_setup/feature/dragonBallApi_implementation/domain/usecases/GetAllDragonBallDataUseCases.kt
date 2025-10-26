package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.usecases

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models.AllItem
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.repo.DragonBallRepository

class GetAllDragonBallDataUseCases(
    private val dragonBallRepository: DragonBallRepository
) {
     suspend operator fun invoke() : AllItem{
        return dragonBallRepository.getAllDragonBallData()
    }

}