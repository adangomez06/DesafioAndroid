package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class ResultadoPrueba(
    val humanoId: String = "",
    val pruebaId: String = "",
    val tituloPrueba: String = "",
    val superada: Boolean = false,
    val destinoObtenido: Int = 0
)