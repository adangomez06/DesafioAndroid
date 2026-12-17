package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class Asignacion(
    val humanoId: String = "",
    val pruebaId: String = "",
    val resuelta: Boolean = false
)