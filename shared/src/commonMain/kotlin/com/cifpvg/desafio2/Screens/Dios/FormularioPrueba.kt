package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Models.Prueba

private val atributos = listOf("sabiduria", "nobleza", "virtud", "maldad", "audacia")

// prueba es null si se crea una nueva, y la prueba elegida si se edita
@Composable
fun FormularioPrueba(
    prueba: Prueba?,
    onGuardado: () -> Unit,
    onVolver: () -> Unit,
    viewModel: FormularioPruebaVM = viewModel { FormularioPruebaVM() }
) {
    var titulo by rememberSaveable { mutableStateOf(prueba?.titulo ?: "") }
    var descripcion by rememberSaveable { mutableStateOf(prueba?.descripcion ?: "") }
    var atributo by rememberSaveable { mutableStateOf(prueba?.atributoObjetivo ?: atributos[0]) }
    var dificultad by rememberSaveable { mutableStateOf((prueba?.dificultad ?: 50).toString()) }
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
        TextField(
            value = titulo,
            onValueChange = { titulo = it; viewModel.limpiarError() },
            label = { Text("Título") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = descripcion,
            onValueChange = { descripcion = it; viewModel.limpiarError() },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        // Menú desplegable con el atributo que se pone a prueba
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

        TextField(
            value = dificultad,
            onValueChange = { dificultad = it; viewModel.limpiarError() },
            label = { Text("Dificultad (1 a 100)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = destinoAcierto,
            onValueChange = { destinoAcierto = it; viewModel.limpiarError() },
            label = { Text("Destino que se gana al superarla") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = destinoFallo,
            onValueChange = { destinoFallo = it; viewModel.limpiarError() },
            label = { Text("Destino que se pierde al fallarla") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        TextoError(error)
        BotonCarga(
            texto = "Guardar",
            cargando = isLoading,
            onClick = {
                viewModel.guardar(
                    prueba, titulo, descripcion, atributo,
                    dificultad, destinoAcierto, destinoFallo
                )
            }
        )
        TextButton(onClick = onVolver) { Text("Cancelar") }
    }
}
