package com.cifpvg.desafio2.Screens.Dios

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Atributos
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Seguridad.cifrar
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CrearHumanoVM(
    private val repository: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _creado = MutableStateFlow(false)
    val creado = _creado.asStateFlow()

    // Los nombres que proponen los dioses
    private val nombres = listOf(
        "Ivanukis", "Giovannyakas", "Ismaelakos", "Danielokis", "Gabrielakas",
        "Jorgepoulus", "Adanakas", "Alvarinides", "JuanCaravantekadis",
        "JuanMariakhalates", "Borjadopulos", "Davidakas", "Gregorykidis"
    )

    fun nombreAleatorio(): String {
        return nombres.random()
    }

    private fun validar(nombre: String, email: String, contrasena: String): String? {
        if (nombre.isBlank() || email.isBlank() || contrasena.isBlank()) {
            return "Todos los campos son obligatorios"
        }
        if (!email.trim().matches(Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))) {
            return "El correo no es válido"
        }
        if (contrasena.length < 6) {
            return "La contraseña debe tener al menos 6 caracteres"
        }
        return null
    }

    fun crear(nombre: String, email: String, contrasena: String) {
        validar(nombre, email, contrasena)?.let { _error.value = it; return }
        val dios = SessionManager.usuario ?: return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            repository.getUsuarioPorEmail(email.trim())
                .onSuccess { existente ->
                    if (existente != null) _error.value = "Ya existe un usuario con ese correo"
                    else guardarHumano(dios.id, nombre, email, contrasena)
                }
                .onFailure { _error.value = mensajeDeError(it) }
            _isLoading.value = false
        }
    }

    // El humano queda bajo la protección del dios que lo crea, y ya está verificado
    private suspend fun guardarHumano(diosId: String, nombre: String, email: String, contrasena: String) {
        val humano = Usuario(
            nombre = nombre.trim(),
            email = email.trim(),
            contrasena = cifrar(contrasena, email),
            rol = "humano",
            diosProtectorId = diosId,
            atributos = Atributos(
                sabiduria = (1..5).random(),
                nobleza = (1..5).random(),
                virtud = (1..5).random(),
                maldad = (1..5).random(),
                audacia = (1..5).random()
            ),
            verificado = true
        )
        repository.crearUsuario(humano)
            .onSuccess { _creado.value = true }
            .onFailure { _error.value = mensajeDeError(it) }
    }

    fun limpiarError() {
        _error.value = null
    }

    fun confirmarCreado() {
        _creado.value = false
    }
}
