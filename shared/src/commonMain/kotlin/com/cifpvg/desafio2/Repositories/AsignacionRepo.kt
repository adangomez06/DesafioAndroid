package com.cifpvg.desafio2.Repositories

import com.cifpvg.desafio2.Models.Asignacion
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore

class AsignacionRepo {
    private val coleccion = Firebase.firestore.collection("asignaciones")


    suspend fun getAsignaciones(humanoId: String): List<Asignacion> {
        val lista = ArrayList<Asignacion>()

        val docs = coleccion.get().documents

        for (doc in docs) {
            val asignacion: Asignacion = doc.data()
            val esDeEsteHumano = asignacion.humanoId == humanoId

            if (esDeEsteHumano) {
                lista.add(asignacion)
            }
        }

        return lista
    }
    suspend fun marcarResuelta(humanoId: String, pruebaId: String) {
        val docs = coleccion.get().documents

        for (doc in docs) {
            val asignacion: Asignacion = doc.data()
            val mismoHumano = asignacion.humanoId == humanoId
            val mismaPrueba = asignacion.pruebaId == pruebaId

            if (mismoHumano && mismaPrueba && !asignacion.resuelta) {
                coleccion.document(doc.id).set(Asignacion(humanoId, pruebaId, true))
                return
            }
        }
    }

    // Asigna la prueba a cada humano de la lista. Si ya la tenía, no se repite.
    // Devuelve a cuántos humanos se les ha asignado de verdad.
    suspend fun asignarPrueba(humanosIds: List<String>, pruebaId: String): Int {
        val yaAsignados = ArrayList<String>()
        val docs = coleccion.get().documents

        for (doc in docs) {
            val asignacion: Asignacion = doc.data()
            if (asignacion.pruebaId == pruebaId) {
                yaAsignados.add(asignacion.humanoId)
            }
        }

        var nuevas = 0
        for (humanoId in humanosIds) {
            if (!yaAsignados.contains(humanoId)) {
                coleccion.add(Asignacion(humanoId, pruebaId, false))
                nuevas = nuevas + 1
            }
        }
        return nuevas
    }
}
