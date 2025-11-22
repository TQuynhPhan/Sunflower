package com.example.database.di

import com.example.database.SunflowerDatabase
import com.example.database.dao.GardenPlantingDao
import com.example.database.dao.PlantDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {
    @Provides
    fun providePlantDao(database: SunflowerDatabase): PlantDao {
        return database.plantDao()
    }

    @Provides
    fun provideGardenPlantingDao(database: SunflowerDatabase) = database.gardenPlantingDao()
}