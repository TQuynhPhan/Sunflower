package com.example.data.di

import com.example.data.repository.GardenPlantingRepository
import com.example.data.repository.GardenPlantingRepositoryImpl
import com.example.data.repository.PlantRepository
import com.example.data.repository.PlantRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPlantRepository(plantRepositoryImpl: PlantRepositoryImpl): PlantRepository

    @Binds
    abstract fun bindGardenPlantingRepository(gardenPlantingRepositoryImpl: GardenPlantingRepositoryImpl): GardenPlantingRepository
}