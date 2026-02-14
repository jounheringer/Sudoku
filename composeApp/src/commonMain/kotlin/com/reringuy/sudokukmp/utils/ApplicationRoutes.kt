package com.reringuy.sudokukmp.utils

import kotlinx.serialization.Serializable

@Serializable
object Menu

@Serializable
data class Game(val mode: Difficulty)

@Serializable
data class GameOver(val mode: Difficulty)