package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class Configuracion( //requisitos minimos
    val destinoMinimoEliseo: Int = 50,
    val porcentajePalabrasClave: Int = 70
)
