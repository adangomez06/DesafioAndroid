package com.cifpvg.desafio2.Components


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.aceptar
import desafio2.shared.generated.resources.error_generico
import desafio2.shared.generated.resources.sin_conexion
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

@Composable
fun TextoError(mensaje: String?) {
    if (mensaje != null) {
        Text(
            text = mensaje,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}

@Composable
fun BotonCarga(
    texto: String,
    cargando: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        enabled = !cargando,
        modifier = modifier.fillMaxWidth().height(50.dp)
    ) {
        if (cargando) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
        } else {
            Text(texto)
        }
    }
}

@Composable
fun DialogoInfo(titulo: String, mensaje: String, onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        title = { Text(titulo) },
        text = { Text(mensaje) },
        confirmButton = { TextButton(onClick = onCerrar) { Text(stringResource(Res.string.aceptar)) } }
    )
}

suspend fun mensajeDeError(e: Throwable): String {
    val mensaje = e.message ?: ""
    if (mensaje.contains("unavailable", ignoreCase = true) ||
        mensaje.contains("offline", ignoreCase = true)
    ) {
        return getString(Res.string.sin_conexion)
    }
    return getString(Res.string.error_generico)
}
