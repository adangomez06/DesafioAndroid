package com.cifpvg.desafio2.Screens.Perfil

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cifpvg.desafio2.Session.SessionManager
import desafio2.shared.generated.resources.Res
import desafio2.shared.generated.resources.atributo_audacia
import desafio2.shared.generated.resources.atributo_maldad
import desafio2.shared.generated.resources.atributo_nobleza
import desafio2.shared.generated.resources.atributo_sabiduria
import desafio2.shared.generated.resources.atributo_virtud
import desafio2.shared.generated.resources.atributos
import desafio2.shared.generated.resources.mi_perfil
import desafio2.shared.generated.resources.no_sesion_iniciada
import desafio2.shared.generated.resources.perfil_correo
import desafio2.shared.generated.resources.perfil_nombre
import desafio2.shared.generated.resources.perfil_rol
import org.jetbrains.compose.resources.stringResource

@Composable
fun PerfilScreen() {
    val usuario = SessionManager.usuario

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (usuario == null) {
            Text(stringResource(Res.string.no_sesion_iniciada))
        } else {
            Text(stringResource(Res.string.mi_perfil), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(Res.string.perfil_nombre, usuario.nombre))
            Text(stringResource(Res.string.perfil_correo, usuario.email))
            Text(stringResource(Res.string.perfil_rol, usuario.rol))

            Text(stringResource(Res.string.atributos), style = MaterialTheme.typography.titleMedium)
            Text(stringResource(Res.string.atributo_sabiduria, usuario.atributos.sabiduria))
            Text(stringResource(Res.string.atributo_nobleza, usuario.atributos.nobleza))
            Text(stringResource(Res.string.atributo_virtud, usuario.atributos.virtud))
            Text(stringResource(Res.string.atributo_maldad, usuario.atributos.maldad))
            Text(stringResource(Res.string.atributo_audacia, usuario.atributos.audacia))
        }
    }
}
