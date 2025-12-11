package com.example.gamedj.data.remote

import retrofit2.http.*

interface ApiService {

    @GET("api/games")
    suspend fun getGames(): List<GameDto>

    @GET("api/games/{gameId}/reviews")
    suspend fun getReviewsForGame(
        @Path("gameId") gameId: Long
    ): List<ReviewDto>

    @POST("api/games/{gameId}/reviews")
    suspend fun createReviewForGame(
        @Path("gameId") gameId: Long,
        @Body body: CreateReviewRequest
    ): ReviewDto

    @DELETE("api/games/{gameId}/reviews/{userId}")
    suspend fun deleteReviewForGame(
        @Path("gameId") gameId: Long,
        @Path("userId") userId: Long
    )
}

