package com.example.data.repository

import com.example.database.dao.PlantDao
import com.example.database.entity.PlantEntity
import com.example.model.Plant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PlantRepositoryImpl @Inject constructor(private val plantDao: PlantDao) : PlantRepository {
    override fun getPlants(): Flow<List<Plant>> {
        //return plantDao.getPlants().map { list -> list.map { item -> item.toPlant() } }
        return plantDao.getPlants().map { it.map(PlantEntity::toPlant) }
    }

    override fun getPlantsWithGrowZoneNumber(growZoneNumber: Int): Flow<List<Plant>> {
        return plantDao.getPlantsWithGrowZoneNumber(growZoneNumber)
            .map { it.map(PlantEntity::toPlant) }
    }

    override fun getPlantById(id: String): Flow<Plant> {
        return plantDao.getPlantById(id).map { it.toPlant() }
    }
}