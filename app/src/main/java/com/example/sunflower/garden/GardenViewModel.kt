package com.example.sunflower.garden

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.GardenPlantingRepository
import com.example.model.PlantAndGardenPlantings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class GardenViewModel @Inject constructor(gardenPlantingRepository: GardenPlantingRepository) :
    ViewModel() {
    /*private val _gardenList: MutableStateFlow<List<Plant>> = MutableStateFlow(emptyList())
    val gardenList = _gardenList.asStateFlow()

    init {
        _gardenList.value = listOf(
            Plant(
                plantId = "1",
                name = "plant 1",
                description = "plant 1 des",
                growZoneNumber = 1,
                wateringInterval = 1,
                imageUrl = ""
            ),
            Plant(
                plantId = "2",
                name = "plant 2",
                description = "plant 2 des",
                growZoneNumber = 1,
                wateringInterval = 1,
                imageUrl = ""
            ),
            Plant(
                plantId = "3",
                name = "plant 3",
                description = "plant 3 des",
                growZoneNumber = 1,
                wateringInterval = 1,
                imageUrl = ""
            )
        )
    }*/
    val gardenPlantingList: StateFlow<List<PlantAndGardenPlantings>> =
        gardenPlantingRepository.getPlantedGardens().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}