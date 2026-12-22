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

@Composable
fun AsignarPruebas(
    viewModel: AsignarPruebasVM = viewModel { AsignarPruebasVM() }
) {
    var menuAbierto by rememberSaveable { mutableStateOf(false) }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()
    val pruebas by viewModel.pruebas.collectAsState()
    val humanos by viewModel.humanos.collectAsState()
    val pruebaElegida by viewModel.pruebaElegida.collectAsState()
    val seleccionados by viewModel.seleccionados.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargar()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asignar pruebas", style = MaterialTheme.typography.headlineMedium)

        if (pruebas.isEmpty()) {
            Text("Todavía no has creado ninguna prueba")
        } else {
            // Menú desplegable con las pruebas del dios
            Box {
                Button(onClick = { menuAbierto = true }) {
                    Text("Prueba: ${pruebaElegida?.titulo ?: "elige una"}")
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
            Text("Humanos", style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = { viewModel.marcarTodos() }) { Text("Todos") }
            TextButton(onClick = { viewModel.quitarTodos() }) { Text("Ninguno") }
        }

        if (isLoading && humanos.isEmpty()) {
            CircularProgressIndicator()
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            if (!isLoading && humanos.isEmpty()) {
                item { Text("No tienes humanos bajo tu protección") }
            }
            items(humanos) { humano ->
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
            texto = "Asignar",
            cargando = isLoading,
            onClick = { viewModel.asignar() }
        )
    }
}
