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

## Tarea 9 - Navegación y tema base

### Qué se hizo
- Se añadió la dependencia de navegación JetBrains (`navigation-compose`) para Compose Multiplatform en `commonMain`.
- Se creó la carpeta `Navigation` con las rutas y el `NavHost` provisional.
- Se creó la carpeta `Theme` con colores azul marino/dorado y `OlimpoTheme` (esquema claro/oscuro según el sistema).
- Se dejó `App.kt` con `OlimpoTheme` y `AppNavHost`, quitando la plantilla del botón "Click me!".

### Dependencias / Gradle
- `gradle/libs.versions.toml`: añadida versión `navigation-compose = "2.9.1"` y librería `org.jetbrains.androidx.navigation:navigation-compose`.
- `shared/build.gradle.kts`: añadida `implementation(libs.navigation.compose)` en `commonMain` (sin tocar más configuración).

### Archivos creados/cambiados
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Navigation/Destinations.kt` (`LOGIN`, `REGISTRO`, `HOME`).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Navigation/AppNavHost.kt` (`NavHost` con `startDestination = LOGIN` y 3 `composable` con `Text` provisional).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Theme/Color.kt` (paleta azul marino/dorado, claro y oscuro).
- Creado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Theme/Theme.kt` (`OlimpoTheme` con `MaterialTheme` y `isSystemInDarkTheme()`).
- Cambiado: `shared/src/commonMain/kotlin/com/cifpvg/desafio2/App.kt` (usa `OlimpoTheme { AppNavHost() }`; se eliminó la plantilla).
- Cambiado: `gradle/libs.versions.toml` y `shared/build.gradle.kts` (dependencia de navegación).
- Cambiado: `LOG.md` (esta entrada).

### Problemas y solución
- No hubo errores de compilación. La versión elegida de `navigation-compose` (2.9.1, JetBrains) resolvió y compiló con la configuración actual del proyecto (Compose Multiplatform 1.13.0).
- Al arrancar Desktop apareció el mismo error ya conocido de Firebase no inicializado (`Default FirebaseApp is not initialized...`) capturado por `cargarDatosIniciales()` y mostrado por consola; no bloquea la apertura y no está relacionado con esta tarea.

### Comandos ejecutados
- `$env:ANDROID_HOME="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.
- `.\gradlew :desktopApp:run` (con salida a log temporal) -> la app llegó a ejecutar `:desktopApp:run` y mostró el error conocido de Firebase capturado por consola; proceso terminado manualmente tras confirmar arranque.

### Comprobaciones
- Compila Android: sí (`:androidApp:assembleDebug` exitoso).
- Arranca Desktop: sí (`:desktopApp:run` ejecutó la app). Se confirmó arranque por la ejecución de la tarea y el log de runtime; se cerró manualmente. No se tocaron Firebase ni otras pantallas/ViewModels.

## Tarea 10 - UsuarioRepository: buscar usuario por email

### Qué se hizo
- Se añadió el campo `contrasena` al modelo `Usuario`.
- Se añadió `getUsuarioPorEmail(email)` en `UsuarioRepository` para buscar en `usuarios` por email y devolver el primer resultado o `null`.

### Archivos cambiados
- `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Usuario.kt` (añadido `contrasena: String = ""` debajo de `email`).
- `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/UsuarioRepository.kt` (añadida función `suspend fun getUsuarioPorEmail(email: String): Result<Usuario?>` con `runCatching`, consulta por `email` y `copy(id = it.id)`).

### Problemas y solución
- No hubo problemas de compilación.

### Comandos ejecutados
- `$env:ANDROID_HOME="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.

### Comprobaciones
- Compila Android: sí (`:androidApp:assembleDebug` exitoso).
- No se tocó ningún otro repositorio ni pantallas.

## Tarea 14 - Añadir librería de iconos en shared

### Qué se hizo
- Se añadió la librería de iconos de Compose Multiplatform (material-icons-core) en el módulo shared, guardando la versión en gradle/libs.versions.toml como el resto de dependencias.

### Dependencias / Gradle
- gradle/libs.versions.toml: añadida versión materialIcons = "1.7.3" en [versions] y librería material-icons-core (org.jetbrains.compose.material:material-icons-core, ersion.ref = "materialIcons") en [libraries].
- shared/build.gradle.kts: añadida implementation(libs.material.icons.core) en commonMain.dependencies.

### Archivos cambiados
- gradle/libs.versions.toml
- shared/build.gradle.kts
- LOG.md

### Comprobaciones previas
- Se comprobó que no existía ningún alias de material-icons en gradle/libs.versions.toml antes del cambio (no se duplicó nada).

