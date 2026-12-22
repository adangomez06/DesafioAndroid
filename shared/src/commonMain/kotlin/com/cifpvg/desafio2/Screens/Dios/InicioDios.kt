package com.cifpvg.desafio2.Screens.Dios

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cifpvg.desafio2.Navigation.Destinations
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.asignar_pruebas
import desafio2.shared.generated.resources.crear_humanos
import desafio2.shared.generated.resources.home_dios
import desafio2.shared.generated.resources.mis_pruebas
import org.jetbrains.compose.resources.stringResource

// Pantalla de inicio del dios. Cada funci��n del dios tiene aqu�� un bot��n
@Composable
fun InicioDios(onIr: (String) -> Unit) {
    val nombre = SessionManager.usuario?.nombre ?: ""

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(Res.string.home_dios, nombre))

        Button(
            onClick = { onIr(Destinations.PRUEBAS_DIOS) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(Res.string.mis_pruebas))
        }

        Button(
            onClick = { onIr(Destinations.CREAR_HUMANO) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(Res.string.crear_humanos))
        }

        Button(
            onClick = { onIr(Destinations.ASIGNAR_PRUEBAS) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(Res.string.asignar_pruebas))
        }
    }
}
