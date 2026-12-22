package com.cifpvg.desafio2.Repositories

import com.cifpvg.desafio2.Models.Prueba
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore

class PruebaRepository {
    private val collection = Firebase.firestore.collection("pruebas")

    suspend fun getPrueba(id: String): Result<Prueba> = runCatching {
        collection.document(id).get().data<Prueba>().copy(id = id)
    }

    suspend fun crearPrueba(prueba: Prueba): Result<String> = runCatching {
        val ref = collection.add(prueba)
        ref.id
    }

    suspend fun actualizarPrueba(prueba: Prueba): Result<Unit> = runCatching {
        collection.document(prueba.id).set(prueba)
    }

    suspend fun getPruebasDeDios(diosId: String): Result<List<Prueba>> = runCatching {
        collection.where { "diosId" equalTo diosId }.get().documents.map {
            it.data<Prueba>().copy(id = it.id)
        }
    }
}
