package com.example.sunflower.navigation

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class SunflowerNavGraph(
    val route: String,
    val arguments: List<NamedNavArgument> = emptyList()
) {
    data object Home : SunflowerNavGraph(route = "home")
    data object PlantDetail : SunflowerNavGraph(
        route = "plantDetail/{id}", arguments = listOf(
            navArgument("id") {
                type = NavType.StringType
            }
        )
    ) {
        fun createRoute(id: String) = "plantDetail/$id"
    }
}