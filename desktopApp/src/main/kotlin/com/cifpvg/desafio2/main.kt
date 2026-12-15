package com.cifpvg.desafio2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

fun main() {
    iniciarFirebase()

    CoroutineScope(Dispatchers.IO).launch {
        runCatching { cargarDatosIniciales() }
            .onFailure { println("Error al cargar datos iniciales: ${it.message}") }
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Desafio2",
        ) {
            App()
        }
    }
}
