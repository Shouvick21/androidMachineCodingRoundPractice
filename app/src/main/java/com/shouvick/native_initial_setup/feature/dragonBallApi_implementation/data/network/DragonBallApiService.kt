package com.shouvick.native_initial_setup.feature.homeScreen.data.network

import com.shouvick.native_initial_setup.feature.homeScreen.data.models.AllItem
import com.shouvick.native_initial_setup.feature.homeScreen.data.models.Character
import retrofit2.http.GET

interface DragonBallApiService {

    @GET("characters")
    suspend fun getAllDragonBallData() : AllItem
}