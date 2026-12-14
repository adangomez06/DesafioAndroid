package com.cifpvg.desafio2.Repositories

import com.cifpvg.desafio2.Models.Usuario
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore

class UsuarioRepository {
    private val collection = Firebase.firestore.collection("usuarios")

    suspend fun getUsuario(id: String): Result<Usuario> = runCatching {
        collection.document(id).get().data<Usuario>().copy(id = id)
    }

    suspend fun getUsuarioPorEmail(email: String): Result<Usuario?> = runCatching {
        collection.where { "email" equalTo email }.get().documents.firstOrNull()?.let {
            it.data<Usuario>().copy(id = it.id)
        }
    }

    suspend fun existeUsuario(id: String): Result<Boolean> = runCatching {
        collection.document(id).get().exists
    }

    suspend fun crearUsuario(usuario: Usuario): Result<String> = runCatching {
        val ref = collection.add(usuario)
        ref.id
    }

    suspend fun actualizarUsuario(usuario: Usuario): Result<Unit> = runCatching {
        collection.document(usuario.id).set(usuario)
    }

    suspend fun getHumanosDeDios(diosId: String): Result<List<Usuario>> = runCatching {
        collection.where { "diosProtectorId" equalTo diosId }.get().documents.map {
            it.data<Usuario>().copy(id = it.id)
        }
    }
}
