package com.cifpvg.desafio2.Screens.Dios

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Models.Prueba
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.AsignacionRepo
import com.cifpvg.desafio2.Repositories.PruebaRepository
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.elige_al_menos_un_humano
import desafio2.shared.generated.resources.elige_una_prueba
import desafio2.shared.generated.resources.los_demas_ya_la_tenian
import desafio2.shared.generated.resources.prueba_asignada_a_humanos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

class AsignarPruebasVM(
    private val repoPruebas: PruebaRepository = PruebaRepository(),
    private val repoUsuarios: UsuarioRepository = UsuarioRepository(),
    private val repoAsignaciones: AsignacionRepo = AsignacionRepo()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje = _mensaje.asStateFlow()

    private val _pruebas = MutableStateFlow<List<Prueba>>(emptyList())
    val pruebas = _pruebas.asStateFlow()

    private val _humanos = MutableStateFlow<List<Usuario>>(emptyList())
    val humanos = _humanos.asStateFlow()

    private val _pruebaElegida = MutableStateFlow<Prueba?>(null)
    val pruebaElegida = _pruebaElegida.asStateFlow()

    // Ids de los humanos marcados
    private val _seleccionados = MutableStateFlow<Set<String>>(emptySet())
    val seleccionados = _seleccionados.asStateFlow()

    fun cargar() {
        val dios = SessionManager.usuario ?: return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            repoPruebas.getPruebasDeDios(dios.id)
                .onSuccess { _pruebas.value = it }
                .onFailure { _error.value = mensajeDeError(it) }
            repoUsuarios.getHumanosDeDios(dios.id)
                .onSuccess { lista ->
                    // Solo los humanos que siguen vivos
                    _humanos.value = lista.filter { it.rol == "humano" && it.estaVivo && !it.fallecido }
                }
                .onFailure { _error.value = mensajeDeError(it) }
            _isLoading.value = false
        }
    }

    fun elegirPrueba(prueba: Prueba) {
        _pruebaElegida.value = prueba
        _error.value = null
        _mensaje.value = null
    }

    // Marca el humano si no estaba marcado, y lo desmarca si lo estaba
    fun marcar(humanoId: String) {
        if (_seleccionados.value.contains(humanoId)) {
            _seleccionados.value = _seleccionados.value - humanoId
        } else {
            _seleccionados.value = _seleccionados.value + humanoId
        }
        _error.value = null
        _mensaje.value = null
    }

    fun marcarTodos() {
        _seleccionados.value = _humanos.value.map { it.id }.toSet()
        _error.value = null
        _mensaje.value = null
    }

    fun quitarTodos() {
        _seleccionados.value = emptySet()
    }

    fun asignar() {
        val prueba = _pruebaElegida.value
        val marcados = _seleccionados.value
        viewModelScope.launch {
            if (prueba == null) {
                _error.value = getString(Res.string.elige_una_prueba)
                return@launch
            }
            if (marcados.isEmpty()) {
                _error.value = getString(Res.string.elige_al_menos_un_humano)
                return@launch
            }

            _isLoading.value = true
            _error.value = null
            try {
                val nuevas = repoAsignaciones.asignarPrueba(marcados.toList(), prueba.id)
                var texto = getString(Res.string.prueba_asignada_a_humanos, nuevas)
                if (nuevas < marcados.size) {
                    texto = texto + ". " + getString(Res.string.los_demas_ya_la_tenian)
                }
                _mensaje.value = texto
                _seleccionados.value = emptySet()
            } catch (e: Exception) {
                _error.value = mensajeDeError(e)
            }
            _isLoading.value = false
        }
    }
}
