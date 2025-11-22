package com.example.data.repository

import com.example.model.Plant
import kotlinx.coroutines.flow.Flow

interface PlantRepository {
    fun getPlants(): Flow<List<Plant>>

    fun getPlantsWithGrowZoneNumber(growZoneNumber: Int): Flow<List<Plant>>

    fun getPlantById(id: String): Flow<Plant>
}