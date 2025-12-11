package com.example.gamedj.ui.controller

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamedj.data.db.AppDatabase
import com.example.gamedj.data.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AuthViewModel(app: Application) : AndroidViewModel(app) {
    private val repo: AuthRepository by lazy {
        val db = AppDatabase.get(app)
        AuthRepository(app, db.userDao())
    }


    val currentUserId: StateFlow<Long?> =
        repo.currentUserId.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    var lastError: String? by mutableStateOf(null)
        private set

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            lastError = null
            val result = repo.register(name.trim(), email.trim(), password)
            if (result.isFailure) lastError = result.exceptionOrNull()?.message
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            lastError = null
            val result = repo.login(email.trim(), password)
            if (result.isFailure) lastError = result.exceptionOrNull()?.message
        }
    }

    fun resetPassword(email: String, newPassword: String, onSuccess: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            lastError = null
            val result = repo.resetPassword(email.trim(), newPassword)
            if (result.isSuccess) onSuccess() else lastError = result.exceptionOrNull()?.message
        }
    }

    fun logout() {
        viewModelScope.launch(Dispatchers.IO) { repo.logout() }
    }
}
