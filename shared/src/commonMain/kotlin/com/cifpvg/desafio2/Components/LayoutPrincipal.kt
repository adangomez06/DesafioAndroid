package com.cifpvg.desafio2.Components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.cifpvg.desafio2.Navigation.Destinations
import com.cifpvg.desafio2.Session.SessionManager
import kotlinx.coroutines.launch

// Cada opción del menú: a dónde va, qué texto lleva y qué icono
data class ItemMenu(val ruta: String, val etiqueta: String, val icono: ImageVector)

// El Inicio es distinto si eres dios o humano
fun itemsMenu(): List<ItemMenu> {
    val inicio = if (SessionManager.esDios) Destinations.HOME_DIOS else Destinations.HOME
    return listOf(
        ItemMenu(inicio, "Inicio", Icons.Default.Home),
        ItemMenu(Destinations.PERFIL, "Perfil", Icons.Default.Person)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayoutPrincipal(
    rutaActual: String,
    titulo: String,
    onNavegar: (String) -> Unit,
    onCerrarSesion: () -> Unit,
    contenido: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var menuAbierto by remember { mutableStateOf(false) }
    var mostrarCerrarSesion by remember { mutableStateOf(false) }
    val items = itemsMenu()

    // Menú lateral
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(modifier = Modifier.padding(12.dp)) {
                    items.forEach { item ->
                        NavigationDrawerItem(
                            label = { Text(item.etiqueta) },
                            icon = { Icon(item.icono, contentDescription = null) },
                            selected = item.ruta == rutaActual,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavegar(item.ruta)
                            }
                        )
                    }
                }
            }
        }
    ) {
        Scaffold(
            // Barra de arriba: hamburguesa, título y tres puntos
            topBar = {
                TopAppBar(
                    title = { Text(titulo) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    },
                    actions = {
                        IconButton(onClick = { menuAbierto = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Opciones")
                        }
                        DropdownMenu(
                            expanded = menuAbierto,
                            onDismissRequest = { menuAbierto = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Mi perfil") },
                                onClick = {
                                    menuAbierto = false
                                    onNavegar(Destinations.PERFIL)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Cerrar sesión") },
                                onClick = {
                                    menuAbierto = false
                                    mostrarCerrarSesion = true
                                }
                            )
                        }
                    }
                )
            },
            // Barra de abajo: una opción por cada item del menú
            bottomBar = {
                NavigationBar {
                    items.forEach { item ->
                        NavigationBarItem(
                            selected = item.ruta == rutaActual,
                            onClick = { onNavegar(item.ruta) },
                            icon = { Icon(item.icono, contentDescription = item.etiqueta) },
                            label = { Text(item.etiqueta) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            // Aquí se dibuja la pantalla que nos pasen
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                contenido()
            }
        }
    }

    // Confirmación para cerrar sesión
    if (mostrarCerrarSesion) {
        AlertDialog(
            onDismissRequest = { mostrarCerrarSesion = false },
            title = { Text("Cerrar sesión") },
            text = { Text("¿Seguro que quieres cerrar sesión?") },
            confirmButton = {
                TextButton(onClick = {
                    mostrarCerrarSesion = false
                    onCerrarSesion()
                }) { Text("Sí") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarCerrarSesion = false }) { Text("Cancelar") }
            }
        )
    }
}