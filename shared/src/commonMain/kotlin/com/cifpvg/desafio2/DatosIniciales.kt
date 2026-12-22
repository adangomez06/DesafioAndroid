package com.cifpvg.desafio2

import com.cifpvg.desafio2.Models.Atributos
import com.cifpvg.desafio2.Models.Configuracion
import com.cifpvg.desafio2.Models.Usuario
import com.cifpvg.desafio2.Repositories.ConfiguracionRepository
import com.cifpvg.desafio2.Repositories.UsuarioRepository
import com.cifpvg.desafio2.Seguridad.cifrar

suspend fun cargarDatosIniciales() {
    val usuarioRepository = UsuarioRepository()
    val configuracionRepository = ConfiguracionRepository()

    val dioses = listOf(
        Usuario(
            id = "zeus",
            nombre = "Zeus",
            email = "zeus@olimpo.com",
            contrasena = cifrar("zeus123", "zeus@olimpo.com"),
            rol = "dios",
            atributos = Atributos(sabiduria = 5, nobleza = 3, virtud = 1, maldad = 2, audacia = 5)
        ),
        Usuario(
            id = "poseidon",
            nombre = "Poseidón",
            email = "poseidon@olimpo.com",
            contrasena = cifrar("poseidon123", "poseidon@olimpo.com"),
            rol = "dios",
            atributos = Atributos(sabiduria = 5, nobleza = 4, virtud = 2, maldad = 2, audacia = 5)
        ),
        Usuario(
            id = "hades",
            nombre = "Hades",
            email = "hades@olimpo.com",
            contrasena = cifrar("hades123", "hades@olimpo.com"),
            rol = "dios",
            atributos = Atributos(sabiduria = 5, nobleza = 4, virtud = 4, maldad = 4, audacia = 2)
        )
    )

    dioses.forEach { dios ->
        val existe = usuarioRepository.existeUsuario(dios.id).getOrThrow()
        if (!existe) {
            usuarioRepository.actualizarUsuario(dios).getOrThrow()
        }
    }

    val existeConfiguracion = configuracionRepository.existeConfiguracion("general").getOrThrow()
    if (!existeConfiguracion) {
        configuracionRepository.guardarConfiguracion("general", Configuracion()).getOrThrow()
    }
}