### Problemas y solución
- No hubo problemas de compilación por este cambio.
- Al probar :desktopApp:run, la app llegó a arrancar (Gradle compiló y ejecutó el desktop) pero falló en runtime con Default FirebaseApp is not initialized... al componer LoginScreen/LoginViewModel (acceso a Firestore sin inicialización Firebase). Es el mismo problema de entorno ya conocido en Desktop (Firebase no inicializado); no está causado por añadir la librería de iconos. Se cerró el proceso tras confirmar el arranque/intento de ejecución.

### Comandos ejecutados
- $env:ANDROID_HOME="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug -> BUILD SUCCESSFUL.
- .\gradlew :desktopApp:run -> compiló y arrancó la app; falló en runtime por Firebase no inicializado (problema conocido de entorno), proceso terminado manualmente.

### Comprobaciones
- Compila Android: sí (:androidApp:assembleDebug exitoso).
- Arranca Desktop: la ejecución de :desktopApp:run llegó a iniciar la app, pero se observó crash runtime por Firebase no inicializado (preexistente, no relacionado con esta tarea). No se tocó nada más.

## Tarea 14b - Inicializar Firebase en Desktop

### Qué se hizo
- Se creó IniciarFirebase.kt junto a main.kt en desktopApp para inicializar Firebase en escritorio antes de abrir la ventana.
- Se ajustó main.kt para que el orden sea: iniciarFirebase() -> carga de datos iniciales (la que ya había) -> abrir ventana con pplication { ... }. main pasa a ser función normal con llaves.

### Archivos creados/cambiados
- Creado: desktopApp/src/main/kotlin/com/cifpvg/desafio2/IniciarFirebase.kt
  - FirebasePlatform.initializeFirebasePlatform(...) con un objeto que guarda datos en un mutableMapOf<String, String>() en memoria (store/retrieve/clear/log).
  - Firebase.initialize(Application(), options) con FirebaseOptions(applicationId = "TU_APP_ID", apiKey = "TU_API_KEY", projectId = "dioses-211bf").
- Cambiado: desktopApp/src/main/kotlin/com/cifpvg/desafio2/main.kt (orden de arranque + main con llaves).
- Cambiado (ajuste mínimo necesario para compilar): desktopApp/build.gradle.kts -> añadida implementation(libs.gitlive.firebase.firestore) en dependencies.

### Nota sobre el cambio extra en build
- La tarea pedía no cambiar nada más. Sin embargo, desktopApp:compileKotlin no compilaba porque los tipos usados (com.google.firebase.FirebasePlatform y ndroid.app.Application, del irebase-java-sdk que trae GitLive) no quedan expuestos al classpath de compilación de desktopApp (en shared la dependencia está como implementation, no transitiva). Se añadió la dependencia de catálogo ya existente en desktopApp/build.gradle.kts (sin versión nueva) para poder compilar. No se tocó ningún otro archivo.

### Comprobaciones
- Búsqueda previa en ndroidApp/src, desktopApp/src y shared/src: no había otra inicialización de Firebase en código fuente.
- Compilación: .\gradlew :desktopApp:compileKotlin -> BUILD SUCCESSFUL.
- No se ejecutó la app (según indicación de la tarea).

### Problemas y solución
- Error inicial de compilación: Unresolved reference 'android' / google al compilar desktopApp porque el tipo FirebasePlatform/Application no estaba en el classpath de compilación del módulo desktop. Solución: añadir implementation(libs.gitlive.firebase.firestore) en desktopApp/build.gradle.kts (dependencia ya existente en el catálogo).

## Tarea 15 - Subir imágenes a Cloudinary

### Qué se hizo
- Se revisó el estado actual: Usuario.kt ya tenía estaVivo, otoUrl y otoPublicId (Paso 1 ya estaba hecho) y ResultadoRepo.registrarResultado ya copiaba esos 3 campos al crear el Usuario actualizado (Paso 2 ya estaba hecho). No se modificaron.
- Se creó ImagenRepo.kt en Repositories (commonMain) con ImagenSubida(url, publicId) y subirImagen(bytes, nombre): Result<ImagenSubida> que sube la imagen por Ktor (multipart) a Cloudinary (upload_preset + ile), lee secure_url y public_id de la respuesta JSON y devuelve Result. cloudName = "TU_CLOUD_NAME" y preset = "TU_PRESET" (sin claves privadas).
- Como las dependencias de Ktor no estaban en el proyecto (aunque la tarea indicaba que estaban puestas), y con confirmación del usuario (opción 2), se añadieron las dependencias mínimas de Ktor.

### Dependencias / Gradle
- gradle/libs.versions.toml: añadida versión ktor = "3.1.3" y librerías ktor-client-core y ktor-client-okhttp (io.ktor).
- shared/build.gradle.kts: añadido implementation(libs.ktor.client.core) en commonMain, implementation(libs.ktor.client.okhttp) en ndroidMain y bloque jvmMain.dependencies con implementation(libs.ktor.client.okhttp).

