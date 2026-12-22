package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cifpvg.desafio2.Components.mensajeDeError
import com.cifpvg.desafio2.Repositories.ConfiguracionRepository
import kotlinx.coroutines.launch

class CaracteristicasHumanoVM : ViewModel() {
    private val repoConfig = ConfiguracionRepository()

    var minimo by mutableStateOf(50)
    var error by mutableStateOf<String?>(null)

    init {
        cargarMinimo()
    }

    fun cargarMinimo() {
        viewModelScope.launch {
            try {
                val config = repoConfig.getConfiguracion("general").getOrThrow()
                minimo = config.destinoMinimoEliseo
            } catch (e: Exception) {
                error = mensajeDeError(e)
            }
        }
    }
}