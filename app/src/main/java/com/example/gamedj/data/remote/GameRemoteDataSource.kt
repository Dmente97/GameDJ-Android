package com.example.gamedj.data.remote

import com.example.gamedj.data.model.GameEntity
import com.example.gamedj.data.remote.mappers.toEntity

class GameRemoteDataSource(
    private val api: ApiService
) {
    suspend fun fetchGames(): List<GameEntity> {
        val remote = api.getGames()
        return remote.map { it.toEntity() }
    }
}
