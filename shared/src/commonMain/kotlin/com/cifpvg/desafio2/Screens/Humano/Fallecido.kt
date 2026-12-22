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
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.alma_acabado_en
import desafio2.shared.generated.resources.cerrar_sesion
import desafio2.shared.generated.resources.destino_final_valor
import desafio2.shared.generated.resources.el_tartaro
import desafio2.shared.generated.resources.fallada
import desafio2.shared.generated.resources.has_fallecido
import desafio2.shared.generated.resources.los_campos_eliseos
import desafio2.shared.generated.resources.pruebas_falladas
import desafio2.shared.generated.resources.pruebas_superadas
import desafio2.shared.generated.resources.resumen_de_tu_vida
import desafio2.shared.generated.resources.resultado_prueba
import desafio2.shared.generated.resources.superada
import desafio2.shared.generated.resources.todavia_sin_decidir
import org.jetbrains.compose.resources.stringResource

@Composable
fun Fallecido(
    onCerrarSesion: () -> Unit,
    vm: FallecidoVM = viewModel { FallecidoVM() }
) {
    val usuario = SessionManager.usuario

    // D��nde ha acabado
    var lugar = stringResource(Res.string.todavia_sin_decidir)
    if (usuario?.destinoFinal == "eliseos") {
        lugar = stringResource(Res.string.los_campos_eliseos)
    } else if (usuario?.destinoFinal == "tartaro") {
        lugar = stringResource(Res.string.el_tartaro)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(stringResource(Res.string.has_fallecido), style = MaterialTheme.typography.headlineMedium)
        }
        item {
            Text(stringResource(Res.string.alma_acabado_en, usuario?.nombre ?: "", lugar))
        }
        item {
            Text(stringResource(Res.string.destino_final_valor, usuario?.destino ?: 0))
        }
        item {
            Text(stringResource(Res.string.resumen_de_tu_vida), style = MaterialTheme.typography.titleLarge)
        }

        if (vm.cargando) {
            item {
                CircularProgressIndicator()
            }
        } else {
            item {
                Text(stringResource(Res.string.pruebas_superadas, vm.superadas))
            }
            item {
                Text(stringResource(Res.string.pruebas_falladas, vm.falladas))
            }
            items(vm.historial) { resultado ->
                var estado = stringResource(Res.string.fallada)
                if (resultado.superada) {
                    estado = stringResource(Res.string.superada)
                }
                Text(stringResource(Res.string.resultado_prueba, resultado.tituloPrueba, estado, resultado.destinoObtenido))
            }
        }

        item {
            Button(onClick = onCerrarSesion) {
                Text(stringResource(Res.string.cerrar_sesion))
            }
        }
    }
}
