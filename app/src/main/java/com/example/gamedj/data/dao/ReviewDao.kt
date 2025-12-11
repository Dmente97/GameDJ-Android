package com.example.gamedj.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.gamedj.data.model.ReviewEntity

@Dao
interface ReviewDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(review: ReviewEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reviews: List<ReviewEntity>)

    @Query("DELETE FROM reviews WHERE gameId = :gameId")
    suspend fun deleteByGameId(gameId: Long)


    @Query("DELETE FROM reviews WHERE gameId = :gameId AND userId = :userId")
    suspend fun deleteByGameIdAndUserId(gameId: Long, userId: Long)

    @Transaction
    suspend fun replaceForGame(gameId: Long, reviews: List<ReviewEntity>) {
        deleteByGameId(gameId)
        if (reviews.isNotEmpty()) {
            insertAll(reviews)
        }
    }
}


