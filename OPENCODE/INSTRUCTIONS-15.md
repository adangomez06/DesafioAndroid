INSTRUCTIONS-15: subir imágenes a Cloudinary

Las librerías ya están puestas (ya hechas). Ahora hay tres cosas.

Paso 1. En Models/Usuario.kt añade al final del data class estos campos, con coma en el anterior. Si estaVivo ya está, no lo repitas:
val estaVivo: Boolean = true,
val fotoUrl: String = "",
val fotoPublicId: String = ""

Paso 2. En Repositories/ResultadoRepo.kt, en registrarResultado, cuando se crea el Usuario campo por campo, añade al final estaVivo = humano.estaVivo, fotoUrl = humano.fotoUrl y fotoPublicId = humano.fotoPublicId.

Paso 3. Crea Repositories/ImagenRepo.kt en commonMain. Tiene una función suspend subirImagen(bytes: ByteArray, nombre: String): Result<ImagenSubida> que envía la imagen con Ktor a:
https://api.cloudinary.com/v1_1/$cloudName/image/upload
con el campo upload_preset y el campo file. Cloudinary responde con un JSON. De ahí sacas secure_url y public_id y devuelves Result.success(ImagenSubida(url, publicId)). Si falla, Result.failure. ImagenSubida es un data class con url y publicId. Deja cloudName = "TU_CLOUD_NAME" y preset = "TU_PRESET", yo los cambio. No pongas ninguna clave privada.

Cuando acabes compila con .\gradlew :desktopApp:compileKotlin y .\gradlew :androidApp:assembleDebug. No ejecutes la app ni toques otros archivos.
