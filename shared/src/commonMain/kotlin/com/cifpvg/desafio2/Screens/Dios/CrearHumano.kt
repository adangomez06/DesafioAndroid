package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.BotonCarga
import com.cifpvg.desafio2.Components.TextoError
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.contrasena
import desafio2.shared.generated.resources.correo
import desafio2.shared.generated.resources.crear_humano
import desafio2.shared.generated.resources.humano_creado
import desafio2.shared.generated.resources.nombre
import desafio2.shared.generated.resources.nombre_aleatorio
import org.jetbrains.compose.resources.stringResource

@Composable
fun CrearHumano(
    viewModel: CrearHumanoVM = viewModel { CrearHumanoVM() }
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }
    var mensaje by rememberSaveable { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val creado by viewModel.creado.collectAsState()
    val textoHumanoCreado = stringResource(Res.string.humano_creado)

    // Cuando se crea, se vac��a el formulario para poder crear otro
    LaunchedEffect(creado) {
        if (creado) {
            mensaje = textoHumanoCreado
            nombre = ""
            email = ""
            contrasena = ""
            viewModel.confirmarCreado()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(Res.string.crear_humano), style = MaterialTheme.typography.headlineMedium)

        TextField(
            value = nombre,
            onValueChange = { nombre = it; mensaje = ""; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.nombre)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        TextButton(onClick = { nombre = viewModel.nombreAleatorio() }) {
            Text(stringResource(Res.string.nombre_aleatorio))
        }
        TextField(
            value = email,
            onValueChange = { email = it; mensaje = ""; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.correo)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = contrasena,
            onValueChange = { contrasena = it; mensaje = ""; viewModel.limpiarError() },
            label = { Text(stringResource(Res.string.contrasena)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        TextoError(error)
        if (mensaje != "") {
            Text(mensaje, color = MaterialTheme.colorScheme.primary)
        }
        BotonCarga(
            texto = stringResource(Res.string.crear_humano),
            cargando = isLoading,
            onClick = { viewModel.crear(nombre, email, contrasena) }
        )
    }
}
