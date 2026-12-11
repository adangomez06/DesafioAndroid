# Tarea 7 - Repositorios Firestore

Hay que hacer los repositorios para leer y guardar en Firestore. Firebase ya funciona y los modelos están en com.cifpvg.desafio2.Models (Usuario, Atributos y Prueba). Usuario vale para humanos y dioses, se distinguen por el rol, y van todos en la colección "usuarios".

Los repositorios van en una carpeta Repositories al lado de Models. Sin carpeta data y sin interfaces, solo dos clases:

UsuarioRepository (colección "usuarios"): getUsuario, crearUsuario, actualizarUsuario y getHumanosDeDios (filtrando por diosProtectorId).

PruebaRepository (colección "pruebas"): getPrueba, crearPrueba, actualizarPrueba y getPruebasDeDios (filtrando por diosId).

Lo quiero sencillo: cada clase con una propiedad para su colección y funciones suspend de dos o tres líneas que devuelvan Result usando runCatching. Al crear, que devuelva el id que genera Firestore, y al leer, que meta el id del documento en el objeto con copy. Usa GitLive, que es lo que ya tenemos.

En los modelos solo hace falta añadir @Serializable y cambiar palabrasClave de Prueba a List<String> = emptyList().

No hagas pantallas, ViewModels, datos iniciales ni archivos de prueba, y no toques Gradle ni Firebase salvo que falte el plugin de serialización. Sin comentarios de "más adelante" ni cosas que no se han pedido.

Antes de empezar dime qué archivos vas a crear o cambiar. Al acabar comprueba que compila Android y que arranca Desktop, y apunta en LOG.md lo que has hecho.
