package com.example.gamedj.data.remote

import java.time.LocalDateTime

data class ReviewDto(
    val id: Long,
    val gameId: Long,
    val userId: Long,
    val stars: Double,
    val comment: String?,
    val createdAt: String?
)
