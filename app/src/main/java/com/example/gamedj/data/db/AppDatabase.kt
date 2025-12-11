package com.example.gamedj.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gamedj.data.dao.GameDao
import com.example.gamedj.data.dao.ReviewDao
import com.example.gamedj.data.dao.UserDao
import com.example.gamedj.data.model.GameEntity
import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.data.model.UserEntity

@Database(
    entities = [
        UserEntity::class,
        GameEntity::class,
        ReviewEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun gameDao(): GameDao
    abstract fun reviewDao(): ReviewDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: build(context).also { INSTANCE = it }
            }

        private fun build(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "gamerate.db"
            )

                .fallbackToDestructiveMigration()
                .build()
        }
    }
}

