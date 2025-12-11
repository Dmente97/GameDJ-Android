package com.example.gamedj.ui.controller

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamedj.data.db.AppDatabase
import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.data.remote.ApiService
import com.example.gamedj.data.remote.ReviewRemoteDataSource
import com.example.gamedj.data.remote.RetrofitProvider
import com.example.gamedj.data.repository.GameRepository
import com.example.gamedj.data.repository.ReviewRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {


    private val db = AppDatabase.get(app)
    private val gameRepo = GameRepository(db.gameDao())

    val games = gameRepo.observeCatalog()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())


    private val api: ApiService by lazy { RetrofitProvider.create<ApiService>() }
    private val reviewRemote by lazy { ReviewRemoteDataSource(api) }
    private val reviewRepo: ReviewRepository by lazy {
        ReviewRepository(
            remote = reviewRemote,
            reviewDao = db.reviewDao()      // 👈 AQUÍ VA EL DAO
        )
    }

    private val _uiMsg = MutableStateFlow<String?>(null)
    val uiMsg: StateFlow<String?> = _uiMsg.asStateFlow()

    init {

        syncCatalog()
    }


    fun upsertReview(userId: Long, gameId: Long, stars: Double, comment: String) {
        viewModelScope.launch {
            try {
                reviewRepo.createReview(
                    gameId = gameId,
                    userId = userId,
                    stars = stars,
                    comment = comment
                )
                _uiMsg.value = "Reseña guardada en servidor"

                syncCatalog()
            } catch (t: Throwable) {
                _uiMsg.value = "Error al guardar reseña: ${t.message}"
            }
        }
    }


    fun deleteReview(userId: Long, gameId: Long) {
        viewModelScope.launch {
            try {
                reviewRepo.deleteReview(gameId, userId)
                _uiMsg.value = "Reseña eliminada"

                syncCatalog()
            } catch (t: Throwable) {
                _uiMsg.value = "Error al eliminar reseña: ${t.message}"
            }
        }
    }


    fun reviewsFor(gameId: Long): Flow<List<ReviewEntity>> =
        flow {
            val list = reviewRepo.getReviewsForGame(gameId)
            emit(list)
        }


    fun syncCatalog() {
        viewModelScope.launch {
            try {
                gameRepo.syncFromApi()
            } catch (t: Throwable) {
                _uiMsg.value = "Error al sincronizar: ${t.message}"
            }
        }
    }

    fun clearUiMsg() {
        _uiMsg.value = null
    }
}






