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
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.destino_resultado
import desafio2.shared.generated.resources.has_superado_la_prueba
import desafio2.shared.generated.resources.no_hay_ninguna_prueba_seleccionada
import desafio2.shared.generated.resources.no_has_superado_la_prueba
import desafio2.shared.generated.resources.responder
import desafio2.shared.generated.resources.se_pone_a_prueba_tu
import desafio2.shared.generated.resources.tu_respuesta
import desafio2.shared.generated.resources.valora_del_1_al_5
import desafio2.shared.generated.resources.volver_a_mis_pruebas
import org.jetbrains.compose.resources.stringResource

@Composable
fun ResolverPrueba(
    onVolver: () -> Unit,
    vm: ResolverPruebaVM = viewModel { ResolverPruebaVM() }
) {
    val prueba = vm.prueba

    if (prueba == null) {
        Text(stringResource(Res.string.no_hay_ninguna_prueba_seleccionada))
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(prueba.titulo, style = MaterialTheme.typography.headlineSmall)
        Text(prueba.descripcion)

        if (vm.superada == null) {
            // Formulario, segǧn el tipo de prueba
            if (prueba.tipo == "puntual") {
                Text(stringResource(Res.string.se_pone_a_prueba_tu, prueba.atributoObjetivo))
            }

            if (prueba.subtipo == "libre") {
                OutlinedTextField(
                    value = vm.respuesta,
                    onValueChange = { vm.respuesta = it },
                    label = { Text(stringResource(Res.string.tu_respuesta)) },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (prueba.subtipo == "valoracion") {
                Text(stringResource(Res.string.valora_del_1_al_5))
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
                texto = stringResource(Res.string.responder),
                cargando = vm.cargando,
                onClick = { vm.resolver() }
            )
        } else {
            // Resultado
            if (vm.superada == true) {
                Text(stringResource(Res.string.has_superado_la_prueba), style = MaterialTheme.typography.titleMedium)
            } else {
                Text(stringResource(Res.string.no_has_superado_la_prueba), style = MaterialTheme.typography.titleMedium)
            }
            Text(stringResource(Res.string.destino_resultado, vm.destinoObtenido))

            Button(onClick = onVolver) {
                Text(stringResource(Res.string.volver_a_mis_pruebas))
            }
        }
    }
}
