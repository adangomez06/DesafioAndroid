package com.cifpvg.desafio2.Navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.cifpvg.desafio2.Components.LayoutPrincipal
import com.cifpvg.desafio2.Screens.Dios.FormularioPrueba
import com.cifpvg.desafio2.Screens.Dios.PruebasDios
import com.cifpvg.desafio2.Session.PruebaSeleccionada

// Aquí van las pantallas del dios. Cada una es un composable con su ruta.
// Para añadir una nueva, copia una de las de abajo.
fun NavGraphBuilder.rutasDios(navController: NavHostController) {

    composable(Destinations.PRUEBAS_DIOS) {
        LayoutPrincipal(
            rutaActual = Destinations.PRUEBAS_DIOS,
            titulo = "Mis pruebas",
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            PruebasDios(
                onNueva = {
                    PruebaSeleccionada.prueba = null
                    navController.navigate(Destinations.FORMULARIO_PRUEBA)
                },
                onEditar = { prueba ->
                    PruebaSeleccionada.prueba = prueba
                    navController.navigate(Destinations.FORMULARIO_PRUEBA)
                }
            )
        }
    }

    composable(Destinations.FORMULARIO_PRUEBA) {
        LayoutPrincipal(
            rutaActual = Destinations.FORMULARIO_PRUEBA,
            titulo = "Prueba puntual",
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            FormularioPrueba(
                prueba = PruebaSeleccionada.prueba,
                onGuardado = { navController.popBackStack() },
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
