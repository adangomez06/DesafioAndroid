package com.cifpvg.desafio2.Navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cifpvg.desafio2.Components.LayoutPrincipal
import com.cifpvg.desafio2.Screens.Humano.CaracteristicasHumano
import com.cifpvg.desafio2.Screens.Login.LoginScreen
import com.cifpvg.desafio2.Screens.Perfil.PerfilScreen
import com.cifpvg.desafio2.Screens.Registro.RegistroScreen
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.home_dios
import desafio2.shared.generated.resources.home_humano
import desafio2.shared.generated.resources.inicio
import desafio2.shared.generated.resources.perfil
import org.jetbrains.compose.resources.stringResource
import com.cifpvg.desafio2.Screens.Dios.InicioDios
import com.cifpvg.desafio2.Screens.Humano.InicioHumano
import com.cifpvg.desafio2.Screens.Humano.PruebasHumano
import com.cifpvg.desafio2.Screens.Humano.ResolverPrueba
import com.cifpvg.desafio2.Session.PruebaSeleccionada
import com.cifpvg.desafio2.Screens.Humano.Fallecido
import desafio2.shared.generated.resources.mis_caracteristicas
import desafio2.shared.generated.resources.mis_pruebas
import desafio2.shared.generated.resources.resolver_prueba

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
                            else -> if (SessionManager.usuario?.fallecido == true) Destinations.FALLECIDO else Destinations.HOME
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
                titulo = stringResource(Res.string.inicio),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                InicioHumano(
                    onVerPruebas = { navController.navigate(Destinations.PRUEBAS) },
                    onVerCaracteristicas = { navController.navigate(Destinations.CARACTERISTICAS) }
                )
            }
        }

        composable(Destinations.HOME_DIOS) {
            LayoutPrincipal(
                rutaActual = Destinations.HOME_DIOS,
                titulo = stringResource(Res.string.inicio),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                InicioDios(onIr = { navController.navigate(it) })
            }
        }

        rutasDios(navController)

        composable(Destinations.PERFIL) {
            LayoutPrincipal(
                rutaActual = Destinations.PERFIL,
                titulo = stringResource(Res.string.perfil),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                PerfilScreen()
            }
        }

        composable(Destinations.PRUEBAS) {
            LayoutPrincipal(
                rutaActual = Destinations.PRUEBAS,
                titulo = stringResource(Res.string.mis_pruebas),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                PruebasHumano(
                    onResolver = { prueba ->
                        PruebaSeleccionada.prueba = prueba
                        navController.navigate(Destinations.RESOLVER)
                    }
                )
            }
        }

        composable(Destinations.RESOLVER) {
            LayoutPrincipal(
                rutaActual = Destinations.RESOLVER,
                titulo = stringResource(Res.string.resolver_prueba),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                ResolverPrueba(
                    onVolver = {
                        navController.navigate(Destinations.PRUEBAS) {
                            popUpTo(Destinations.HOME)
                        }
                    }
                )
            }
        }

        composable(Destinations.CARACTERISTICAS) {
            LayoutPrincipal(
                rutaActual = Destinations.CARACTERISTICAS,
                titulo = stringResource(Res.string.mis_caracteristicas),
                onNavegar = { navController.irA(it) },
                onCerrarSesion = { navController.cerrarSesion() }
            ) {
                CaracteristicasHumano()
            }
        }

        composable(Destinations.FALLECIDO) {
            Fallecido(onCerrarSesion = { navController.cerrarSesion() })
        }
    }
}

internal fun NavHostController.irA(ruta: String) {
    val inicio = if (SessionManager.esDios) Destinations.HOME_DIOS else Destinations.HOME
    navigate(ruta) {
        popUpTo(inicio)
        launchSingleTop = true
    }
}

internal fun NavHostController.cerrarSesion() {
    SessionManager.cerrar()
    navigate(Destinations.LOGIN) {
        popUpTo(0) { inclusive = true }
    }
}
