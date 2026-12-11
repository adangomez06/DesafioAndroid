package com.cifpvg.desafio2.Models

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val email: String = "",
    val rol: String = "", // humano/dios
    val destino: Int = 0,
    val diosProtectorId: String = "",
    val atributos: Atributos = Atributos()
)
