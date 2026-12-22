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

// Lo que el dios escribe en el formulario
data class DatosOraculo(
    val subtipo: String,
    val titulo: String,
    val descripcion: String,
    val atributo: String,
    val palabrasClave: String,
    val opcion1: String,
    val valor1: String,
    val opcion2: String,
    val valor2: String,
    val destinoAcierto: String,
    val destinoFallo: String
)

class FormularioOraculoVM(
    private val repository: PruebaRepository = PruebaRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _guardado = MutableStateFlow(false)
    val guardado = _guardado.asStateFlow()

    // Convierte "a, b, c" en una lista sin los huecos vacíos
    private fun separarPalabras(texto: String): List<String> {
        val lista = ArrayList<String>()
        for (palabra in texto.split(",")) {
            if (palabra.isNotBlank()) {
                lista.add(palabra.trim())
            }
        }
        return lista
    }

    private fun validar(d: DatosOraculo): String? {
        if (d.titulo.isBlank() || d.descripcion.isBlank()) {
            return "El título y la pregunta son obligatorios"
        }

        val acierto = d.destinoAcierto.toIntOrNull()
        val fallo = d.destinoFallo.toIntOrNull()
        if (acierto == null || fallo == null || acierto < 0 || fallo < 0) {
            return "El destino debe ser un número igual o mayor que 0"
        }

        if (d.subtipo == "libre" && separarPalabras(d.palabrasClave).isEmpty()) {
            return "Escribe al menos una palabra clave"
        }

        if (d.subtipo == "eleccion") {
            if (d.opcion1.isBlank() || d.opcion2.isBlank()) {
                return "Escribe las dos opciones"
            }
            val valor1 = d.valor1.toIntOrNull()
            val valor2 = d.valor2.toIntOrNull()
            if (valor1 == null || valor2 == null || valor1 < 1 || valor1 > 5 || valor2 < 1 || valor2 > 5) {
                return "El valor de cada opción debe ser un número de 1 a 5"
            }
        }
        return null
    }

    // existente es null si se crea una prueba nueva, y la prueba si se está editando
    fun guardar(existente: Prueba?, d: DatosOraculo) {
        validar(d)?.let { _error.value = it; return }
        val dios = SessionManager.usuario ?: return

        var palabrasClave = emptyList<String>()
        var opciones = emptyList<String>()
        var valores = emptyList<Int>()

        if (d.subtipo == "libre") {
            palabrasClave = separarPalabras(d.palabrasClave)
        }
        if (d.subtipo == "eleccion") {
            opciones = listOf(d.opcion1.trim(), d.opcion2.trim())
            valores = listOf(d.valor1.toInt(), d.valor2.toInt())
        }

        // El atributo se guarda siempre, porque al resolver la prueba se lee del humano
        val prueba = Prueba(
            id = existente?.id ?: "",
            diosId = dios.id,
            titulo = d.titulo.trim(),
            descripcion = d.descripcion.trim(),
            tipo = "oraculo",
            atributoObjetivo = d.atributo,
            destinoAcierto = d.destinoAcierto.toInt(),
            destinoFallo = -d.destinoFallo.toInt(), // lo que pierde se guarda en negativo
            palabrasClave = palabrasClave,
            subtipo = d.subtipo,
            opciones = opciones,
            valores = valores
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
