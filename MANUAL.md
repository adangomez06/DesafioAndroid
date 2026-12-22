# Desafío Olimpo: manual de instalación y de uso

Aplicación hecha con Kotlin Multiplatform y Compose Multiplatform. Funciona en Android y en escritorio (Windows, macOS y Linux). Los datos se guardan en Firebase Cloud Firestore, las imágenes en Cloudinary, y las dos versiones comparten los mismos datos.

## 1. Requisitos

- JDK 17.
- Android Studio reciente, que admita el plugin de Android 9.3 (AGP 9.3.1).
- Android SDK 37 instalado desde el SDK Manager. La app necesita Android 9 (API 28) o superior.
- Conexión a internet. Sin ella la app avisa con el mensaje "Sin conexión a internet".
- No hace falta instalar Gradle. El proyecto trae su propio `gradlew` (Gradle 9.9.3).

## 2. Instalación

1. Clona el repositorio y ábrelo con Android Studio (File, Open, la carpeta del proyecto).
2. Espera a que termine la sincronización de Gradle. La primera vez tarda varios minutos.
3. Si Android Studio dice "SDK location not found", acepta que cree el archivo `local.properties` o créalo en la raíz con la ruta de tu SDK, por ejemplo:
   `sdk.dir=C\:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk`
   Este archivo es de cada ordenador y no se sube a GitHub.

### Configuración que ya viene en el proyecto

No hay que pedir ni copiar ninguna clave para ejecutar la app:

- **Firebase en Android:** el archivo `androidApp/google-services.json` ya está en el repositorio.
- **Firebase en escritorio:** la configuración está en `desktopApp/src/main/kotlin/com/cifpvg/desafio2/IniciarFirebase.kt`. Usa los datos de la aplicación web del proyecto de Firebase.
- **Cloudinary:** el nombre de la cuenta (`cloudName`) y el preset de subida (`preset`) están en `shared/src/commonMain/kotlin/com/cifpvg/desafio2/Repositories/ImagenRepo.kt`. El preset es de tipo *unsigned*, así que no se necesita ninguna clave privada y no hay ninguna en el código.

## 3. Ejecutar la aplicación

**Android**
1. Arranca un emulador (API 28 o superior) con internet, o conecta un móvil con la depuración USB activada.
2. En la barra superior elige la configuración `androidApp` y pulsa Run.
3. También se puede compilar con `.\gradlew :androidApp:assembleDebug` (en macOS o Linux, `./gradlew`).

**Escritorio**
- Desde la terminal, en la raíz del proyecto: `.\gradlew :desktopApp:run`
- O con la configuración `desktopApp` del botón Run de Android Studio.
- Para generar un instalador: `.\gradlew :desktopApp:packageMsi` en Windows, `packageDmg` en macOS y `packageDeb` en Linux.

**Pruebas automáticas**
- Android: `.\gradlew :shared:testAndroidHostTest`
- Escritorio: `.\gradlew :shared:jvmTest`

## 4. Primer arranque y datos iniciales

Al abrir la app por primera vez se crean solos, si no existían, los tres dioses principales y la configuración del sistema. No hay que hacer nada a mano en Firebase.

### Usuarios del sistema

| Rol | Nombre | Correo | Contraseña |
|---|---|---|---|
| Dios | Zeus | zeus@olimpo.com | zeus123 |
| Dios | Poseidón | poseidon@olimpo.com | poseidon123 |
| Dios | Hades | hades@olimpo.com | hades123 |
| Humano de ejemplo | Ejemplo | ejemplo@gmail.com | ejemplo |

Los dioses tienen estos atributos (sabiduría, nobleza, virtud, maldad, audacia): Zeus 5, 3, 1, 2, 5. Poseidón 5, 4, 2, 2, 5. Hades 5, 4, 4, 4, 2.

El humano de ejemplo no existe de entrada, se crea de una de estas dos formas:
- **Desde un dios (recomendado):** entra como Zeus, pulsa Crear humanos y rellena el nombre, `ejemplo@gmail.com` y la contraseña `ejemplo`. Queda bajo la protección de Zeus.
- **Desde el registro:** pulsa Crear cuenta en la pantalla de entrada. En este caso el dios protector se asigna al azar entre los tres, y solo ese dios podrá enviarle pruebas.

Las contraseñas no se guardan en claro. Se guarda un hash SHA-256 calculado con el correo, y el login compara hashes.

