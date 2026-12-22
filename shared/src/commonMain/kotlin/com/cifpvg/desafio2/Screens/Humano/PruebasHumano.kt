package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Models.Prueba
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.no_tienes_pruebas_pendientes
import desafio2.shared.generated.resources.pendientes
import desafio2.shared.generated.resources.resueltas
import desafio2.shared.generated.resources.todavia_no_has_resuelto_ninguna_prueba
import org.jetbrains.compose.resources.stringResource

@Composable
fun PruebasHumano(
    onResolver: (Prueba) -> Unit,
    vm: PruebasHumanoVM = viewModel { PruebasHumanoVM() }
) {
    val cargando = vm.cargando
    val error = vm.error
    val pendientesLista = vm.pendientes
    val resueltasLista = vm.resueltas

    if (cargando) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            CircularProgressIndicator()
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TextoError(error)
        }

        item {
            Text(
                text = stringResource(Res.string.pendientes),
                style = MaterialTheme.typography.titleLarge
            )
        }
        if (pendientesLista.isEmpty()) {
            item {
                Text(stringResource(Res.string.no_tienes_pruebas_pendientes))
            }
        }
        items(pendientesLista) { prueba ->
            TarjetaPrueba(prueba)
        }

        item {
            Text(
                text = stringResource(Res.string.resueltas),
                style = MaterialTheme.typography.titleLarge
            )
        }
        if (resueltasLista.isEmpty()) {
            item {
                Text(stringResource(Res.string.todavia_no_has_resuelto_ninguna_prueba))
            }
        }
        items(resueltasLista) { prueba ->
            TarjetaPrueba(prueba)
        }
    }
}

@Composable
private fun TarjetaPrueba(prueba: Prueba) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(prueba.titulo, style = MaterialTheme.typography.titleMedium)
            Text(prueba.descripcion)
        }
    }
}
