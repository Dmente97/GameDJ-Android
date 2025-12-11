package com.example.gamedj.data.remote

import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.data.remote.mappers.toEntity

class ReviewRemoteDataSource(
    private val api: ApiService
) {

    suspend fun getReviewsForGame(gameId: Long): List<ReviewEntity> {
        val remote = api.getReviewsForGame(gameId)
        return remote.map { it.toEntity() }
    }

    suspend fun createReviewForGame(
        gameId: Long,
        userId: Long,
        stars: Double,
        comment: String
    ): ReviewEntity {
        val body = CreateReviewRequest(
            userId = userId,
            stars = stars,
            comment = comment
        )
        val remote = api.createReviewForGame(gameId, body)
        return remote.toEntity()
    }

    suspend fun deleteReviewForGame(
        gameId: Long,
        userId: Long
    ) {
        api.deleteReviewForGame(gameId, userId)
    }
}


