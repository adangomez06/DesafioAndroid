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
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.elige_una_opcion
import desafio2.shared.generated.resources.elige_una_valoracion
import desafio2.shared.generated.resources.escribe_una_respuesta
import desafio2.shared.generated.resources.no_se_ha_podido_guardar_resultado
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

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
        val pruebaActual = prueba
        if (humano == null || pruebaActual == null) {
            return
        }

        viewModelScope.launch {
            if (pruebaActual.subtipo == "libre" && respuesta == "") {
                error = getString(Res.string.escribe_una_respuesta)
                return@launch
            }
            if (pruebaActual.subtipo == "valoracion" && valoracion == 0) {
                error = getString(Res.string.elige_una_valoracion)
                return@launch
            }
            if (pruebaActual.subtipo == "eleccion" && opcion == -1) {
                error = getString(Res.string.elige_una_opcion)
                return@launch
            }

            cargando = true
            error = null

            try {
                val valorHumano = obtenerValorAtributo(humano.atributos, pruebaActual.atributoObjetivo)
                var aprobada = false

                if (pruebaActual.tipo == "puntual") {
                    aprobada = superarPruebaPuntual(valorHumano, pruebaActual.dificultad)
                }
                if (pruebaActual.subtipo == "libre") {
                    val config = repoConfig.getConfiguracion("general").getOrThrow()
                    aprobada = superarOraculoLibre(respuesta, pruebaActual.palabrasClave, config.porcentajePalabrasClave)
                }
                if (pruebaActual.subtipo == "valoracion") {
                    aprobada = superarOraculoValoracion(valoracion, valorHumano)
                }
                if (pruebaActual.subtipo == "eleccion") {
                    aprobada = superarOraculoEleccion(valorHumano, pruebaActual.valores[opcion])
                }

                // La marcamos como resuelta antes de guardar para que no se pueda repetir
                repoAsig.marcarResuelta(humano.id, pruebaActual.id)

                val humanoNuevo = repoResultados.registrarResultado(humano, pruebaActual, aprobada)
                if (humanoNuevo == null) {
                    error = getString(Res.string.no_se_ha_podido_guardar_resultado)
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
