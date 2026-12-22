package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Models.ResultadoPrueba
import com.cifpvg.desafio2.Repositories.ResultadoRepo
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.launch

class FallecidoVM : ViewModel() {
    private val repoResultados = ResultadoRepo()

    var cargando by mutableStateOf(true)
    var historial by mutableStateOf(listOf<ResultadoPrueba>())
    var superadas by mutableStateOf(0)
    var falladas by mutableStateOf(0)

    init {
        cargarHistorial()
    }
    fun cargarHistorial() {
        val humano = SessionManager.usuario
        if (humano == null) {
            cargando = false
            return
        }

        viewModelScope.launch {
            cargando = true
            val lista = repoResultados.getHistorialDeHumano(humano.id)

            var contSuperadas = 0
            var contFalladas = 0
            for (resultado in lista) {
                if (resultado.superada) {
                    contSuperadas = contSuperadas + 1
                } else {
                    contFalladas = contFalladas + 1
                }
            }

            historial = lista
            superadas = contSuperadas
            falladas = contFalladas
            cargando = false
        }
    }
}