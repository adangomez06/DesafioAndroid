package com.cifpvg.desafio2

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.cifpvg.desafio2.Navigation.AppNavHost
import com.cifpvg.desafio2.Theme.OlimpoTheme

@Composable
@Preview
fun App() {
    OlimpoTheme {
        AppNavHost()
    }
}
