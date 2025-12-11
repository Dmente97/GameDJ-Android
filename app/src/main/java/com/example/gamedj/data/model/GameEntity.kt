package com.example.gamedj.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey(autoGenerate = true) val gameId: Long = 0,
    val title: String,
    val platform: String,
    val releaseYear: Int
)
