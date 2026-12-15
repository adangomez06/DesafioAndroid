package com.cifpvg.desafio2.Navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cifpvg.desafio2.Components.LayoutPrincipal
import com.cifpvg.desafio2.Screens.Login.LoginScreen
import com.cifpvg.desafio2.Screens.Perfil.PerfilScreen
import com.cifpvg.desafio2.Screens.Registro.RegistroScreen
import com.cifpvg.desafio2.Session.SessionManager

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Destinations.LOGIN) {

        composable(Destinations.LOGIN) {
            LoginScreen(
                onLogin = { rol ->
                    navController.navigate(
                        when (rol) {
                            "dios" -> Destinations.HOME_DIOS
                            else -> Destinations.HOME
                        }
                    ) {
                        popUpTo(Destinations.LOGIN) { inclusive = true }
                    }
                },
                onIrARegistro = { navController.navigate(Destinations.REGISTRO) }
            )
        }

        composable(Destinations.REGISTRO) {
            RegistroScreen(
                onRegistrado = { navController.popBackStack() },
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Destinations.HOME) {
            LayoutPrincipal(
                rutaActual = Destinations.HOME,
                titulo = "Inicio",
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                Text("Home humano: ${SessionManager.usuario?.nombre}")
            }
        }

        composable(Destinations.HOME_DIOS) {
            LayoutPrincipal(
                rutaActual = Destinations.HOME_DIOS,
                titulo = "Inicio",
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                Text("Home dios: ${SessionManager.usuario?.nombre}")
            }
        }

        composable(Destinations.PERFIL) {
            LayoutPrincipal(
                rutaActual = Destinations.PERFIL,
                titulo = "Perfil",
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                PerfilScreen()
            }
        }
    }
}

private fun NavHostController.irA(ruta: String) {
    val inicio = if (SessionManager.esDios) Destinations.HOME_DIOS else Destinations.HOME
    navigate(ruta) {
        popUpTo(inicio)
        launchSingleTop = true
    }
}

private fun NavHostController.cerrarSesion() {
    SessionManager.cerrar()
    navigate(Destinations.LOGIN) {
        popUpTo(0) { inclusive = true }
    }
}