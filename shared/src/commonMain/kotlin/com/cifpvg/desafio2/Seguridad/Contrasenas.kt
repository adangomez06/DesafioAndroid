package com.cifpvg.desafio2.Seguridad

import org.kotlincrypto.hash.sha2.SHA256

// Convierte la contraseña en un hash. El hash no se puede deshacer,
// así que en Firestore nunca se guarda la contraseña real.
fun cifrar(contrasena: String, email: String): String {

    // Se junta el correo con la contraseña. El correo hace de "sal":
    // dos usuarios con la misma contraseña acaban con hashes distintos.
    val texto = email.trim().lowercase() + ":" + contrasena

    // SHA-256 convierte ese texto en 32 bytes
    val bytes = SHA256().digest(texto.encodeToByteArray())

    // Cada byte se escribe como dos letras o números en hexadecimal
    var resultado = ""
    for (b in bytes) {
        resultado += (b.toInt() and 0xff).toString(16).padStart(2, '0')
    }
    return resultado
}