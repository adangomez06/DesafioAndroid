package com.cifpvg.desafio2.Algoritmos

object OraculoLibre {
    fun contarPalabrasClave(respuesta: String, palabrasClave: List<String>): Int {
        val respuestaEnMinusculas = respuesta.lowercase()
        var aciertos = 0

        for (palabra in palabrasClave) {
            if (respuestaEnMinusculas.contains(palabra.lowercase())) {
                aciertos = aciertos + 1
            }
        }
        return aciertos
    }
    
    fun superarOraculoLibre(
        respuesta: String,
        palabrasClave: List<String>,
        porcentajeNecesario: Int
    ): Boolean {
        if (palabrasClave.isEmpty()) {
            return false
        }

        val aciertos = contarPalabrasClave(respuesta, palabrasClave)
        val porcentajeAcertado = aciertos * 100 / palabrasClave.size
        return porcentajeAcertado >= porcentajeNecesario
    }
}