package com.cifpvg.desafio2.Screens.Registro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Atributos
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Seguridad.cifrar
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.contrasena_minimo_6
import desafio2.shared.generated.resources.correo_no_valido
import desafio2.shared.generated.resources.todos_los_campos_obligatorios
import desafio2.shared.generated.resources.ya_existe_usuario_correo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

class RegistroViewModel(
    private val repository: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _registroCompletado = MutableStateFlow(false)
    val registroCompletado = _registroCompletado.asStateFlow()

    private suspend fun validar(nombre: String, email: String, contrasena: String): String? {

        if (nombre.isBlank() || email.isBlank() || contrasena.isBlank()) {
            return getString(Res.string.todos_los_campos_obligatorios)
        }
        if (!email.trim().matches(Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))) {
            return getString(Res.string.correo_no_valido)
        }
        if (contrasena.length < 6) {
            return getString(Res.string.contrasena_minimo_6)
        }
        return null
    }
    fun registrar(nombre: String, email: String, contrasena: String) {
        viewModelScope.launch {
            validar(nombre, email, contrasena)?.let { _error.value = it; return@launch }
            _isLoading.value = true
            _error.value = null
            repository.getUsuarioPorEmail(email.trim())
                .onSuccess { existente ->
                    if (existente != null) _error.value = getString(Res.string.ya_existe_usuario_correo)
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
