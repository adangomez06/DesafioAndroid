package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val email: String = "",
    val contrasena: String = "",
    val rol: String = "", // humano/dios
    val destino: Int = 0,
    val diosProtectorId: String = "",
    val atributos: Atributos = Atributos(),
    val estaVivo: Boolean = true,
    val fotoUrl: String = "",
    val fotoPublicId: String = "",
    val fallecido: Boolean = false,
    val destinoFinal: String = "",
    val verificado: Boolean = true
)
