package com.cifpvg.desafio2.Screens.Registro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.contrasena
import desafio2.shared.generated.resources.correo
import desafio2.shared.generated.resources.nombre
import desafio2.shared.generated.resources.registrarme
import desafio2.shared.generated.resources.registro
import desafio2.shared.generated.resources.volver_al_login
import org.jetbrains.compose.resources.stringResource


@Composable
fun RegistroScreen(
    onRegistrado: () -> Unit,
    onVolver: () -> Unit,
    viewModel: RegistroViewModel = viewModel { RegistroViewModel() }
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val registroCompletado by viewModel.registroCompletado.collectAsState()

    LaunchedEffect(registroCompletado) {
        if (registroCompletado) {
            viewModel.onNavegado()
            onRegistrado()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(Res.string.registro), style = MaterialTheme.typography.headlineMedium)

        TextField(
            value = nombre,
            onValueChange = { nombre = it; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.nombre)) },
            singleLine = true
        )
        TextField(
            value = email,
            onValueChange = { email = it; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.correo)) },
            singleLine = true
        )
        TextField(
            value = contrasena,
            onValueChange = { contrasena = it; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.contrasena)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        TextoError(error)
        BotonCarga(
            texto = stringResource(Res.string.registrarme),
            cargando = isLoading,
            onClick = { viewModel.registrar(nombre, email, contrasena) }
        )
        TextButton(onClick = onVolver) { Text(stringResource(Res.string.volver_al_login)) }
    }
}
