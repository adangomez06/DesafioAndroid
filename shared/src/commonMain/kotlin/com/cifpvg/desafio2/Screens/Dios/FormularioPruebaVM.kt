package com.cifpvg.desafio2.Screens.Dios

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Prueba
import com.cifpvg.desafio2.Repositories.PruebaRepository
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.destino_mayor_o_igual_0
import desafio2.shared.generated.resources.dificultad_entre_1_100
import desafio2.shared.generated.resources.titulo_descripcion_obligatorios
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

class FormularioPruebaVM(
    private val repository: PruebaRepository = PruebaRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _guardado = MutableStateFlow(false)
    val guardado = _guardado.asStateFlow()

    private suspend fun validar(
        titulo: String,
        descripcion: String,
        dificultad: String,
        destinoAcierto: String,
        destinoFallo: String
    ): String? {
        if (titulo.isBlank() || descripcion.isBlank()) {
            return getString(Res.string.titulo_descripcion_obligatorios)
        }
        val dif = dificultad.toIntOrNull()
        if (dif == null || dif < 1 || dif > 100) {
            return getString(Res.string.dificultad_entre_1_100)
        }
        val acierto = destinoAcierto.toIntOrNull()
        val fallo = destinoFallo.toIntOrNull()
        if (acierto == null || fallo == null || acierto < 0 || fallo < 0) {
            return getString(Res.string.destino_mayor_o_igual_0)
        }
        return null
    }

    // existente es null si se crea una prueba nueva, y la prueba si se estǭ editando
    fun guardar(
        existente: Prueba?,
        titulo: String,
        descripcion: String,
        atributo: String,
        dificultad: String,
        destinoAcierto: String,
        destinoFallo: String
    ) {
        val dios = SessionManager.usuario ?: return

        viewModelScope.launch {
            validar(titulo, descripcion, dificultad, destinoAcierto, destinoFallo)
                ?.let { _error.value = it; return@launch }

            val dif = dificultad.toInt()
            val acierto = destinoAcierto.toInt()
            val fallo = destinoFallo.toInt()

            // Si se edita mantiene el id, y si es nueva el id va vac��o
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
