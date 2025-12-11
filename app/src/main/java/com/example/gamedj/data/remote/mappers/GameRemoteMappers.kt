package com.example.gamedj.data.remote.mappers

import com.example.gamedj.data.model.GameEntity
import com.example.gamedj.data.model.ReviewEntity
import com.example.gamedj.data.remote.GameDto
import com.example.gamedj.data.remote.ReviewDto
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter


private val backendFormatter: DateTimeFormatter =
    DateTimeFormatter.ISO_LOCAL_DATE_TIME

private fun String.toEpochMillisFromBackend(): Long =
    LocalDateTime.parse(this, backendFormatter)
        .atZone(ZoneId.systemDefault())
        .toInstant()
        .toEpochMilli()


fun GameDto.toEntity(): GameEntity =
    GameEntity(
        gameId = id,
        title = title,
        platform = platform,
        releaseYear = releaseYear
    )


fun ReviewDto.toEntity(): ReviewEntity =
    ReviewEntity(
        reviewId = id ?: 0L,
        userId = userId,
        gameId = gameId,
        stars = stars,
        comment = comment ?: "",
        createdAt = createdAt
            ?.toEpochMillisFromBackend()
            ?: System.currentTimeMillis()
    )

