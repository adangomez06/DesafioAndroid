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

@Composable
fun PerfilScreen() {
    val usuario = SessionManager.usuario

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (usuario == null) {
            Text("No hay ninguna sesión iniciada")
        } else {
            Text("Mi perfil", style = MaterialTheme.typography.headlineMedium)
            Text("Nombre: ${usuario.nombre}")
            Text("Correo: ${usuario.email}")
            Text("Rol: ${usuario.rol}")

            Text("Atributos", style = MaterialTheme.typography.titleMedium)
            Text("Sabiduría: ${usuario.atributos.sabiduria}")
            Text("Nobleza: ${usuario.atributos.nobleza}")
            Text("Virtud: ${usuario.atributos.virtud}")
            Text("Maldad: ${usuario.atributos.maldad}")
            Text("Audacia: ${usuario.atributos.audacia}")
        }
    }
}