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

private val atributos = listOf("sabiduria", "nobleza", "virtud", "maldad", "audacia")
private val subtipos = listOf("libre", "valoracion", "eleccion")

private fun nombreSubtipo(subtipo: String): String {
    if (subtipo == "libre") {
        return "Respuesta libre"
    }
    if (subtipo == "valoracion") {
        return "Valoración (1 a 5)"
    }
    return "Elección"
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
    var atributo by rememberSaveable { mutableStateOf(prueba?.atributoObjetivo ?: atributos[0]) }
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
        // Tipo de pregunta del oráculo
        for (opcion in subtipos) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = subtipo == opcion,
                    onClick = { subtipo = opcion; viewModel.limpiarError() }
                )
                Text(nombreSubtipo(opcion))
            }
        }

        Campo(titulo, "Título") { titulo = it; viewModel.limpiarError() }
        Campo(descripcion, "Pregunta") { descripcion = it; viewModel.limpiarError() }

        if (subtipo == "libre") {
            Campo(palabrasClave, "Palabras clave (separadas por comas)") {
                palabrasClave = it
                viewModel.limpiarError()
            }
        }

        // La respuesta libre no lo usa, pero se guarda igual
        if (subtipo != "libre") {
            Box {
                Button(onClick = { menuAbierto = true }) {
                    Text("Atributo: $atributo")
                }
                DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                    for (opcion in atributos) {
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                atributo = opcion
                                menuAbierto = false
                            }
                        )
                    }
                }
            }
        }

        if (subtipo == "eleccion") {
            Campo(opcion1, "Opción 1") { opcion1 = it; viewModel.limpiarError() }
            Campo(valor1, "Valor del atributo de la opción 1 (1 a 5)", true) {
                valor1 = it
                viewModel.limpiarError()
            }
            Campo(opcion2, "Opción 2") { opcion2 = it; viewModel.limpiarError() }
            Campo(valor2, "Valor del atributo de la opción 2 (1 a 5)", true) {
                valor2 = it
                viewModel.limpiarError()
            }
        }

        Campo(destinoAcierto, "Destino que se gana al superarla", true) {
            destinoAcierto = it
            viewModel.limpiarError()
        }
        Campo(destinoFallo, "Destino que se pierde al fallarla", true) {
            destinoFallo = it
            viewModel.limpiarError()
        }

        TextoError(error)
        BotonCarga(
            texto = "Guardar",
            cargando = isLoading,
            onClick = {
                viewModel.guardar(
                    prueba,
                    DatosOraculo(
                        subtipo, titulo, descripcion, atributo, palabrasClave,
                        opcion1, valor1, opcion2, valor2, destinoAcierto, destinoFallo
                    )
                )
            }
        )
        TextButton(onClick = onVolver) { Text("Cancelar") }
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
