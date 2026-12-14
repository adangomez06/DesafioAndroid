# Tarea 10 - Cambio en UsuarioRepository: buscar usuario por email

Para el registro necesitamos saber si ya existe un usuario con un correo. En UsuarioRepository (Repositories) añade una función getUsuarioPorEmail(email) que busque en la colección "usuarios" los documentos con ese email y devuelva el primero, o null si no hay ninguno. Con el mismo estilo que las demás: suspend, que devuelva Result<Usuario?> con runCatching y que meta el id del documento en el usuario con copy.

En Usuario (Models) añade un campo contrasena de tipo String con valor por defecto "", justo debajo de email.

No toques nada más, ni los otros repositorios ni pantallas. Sin comentarios de "más adelante".

Antes de empezar dime qué archivos vas a cambiar. Al acabar comprueba que compila Android (.\gradlew :androidApp:assembleDebug) y apúntalo en LOG.md.
