package com.cifpvg.desafio2.Algoritmos
import kotlin.math.abs
import com.cifpvg.desafio2.Models.Atributos

object afinidad {
    //Si no pongo abs si hacemos una resta para calcular la afinidad podria salir negativo y estaria mal
    fun calcularAfinidad(atributosHumano: Atributos, atributosDios: Atributos): Int {
        val diferenciaSabiduria = abs(atributosHumano.sabiduria - atributosDios.sabiduria)
        val diferenciaNobleza = abs(atributosHumano.nobleza - atributosDios.nobleza)
        val diferenciaVirtud = abs(atributosHumano.virtud - atributosDios.virtud)
        val diferenciaMaldad = abs(atributosHumano.maldad - atributosDios.maldad)
        val diferenciaAudacia = abs(atributosHumano.audacia - atributosDios.audacia)

        val diferenciaTotal = diferenciaSabiduria + diferenciaNobleza + diferenciaVirtud +
                diferenciaMaldad + diferenciaAudacia
        
        val afinidad = 100 - diferenciaTotal * 5
        return afinidad
    }


    fun calcularAfinidadAtributo(valorHumano: Int, valorObjetivo: Int): Int {
        val diferencia = abs(valorHumano - valorObjetivo)

        val afinidad = 100 - diferencia * 25
        return afinidad
    }

    fun obtenerValorAtributo(atributos: Atributos, nombreAtributo: String): Int {
        return when (nombreAtributo) {
            "sabiduria" -> atributos.sabiduria
            "nobleza" -> atributos.nobleza
            "virtud" -> atributos.virtud
            "maldad" -> atributos.maldad
            "audacia" -> atributos.audacia
            else -> throw IllegalArgumentException("Atributo desconocido: $nombreAtributo")
        }
    }
}