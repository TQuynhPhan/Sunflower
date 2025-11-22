package com.example.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.database.dao.GardenPlantingDao
import com.example.database.entity.PlantEntity
import com.example.database.dao.PlantDao
import com.example.database.entity.GardenPlantingEntity

@Database(
    entities = [PlantEntity::class, GardenPlantingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SunflowerDatabase : RoomDatabase() {
    abstract fun plantDao(): PlantDao
    abstract fun gardenPlantingDao(): GardenPlantingDao

    companion object {
        @Volatile
        private var instance: SunflowerDatabase? = null
        fun getDatabase(context: Context): SunflowerDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(context, SunflowerDatabase::class.java, "sunflower-db")
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            val inputData = Data.Builder().putString(
                                SeedDatabaseWorker.KEY_FILENAME,
                                SeedDatabaseWorker.PLANT_DATA_FILENAME
                            ).build()
                            //val inputData = workDataOf(SeedDatabaseWorker.KEY_FILENAME to SeedDatabaseWorker.PLANT_DATA_FILENAME)
                            WorkManager.getInstance(context).enqueueUniqueWork(
                                SeedDatabaseWorker.TAG,
                                ExistingWorkPolicy.KEEP,
                                OneTimeWorkRequestBuilder<SeedDatabaseWorker>().setInputData(
                                    inputData
                                ).build()
                            )
                        }
                    }).build()
                    .also { instance = it }
            }
        }
    }
}