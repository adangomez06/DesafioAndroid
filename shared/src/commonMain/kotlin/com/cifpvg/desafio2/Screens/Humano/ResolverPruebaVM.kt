package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Algoritmos.afinidad.obtenerValorAtributo
import com.cifpvg.desafio2.Algoritmos.PruebaPuntual.superarPruebaPuntual
import com.cifpvg.desafio2.Algoritmos.OraculoLibre.superarOraculoLibre
import com.cifpvg.desafio2.Algoritmos.OraculoValoracion.superarOraculoValoracion
import com.cifpvg.desafio2.Algoritmos.OraculoEleccion.superarOraculoEleccion
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Repositories.AsignacionRepo
import com.cifpvg.desafio2.Repositories.ConfiguracionRepository
import com.cifpvg.desafio2.Repositories.ResultadoRepo
import com.cifpvg.desafio2.Session.PruebaSeleccionada
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.launch

class ResolverPruebaVM : ViewModel() {
    private val repoResultados = ResultadoRepo()
    private val repoAsig = AsignacionRepo()
    private val repoConfig = ConfiguracionRepository()

    val prueba = PruebaSeleccionada.prueba

    // Lo que contesta el humano
    var respuesta by mutableStateOf("")
    var valoracion by mutableStateOf(0)
    var opcion by mutableStateOf(-1)

    var cargando by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    // Resultado (null hasta que responde)
    var superada by mutableStateOf<Boolean?>(null)
    var destinoObtenido by mutableStateOf(0)

    fun resolver() {
        val humano = SessionManager.usuario
        if (humano == null || prueba == null) {
            return
        }

        if (prueba.subtipo == "libre" && respuesta == "") {
            error = "Escribe una respuesta"
            return
        }
        if (prueba.subtipo == "valoracion" && valoracion == 0) {
            error = "Elige una valoración"
            return
        }
        if (prueba.subtipo == "eleccion" && opcion == -1) {
            error = "Elige una opción"
            return
        }

        viewModelScope.launch {
            cargando = true
            error = null

            try {
                val valorHumano = obtenerValorAtributo(humano.atributos, prueba.atributoObjetivo)
                var aprobada = false

                if (prueba.tipo == "puntual") {
                    aprobada = superarPruebaPuntual(valorHumano, prueba.dificultad)
                }
                if (prueba.subtipo == "libre") {
                    val config = repoConfig.getConfiguracion("general").getOrThrow()
                    aprobada = superarOraculoLibre(respuesta, prueba.palabrasClave, config.porcentajePalabrasClave)
                }
                if (prueba.subtipo == "valoracion") {
                    aprobada = superarOraculoValoracion(valoracion, valorHumano)
                }
                if (prueba.subtipo == "eleccion") {
                    aprobada = superarOraculoEleccion(valorHumano, prueba.valores[opcion])
                }

                // La marcamos como resuelta antes de guardar para que no se pueda repetir
                repoAsig.marcarResuelta(humano.id, prueba.id)

                val humanoNuevo = repoResultados.registrarResultado(humano, prueba, aprobada)
                if (humanoNuevo == null) {
                    error = "No se ha podido guardar el resultado"
                } else {
                    SessionManager.iniciar(humanoNuevo)
                    destinoObtenido = humanoNuevo.destino - humano.destino
                    superada = aprobada
                }
            } catch (e: Exception) {
                error = mensajeDeError(e)
            }

            cargando = false
        }
    }
}