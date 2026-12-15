Hay que preparar la app para tres idiomas: español, inglés y francés.
Ahora todos los textos de las pantallas están escritos dentro del código.
Hay que sacarlos a archivos de recursos y leerlos con stringResource.

1. Crea estas carpetas dentro de shared/src/commonMain/composeResources/:
   - values, con strings.xml en español. Es el idioma por defecto.
   - values-en, con strings.xml en inglés.
   - values-fr, con strings.xml en francés.
   Las tres tienen que tener exactamente los mismos nombres de texto.

2. Busca todos los textos que se ven en pantalla en estos archivos:
   - la pantalla de login
   - la pantalla de registro
   - LayoutPrincipal, es decir, el menú lateral, la barra de arriba, la
     de abajo y los diálogos
   - PerfilScreen
   - los textos de las pantallas de Home que hay en AppNavHost
   Pásalos a los tres strings.xml. Pon los nombres en español, en minúsculas
   y con guion bajo, por ejemplo entrar, correo, cerrar_sesion.

3. En cada archivo, cambia Text("...") por Text(stringResource(Res.string.nombre)).
   Si el texto lleva un dato, como el nombre del usuario, usa un parámetro
   (%1$s en el xml) y pásalo a stringResource. Mira cuál es el package de
   Res en el proyecto, no lo inventes.

4. Si un texto lleva apóstrofo o comillas en el xml, escápalo bien.
   Si algo no está claro en francés o en inglés, traduce de forma sencilla.

5. No toques los ViewModels ni los mensajes de error que salen de ellos.
   Eso se hace en otra tarea.

6. Si falta alguna dependencia o configuración de recursos en
   shared/build.gradle.kts o en libs.versions.toml, dímelo antes de
   cambiarla.

No cambies nada más.

Comprueba que compila con
.\gradlew :androidApp:assembleDebug
y con
.\gradlew :desktopApp:compileKotlin
No ejecutes la app.
