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

@Composable
fun CaracteristicasHumano(
    vm: CaracteristicasHumanoVM = viewModel { CaracteristicasHumanoVM() }
) {
    val usuario = SessionManager.usuario

    if (usuario == null) {
        Text("No has iniciado sesión")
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
        Text("Tus características", style = MaterialTheme.typography.titleLarge)

        FilaAtributo("Sabiduría", usuario.atributos.sabiduria)
        FilaAtributo("Nobleza", usuario.atributos.nobleza)
        FilaAtributo("Virtud", usuario.atributos.virtud)
        FilaAtributo("Maldad", usuario.atributos.maldad)
        FilaAtributo("Audacia", usuario.atributos.audacia)

        Text("Tu destino", style = MaterialTheme.typography.titleLarge)

        LinearProgressIndicator(
            progress = { progreso },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Destino: ${usuario.destino} (hacen falta ${vm.minimo} para los Campos Elíseos)")

        TextoError(vm.error)
    }
}

@Composable
private fun FilaAtributo(nombre: String, valor: Int) {
    Column {
        Text("$nombre: $valor / 5")
        LinearProgressIndicator(
            progress = { valor / 5f },
            modifier = Modifier.fillMaxWidth()
        )
    }
}