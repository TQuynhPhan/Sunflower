package com.example.database.entity

import androidx.room.Embedded
import androidx.room.Relation
import com.example.model.PlantAndGardenPlantings

data class PlantAndGardenPlantingsEntity(
    @Embedded
    val plant: PlantEntity,

    @Relation(parentColumn = "id", entityColumn = "plant_id")
    val gardenPlantings: List<GardenPlantingEntity>
) {
    fun toPlantAndGardenPlantings() =
        PlantAndGardenPlantings(plant.toPlant(), gardenPlantings.map { it.toGardenPlanting() })
}
