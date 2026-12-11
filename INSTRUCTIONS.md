# Tarea 8 - Cargar dioses y parámetros iniciales

Al abrir la app tienen que estar en Firestore los tres dioses y la configuración. Si ya están, no se tocan.

## Dioses
Usuario con rol `"dios"` en la colección `"usuarios"`, con id fijo y email `<id>@olimpo.com`:
- `zeus`: Zeus, atributos `5, 3, 1, 2, 5`
- `poseidon`: Poseidón, atributos `5, 4, 2, 2, 5`
- `hades`: Hades, atributos `5, 4, 4, 4, 2`

## Configuración
- Modelo `Configuracion` (`destinoMinimoEliseo = 50`, `porcentajePalabrasClave = 70`).
- Guardado en el documento `"general"` de la colección `"configuracion"`.
- Repositorio `ConfiguracionRepository` sencillo como los demás.

## Repositorios e inicialización
- En `UsuarioRepository` añadir `existeUsuario(id)`.
- Para guardar los dioses usar `actualizarUsuario`.
- Crear `DatosIniciales.kt` en `com.cifpvg.desafio2` (no en `Repositories`, porque no es un repositorio) con una función `suspend cargarDatosIniciales()` que cree lo que falte usando los repositorios.
- Llamarla justo después de inicializar Firebase, en `MainActivity` para Android y en `main()` para Desktop, sin bloquear la apertura de la app.
- Si falla, que se escriba el error por consola.

## Reglas y seguimiento
- No hacer pantallas ni cambiar los otros modelos.
- Código corto y sin comentarios de "más adelante".
- Antes de empezar indicar qué archivos se van a tocar.
- Al acabar probar Android y Desktop y apuntarlo en `LOG.md`.