## 5. Uso de la aplicación

### Entrar y registrarse
- En la pantalla de entrada se escribe el correo y la contraseña. La app detecta el rol y abre la pantalla del humano o la del dios.
- Un humano nuevo se registra con nombre, correo y contraseña de al menos 6 caracteres. Al registrarse recibe valores aleatorios de 1 a 5 en sus cinco atributos y un dios protector al azar.
- Si falla la conexión o los datos no son correctos, se muestra un mensaje en rojo en la misma pantalla.

### Menú
Todas las pantallas tienen una barra superior con el menú lateral (la hamburguesa), el menú de opciones con Mi perfil y Cerrar sesión, y una barra inferior para ir al inicio o al perfil. Cerrar sesión pide confirmación.

### Perfil
Muestra el nombre, el correo, el rol y los cinco atributos de quien ha entrado.

### Humano
- **Inicio:** avisa de cuántas pruebas tiene pendientes y da acceso a Ver mis pruebas y Ver mis características.
- **Mis pruebas:** lista las pendientes y las resueltas. Al pulsar una pendiente se abre para resolverla.
- **Resolver una prueba:**
  - Puntual: se pulsa Responder y el resultado depende de su atributo y de la dificultad de la prueba.
  - Oráculo de respuesta libre: se escribe la respuesta. Se supera si contiene suficientes palabras clave.
  - Oráculo de valoración: se elige un número del 1 al 5.
  - Oráculo de elección: se elige una de las dos opciones.

  Después se muestra si se ha superado y cuánto destino se ha ganado o perdido. Una prueba resuelta no se puede repetir.
- **Mis características:** atributos y destino con barras de progreso, en solo lectura.
- **Si el humano muere:** al entrar solo ve un resumen de su vida y dónde ha acabado (Campos Elíseos o Tártaro).

### Dios
En el inicio hay un botón por cada función:
- **Mis pruebas:** lista las pruebas que ha creado el dios. Con Nueva puntual se indica título, descripción, atributo a prueba, dificultad de 1 a 100 y el destino que se gana y se pierde. Con Nueva de oráculo se elige el tipo (respuesta libre, valoración o elección) y se escriben la pregunta y sus datos: las palabras clave separadas por comas, o las dos opciones con su valor de 1 a 5. Al pulsar una prueba se edita.
- **Crear humanos:** nombre (hay un botón de Nombre aleatorio con los nombres que proponen los dioses), correo y contraseña. El humano queda bajo la protección del dios que lo crea y ya está activo. Se pueden crear tantos como se quiera, seguidos.
- **Asignar pruebas:** se elige una de las pruebas del dios en el desplegable, se marcan los humanos que protege (hay botones Todos y Ninguno) y se pulsa Asignar. Si un humano ya tenía esa prueba, no se repite.

## 6. Idiomas

La aplicación está preparada en español, inglés y francés. Usa el idioma del sistema: en Android el del móvil o emulador, y en escritorio el del sistema operativo.

## 7. Datos en Firestore

| Colección | Contenido |
|---|---|
| usuarios | Dioses y humanos, con atributos, destino, dios protector y datos de la foto |
| pruebas | Pruebas puntuales y de oráculo creadas por los dioses |
| asignaciones | Qué prueba tiene cada humano y si la ha resuelto |
| resultados | Historial de pruebas resueltas, con el destino obtenido |
| configuracion | Parámetros del sistema, como el porcentaje de palabras clave y el destino mínimo para los Campos Elíseos |

Las imágenes no se guardan en Firestore. Se suben a Cloudinary y en el usuario solo se guarda la URL y el identificador público.

## 8. Problemas frecuentes

- **El emulador no carga datos o dice "Sin conexión a internet":** revisa el wifi del emulador, o reinícialo con Cold Boot.
- **"SDK location not found" al sincronizar:** falta `local.properties`, mira el paso 3 de la instalación.
- **La sincronización de Gradle falla:** comprueba que Android Studio usa el JDK 17 (Settings, Build Tools, Gradle, Gradle JDK).
- **La app no lee ni escribe datos de repente:** las reglas de Firestore pueden haber caducado. Se revisan en la consola de Firebase, en Firestore Database, pestaña Reglas.
- **No puedo entrar con un dios:** los dioses se crean al abrir la app con conexión. Si se borraron de Firestore, basta con reiniciar la app.
