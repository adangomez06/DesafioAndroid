# AGENTS.md --- Desafío Olimpo (KMP + Compose Multiplatform + Firebase Firestore)

## 1. Propósito y alcance

Este documento define las instrucciones de trabajo para cualquier agente
de programación que modifique este repositorio. El proyecto es el
**Desafío Olimpo** (2º CFGS DAM, CIFP Virgen de Gracia): una aplicación
**Kotlin Multiplatform (KMP)** con **Compose Multiplatform** que gestiona
humanos, dioses, pruebas y el destino final de los humanos (Campos
Elíseos o Tártaro), con datos centralizados en **Cloud Firestore**.

Clientes obligatorios:

-   Android.
-   Desktop (JVM), empaquetado con Compose Multiplatform.

Se debe compartir el máximo código posible (modelo, lógica de negocio,
acceso a datos, ViewModels e interfaz Compose). El enunciado completo
está en `enunciado.md` si existe en la raíz; ante cualquier duda funcional,
consúltalo y no inventes requisitos.

El trabajo se organiza en tareas (issues) del tablero del equipo. **Cada
sesión del agente implementa una única tarea**, descrita en
`INSTRUCTIONS.md`. No adelantes trabajo de otras tareas.

### Equipo y Git

-   Tres desarrolladores trabajando en paralelo, cada uno en su rama
    `feature/...` creada desde `dev`.
-   No toques archivos que no sean necesarios para la tarea actual: otro
    compañero puede estar modificándolos.
-   No hagas commits ni push: los hace el desarrollador tras revisar.
-   No subas ni modifiques archivos generados (`build/`, `.gradle/`,
    `.idea/`, `local.properties`).

## 2. Reglas generales de trabajo

1.  **Inspecciona antes de modificar.** Revisa los módulos,
    `settings.gradle.kts`, Gradle raíz, `gradle/libs.versions.toml`, los
    `build.gradle.kts`, los source sets y los archivos existentes. No
    presupongas que la estructura coincide con otro proyecto.
2.  **Respeta el proyecto creado.** No regeneres el proyecto ni
    reemplaces archivos completos sin necesidad. Conserva configuración,
    versiones, identificadores de paquete, nombres de módulos y
    convenciones existentes.
3.  **No hagas cambios especulativos.** Cada dependencia, plugin y
    archivo de configuración debe tener una razón concreta.
4.  **Trabaja por fases pequeñas.** Después de cada fase, compila el
    módulo afectado y corrige los errores antes de continuar.
5.  **No declares que algo funciona sin comprobarlo.** Distingue entre
    compilación, ejecución real y prueba de conexión a Firestore.
6.  **No ocultes errores.** No conviertas excepciones en listas vacías
    ni uses valores por defecto que hagan parecer que Firestore funciona
    cuando ha fallado. Expón estados de carga, vacío y error
    diferenciados.
7.  **Evita duplicaciones.** La lógica de validación y negocio debe
    estar en una única capa compartida, no repetida en Android y
    Desktop.
8.  **Mantén la documentación actualizada.** Registra decisiones,
    comandos, resultados reales, errores y soluciones en `LOG.md`.

Antes de terminar, presenta un resumen de archivos modificados,
decisiones técnicas, comandos ejecutados y verificaciones pendientes.

## 3. Arquitectura y estructura

Estructura real del repositorio:

-   `androidApp`: aplicación Android (`MainActivity`), `google-services.json`
    y plugin Google Services.
-   `desktopApp`: punto de entrada Desktop (`main()`), configuración JVM
    (Java 17) y empaquetado (`compose.desktop { nativeDistributions }`).
    Ya configurado en la tarea #4: no lo cambies salvo necesidad real.
-   `shared`: código común (`commonMain`) y específico (`androidMain`,
    `jvmMain`). Targets `android` y `jvm()` con Java 17 para JVM.
-   `gradle/libs.versions.toml`: catálogo único de versiones y
    dependencias. **Toda versión nueva va aquí.**

