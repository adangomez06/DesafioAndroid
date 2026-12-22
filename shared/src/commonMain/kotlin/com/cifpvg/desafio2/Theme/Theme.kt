package com.cifpvg.desafio2.Theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = AzulMarino,
    secondary = Dorado,
    background = FondoClaro,
    surface = FondoClaro,
    onPrimary = TextoClaro,
    onSecondary = TextoOscuro,
    onBackground = TextoOscuro,
    onSurface = TextoOscuro
)

private val EsquemaOscuro = darkColorScheme(
    primary = Dorado,
    secondary = DoradoClaro,
    background = FondoOscuro,
    surface = FondoOscuro,
    onPrimary = TextoOscuro,
    onSecondary = TextoOscuro,
    onBackground = TextoClaro,
    onSurface = TextoClaro
)

@Composable
fun OlimpoTheme(content: @Composable () -> Unit) {
    val esquema = if (isSystemInDarkTheme()) EsquemaOscuro else EsquemaClaro
    MaterialTheme(
        colorScheme = esquema,
        content = content
    )
}
