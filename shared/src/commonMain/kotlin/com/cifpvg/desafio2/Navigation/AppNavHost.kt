package com.cifpvg.desafio2.Navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Destinations.LOGIN) {
        composable(Destinations.LOGIN) {
            Text("Login")
        }
        composable(Destinations.REGISTRO) {
            Text("Registro")
        }
        composable(Destinations.HOME) {
            Text("Home")
        }
    }
}
