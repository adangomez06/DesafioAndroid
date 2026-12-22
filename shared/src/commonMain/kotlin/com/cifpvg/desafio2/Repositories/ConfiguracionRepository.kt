package com.cifpvg.desafio2.Repositories

import com.cifpvg.desafio2.Models.Configuracion
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore

class ConfiguracionRepository {
    private val collection = Firebase.firestore.collection("configuracion")

    suspend fun getConfiguracion(id: String): Result<Configuracion> = runCatching {
        collection.document(id).get().data<Configuracion>()
    }

    suspend fun existeConfiguracion(id: String): Result<Boolean> = runCatching {
        collection.document(id).get().exists
    }

    suspend fun guardarConfiguracion(id: String, configuracion: Configuracion): Result<Unit> = runCatching {
        collection.document(id).set(configuracion)
    }
}
