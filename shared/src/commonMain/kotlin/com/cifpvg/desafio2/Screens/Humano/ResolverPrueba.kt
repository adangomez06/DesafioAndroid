package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError

@Composable
fun ResolverPrueba(
    onVolver: () -> Unit,
    vm: ResolverPruebaVM = viewModel { ResolverPruebaVM() }
) {
    val prueba = vm.prueba

    if (prueba == null) {
        Text("No hay ninguna prueba seleccionada")
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(prueba.titulo, style = MaterialTheme.typography.headlineSmall)
        Text(prueba.descripcion)

        if (vm.superada == null) {
            // Formulario, según el tipo de prueba
            if (prueba.tipo == "puntual") {
                Text("Se pone a prueba tu ${prueba.atributoObjetivo}")
            }

            if (prueba.subtipo == "libre") {
                OutlinedTextField(
                    value = vm.respuesta,
                    onValueChange = { vm.respuesta = it },
                    label = { Text("Tu respuesta") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (prueba.subtipo == "valoracion") {
                Text("Valora del 1 al 5")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    for (numero in 1..5) {
                        RadioButton(
                            selected = vm.valoracion == numero,
                            onClick = { vm.valoracion = numero }
                        )
                        Text("$numero")
                    }
                }
            }

            if (prueba.subtipo == "eleccion") {
                for (i in prueba.opciones.indices) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = vm.opcion == i,
                            onClick = { vm.opcion = i }
                        )
                        Text(prueba.opciones[i])
                    }
                }
            }

            TextoError(vm.error)

            BotonCarga(
                texto = "Responder",
                cargando = vm.cargando,
                onClick = { vm.resolver() }
            )
        } else {
            // Resultado
            if (vm.superada == true) {
                Text("Has superado la prueba", style = MaterialTheme.typography.titleMedium)
            } else {
                Text("No has superado la prueba", style = MaterialTheme.typography.titleMedium)
            }
            Text("Destino: ${vm.destinoObtenido}")

            Button(onClick = onVolver) {
                Text("Volver a mis pruebas")
            }
        }
    }
}