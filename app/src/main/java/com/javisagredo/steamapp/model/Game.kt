package com.javisagredo.steamapp.model

/**
 * Representa un juego individual de la biblioteca del usuario.
 * Se genera a partir del JSON devuelto por Steam.
 */
data class Game(
    val appid: Int,             // ID del juego en Steam
    val name: String,           // Nombre del juego
    val playtime_forever: Int,  // Tiempo jugado (en minutos)
    val img_icon_url: String?   // Hash para el icono del juego
)
