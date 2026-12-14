package com.cifpvg.desafio2.Session

import com.cifpvg.desafio2.Models.Usuario

object SessionManager {

    var usuario: Usuario? = null
        private set

    val esDios: Boolean
        get() = usuario?.rol == "dios"

    fun iniciar(nuevo: Usuario) {
        usuario = nuevo
    }

    fun cerrar() {
        usuario = null
    }
}