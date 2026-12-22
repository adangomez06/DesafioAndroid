package com.cifpvg.desafio2.Screens.Dios

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Prueba
import com.cifpvg.desafio2.Repositories.PruebaRepository
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PruebasDiosVM(
    private val repository: PruebaRepository = PruebaRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _pruebas = MutableStateFlow<List<Prueba>>(emptyList())
    val pruebas = _pruebas.asStateFlow()

    fun cargarPruebas() {
        val dios = SessionManager.usuario ?: return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            repository.getPruebasDeDios(dios.id)
                .onSuccess { _pruebas.value = it }
                .onFailure { _error.value = mensajeDeError(it) }
            _isLoading.value = false
        }
    }
}
