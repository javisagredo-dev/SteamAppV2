package com.javisagredo.steamapp.model

data class SteamResponse(
    val response: GameResponse?
)

data class GameResponse(
    val game_count: Int = 0,
    val games: List<Game> = emptyList()
)
