# Desafío Olimpo - Instrucciones para el agente

Proyecto de 2º DAM (CIFP Virgen de Gracia). App en Kotlin Multiplatform con Compose Multiplatform para Android y Desktop. Los datos van en Firebase Firestore y las imágenes en Cloudinary. Somos tres trabajando a la vez, cada uno en su rama feature/... que sale de dev.

El enunciado completo está en enunciado.md si lo necesitas. Cada vez solo hacemos una tarea, la que diga INSTRUCTIONS.md. No adelantes trabajo de otras.

## Cómo está montado

- androidApp: la app de Android. Aquí está google-services.json.
- desktopApp: la app de escritorio. Ya tiene Java 17 y el empaquetado configurado, no lo cambies.
- shared: el código común. Lo nuestro va en shared/src/commonMain/kotlin/com/cifpvg/desafio2/
  - Models: los modelos (Usuario, Atributos, Prueba...)
  - Repositories: los repositorios que hablan con Firestore
  - las pantallas y ViewModels cuando lleguen
- gradle/libs.versions.toml: todas las versiones y dependencias van aquí, nunca a mano en los build.gradle.kts.

No usamos carpeta data. No crees carpetas, interfaces ni clases que no se hayan pedido. Solo usa androidMain o jvmMain cuando de verdad haya algo distinto entre plataformas.

## Firebase

Usamos GitLive (dev.gitlive:firebase-firestore) porque el SDK oficial no funciona en Desktop. Firebase ya se inicializa en Android y en Desktop, no lo toques salvo que la tarea lo pida.

Usuario vale para humanos y dioses, se distinguen por el campo rol, y van todos en la colección "usuarios". Las pruebas van en "pruebas". El id de los objetos es el id del documento de Firestore.

Cosas que ya nos han dado problemas:
- Si GitLive choca con la BoM de Firebase, quita los artefactos -ktx y usa la versión de BoM que funcione.
- Las bibliotecas de Firebase para Desktop necesitan Java 17.
- No uses get<Number>() al leer: falla en Android. Lee Int o Long directamente.
- Si falta el plugin de serialización, los modelos no se pueden leer ni guardar.

Nunca metas claves privadas, cuentas de servicio ni credenciales de Cloudinary en el código, y no subas google-services.json.

## Cómo queremos el código

- Sencillo. Funciones cortas, que se entiendan leyéndolas una vez.
- Pantalla -> ViewModel -> Repository -> Firestore. La pantalla no toca Firestore.
- Las funciones de los repositorios devuelven Result con runCatching. Si algo falla, que se vea el error, no devuelvas listas vacías.
- Nombres como los que ya hay en el proyecto.
- Nada de comentarios "más adelante", TODO, código de prueba o cosas "por si acaso".
- No toques archivos que no tengan que ver con la tarea: puede que un compañero los esté cambiando.
- No hagas commits ni push, eso lo hacemos nosotros.

## Al trabajar

Antes de cambiar nada, dime qué archivos vas a crear o tocar y espera a que te diga que sí.

Al terminar, comprueba que compila Android (.\gradlew :androidApp:assembleDebug) y que arranca Desktop (.\gradlew :desktopApp:run). Si algo no lo has podido probar, dilo.

Apunta en LOG.md, en la raíz, lo que has hecho: dependencias añadidas y dónde, archivos creados o cambiados, problemas que hayan salido y cómo se arreglaron, y los comandos que has ejecutado.