Organización del código compartido (adaptar al paquete real
`com.cifpvg.desafio2`):

``` text
shared/src/
  commonMain/kotlin/com/cifpvg/desafio2/
    data/
      model/          (Usuario, Humano, Dios, Prueba, ...)
      repository/     (interfaces e implementaciones Firestore)
    ui/
      navigation/
      screens/
      theme/
  androidMain/kotlin/.../
    data/FirebaseInit.android.kt   (solo si hace falta)
  jvmMain/kotlin/.../
    data/FirebaseInit.jvm.kt
```

No crees `expect/actual` por rutina: úsalo solo cuando exista una
diferencia real entre plataformas.

### Responsabilidades

-   **Modelo:** datos del dominio y reglas básicas.
-   **Repositorio:** encapsula Firestore. La UI y el ViewModel no acceden
    a colecciones ni documentos.
-   **ViewModel:** estado observable (`StateFlow`) y acciones. Sin UIState
    (ver `SKILL.md`).
-   **UI:** pantallas Compose comunes; estados de carga, error y vacío.
-   **Inicialización Firebase:** una sola vez, antes de cualquier uso.

## 4. Modelo de datos y colecciones de Firestore

Colecciones previstas (el diseño definitivo de modelos es la tarea #6;
no lo cambies sin que la tarea actual lo pida):

  -----------------------------------------------------------------------
  Colección          Contenido
  ------------------ ----------------------------------------------------
  `usuarios`         Datos de acceso y perfil: nombre, correo, rol
                     (DIOS/HUMANO), fotoUrl y fotoPublicId (Cloudinary).

  `dioses`           Zeus, Poseidón y Hades con sus atributos.

  `humanos`          Atributos, destino, dios protector, vivo/muerto,
                     fecha de muerte y destino final.

  `pruebas`          Pruebas puntuales y de oráculo (respuesta libre,
                     valoración y elección).

  `asignaciones`     Prueba asignada a un humano y su estado.

  `resultados`       Resultado de cada prueba y destino ganado/perdido.

  `configuracion`    Parámetros del sistema (umbral para el Elíseo,
                     porcentaje de palabras clave, etc.).
  -----------------------------------------------------------------------

Atributos de humanos y dioses: `sabiduria`, `nobleza`, `virtud`,
`maldad`, `audacia` (enteros de 1 a 5). Valores iniciales de los dioses:
Zeus [5, 3, 1, 2, 5], Poseidón [5, 4, 2, 2, 5], Hades [5, 4, 4, 4, 2].

Reglas comunes:

-   El `id` del modelo corresponde al ID del documento; no guardes dos
    identificadores distintos para el mismo documento.
-   Números como enteros, no como texto. No uses `get<Number>()`: lee con
    tipos concretos (`Int`, `Long`) y conversiones controladas.
-   Si un documento no tiene un campo obligatorio o su tipo es
    inesperado, informa del error; no lo conviertas en `""` o `0`.
-   Las imágenes van a Cloudinary; en Firestore solo URL y `public_id`.
    Las credenciales privadas de Cloudinary no van en el código.

## 5. Firebase y Gradle: reglas críticas

### 5.1 Comprueba versiones antes de añadir dependencias

No copies versiones de otro proyecto sin comprobar compatibilidad.
Inspecciona el catálogo de versiones y los plugins ya declarados. Evita
declarar una misma dependencia en varios lugares o mezclar versiones
incompatibles.

El proyecto anterior encontró dos problemas que deben prevenirse:

1.  **GitLive 2.1.0 y Firebase BoM 35.2.0 (proyecto anterior del profesor):** la resolución Android falló
    porque la versión de GitLive utilizada dependía de artefactos
    `*-ktx` que no se resolvían con esa configuración del BoM. En aquel
    proyecto se tuvo que ajustar el BoM a una versión compatible. Esto
    no significa que debas fijar automáticamente `33.2.0`: comprueba las
    versiones actuales y resuelve el grafo real de dependencias.
