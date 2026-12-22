package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Models.Prueba
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.atributo
import desafio2.shared.generated.resources.cancelar
import desafio2.shared.generated.resources.destino_gana_superarla
import desafio2.shared.generated.resources.destino_pierde_fallarla
import desafio2.shared.generated.resources.eleccion
import desafio2.shared.generated.resources.guardar
import desafio2.shared.generated.resources.opcion_1
import desafio2.shared.generated.resources.opcion_2
import desafio2.shared.generated.resources.palabras_clave_comas
import desafio2.shared.generated.resources.pregunta
import desafio2.shared.generated.resources.respuesta_libre
import desafio2.shared.generated.resources.titulo
import desafio2.shared.generated.resources.valor_atributo_opcion_1
import desafio2.shared.generated.resources.valor_atributo_opcion_2
import desafio2.shared.generated.resources.valoracion_1_5
import org.jetbrains.compose.resources.stringResource

private val atributos = listOf("sabiduria", "nobleza", "virtud", "maldad", "audacia")
private val subtipos = listOf("libre", "valoracion", "eleccion")

@Composable
private fun nombreSubtipo(subtipo: String): String {
    if (subtipo == "libre") {
        return stringResource(Res.string.respuesta_libre)
    }
    if (subtipo == "valoracion") {
        return stringResource(Res.string.valoracion_1_5)
    }
    return stringResource(Res.string.eleccion)
}

// prueba es null si se crea una nueva, y la prueba elegida si se edita
@Composable
fun FormularioOraculo(
    prueba: Prueba?,
    onGuardado: () -> Unit,
    onVolver: () -> Unit,
    viewModel: FormularioOraculoVM = viewModel { FormularioOraculoVM() }
) {
    var subtipo by rememberSaveable { mutableStateOf(prueba?.subtipo ?: "libre") }
    var titulo by rememberSaveable { mutableStateOf(prueba?.titulo ?: "") }
    var descripcion by rememberSaveable { mutableStateOf(prueba?.descripcion ?: "") }
    var atributoSeleccionado by rememberSaveable { mutableStateOf(prueba?.atributoObjetivo ?: atributos[0]) }
    var palabrasClave by rememberSaveable { mutableStateOf(prueba?.palabrasClave?.joinToString(", ") ?: "") }
    var opcion1 by rememberSaveable { mutableStateOf(prueba?.opciones?.getOrNull(0) ?: "") }
    var valor1 by rememberSaveable { mutableStateOf(prueba?.valores?.getOrNull(0)?.toString() ?: "") }
    var opcion2 by rememberSaveable { mutableStateOf(prueba?.opciones?.getOrNull(1) ?: "") }
    var valor2 by rememberSaveable { mutableStateOf(prueba?.valores?.getOrNull(1)?.toString() ?: "") }
    var destinoAcierto by rememberSaveable { mutableStateOf((prueba?.destinoAcierto ?: 10).toString()) }
    var destinoFallo by rememberSaveable { mutableStateOf((-(prueba?.destinoFallo ?: -10)).toString()) }
    var menuAbierto by rememberSaveable { mutableStateOf(false) }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val guardado by viewModel.guardado.collectAsState()

    LaunchedEffect(guardado) {
        if (guardado) {
            viewModel.onNavegado()
            onGuardado()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Tipo de pregunta del orǭculo
        for (opcion in subtipos) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = subtipo == opcion,
                    onClick = { subtipo = opcion; viewModel.limpiarError() }
                )
                Text(nombreSubtipo(opcion))
            }
        }

        Campo(titulo, stringResource(Res.string.titulo)) { titulo = it; viewModel.limpiarError() }
        Campo(descripcion, stringResource(Res.string.pregunta)) { descripcion = it; viewModel.limpiarError() }

        if (subtipo == "libre") {
            Campo(palabrasClave, stringResource(Res.string.palabras_clave_comas)) {
                palabrasClave = it
                viewModel.limpiarError()
            }
        }

        // La respuesta libre no lo usa, pero se guarda igual
        if (subtipo != "libre") {
            Box {
                Button(onClick = { menuAbierto = true }) {
                    Text(stringResource(Res.string.atributo, atributoSeleccionado))
                }
                DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                    for (opcion in atributos) {
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                atributoSeleccionado = opcion
                                menuAbierto = false
                            }
                        )
                    }
                }
            }
        }

        if (subtipo == "eleccion") {
            Campo(opcion1, stringResource(Res.string.opcion_1)) { opcion1 = it; viewModel.limpiarError() }
            Campo(valor1, stringResource(Res.string.valor_atributo_opcion_1), true) {
                valor1 = it
                viewModel.limpiarError()
            }
            Campo(opcion2, stringResource(Res.string.opcion_2)) { opcion2 = it; viewModel.limpiarError() }
            Campo(valor2, stringResource(Res.string.valor_atributo_opcion_2), true) {
                valor2 = it
                viewModel.limpiarError()
            }
        }

        Campo(destinoAcierto, stringResource(Res.string.destino_gana_superarla), true) {
            destinoAcierto = it
            viewModel.limpiarError()
        }
        Campo(destinoFallo, stringResource(Res.string.destino_pierde_fallarla), true) {
            destinoFallo = it
            viewModel.limpiarError()
        }

        TextoError(error)
        BotonCarga(
            texto = stringResource(Res.string.guardar),
            cargando = isLoading,
            onClick = {
                viewModel.guardar(
                    prueba,
                    DatosOraculo(
                        subtipo, titulo, descripcion, atributoSeleccionado, palabrasClave,
                        opcion1, valor1, opcion2, valor2, destinoAcierto, destinoFallo
                    )
                )
            }
        )
        TextButton(onClick = onVolver) { Text(stringResource(Res.string.cancelar)) }
    }
}

// Un campo de texto del formulario, para no repetir el mismo codigo
@Composable
private fun Campo(
    valor: String,
    etiqueta: String,
    numerico: Boolean = false,
    onCambio: (String) -> Unit
) {
    var teclado = KeyboardType.Text
    if (numerico) {
        teclado = KeyboardType.Number
    }
    TextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        keyboardOptions = KeyboardOptions(keyboardType = teclado),
        modifier = Modifier.fillMaxWidth()
    )
}
