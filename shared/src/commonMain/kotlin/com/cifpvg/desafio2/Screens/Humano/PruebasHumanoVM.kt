package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Prueba
import com.cifpvg.desafio2.Repositories.AsignacionRepo
import com.cifpvg.desafio2.Repositories.PruebaRepository
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.launch

class PruebasHumanoVM(
    private val repoAsig: AsignacionRepo = AsignacionRepo(),
    private val repoPruebas: PruebaRepository = PruebaRepository()
) : ViewModel() {

    var cargando by mutableStateOf(true)
    var error by mutableStateOf<String?>(null)
    var pendientes by mutableStateOf(listOf<Prueba>())
    var resueltas by mutableStateOf(listOf<Prueba>())

    init {
        cargarPruebas()
    }

    fun cargarPruebas() {
        val humano = SessionManager.usuario
        if (humano == null) {
            cargando = false
            return
        }

        viewModelScope.launch {
            cargando = true
            error = null

            try {
                val asignaciones = repoAsig.getAsignaciones(humano.id)
                val listaPendientes = ArrayList<Prueba>()
                val listaResueltas = ArrayList<Prueba>()

                for (asig in asignaciones) {
                    val prueba = repoPruebas.getPrueba(asig.pruebaId).getOrNull()

                    if (prueba != null) {
                        if (asig.resuelta) {
                            listaResueltas.add(prueba)
                        } else {
                            listaPendientes.add(prueba)
                        }
                    }
                }

                pendientes = listaPendientes
                resueltas = listaResueltas
            } catch (e: Exception) {
                error = mensajeDeError(e)
            }

            cargando = false
        }
    }
}