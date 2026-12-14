package com.cifpvg.desafio2.Navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cifpvg.desafio2.Screens.Registro.RegistroScreen
import androidx.compose.material3.Button
@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Destinations.LOGIN) {
        composable(Destinations.LOGIN) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Login")
                Button(onClick = { navController.navigate(Destinations.REGISTRO) }) {
                    Text("Ir a registro")
                }
            }
        }

        composable(Destinations.REGISTRO) {
            RegistroScreen(
                onRegistrado = { navController.popBackStack() },
                onVolver = { navController.popBackStack() }
            )
        }
        composable(Destinations.HOME) {
            Text("Home")
        }
    }
}


