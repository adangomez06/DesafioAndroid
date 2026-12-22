package com.cifpvg.desafio2.Algoritmos
import kotlin.random.Random

object PruebaPuntual {
    fun calcularProbabilidadPuntual(valorAtributo: Int, dificultad: Int): Int {
        val probabilidadMinima = 100 - dificultad
        val puntosExtra = (valorAtributo - 1) * dificultad / 4
        val probabilidad = probabilidadMinima + puntosExtra
        return probabilidad
    }
    
    fun superarPruebaPuntual(
        valorAtributo: Int,
        dificultad: Int,
        numeroAleatorio: Int = Random.nextInt(100)
    ): Boolean {
        val probabilidad = calcularProbabilidadPuntual(valorAtributo, dificultad)
        return numeroAleatorio < probabilidad
    }
}