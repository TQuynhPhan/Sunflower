package com.example.data.repository

import com.example.model.GardenPlanting
import com.example.model.PlantAndGardenPlantings
import kotlinx.coroutines.flow.Flow

interface GardenPlantingRepository {
    suspend fun insertGardenPlanting(plantId: String)

    suspend fun deleteGardenPlanting(gardenPlanting: GardenPlanting)

    fun isPlanted(plantId: String): Flow<Boolean>

    fun getPlantedGardens(): Flow<List<PlantAndGardenPlantings>>
}