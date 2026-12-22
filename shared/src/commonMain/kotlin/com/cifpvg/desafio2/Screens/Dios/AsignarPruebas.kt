package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.asignar
import desafio2.shared.generated.resources.asignar_pruebas
import desafio2.shared.generated.resources.elige_una
import desafio2.shared.generated.resources.humanos
import desafio2.shared.generated.resources.ninguno
import desafio2.shared.generated.resources.no_tienes_humanos_bajo_tu_proteccion
import desafio2.shared.generated.resources.prueba_elegida
import desafio2.shared.generated.resources.todavia_no_has_creado_ninguna_prueba
import desafio2.shared.generated.resources.todos
import org.jetbrains.compose.resources.stringResource

@Composable
fun AsignarPruebas(
    viewModel: AsignarPruebasVM = viewModel { AsignarPruebasVM() }
) {
    var menuAbierto by rememberSaveable { mutableStateOf(false) }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()
    val pruebas by viewModel.pruebas.collectAsState()
    val humanosLista by viewModel.humanos.collectAsState()
    val pruebaElegida by viewModel.pruebaElegida.collectAsState()
    val seleccionados by viewModel.seleccionados.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargar()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(Res.string.asignar_pruebas), style = MaterialTheme.typography.headlineMedium)

        if (pruebas.isEmpty()) {
            Text(stringResource(Res.string.todavia_no_has_creado_ninguna_prueba))
        } else {
            // Menǧ desplegable con las pruebas del dios
            Box {
                Button(onClick = { menuAbierto = true }) {
                    Text(stringResource(Res.string.prueba_elegida, pruebaElegida?.titulo ?: stringResource(Res.string.elige_una)))
                }
                DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                    for (prueba in pruebas) {
                        DropdownMenuItem(
                            text = { Text(prueba.titulo) },
                            onClick = {
                                viewModel.elegirPrueba(prueba)
                                menuAbierto = false
                            }
                        )
                    }
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(Res.string.humanos), style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = { viewModel.marcarTodos() }) { Text(stringResource(Res.string.todos)) }
            TextButton(onClick = { viewModel.quitarTodos() }) { Text(stringResource(Res.string.ninguno)) }
        }

        if (isLoading && humanosLista.isEmpty()) {
            CircularProgressIndicator()
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            if (!isLoading && humanosLista.isEmpty()) {
                item { Text(stringResource(Res.string.no_tienes_humanos_bajo_tu_proteccion)) }
            }
            items(humanosLista) { humano ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = seleccionados.contains(humano.id),
                        onCheckedChange = { viewModel.marcar(humano.id) }
                    )
                    Text(humano.nombre)
                }
            }
        }

        TextoError(error)
        if (mensaje != null) {
            Text(mensaje ?: "", color = MaterialTheme.colorScheme.primary)
        }
        BotonCarga(
            texto = stringResource(Res.string.asignar),
            cargando = isLoading,
            onClick = { viewModel.asignar() }
        )
    }
}