2.  **Inicialización GitLive en Desktop/JVM:** una llamada a
    `Firebase.initialize(options = options)` sin contexto ni plataforma
    registrada provocó un `NullPointerException` relacionado con
    `android.content.Context`. La implementación JVM de aquella versión
    necesitó inicializar `FirebasePlatform` y proporcionar el contexto
    `Application` esperado por el SDK Java subyacente.

No reproduzcas esos errores ni copies el arreglo anterior a ciegas:
confirma que la versión elegida sigue usando la misma implementación y
API. Si la biblioteca ha cambiado, sigue su documentación y sus ejemplos
correspondientes a esa versión.

### 5.2 Google Services y Firebase Android

-   El plugin `com.google.gms.google-services` se declara con versión en
    el nivel raíz o en el catálogo de versiones, aplicándolo con
    `apply false` en el lugar adecuado para la estructura real.
-   Se aplica **solo en el módulo de aplicación Android** (`androidApp`
    o el nombre real del módulo), no en `shared` ni en Desktop.
-   `google-services.json` debe estar en la ubicación que espera el
    plugin para el módulo Android de aplicación; normalmente
    `androidApp/google-services.json`. 
     >`En este proyecto 'google-services.json' ya está en 'androidApp/'.`
    No lo muevas ni lo modifiques; si hiciera falta, registra el motivo en LOG.md.
-   Comprueba que el `package_name` del JSON coincide exactamente con el
    `applicationId` Android.
-   No edites manualmente el JSON para hacer coincidir identificadores.
    Si no coincide, solicita o descarga la configuración correcta desde
    Firebase Console.
-   No copies el archivo JSON a `shared` ni lo empaquetes en Desktop.
-   No añadas Analytics si no forma parte de los requisitos. Firestore
    no necesita Analytics para funcionar.

### 5.3 GitLive y código compartido

Si se utiliza GitLive para acceder a Firestore desde `commonMain`:

-   Declara los artefactos GitLive necesarios en el source set
    compartido correcto, siguiendo la documentación de la versión
    seleccionada.
-   Usa el BOM y los SDK Firebase nativos Android únicamente donde sean
    necesarios. No asumas que añadir `firebase-firestore` nativo Android
    hace que la API esté disponible en `commonMain`.
-   No mezcles llamadas del SDK nativo Android con llamadas GitLive
    dentro del repositorio común.
-   Comprueba que las dependencias de Android, JVM y commonMain se
    resuelven sin conflictos.
-   Comprueba que las versiones de Kotlin, Kotlin Serialization, Compose
    Multiplatform, Gradle, AGP y GitLive son compatibles entre sí.

Si GitLive no ofrece una ruta Desktop/JVM fiable para las versiones del
proyecto, detente y presenta alternativas antes de construir una
solución híbrida improvisada. No afirmes que Desktop usa el SDK oficial
Android: son entornos distintos.

### 5.4 Repositorios Gradle

Verifica que los repositorios requeridos están declarados en la
configuración centralizada del proyecto (por ejemplo,
`settings.gradle.kts`). No dupliques repositorios sin motivo y no añadas
repositorios obsoletos o inseguros.

## 6. Inicialización por plataforma

La inicialización debe estar separada por plataforma cuando los
requisitos sean distintos.

### Android

-   Usa el mecanismo de inicialización admitido por la biblioteca
    seleccionada y el plugin Google Services.
-   Evita inicializaciones repetidas en recomposiciones de Compose.
-   No llames a la inicialización desde una función composable que se
    ejecute repetidamente.
-   Si la biblioteca requiere inicialización explícita, hazla desde el
    punto de entrada apropiado y documenta por qué.

### Desktop/JVM

-   No supongas que `google-services.json` inicializa Firebase
    automáticamente en Desktop: el plugin Google Services está orientado
    al módulo Android.
