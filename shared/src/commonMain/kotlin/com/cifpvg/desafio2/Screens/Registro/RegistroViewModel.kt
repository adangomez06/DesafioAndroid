package com.cifpvg.desafio2.Screens.Registro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Atributos
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Seguridad.cifrar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegistroViewModel(
    private val repository: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _registroCompletado = MutableStateFlow(false)
    val registroCompletado = _registroCompletado.asStateFlow()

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
    fun registrar(nombre: String, email: String, contrasena: String) {
        validar(nombre, email, contrasena)?.let { _error.value = it; return }
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            repository.getUsuarioPorEmail(email.trim())
                .onSuccess { existente ->
                    if (existente != null) _error.value = "Ya existe un usuario con ese correo"
                    else crearHumano(nombre, email, contrasena)
                }
                .onFailure { _error.value = mensajeDeError(it) }
            _isLoading.value = false
        }
    }

    private suspend fun crearHumano(nombre: String, email: String, contrasena: String) {
        val humano = Usuario(
            nombre = nombre.trim(),
            email = email.trim(),
            contrasena = cifrar(contrasena, email), // el hash
            rol = "humano",
            diosProtectorId = arrayOf("zeus", "poseidon", "hades").random(),
            atributos = Atributos(
                sabiduria = (1..5).random(),
                nobleza = (1..5).random(),
                virtud = (1..5).random(),
                maldad = (1..5).random(),
                audacia = (1..5).random()
            )
        )
        repository.crearUsuario(humano)
            .onSuccess { _registroCompletado.value = true }
            .onFailure { _error.value = mensajeDeError(it) }
    }

    fun limpiarError() {
        _error.value = null
    }

    fun onNavegado() {
        _registroCompletado.value = false
    }
}