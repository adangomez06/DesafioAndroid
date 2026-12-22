package com.cifpvg.desafio2.Repositories

import com.cifpvg.desafio2.Models.Prueba
import com.cifpvg.desafio2.Models.ResultadoPrueba
import com.cifpvg.desafio2.Models.Usuario
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore

class ResultadoRepo {
    private val resultados = Firebase.firestore.collection("resultados")
    private val usuarios = Firebase.firestore.collection("usuarios")
    suspend fun registrarResultado(humano: Usuario, prueba: Prueba, superada: Boolean): Usuario? {
        try {
            // Si supera la prueba suma destinoAcierto, si no suma destinoFallo
            var destinoObtenido = prueba.destinoFallo
            if (superada) {
                destinoObtenido = prueba.destinoAcierto
            }

            val resultado = ResultadoPrueba(
                humano.id,
                prueba.id,
                prueba.titulo,
                superada,
                destinoObtenido
            )
            resultados.add(resultado)

            // Guardar el usuario con el destino nuevo
            val humanoActualizado = Usuario(
                humano.id,
                humano.nombre,
                humano.email,
                humano.contrasena,
                humano.rol,
                humano.destino + destinoObtenido,
                humano.diosProtectorId,
                humano.atributos,
                estaVivo = humano.estaVivo,
                fotoUrl = humano.fotoUrl,
                fotoPublicId = humano.fotoPublicId
            )
            usuarios.document(humano.id).set(humanoActualizado)

            return humanoActualizado
        } catch (e: Exception) {
            return null
        }
    }

    suspend fun getHistorialDeHumano(humanoId: String): List<ResultadoPrueba> {
        val historial = ArrayList<ResultadoPrueba>()
        try {
            val documentos = resultados.get().documents
            for (documento in documentos) {
                val resultado = documento.data<ResultadoPrueba>()
                if (resultado.humanoId == humanoId) {
                    historial.add(resultado)
                }
            }
        } catch (e: Exception) {
            println("Error al leer el historial: ${e.message}")
        }
        return historial
    }


}