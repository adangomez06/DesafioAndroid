package com.cifpvg.desafio2.Algoritmos
import com.cifpvg.desafio2.Algoritmos.afinidad.calcularAfinidadAtributo

object OraculoValoracion {
    fun superarOraculoValoracion(
        valoracion: Int,
        valorAtributoHumano: Int,
        afinidadNecesaria: Int = 75
    ): Boolean {
        if (valoracion < 1 || valoracion > 5) {
            throw IllegalArgumentException("La valoración tiene que ser de 1 a 5: $valoracion")
        }
        val afinidad = calcularAfinidadAtributo(valoracion, valorAtributoHumano)
        return afinidad >= afinidadNecesaria
    }
}