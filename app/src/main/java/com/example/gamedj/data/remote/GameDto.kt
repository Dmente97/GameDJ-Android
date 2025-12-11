package com.example.gamedj.data.remote

data class GameDto(
    val id: Long,
    val title: String,
    val platform: String,
    val releaseYear: Int,
    val imageName: String,
    val averageStars: Double? = 0.0,
    val reviewCount: Int = 0
)