package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Session.SessionManager

@Composable
fun Fallecido(
    onCerrarSesion: () -> Unit,
    vm: FallecidoVM = viewModel { FallecidoVM() }
) {
    val usuario = SessionManager.usuario

    // Dónde ha acabado
    var lugar = "todavía sin decidir"
    if (usuario?.destinoFinal == "eliseos") {
        lugar = "los Campos Elíseos"
    } else if (usuario?.destinoFinal == "tartaro") {
        lugar = "el Tártaro"
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Has fallecido", style = MaterialTheme.typography.headlineMedium)
        }
        item {
            Text("${usuario?.nombre}, tu alma ha acabado en $lugar")
        }
        item {
            Text("Destino final: ${usuario?.destino}")
        }
        item {
            Text("Resumen de tu vida", style = MaterialTheme.typography.titleLarge)
        }

        if (vm.cargando) {
            item {
                CircularProgressIndicator()
            }
        } else {
            item {
                Text("Pruebas superadas: ${vm.superadas}")
            }
            item {
                Text("Pruebas falladas: ${vm.falladas}")
            }
            items(vm.historial) { resultado ->
                var estado = "fallada"
                if (resultado.superada) {
                    estado = "superada"
                }
                Text("${resultado.tituloPrueba}: $estado (${resultado.destinoObtenido})")
            }
        }

        item {
            Button(onClick = onCerrarSesion) {
                Text("Cerrar sesión")
            }
        }
    }
}