package com.example.gamedj.ui.screens

import com.example.gamedj.R

object GameArt {

    fun imageForTitle(title: String): Int = when (title) {

        "Baldur's Gate 3" -> R.drawable.bg3
        "Elden Ring" -> R.drawable.elden_ring
        "Spider-Man 2" -> R.drawable.spiderman2
        "Starfield" -> R.drawable.starfield
        "Hi-Fi RUSH" -> R.drawable.hifi_rush
        "Helldivers 2" -> R.drawable.helldivers2
        "Bloodborne" -> R.drawable.bloodborne
        "Skyrim" -> R.drawable.skyrim
        "Silent Hill 2" -> R.drawable.silent_hill_2
        "The Witcher 3" -> R.drawable.witcher3

        else -> R.drawable.placeholder_game
    }
}
