package com.example.sunflower.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.PlantRepository
import com.example.model.Plant
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(plantRepository: PlantRepository) : ViewModel() {
    val plants: StateFlow<List<Plant>> =
        plantRepository.getPlants()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}