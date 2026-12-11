# LOG.md

## Tarea 7 - Repositorios Firestore

### Qué se hizo
- Se añadieron los repositorios Firestore en `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/` (al lado de `Models`), sin carpeta `data` y sin interfaces.
- Se ajustaron los modelos para soportar serialización con GitLive.

### Dependencias / Gradle (mínimo necesario)
- `gradle/libs.versions.toml`: añadidos `gitlive-firebase` (2.1.0), `google-services` (4.4.2), `firebase-bom` (33.2.0) y alias `gitlive-firebase-firestore`, `firebase-bom`, plugins `kotlinSerialization` y `googleServices`.
- `build.gradle.kts` (raíz): añadidos `kotlinSerialization` y `googleServices` con `apply false`.
- `shared/build.gradle.kts`: añadido plugin `kotlinSerialization`; añadida dependencia `dev.gitlive:firebase-firestore` en `commonMain`; añadida `firebase-bom` (platform) en `androidMain`; alineado `jvmTarget` Android a 17 (necesario por bytecode de dependencias Firebase/GitLive).
- `androidApp/build.gradle.kts`: aplicado plugin `googleServices`; alineado `jvmTarget`/compileOptions a 17.
- `androidApp/src/main/AndroidManifest.xml`: añadido permiso `android.permission.INTERNET`.

Nota: el usuario confirmó opción B (mínimo para compilar/arrancar) porque en el estado actual del repo no estaban presentes GitLive/Firebase init, aunque la tarea los asumía.

### Archivos creados/cambiados
- Cambiado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Atributos.kt` (`@Serializable`).
- Cambiado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Usuario.kt` (`@Serializable`).
- Cambiado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Prueba.kt` (`@Serializable`, `palabrasClave: List<String> = emptyList()`).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/UsuarioRepository.kt` (colección `usuarios`: `getUsuario`, `crearUsuario`, `actualizarUsuario`, `getHumanosDeDios` por `diosProtectorId`; `Result` + `runCatching`).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/PruebaRepository.kt` (colección `pruebas`: `getPrueba`, `crearPrueba`, `actualizarPrueba`, `getPruebasDeDios` por `diosId`; `Result` + `runCatching`).

### Problemas y solución
- No se encontraron errores de compilación en esta implementación.
- Se aplicaron de forma preventiva los ajustes mínimos ya conocidos para GitLive 2.1.0 en este proyecto: BoM Firebase 33.2.0 y alineación JVM 17 en Android.

### Comandos ejecutados
- `.\gradlew :shared:compileKotlinJvm` -> BUILD SUCCESSFUL.
- `$env:ANDROID_HOME="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.
- `.\gradlew :desktopApp:run` -> la tarea de ejecución arrancó (se observó `:desktopApp:run` en ejecución y procesos Java del desktop activos); se detuvo manualmente tras confirmar arranque.

### Comprobaciones
- Compila Android: sí (`assembleDebug` exitoso).
- Arranca Desktop: sí, arranque confirmado por ejecución de `:desktopApp:run`/proceso activo; no se validó funcionalidad de Firestore en runtime porque la tarea no lo pedía y no hay UI/repos conectados.

## Tarea 8 - Cargar dioses y parámetros iniciales

### Qué se hizo
- Se creó el modelo `Configuracion` y el repositorio `ConfiguracionRepository` para la colección `configuracion`.
- Se añadió `existeUsuario(id)` en `UsuarioRepository`.
- Se creó `DatosIniciales.kt` en `com.cifpvg.desafio2` con `suspend fun cargarDatosIniciales()` para crear solo lo que falte (idempotente).
- Se llamó a `cargarDatosIniciales()` al iniciar Android (`MainActivity`) y Desktop (`main()`), sin bloquear la apertura y escribiendo el error por consola si falla.

### Datos iniciales cargados (si no existen)
- Dioses en colección `usuarios` (rol `dios`, id fijo, email `<id>@olimpo.com`):
  - `zeus` / Zeus / atributos `5,3,1,2,5`
  - `poseidon` / Poseidón / atributos `5,4,2,2,5`
  - `hades` / Hades / atributos `5,4,4,4,2`
- Configuración en `configuracion/general`: `destinoMinimoEliseo=50`, `porcentajePalabrasClave=70`.

### Archivos creados/cambiados
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Configuracion.kt`
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/ConfiguracionRepository.kt`
- Cambiado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/UsuarioRepository.kt` (añadido `existeUsuario`).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/DatosIniciales.kt`
- Cambiado: `androidApp/src/main/kotlin/com/cifpvg/desafio2/MainActivity.kt` (llamada a carga inicial en corrutina, con captura de error por consola).
- Cambiado: `desktopApp/src/main/kotlin/com/cifpvg/desafio2/main.kt` (llamada a carga inicial en corrutina IO, con captura de error por consola).

### Problemas y solución
- No hubo errores de compilación.
- Al arrancar Desktop, la carga inicial falló en runtime con: `Default FirebaseApp is not initialized in this process null. Make sure to call FirebaseApp.initializeApp(Context) first.` El error se capturó y se mostró por consola (`Error al cargar datos iniciales: ...`) sin bloquear la apertura de la app, cumpliendo lo pedido. No se añadió inicialización de Firebase porque la tarea indica no tocarla salvo que se pida; el proyecto no tiene init explícita de Firebase en `main.kt` (Android depende del auto-init de google-services). La escritura real en Firestore queda pendiente de un entorno con Firebase inicializado correctamente.

### Comandos ejecutados
- `$env:ANDROID_HOME="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.
- `.\gradlew :desktopApp:run` (arranque en background con log) -> `:desktopApp:run` en ejecución; se observó el mensaje de error capturado por consola; proceso terminado manualmente tras confirmar arranque.

### Comprobaciones
- Compila Android: sí (`:androidApp:assembleDebug` exitoso).
- Arranca Desktop: sí (tarea `:desktopApp:run` llegó a ejecutar la app). No se comprobó la inserción en Firestore por falta de inicialización Firebase efectiva en Desktop en el estado actual del proyecto.