-   Obtén las opciones de configuración de Firebase para Desktop
    mediante el mecanismo documentado por la biblioteca elegida. No
    dependas de leer un JSON Android en tiempo de ejecución salvo que la
    biblioteca y el diseño lo requieran expresamente.
-   Si la versión GitLive utilizada requiere registrar
    `FirebasePlatform`, almacenamiento, logger o un contexto JVM
    específico, implementa exactamente la API de esa versión y explica
    cada parte.
-   Inicializa Firebase una sola vez, antes de crear el ViewModel o
    ejecutar consultas.
-   No incluyas claves privadas, credenciales de servicio ni secretos
    administrativos en el cliente Desktop. La configuración pública de
    Firebase de una aplicación cliente no sustituye las reglas de
    seguridad de Firestore.

## 7. Repositorios y operaciones

Un repositorio por área (`UsuarioRepository`, `HumanoRepository`,
`PruebaRepository`, `ConfiguracionRepository`...), con interfaz en
`commonMain`. Ejemplo orientativo:

``` kotlin
interface HumanoRepository {
    fun observeHumanosDeDios(diosId: String): Flow<List<Humano>>
    suspend fun getHumano(id: String): Result<Humano>
    suspend fun saveHumano(humano: Humano): Result<Humano>
}
```

-   Usa una estrategia de errores coherente (`Result` o excepciones) y
    documéntala.
-   Distingue, cuando sea posible, errores de red, permisos,
    configuración, serialización y datos inválidos.
-   Controla la pérdida de conexión (lo exige el enunciado).
-   No uses datos de ejemplo como si fueran reales.

## 8. Interfaz Compose

-   Material 3, interfaz común para Android y Desktop.
-   Estados de carga, error y vacío siempre visibles y diferenciados.
-   Textos de UI preparados para varios idiomas (español, inglés y
    francés) mediante recursos, no escritos a mano en el código.
-   No bloquees el hilo principal; ten en cuenta el mayor espacio en
    Desktop y el desplazamiento vertical en Android.

## 9. Seguridad de Firestore

La seguridad no se resuelve ocultando botones ni validando únicamente en
Compose.

-   Comprueba las reglas de Firestore del proyecto Firebase.
-   No publiques reglas abiertas como `allow read, write: if true` en
    producción.
-   Si se requiere autenticación, define el flujo de autenticación y las
    reglas correspondientes antes de considerar terminada la conexión.
-   No incluyas credenciales de cuentas de servicio ni claves privadas
    en el repositorio.
-   No registres tokens, credenciales ni datos sensibles.
-   Explica qué reglas y configuración necesita el proyecto para probar
    Android y Desktop.

La configuración de cliente (API key, project ID, etc.) no debe tratarse
como un secreto equivalente a una clave privada; la protección de datos
debe descansar en Authentication, reglas y controles del proyecto
Firebase.

## 10. Verificación obligatoria

Adapta las comprobaciones a la tarea, en este orden:

1.  Sync de Gradle y resolución de dependencias.
2.  `.\gradlew :shared:compileKotlinJvm` y compilación Android del shared.
3.  `.\gradlew :androidApp:assembleDebug`
4.  `.\gradlew :desktopApp:run` (arranca la ventana)
5.  Si la tarea toca Firestore: escritura desde Android y lectura desde
    Desktop (y al revés) contra el proyecto Firebase real.
6.  Prueba de error (sin red o con reglas que denieguen) y comprobación
    de que la UI lo informa.

No marques una prueba como realizada si solo has escrito código o
compilado. Registra el comando exacto y el resultado.

## 11. Diagnóstico de errores conocidos de proyectos anteriores.

