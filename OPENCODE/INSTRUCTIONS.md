# Tarea 9 - Navegación y tema base

Hay que dejar preparada la navegación y el tema de la app, para que las pantallas de las siguientes tareas (registro, login...) ya tengan donde colgarse. Funciona en Android y Desktop, todo en `shared/src/commonMain/kotlin/com/cifpvg/desafio2/`.

## Navegación

Carpeta `Navigation` con:
- `Destinations.kt`: un `object` con las rutas como constantes de texto: `LOGIN = "login"`, `REGISTRO = "registro"` y `HOME = "home"`.
- `AppNavHost.kt`: un `NavHost` con `startDestination` `LOGIN` y un `composable` por cada ruta. Las pantallas todavía no existen, así que cada una lleva un `Text` provisional (`"Login"`, `"Registro"`, `"Home"`).

La dependencia es la de JetBrains, `org.jetbrains.androidx.navigation:navigation-compose`, no la de Google porque no va en Desktop. Va en `libs.versions.toml` y se añade a `commonMain` en `shared/build.gradle.kts`. Usa una versión que case con nuestra versión de Compose Multiplatform.

## Tema

Carpeta `Theme` con:
- `Color.kt`: colores en tonos azul marino y dorado, para un esquema claro y otro oscuro.
- `Theme.kt`: una función `OlimpoTheme` que use `MaterialTheme` con el esquema claro u oscuro según el sistema.

`App.kt`: que quede con `OlimpoTheme` y dentro `AppNavHost`, quitando lo que queda de la plantilla (el botón `"Click me!"`). Si ya hay un `LaunchedEffect` con `cargarDatosIniciales`, déjalo.

No hagas pantallas reales, ViewModels ni login, y no toques Gradle más que para la dependencia de navegación. Código corto y sin comentarios de "más adelante".

Antes de empezar dime qué archivos vas a crear o cambiar. Al acabar comprueba que compila Android (`.\gradlew :androidApp:assembleDebug`) y que arranca Desktop (`.\gradlew :desktopApp:run`), y apúntalo en `LOG.md`.