package com.cifpvg.desafio2.Screens.Humano

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpvg.desafio2.Components.TextoError
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.atributo_valor
import desafio2.shared.generated.resources.audacia
import desafio2.shared.generated.resources.destino_campos_eliseos
import desafio2.shared.generated.resources.maldad
import desafio2.shared.generated.resources.no_has_iniciado_sesion
import desafio2.shared.generated.resources.nobleza
import desafio2.shared.generated.resources.sabiduria
import desafio2.shared.generated.resources.tu_destino
import desafio2.shared.generated.resources.tus_caracteristicas
import desafio2.shared.generated.resources.virtud
import org.jetbrains.compose.resources.stringResource

@Composable
fun CaracteristicasHumano(
    vm: CaracteristicasHumanoVM = viewModel { CaracteristicasHumanoVM() }
) {
    val usuario = SessionManager.usuario

    if (usuario == null) {
        Text(stringResource(Res.string.no_has_iniciado_sesion))
        return
    }

    var progreso = 0f
    if (vm.minimo > 0) {
        progreso = usuario.destino.toFloat() / vm.minimo
    }
    if (progreso < 0) {
        progreso = 0f
    }
    if (progreso > 1f) {
        progreso = 1f
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(stringResource(Res.string.tus_caracteristicas), style = MaterialTheme.typography.titleLarge)

        FilaAtributo(stringResource(Res.string.sabiduria), usuario.atributos.sabiduria)
        FilaAtributo(stringResource(Res.string.nobleza), usuario.atributos.nobleza)
        FilaAtributo(stringResource(Res.string.virtud), usuario.atributos.virtud)
        FilaAtributo(stringResource(Res.string.maldad), usuario.atributos.maldad)
        FilaAtributo(stringResource(Res.string.audacia), usuario.atributos.audacia)

        Text(stringResource(Res.string.tu_destino), style = MaterialTheme.typography.titleLarge)

        LinearProgressIndicator(
            progress = { progreso },
            modifier = Modifier.fillMaxWidth()
        )
        Text(stringResource(Res.string.destino_campos_eliseos, usuario.destino, vm.minimo))

        TextoError(vm.error)
    }
}

@Composable
private fun FilaAtributo(nombre: String, valor: Int) {
    Column {
        Text(stringResource(Res.string.atributo_valor, nombre, valor))
        LinearProgressIndicator(
            progress = { valor / 5f },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