Estos antecedentes deben servir como lista preventiva, no como receta
automática:

  --------------------------------------------------------------------------------------------
  Síntoma anterior                           Causa identificada        Prevención
  ------------------------------------------ ------------------------- -----------------------
  `Could not find ... firebase-common-ktx`   Incompatibilidad entre    Verificar el árbol de
                                             GitLive 2.1.0,            dependencias y
                                             dependencias KTX          compatibilidad de
                                             transitivas y el BoM      versiones; no fijar
                                             usado.                    versiones por
                                                                       intuición.

  `NullPointerException` al inicializar      La implementación JVM de  Revisar la API y el
  Desktop, con cast a                        aquella versión esperaba  ejemplo JVM exactos de
  `android.content.Context`                  inicialización de         la versión GitLive
                                             `FirebasePlatform` y un   instalada; probar
                                             contexto `Application`.   Desktop por separado.

  `Number is not found` / serializer de      Se solicitó               Usar tipos concretos
  `Number`                                   `doc.get<Number>(...)`;   serializables y probar
                                             `Number` no tiene         la conversión de campos
                                             serializer compatible.    numéricos.

  Datos que desaparecen ante una excepción   Un `catch` podía          Mantener estado de
                                             transformar un error en   error diferenciado;
                                             lista vacía.              nunca simular una
                                                                       consulta vacía.

  Plugin Google Services no encuentra        JSON en una ruta          Verificar ubicación y
  configuración                              incorrecta o              coincidencia exacta del
                                             `package_name` distinto   identificador Android.
                                             del `applicationId`.      
  --------------------------------------------------------------------------------------------

## 12. Gestión de errores y depuración

Cuando aparezca un error:

1.  Copia el mensaje completo y el primer stack trace relevante.
2.  Identifica si ocurre durante Gradle, inicialización, consulta,
    escritura o serialización.
3.  Localiza la versión exacta de la dependencia implicada.
4.  Consulta la API/documentación correspondiente a esa versión.
5.  Formula una hipótesis concreta antes de cambiar código.
6.  Realiza el cambio mínimo.
7.  Repite la compilación o prueba que falló.
8.  Comprueba que el arreglo no rompe la otra plataforma.
9.  Anota causa, solución y verificación en `LOG.md`.

No soluciones errores eliminando dependencias al azar, bajando múltiples
versiones a la vez o añadiendo casts inseguros.

## 13. Registro obligatorio en `LOG.md`

Crea o actualiza `LOG.md` en la raíz del proyecto. Debe incluir:

-   objetivo y estructura inicial encontrada;
-   versiones de Kotlin, Gradle, AGP, Compose, GitLive y Firebase;
-   configuración aplicada a cada módulo;
-   ubicación del archivo de configuración Firebase (sin copiar
    secretos);
-   colección y esquema Firestore;
-   decisiones de arquitectura;
-   inicialización Android y Desktop;
-   comandos ejecutados y resultados;
-   errores encontrados, causa raíz y solución;
-   pruebas realizadas por plataforma;
-   limitaciones conocidas y pasos manuales que deba realizar el
    usuario.

Diferencia claramente entre **realizado**, **compilado**, **probado en
ejecución** y **pendiente de verificar**. No escribas en el LOG que una
conexión funciona si no se ha probado contra el proyecto Firestore real.

## 14. Criterios de aceptación generales

Una tarea solo está terminada cuando:

-   Android compila y arranca.
-   Desktop compila y arranca.
-   Se cumple lo indicado en `INSTRUCTIONS.md` para la tarea.
-   La UI no accede a Firestore y se respeta MVVM.
-   Los errores se muestran de forma comprensible.
-   No se han modificado archivos ajenos a la tarea.
-   `LOG.md` refleja lo realmente hecho y probado.

## 15. Instrucción final al agente

Antes de programar, inspecciona el repositorio y presenta un plan breve
con los módulos y archivos que vas a modificar, y **espera confirmación**.
Si encuentras una incompatibilidad importante (especialmente
GitLive/Firestore en Desktop), explícala antes de introducir una solución
frágil. Implementa por fases, compila Android y Desktop por separado y
actualiza `LOG.md` durante el trabajo.
