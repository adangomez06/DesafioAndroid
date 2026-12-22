package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.DialogoInfo
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.aviso_pruebas_pendientes
import desafio2.shared.generated.resources.bienvenido
import desafio2.shared.generated.resources.no_tienes_pruebas_pendientes
import desafio2.shared.generated.resources.pruebas_pendientes
import desafio2.shared.generated.resources.tienes_1_prueba_pendiente
import desafio2.shared.generated.resources.tienes_pruebas_pendientes
import desafio2.shared.generated.resources.ver_mis_caracteristicas
import desafio2.shared.generated.resources.ver_mis_pruebas
import org.jetbrains.compose.resources.stringResource

@Composable
fun InicioHumano(
    onVerPruebas: () -> Unit,
    onVerCaracteristicas: () -> Unit,
    vm: InicioHumanoVM = viewModel { InicioHumanoVM() }
) {
    val usuario = SessionManager.usuario

    val cargando by vm.cargando.collectAsState()
    val error by vm.error.collectAsState()
    val pendientes by vm.pendientes.collectAsState()

    var aviso by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(Res.string.bienvenido, usuario?.nombre ?: ""),
            style = MaterialTheme.typography.headlineMedium
        )

        if (cargando) {
            CircularProgressIndicator()
        } else {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(stringResource(Res.string.pruebas_pendientes), style = MaterialTheme.typography.titleMedium)

                    if (pendientes == 0) {
                        Text(stringResource(Res.string.no_tienes_pruebas_pendientes))
                    } else if (pendientes == 1) {
                        Text(stringResource(Res.string.tienes_1_prueba_pendiente))
                    } else {
                        Text(stringResource(Res.string.tienes_pruebas_pendientes, pendientes))
                    }
                }
            }
            Button(onClick = onVerPruebas) {
                Text(stringResource(Res.string.ver_mis_pruebas))
            }
            Button(onClick = onVerCaracteristicas) {
                Text(stringResource(Res.string.ver_mis_caracteristicas))
            }
        }

        TextoError(error)
    }

    if (!cargando && pendientes > 0 && aviso) {
        DialogoInfo(
            titulo = stringResource(Res.string.pruebas_pendientes),
            mensaje = stringResource(Res.string.aviso_pruebas_pendientes, pendientes),
            onCerrar = { aviso = false }
        )
    }
}
