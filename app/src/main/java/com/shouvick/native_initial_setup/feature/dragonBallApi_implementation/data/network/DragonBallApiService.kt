package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.network

import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models.AllItem
import retrofit2.http.GET

interface DragonBallApiService {

    @GET("characters")
    suspend fun getAllDragonBallData() : AllItem
}