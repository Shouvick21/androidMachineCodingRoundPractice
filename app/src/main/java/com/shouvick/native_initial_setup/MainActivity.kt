package com.shouvick.native_initial_setup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.ui.screens.DragonBallScreen
import com.shouvick.native_initial_setup.ui.theme.Native_Initial_SetupTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Native_Initial_SetupTheme {
                DragonBallScreen()
            }
        }
    }
}

