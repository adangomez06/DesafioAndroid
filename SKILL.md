---
name: desafio-olimpo-kmp
description: Cómo programamos en el Desafío Olimpo (KMP + Compose + Firestore con GitLive). Úsala al crear modelos, repositorios, ViewModels o pantallas.
---

# Cómo programamos en el proyecto

## Capas

Pantalla -> ViewModel -> Repository -> Firestore

- Models: data class con @Serializable y valores por defecto en todos los campos.
- Repositories: una clase por colección. Una propiedad con la colección y funciones suspend cortas que devuelven Result con runCatching. Al leer se mete el id del documento con copy, y al crear se devuelve el id que genera Firestore.
- ViewModel: llama al repositorio y guarda lo que necesita la pantalla.
- Pantalla: muestra lo que hay en el ViewModel y le avisa cuando el usuario hace algo.

## ViewModels

- Una clase por pantalla, que extiende de ViewModel.
- Cada dato en su propio StateFlow, privado como MutableStateFlow y público con asStateFlow(). Nada de clases UIState que lo junten todo.
- Siempre algo para saber si está cargando y otro para el error.
- Las llamadas al repositorio van dentro de viewModelScope.launch.
- Funciones públicas con nombre de acción: cargarPruebas(), crearPrueba(...).

Ejemplo:

```kotlin
class PruebasViewModel(
    private val repo: PruebaRepository = PruebaRepository()
) : ViewModel() {

    private val _pruebas = MutableStateFlow<List<Prueba>>(emptyList())
    val pruebas = _pruebas.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando = _cargando.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun cargarPruebas(diosId: String) {
        viewModelScope.launch {
            _cargando.value = true
            repo.getPruebasDeDios(diosId)
                .onSuccess { _pruebas.value = it }
                .onFailure { _error.value = "No se han podido cargar las pruebas" }
            _cargando.value = false
        }
    }
}
```

## Pantallas

- Compose con Material 3, comunes para Android y Desktop.
- Reciben el ViewModel y funciones para navegar (onVolver, onAbrirPrueba...). No navegan por su cuenta.
- La carga inicial con LaunchedEffect.
- Siempre se ve si está cargando, si hay error o si no hay datos.
- Listas con LazyColumn.
- Los textos en recursos, porque la app tiene que estar en español, inglés y francés.

## Navegación

Las rutas en un object y la navegación en AppNavHost. Las pantallas solo reciben callbacks.

## Estilo

- Funciones cortas. Si no cabe en la pantalla, se parte.
- No usar !!.
- Comentarios solo si explican algo raro.
- No meter datos inventados en la app.
- No añadir dependencias si se puede hacer con lo que ya hay.
