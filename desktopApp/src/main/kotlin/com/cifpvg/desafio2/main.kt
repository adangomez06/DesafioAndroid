package com.cifpvg.desafio2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Desafio2",
    ) {
        App()
    }
}
