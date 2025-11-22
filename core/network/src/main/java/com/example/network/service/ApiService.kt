package com.example.network.service

import android.os.Build
import com.example.network.model.UnsplashSearchResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET(value = "search/photos")
    suspend fun searchPhotos(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
        @Query("client_id") clientId: String
    ): Response<UnsplashSearchResponse>

    companion object {
        private const val BASE_URL = "https://api.unsplash.com/"

        private val loggingInterceptor =
            HttpLoggingInterceptor().apply {
                //if(Build.)
                level = HttpLoggingInterceptor.Level.BODY
            }
        private val client = OkHttpClient.Builder().addInterceptor(loggingInterceptor).build()

        fun createApiService(): ApiService {
            return Retrofit.Builder().baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build().create(ApiService::class.java)
        }
    }
}