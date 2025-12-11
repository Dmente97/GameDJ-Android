package com.example.gamedj.data.remote

data class CreateReviewRequest(
    val userId: Long,
    val stars: Double,
    val comment: String?
)
