package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class Prueba(
    val id: String = "", // id del documento en Firestore
    val diosId: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val tipo: String = "", //puntual o oraculo
    val atributoObjetivo: String = "", //atributo principal q se evalua
    val dificultad: Int = 50,
    val destinoAcierto: Int = 10,
    val destinoFallo: Int = -10,
    val palabrasClave: List<String> = emptyList(),
    val subtipo: String = "",
    val opciones: List<String> = emptyList(),
    val valores: List<Int> = emptyList()
)