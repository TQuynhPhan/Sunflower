package com.example.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Plant

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey @ColumnInfo(name = "id") val plantId: String, //plantId get from plant.json file
    val name: String,
    val description: String,
    val growZoneNumber: Int,
    val wateringInterval: Int,
    val imageUrl: String
) {
    fun toPlant() = Plant(plantId, name, description, growZoneNumber, wateringInterval, imageUrl)
}
