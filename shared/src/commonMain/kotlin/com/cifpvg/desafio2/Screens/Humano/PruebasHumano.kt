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

@Composable
fun PruebasHumano(
    onResolver: (Prueba) -> Unit,
    vm: PruebasHumanoVM = viewModel { PruebasHumanoVM() }
) {
    val cargando = vm.cargando
    val error = vm.error
    val pendientes = vm.pendientes
    val resueltas = vm.resueltas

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
                text = "Pendientes",
                style = MaterialTheme.typography.titleLarge
            )
        }
        if (pendientes.isEmpty()) {
            item {
                Text("No tienes pruebas pendientes")
            }
        }
        items(pendientes) { prueba ->
            TarjetaPrueba(prueba)
        }

        item {
            Text(
                text = "Resueltas",
                style = MaterialTheme.typography.titleLarge
            )
        }
        if (resueltas.isEmpty()) {
            item {
                Text("Todavía no has resuelto ninguna prueba")
            }
        }
        items(resueltas) { prueba ->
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