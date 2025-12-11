package com.example.gamedj.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import com.example.gamedj.data.model.GameEntity

@Dao
interface GameDao {

    @Query("SELECT * FROM games ORDER BY title ASC")
    fun observeAll(): Flow<List<GameEntity>>


    @Query("""
        SELECT 
            g.gameId AS gameId,
            g.title AS title,
            g.platform AS platform,
            g.releaseYear AS releaseYear,
            AVG(r.stars) AS avgStars,
            COUNT(r.reviewId) AS reviewsCount
        FROM games g
        LEFT JOIN reviews r ON g.gameId = r.gameId
        GROUP BY g.gameId
        ORDER BY g.title ASC
    """)
    fun observeWithStats(): Flow<List<GameWithStats>>




    @Upsert
    suspend fun upsertAll(games: List<GameEntity>)

    @Query("DELETE FROM games")
    suspend fun clearAll()
}


data class GameWithStats(
    val gameId: Long,
    val title: String,
    val platform: String,
    val releaseYear: Int,
    val avgStars: Double?,
    val reviewsCount: Int
)
