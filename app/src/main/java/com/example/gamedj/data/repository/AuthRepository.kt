package com.example.gamedj.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.gamedj.data.dao.UserDao
import com.example.gamedj.data.model.UserEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.authDataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

class AuthRepository(
    private val context: Context,
    private val userDao: UserDao
) {
    private val KEY_USER_ID = longPreferencesKey("current_user_id")


    val currentUserId: Flow<Long?> =
        context.authDataStore.data.map { prefs -> prefs[KEY_USER_ID] }

    suspend fun register(name: String, email: String, password: String): Result<Long> = try {
        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            Result.failure(IllegalArgumentException("Completa todos los campos"))
        } else {
            val exists = userDao.findByEmail(email)
            if (exists != null) {
                Result.failure(IllegalStateException("Email ya registrado"))
            } else {
                val id = userDao.insert(UserEntity(name = name, email = email, password = password))
                context.authDataStore.edit { it[KEY_USER_ID] = id } // auto-login
                Result.success(id)
            }
        }
    } catch (t: Throwable) {
        Result.failure(RuntimeException("No se pudo registrar: ${t.message}"))
    }

    suspend fun login(email: String, password: String): Result<Long> = try {
        val user = userDao.findByEmail(email)
            ?: return Result.failure(IllegalArgumentException("Usuario no encontrado"))
        if (user.password != password) {
            Result.failure(IllegalArgumentException("Contraseña incorrecta"))
        } else {
            context.authDataStore.edit { it[KEY_USER_ID] = user.userId }
            Result.success(user.userId)
        }
    } catch (t: Throwable) {
        Result.failure(RuntimeException("No se pudo iniciar sesión: ${t.message}"))
    }


    suspend fun resetPassword(email: String, newPassword: String): Result<Unit> = try {
        if (email.isBlank() || newPassword.isBlank()) {
            Result.failure(IllegalArgumentException("Completa todos los campos"))
        } else {
            val user = userDao.findByEmail(email)
                ?: return Result.failure(IllegalArgumentException("Email no registrado"))
            val updated = userDao.updatePasswordByEmail(email, newPassword)
            if (updated > 0) Result.success(Unit)
            else Result.failure(IllegalStateException("No se pudo actualizar"))
        }
    } catch (t: Throwable) {
        Result.failure(RuntimeException("Error al actualizar: ${t.message}"))
    }

    suspend fun logout() {
        try {
            context.authDataStore.edit { it.remove(KEY_USER_ID) }
        } catch (_: Throwable) {

        }
    }
}


