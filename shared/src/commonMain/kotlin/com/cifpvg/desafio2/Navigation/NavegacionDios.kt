package com.cifpvg.desafio2.Navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.cifpvg.desafio2.Components.LayoutPrincipal
import com.cifpvg.desafio2.Screens.Dios.AsignarPruebas
import com.cifpvg.desafio2.Screens.Dios.CrearHumano
import com.cifpvg.desafio2.Screens.Dios.FormularioOraculo
import com.cifpvg.desafio2.Screens.Dios.FormularioPrueba
import com.cifpvg.desafio2.Screens.Dios.PruebasDios
import com.cifpvg.desafio2.Session.PruebaSeleccionada
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.asignar_pruebas
import desafio2.shared.generated.resources.crear_humanos
import desafio2.shared.generated.resources.mis_pruebas
import desafio2.shared.generated.resources.prueba_de_oraculo
import desafio2.shared.generated.resources.prueba_puntual
import org.jetbrains.compose.resources.stringResource

// Aqu�� van las pantallas del dios. Cada una es un composable con su ruta.
// Para a��adir una nueva, copia una de las de abajo.
fun NavGraphBuilder.rutasDios(navController: NavHostController) {

    composable(Destinations.PRUEBAS_DIOS) {
        LayoutPrincipal(
            rutaActual = Destinations.PRUEBAS_DIOS,
            titulo = stringResource(Res.string.mis_pruebas),
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            PruebasDios(
                onNuevaPuntual = {
                    PruebaSeleccionada.prueba = null
                    navController.navigate(Destinations.FORMULARIO_PRUEBA)
                },
                onNuevaOraculo = {
                    PruebaSeleccionada.prueba = null
                    navController.navigate(Destinations.FORMULARIO_ORACULO)
                },
                onEditar = { prueba ->
                    PruebaSeleccionada.prueba = prueba
                    if (prueba.tipo == "oraculo") {
                        navController.navigate(Destinations.FORMULARIO_ORACULO)
                    } else {
                        navController.navigate(Destinations.FORMULARIO_PRUEBA)
                    }
                }
            )
        }
    }

    composable(Destinations.FORMULARIO_PRUEBA) {
        LayoutPrincipal(
            rutaActual = Destinations.FORMULARIO_PRUEBA,
            titulo = stringResource(Res.string.prueba_puntual),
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

    composable(Destinations.FORMULARIO_ORACULO) {
        LayoutPrincipal(
            rutaActual = Destinations.FORMULARIO_ORACULO,
            titulo = stringResource(Res.string.prueba_de_oraculo),
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            FormularioOraculo(
                prueba = PruebaSeleccionada.prueba,
                onGuardado = { navController.popBackStack() },
                onVolver = { navController.popBackStack() }
            )
        }
    }

    composable(Destinations.CREAR_HUMANO) {
        LayoutPrincipal(
            rutaActual = Destinations.CREAR_HUMANO,
            titulo = stringResource(Res.string.crear_humanos),
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            CrearHumano()
        }
    }

    composable(Destinations.ASIGNAR_PRUEBAS) {
        LayoutPrincipal(
            rutaActual = Destinations.ASIGNAR_PRUEBAS,
            titulo = stringResource(Res.string.asignar_pruebas),
            onNavegar = { navController.irA(it) },
            onCerrarSesion = { navController.cerrarSesion() }
        ) {
            AsignarPruebas()
        }
    }
}
