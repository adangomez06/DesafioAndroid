package com.cifpvg.desafio2.Screens.Humano

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Repositories.AsignacionRepo
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InicioHumanoVM(
    private val repo: AsignacionRepo = AsignacionRepo()
) : ViewModel() {

    private val _cargando = MutableStateFlow(true)
    val cargando = _cargando.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _pendientes = MutableStateFlow(0)
    val pendientes = _pendientes.asStateFlow()

    init {
        cargarPendientes()
    }

    fun cargarPendientes() {
        val humano = SessionManager.usuario
        if (humano == null) {
            _cargando.value = false
            return
        }

        viewModelScope.launch {
            _cargando.value = true
            _error.value = null

            try {
                val asignaciones = repo.getAsignaciones(humano.id)
                var total = 0
                for (asig in asignaciones) {
                    if (!asig.resuelta) {
                        total += 1
                    }
                }
                _pendientes.value = total
            } catch (e: Exception) {
                _error.value = mensajeDeError(e)
            }

            _cargando.value = false
        }
    }
}