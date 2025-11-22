package com.example.network.model

import com.google.gson.annotations.SerializedName

data class UnsplashSearchResponse(
    val results: List<UnsplashPhoto>,
    @SerializedName("total_pages") val totalPages: Int
)
