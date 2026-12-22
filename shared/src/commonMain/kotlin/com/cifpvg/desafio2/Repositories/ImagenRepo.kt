package com.cifpvg.desafio2.Repositories

import io.ktor.client.HttpClient
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.statement.bodyAsText
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders

data class ImagenSubida(
    val url: String,
    val publicId: String
)

class ImagenRepo {
    private val cloudName = "cybjc99a"
    private val preset = "olimpo_perfiles"
    private val client = HttpClient()

    suspend fun subirImagen(bytes: ByteArray, nombre: String): Result<ImagenSubida> {
        return runCatching {
            val respuesta = client.submitFormWithBinaryData(
                url = "https://api.cloudinary.com/v1_1/$cloudName/image/upload",
                formData = formData {
                    append("upload_preset", preset)
                    append("file", bytes, Headers.build {
                        append(HttpHeaders.ContentDisposition, "filename=\"$nombre\"")
                    })
                }
            )
            val texto = respuesta.bodyAsText()
            val url = leerCampo(texto, "secure_url")
            val publicId = leerCampo(texto, "public_id")
            if (url.isBlank() || publicId.isBlank()) {
                throw IllegalStateException("Respuesta de Cloudinary incompleta")
            }
            ImagenSubida(url, publicId)
        }
    }

    private fun leerCampo(texto: String, campo: String): String {
        val marca = "\"$campo\":\""
        val inicio = texto.indexOf(marca)
        if (inicio == -1) return ""
        val desde = inicio + marca.length
        val fin = texto.indexOf("\"", desde)
        if (fin == -1) return ""
        return texto.substring(desde, fin)
    }
}