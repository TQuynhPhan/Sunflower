package com.example.sunflower.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sunflower.home.HomeScreen
import com.example.sunflower.plantdetail.PlantDetailScreen

@Composable
fun SunflowerNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(navController, SunflowerNavGraph.Home.route, modifier) {
        composable(route = SunflowerNavGraph.Home.route) {
            HomeScreen(onPlantClick = { id ->
                navController.navigate(SunflowerNavGraph.PlantDetail.createRoute(id))
            })
        }

        composable(
            route = SunflowerNavGraph.PlantDetail.route,
            arguments = SunflowerNavGraph.PlantDetail.arguments
        ) {
            PlantDetailScreen()
        }
    }
}