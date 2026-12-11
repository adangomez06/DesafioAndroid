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
