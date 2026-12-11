package com.cifpvg.desafio2.Models

import kotlinx.serialization.Serializable

@Serializable
data class Atributos(
    val sabiduria: Int = 1,
    val nobleza: Int = 1,
    val virtud: Int = 1,
    val maldad: Int = 1,
    val audacia: Int = 1
)
