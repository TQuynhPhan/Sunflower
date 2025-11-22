package com.example.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.model.GardenPlanting
import java.util.Calendar

@Entity(
    tableName = "garden_plantings",
    foreignKeys = [ForeignKey(
        entity = PlantEntity::class,
        parentColumns = ["id"],
        childColumns = ["plant_id"]
    )]
)
data class GardenPlantingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "plant_id")
    val plantId: String,
    @ColumnInfo(name = "plant_date")
    val plantDate: Calendar = Calendar.getInstance() //cannot save this type of property into db -> use Converter
) {
    fun toGardenPlanting() = GardenPlanting(id, plantId, plantDate)
}
