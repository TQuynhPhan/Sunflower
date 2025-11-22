package com.example.sunflower.plantlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.PlantRepository
import com.example.model.Plant
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PlantListViewModel @Inject constructor(plantRepository: PlantRepository) : ViewModel() {
    private var _growZone = MutableStateFlow(NO_GROW_ZONE)

    @OptIn(ExperimentalCoroutinesApi::class)
    val plantList = _growZone.flatMapLatest { zone ->
        if (zone == NO_GROW_ZONE)
            plantRepository.getPlants()
        else
            plantRepository.getPlantsWithGrowZoneNumber(zone)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun filterPlantList() {
        if (_growZone.value == NO_GROW_ZONE)
            _growZone.value = 9
        else
            _growZone.value = NO_GROW_ZONE
    }

    companion object {
        private const val NO_GROW_ZONE = -1
    }
}