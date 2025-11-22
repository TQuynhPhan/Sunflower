package com.example.model

import java.util.Calendar

data class GardenPlanting(
    val id: Long,
    val plantId: String,
    val plantDate: Calendar
)