### Archivos creados/cambiados
- Creado: shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/ImagenRepo.kt
- Cambiado: gradle/libs.versions.toml (versión/librerías Ktor)
- Cambiado: shared/build.gradle.kts (dependencias Ktor)
- Cambiado: LOG.md (esta entrada)
- No tocados (ya cumplían la tarea): shared/src/commonMain/kotlin/com/cifpvg/desafio2/Models/Usuario.kt, shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/ResultadoRepo.kt

### Problemas y solución
- La tarea indicaba que las librerías ya estaban puestas, pero no existían dependencias de Ktor en el proyecto. Se consultó al usuario y se autorizó añadirlas (opción 2). Se usó Ktor 3.1.3 con engine OkHttp para Android y JVM/Desktop, y parseo manual simple del JSON de respuesta para no añadir más dependencias.
- No hubo errores de compilación.

### Comandos ejecutados
- .\gradlew :desktopApp:compileKotlin -> BUILD SUCCESSFUL.
- `="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.

### Comprobaciones
- Compila Desktop (compileKotlin): sí.
- Compila Android (assembleDebug): sí.
- No se ejecutó la app (según indicación de la tarea). No se tocaron otros archivos fuera de los necesarios.

## Tarea 48 - Terminar traducción ES/EN/FR

### Qué se hizo
- Se añadieron claves de texto en los 3 strings.xml (alues, alues-en, alues-fr) para los textos visibles de las pantallas nuevas y mensajes de error de ViewModels. Los tres archivos mantienen los mismos nombres de claves.
- Se sustituyeron textos hardcodeados por stringResource(Res.string...) en todas las pantallas de Screens/Dios y Screens/Humano, en los títulos de Navigation/AppNavHost.kt y Navigation/NavegacionDios.kt, y en el botón de Components/Componentes.kt.
- Se tradujeron mensajes de error/validación de ViewModels usando getString(Res.string...) (suspend) en los 7 VMs indicados: LoginViewModel, RegistroViewModel, CrearHumanoVM, AsignarPruebasVM, FormularioPruebaVM, FormularioOraculoVM, ResolverPruebaVM.
- mensajeDeError en Componentes.kt pasó a ser suspend y usa getString. Sus llamadas ya estaban en contexto de corrutina, por lo que no se tocaron otros VMs por ese cambio.
- Las funciones alidar (y la validación inline de ResolverPruebaVM) se movieron a ejecutarse dentro de iewModelScope.launch para poder usar getString. Solo se cambió lo necesario.
- No se tradujeron valores guardados en Firestore (sabiduria, puntual, libre, humano, oraculo, eliseos, 	artaro, etc.); se mantienen tal cual.

### Archivos cambiados
- shared/src/commonMain/composeResources/values/strings.xml
- shared/src/commonMain/composeResources/values-en/strings.xml
- shared/src/commonMain/composeResources/values-fr/strings.xml
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Components/Componentes.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Navigation/AppNavHost.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Navigation/NavegacionDios.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/InicioDios.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/PruebasDios.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/CrearHumano.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/AsignarPruebas.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/FormularioPrueba.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/FormularioOraculo.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/InicioHumano.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/PruebasHumano.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/ResolverPrueba.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/CaracteristicasHumano.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/Fallecido.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Login/LoginViewModel.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Registro/RegistroViewModel.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/CrearHumanoVM.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/AsignarPruebasVM.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/FormularioPruebaVM.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Dios/FormularioOraculoVM.kt
- shared/src/commonMain/kotlin/com/cifpvg/desafio2/Screens/Humano/ResolverPruebaVM.kt
- LOG.md

### Problemas y solución
- mensajeDeError pasó a suspend para poder usar getString; no requirió cambios en otros VMs porque sus llamadas ya estaban dentro de corrutinas.
- En AsignarPruebasVM y ResolverPruebaVM no había función alidar separada pero sí validaciones con textos antes del launch; se movieron dentro del iewModelScope.launch (cambio mínimo) para usar getString.
- No hubo errores de compilación.

### Comandos ejecutados
- .\gradlew :desktopApp:compileKotlin -> BUILD SUCCESSFUL.
- `="C:\Users\gabri\AppData\Local\Android\Sdk"; .\gradlew :androidApp:assembleDebug` -> BUILD SUCCESSFUL.

### Comprobaciones
- Compila Desktop (compileKotlin): sí.
- Compila Android (assembleDebug): sí.
- No se ejecutó la app (según indicación de la tarea). No se tocaron archivos fuera de los indicados.
