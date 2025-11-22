package com.example.data.repository

import com.example.database.dao.GardenPlantingDao
import com.example.database.entity.GardenPlantingEntity
import com.example.database.entity.PlantAndGardenPlantingsEntity
import com.example.model.GardenPlanting
import com.example.model.PlantAndGardenPlantings
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GardenPlantingRepositoryImpl @Inject constructor(
    private val gardenPlantingDao: GardenPlantingDao,
    private val ioDispatcher: CoroutineDispatcher
) :
    GardenPlantingRepository {
    override suspend fun insertGardenPlanting(plantId: String) {
        withContext(ioDispatcher) {
            gardenPlantingDao.insertGardenPlanting(GardenPlantingEntity(plantId = plantId))
        }
    }

    override suspend fun deleteGardenPlanting(gardenPlanting: GardenPlanting) {
        TODO("Not yet implemented")
    }

    override fun isPlanted(plantId: String): Flow<Boolean> = gardenPlantingDao.isPlanted(plantId)

    override fun getPlantedGardens(): Flow<List<PlantAndGardenPlantings>> {
        return gardenPlantingDao.getPlantedGardens()
            .map { it.map(PlantAndGardenPlantingsEntity::toPlantAndGardenPlantings) }
    }
}