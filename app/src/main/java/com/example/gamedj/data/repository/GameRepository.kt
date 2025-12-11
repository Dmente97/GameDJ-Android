package com.example.gamedj.data.repository

import com.example.gamedj.data.dao.GameDao
import com.example.gamedj.data.dao.GameWithStats
import com.example.gamedj.data.model.GameEntity
import com.example.gamedj.data.remote.ApiService
import com.example.gamedj.data.remote.GameRemoteDataSource
import com.example.gamedj.data.remote.RetrofitProvider
import kotlinx.coroutines.flow.Flow

class GameRepository(
    private val dao: GameDao
) {

    private val remoteDataSource: GameRemoteDataSource by lazy {
        val api = RetrofitProvider.create<ApiService>()
        GameRemoteDataSource(api)
    }

    fun observeCatalog(): Flow<List<GameWithStats>> = dao.observeWithStats()


    suspend fun syncFromApi() {
        val remoteGames: List<GameEntity> = remoteDataSource.fetchGames()
        if (remoteGames.isNotEmpty()) {
            dao.upsertAll(remoteGames)
        }
    }
}

