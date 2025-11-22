package com.example.database

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.database.entity.PlantEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.google.gson.stream.JsonReader

class SeedDatabaseWorker(appContext: Context, params: WorkerParameters) :
    CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        try {
            val filename = inputData.getString(KEY_FILENAME)
            if (filename != null) {
                applicationContext.assets.open(filename).use { inputStream ->
                    JsonReader(inputStream.reader()).use { jsonReader ->
                        val plantType = object : TypeToken<List<PlantEntity>>() {}.type
                        val plantList: List<PlantEntity> = Gson().fromJson(jsonReader, plantType)

                        val database = SunflowerDatabase.getDatabase(applicationContext)
                        database.plantDao().insertAll(plantList)

                        return Result.success(workDataOf("plantList" to plantList))
                    }
                }
            } else {
                Log.e(TAG, "Error seeding database - no valid filename")
                return Result.failure()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error seeding database - ${e.message}")
            return Result.failure()
        }
    }

    companion object {
        const val TAG = "SeedDatabaseWorker"
        const val KEY_FILENAME = "PLANT_DATA_FILENAME"
        const val PLANT_DATA_FILENAME = "plants.json"
    }
}