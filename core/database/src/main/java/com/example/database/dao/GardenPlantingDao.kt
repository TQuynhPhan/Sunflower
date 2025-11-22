package com.example.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.database.entity.GardenPlantingEntity
import com.example.database.entity.PlantAndGardenPlantingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GardenPlantingDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGardenPlanting(gardenPlanting: GardenPlantingEntity)

    @Delete
    suspend fun deleteGardenPlanting(gardenPlanting: GardenPlantingEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM garden_plantings WHERE plant_id=:plantId LIMIT 1)")
    fun isPlanted(plantId: String): Flow<Boolean>

    @Transaction
    @Query("SELECT * FROM plants WHERE id in (SELECT DISTINCT(plant_id) FROM garden_plantings)")
    fun getPlantedGardens(): Flow<List<PlantAndGardenPlantingsEntity>>
}