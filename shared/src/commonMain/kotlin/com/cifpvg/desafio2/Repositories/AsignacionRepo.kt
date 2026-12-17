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
}