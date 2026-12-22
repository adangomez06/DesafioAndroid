package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Models.Prueba
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.dificultad
import desafio2.shared.generated.resources.nueva_de_oraculo
import desafio2.shared.generated.resources.nueva_puntual
import desafio2.shared.generated.resources.todavia_no_has_creado_ninguna_prueba
import org.jetbrains.compose.resources.stringResource

@Composable
fun PruebasDios(
    onNuevaPuntual: () -> Unit,
    onNuevaOraculo: () -> Unit,
    onEditar: (Prueba) -> Unit,
    viewModel: PruebasDiosVM = viewModel { PruebasDiosVM() }
) {
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val pruebas by viewModel.pruebas.collectAsState()

    // Cada vez que se entra en la pantalla se vuelve a leer la lista
    LaunchedEffect(Unit) {
        viewModel.cargarPruebas()
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = onNuevaPuntual, modifier = Modifier.weight(1f)) {
                Text(stringResource(Res.string.nueva_puntual))
            }
            Button(onClick = onNuevaOraculo, modifier = Modifier.weight(1f)) {
                Text(stringResource(Res.string.nueva_de_oraculo))
            }
        }

        TextoError(error)

        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
        } else {
            LazyColumn(
                modifier = Modifier.padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (pruebas.isEmpty()) {
                    item { Text(stringResource(Res.string.todavia_no_has_creado_ninguna_prueba)) }
                }
                items(pruebas) { prueba ->
                    TarjetaPruebaDios(prueba, onClick = { onEditar(prueba) })
                }
            }
        }
    }
}

@Composable
private fun TarjetaPruebaDios(prueba: Prueba, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(prueba.titulo, style = MaterialTheme.typography.titleMedium)
            Text(prueba.descripcion)
            var detalle = "${prueba.tipo} · ${prueba.atributoObjetivo} · ${stringResource(Res.string.dificultad)} ${prueba.dificultad}%"
            if (prueba.tipo == "oraculo") {
                detalle = "${prueba.tipo} · ${prueba.subtipo}"
            }
            Text(detalle)
        }
    }
}
