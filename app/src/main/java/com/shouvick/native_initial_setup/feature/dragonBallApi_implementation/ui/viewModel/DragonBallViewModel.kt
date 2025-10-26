package com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.data.models.Character
import com.shouvick.native_initial_setup.feature.dragonBallApi_implementation.domain.usecases.GetAllDragonBallDataUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.lang.Exception
import javax.inject.Inject

@HiltViewModel
class DragonBallViewModel @Inject constructor(
    private val dragonBallDataUseCases: GetAllDragonBallDataUseCases
) : ViewModel() {


    private val _allDragonBallCharacter = MutableStateFlow<List<Character>?>(null)
    val allDragonBallCharacter = _allDragonBallCharacter.asStateFlow()

    init {
        getAllDragonBallData()
    }

    fun getAllDragonBallData() {
        viewModelScope.launch {
            try {
                val data =  dragonBallDataUseCases().items
                _allDragonBallCharacter.value = data
                Log.d("TAG", "getAllDragonBallData: data ->$data")
            }catch (e : Exception){
                Log.d("TAG", "getAllDragonBallData: exception ${e.message}")
            }
        }
    }

}