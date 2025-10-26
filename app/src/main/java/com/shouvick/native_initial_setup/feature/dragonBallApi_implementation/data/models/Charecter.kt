package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models

data class AllItem(
    val items : List<Character>
)
data class Character(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val deletedAt: String? // nullable because it can be null
)

