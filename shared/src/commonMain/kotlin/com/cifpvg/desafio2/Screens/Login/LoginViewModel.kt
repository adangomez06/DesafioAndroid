package com.cifpvg.desafio2.Screens.Login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Seguridad.cifrar
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.correo_o_contrasena_incorrectos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

class LoginViewModel(
    private val repository: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _usuarioLogueado = MutableStateFlow<Usuario?>(null)
    val usuarioLogueado = _usuarioLogueado.asStateFlow()

    fun login(email: String, contrasena: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            repository.getUsuarioPorEmail(email)
                .onSuccess { usuario ->
                    if (usuario == null || usuario.contrasena != cifrar(contrasena, email)) { // cifra y compara con el hash
                        _error.value = getString(Res.string.correo_o_contrasena_incorrectos)
                    } else {
                        SessionManager.iniciar(usuario)
                        _usuarioLogueado.value = usuario
                    }
                }
                .onFailure { _error.value = mensajeDeError(it) }
            _isLoading.value = false
        }
    }
}
