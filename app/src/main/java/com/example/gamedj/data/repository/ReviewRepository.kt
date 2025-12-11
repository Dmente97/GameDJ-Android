package com.example.gamedj.data.repository

import com.example.gamedj.data.dao.ReviewDao
import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.data.remote.ReviewRemoteDataSource

class ReviewRepository(
    private val remote: ReviewRemoteDataSource,
    private val reviewDao: ReviewDao
) {


    suspend fun getReviewsForGame(gameId: Long): List<ReviewEntity> {
        val remoteList = remote.getReviewsForGame(gameId)
        reviewDao.replaceForGame(gameId, remoteList)
        return remoteList
    }


    suspend fun createReview(
        gameId: Long,
        userId: Long,
        stars: Double,
        comment: String
    ): ReviewEntity {
        val created = remote.createReviewForGame(
            gameId = gameId,
            userId = userId,
            stars = stars,
            comment = comment
        )
        reviewDao.insert(created)
        return created
    }


    suspend fun deleteReview(
        gameId: Long,
        userId: Long
    ) {
        remote.deleteReviewForGame(gameId, userId)
        reviewDao.deleteByGameIdAndUserId(gameId, userId)
    }
}



