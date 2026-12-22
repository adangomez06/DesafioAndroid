Hay que terminar de traducir la app al español, inglés y francés.
Las pantallas nuevas tienen los textos escritos dentro del código.

1. Mira los tres strings.xml de shared/src/commonMain/composeResources
   (values, values-en y values-fr). Si ya existe un texto igual, usa su
   nombre. Los tres archivos tienen que tener los mismos nombres.

2. Pasa a los tres strings.xml los textos de estos archivos:
   - Screens/Dios y Screens/Humano, todas las pantallas
   - los títulos de AppNavHost y NavegacionDios
   - el botón Aceptar de Componentes.kt
   Pon los nombres en español, en minúsculas y con guion bajo.
   Cambia cada texto por stringResource(Res.string.nombre).
   Si el texto lleva un dato, usa %1$s (texto) o %1$d (número) en el xml.

3. Los mensajes de error de los ViewModels también se traducen. Ahí no vale
   stringResource, se usa getString(Res.string.nombre), que es suspend
   (org.jetbrains.compose.resources.getString). Por eso mensajeDeError y las
   funciones validar pasan a ser suspend, y la llamada a validar se mueve
   dentro del viewModelScope.launch. Hazlo en LoginViewModel,
   RegistroViewModel, CrearHumanoVM, AsignarPruebasVM, FormularioPruebaVM,
   FormularioOraculoVM y ResolverPruebaVM. Cambia solo lo necesario.

4. No traduzcas los valores que se guardan en Firestore (sabiduria, puntual,
   libre, humano, etc.).

No toques nada más.

Comprueba que compila con
.\gradlew :androidApp:assembleDebug
y con
.\gradlew :desktopApp:compileKotlin
No ejecutes la app.
