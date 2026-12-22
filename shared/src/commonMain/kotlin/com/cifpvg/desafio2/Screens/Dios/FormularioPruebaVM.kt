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

class FormularioPruebaVM(
    private val repository: PruebaRepository = PruebaRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _guardado = MutableStateFlow(false)
    val guardado = _guardado.asStateFlow()

    private fun validar(
        titulo: String,
        descripcion: String,
        dificultad: String,
        destinoAcierto: String,
        destinoFallo: String
    ): String? {
        if (titulo.isBlank() || descripcion.isBlank()) {
            return "El título y la descripción son obligatorios"
        }
        val dif = dificultad.toIntOrNull()
        if (dif == null || dif < 1 || dif > 100) {
            return "La dificultad debe ser un número entre 1 y 100"
        }
        val acierto = destinoAcierto.toIntOrNull()
        val fallo = destinoFallo.toIntOrNull()
        if (acierto == null || fallo == null || acierto < 0 || fallo < 0) {
            return "El destino debe ser un número igual o mayor que 0"
        }
        return null
    }

    // existente es null si se crea una prueba nueva, y la prueba si se está editando
    fun guardar(
        existente: Prueba?,
        titulo: String,
        descripcion: String,
        atributo: String,
        dificultad: String,
        destinoAcierto: String,
        destinoFallo: String
    ) {
        validar(titulo, descripcion, dificultad, destinoAcierto, destinoFallo)
            ?.let { _error.value = it; return }
        val dios = SessionManager.usuario ?: return

        val dif = dificultad.toInt()
        val acierto = destinoAcierto.toInt()
        val fallo = destinoFallo.toInt()

        // Si se edita mantiene el id, y si es nueva el id va vacío
        val prueba = Prueba(
            id = existente?.id ?: "",
            diosId = dios.id,
            titulo = titulo.trim(),
            descripcion = descripcion.trim(),
            tipo = "puntual",
            atributoObjetivo = atributo,
            dificultad = dif,
            destinoAcierto = acierto,
            destinoFallo = -fallo // lo que pierde se guarda en negativo
        )

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            if (existente == null) {
                repository.crearPrueba(prueba)
                    .onSuccess { _guardado.value = true }
                    .onFailure { _error.value = mensajeDeError(it) }
            } else {
                repository.actualizarPrueba(prueba)
                    .onSuccess { _guardado.value = true }
                    .onFailure { _error.value = mensajeDeError(it) }
            }
            _isLoading.value = false
        }
    }

    fun limpiarError() {
        _error.value = null
    }

    fun onNavegado() {
        _guardado.value = false
    }
}
