# INSTRUCTIONS.md — Tarea #5: Probar conexión a Firestore en Android y Desktop

## Propósito
Estas instrucciones guían al agente para implementar **solo la tarea #5**:
conectar la app KMP con Cloud Firestore en **Android y Desktop** y comprobar
que ambas plataformas leen y escriben en la misma base de datos.
Las reglas generales del proyecto están en `AGENTS.md` y la arquitectura y
estilo en `SKILL.md`.

## Fuentes de verdad (leer antes de tocar código)
1. **`AGENTS.md`**: reglas del proyecto, sobre todo las secciones 5
   (Firebase y Gradle), 6 (inicialización por plataforma), 11 (errores
   conocidos) y 13 (`LOG.md`).
2. **`SKILL.md`**: arquitectura y convenciones (sección 13: gotchas de
   KMP + GitLive).
3. **Código existente**: `settings.gradle.kts`, `gradle/libs.versions.toml`
   y los `build.gradle.kts` de la raíz, `shared`, `androidApp` y `desktopApp`.

## Situación de partida
- `google-services.json` ya está en `androidApp/`.
- Firestore ya está creado en la consola de Firebase en **modo de prueba**.
- Java 17 ya está configurado en `shared` y `desktopApp` (tarea #4): no lo cambies.
- El desarrollador te dará los datos de la **app Web** de Firebase
  (`apiKey`, `projectId`, `appId`, `storageBucket`...) para Desktop.

## Reglas de actuación

### 1. Alcance
- Solo conexión y prueba. **No** crees modelos del dominio (tarea #6),
  repositorios (tarea #7), datos iniciales (tarea #8) ni pantallas.
- No añadas Analytics, Auth ni otros servicios de Firebase.
- Añade solo las dependencias imprescindibles.

### 2. Dependencias y Gradle
- GitLive `dev.gitlive:firebase-firestore` en `commonMain` de `shared`,
  con una versión compatible con el Kotlin del proyecto (compruébalo).
- Plugin `kotlinx.serialization` si GitLive lo necesita.
- Plugin `com.google.gms.google-services`: declarado con `apply false` en
  la raíz y aplicado **solo** en `androidApp`.
- Todas las versiones en `libs.versions.toml`.
- Si aparecen conflictos con la BoM o artefactos `-ktx`, resuélvelos
  según `AGENTS.md` (5.1) y regístralo en `LOG.md`.

### 3. Inicialización
- **Android**: la que corresponda a GitLive + Google Services, una sola
  vez, fuera de cualquier composable. Comprueba el permiso `INTERNET` y
  que `package_name` del JSON coincide con el `applicationId`.
- **Desktop**: en `main()` de `desktopApp`, antes de abrir la ventana:
  `FirebasePlatform.initializeFirebasePlatform(...)` (storage y log) y
  `Firebase.initialize(Application(), FirebaseOptions(...))` con los datos
  de la app Web. Comprueba la API exacta de la versión instalada.
- No incluyas claves privadas ni cuentas de servicio.

### 4. Prueba de conexión
- Función en `commonMain` (por ejemplo `FirestoreConnectionTest`) que
  escriba un documento en la colección `test` con la plataforma y la hora,
  y lo lea después.
- Mostrar en `App.kt` un texto sencillo con el resultado: cargando, éxito
  (documento leído) o el error real. No conviertas errores en éxito o vacío.
- Es código provisional de prueba: márcalo con un comentario
  `// Tarea #5 - prueba de conexión` para quitarlo en tareas posteriores.

### 5. Estilo de código
- Nombres en inglés en el código; textos de UI en español.
- No usar `!!`; funciones pequeñas; comentarios solo si aportan.

### 6. Verificación antes de terminar
1. `.\gradlew :shared:compileKotlinJvm`
2. `.\gradlew :androidApp:assembleDebug`
3. `.\gradlew :desktopApp:run` y comprobar que la ventana muestra el resultado.
4. Indicar al desarrollador cómo comprobar en la consola de Firebase que
   aparecen los documentos de Android y de Desktop en `test`.
5. Distinguir en el resumen entre **compilado**, **probado en ejecución**
   y **pendiente de verificar por el desarrollador**.

## Formato de trabajo
1. Leer `AGENTS.md`, `SKILL.md` y los archivos Gradle.
2. Presentar un plan breve con archivos a modificar y **esperar confirmación**.
3. Dependencias → inicialización Android → inicialización Desktop → prueba.
4. Compilar cada plataforma por separado y corregir antes de seguir.
5. Crear o actualizar `LOG.md` en la raíz con:
   - Versiones de Kotlin, Gradle, AGP, Compose, GitLive y Firebase.
   - Dependencias añadidas y en qué archivos.
   - Ubicación de `google-services.json` (sin copiar su contenido).
   - Código compartido creado y dónde.
   - Código por plataforma creado y dónde.
   - Comandos ejecutados, resultados, errores y su solución.
6. Resumen final con archivos tocados y verificaciones.
