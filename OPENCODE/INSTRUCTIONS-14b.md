La app de escritorio da este error al abrirse: "Default FirebaseApp is not
initialized". Pasa porque en escritorio nadie arranca Firebase.

Hay que arrancarlo en desktopApp, antes de abrir la ventana.

1. Crea un archivo nuevo, IniciarFirebase.kt, junto a main.kt, con una
   función iniciarFirebase().

2. Dentro de esa función, primero prepara Firebase para escritorio con
   FirebasePlatform.initializeFirebasePlatform. Usa un objeto que guarde
   los datos en un mapa en memoria.

3. Después inicia Firebase con Firebase.initialize(Application(), opciones).
   Las opciones son apiKey, applicationId y projectId. El projectId es
   "dioses-211bf". En apiKey y applicationId escribe TU_API_KEY y TU_APP_ID,
   que los cambio yo después.

4. En main.kt, el orden tiene que ser este: primero iniciarFirebase(),
   luego la carga de datos iniciales que ya hay, y al final abrir la
   ventana con application. El main pasa a ser una función normal con
   llaves, no fun main() = application.

No cambies nada más. Si ves que otro archivo también inicia Firebase en
escritorio, avísame sin borrarlo.

Para comprobar que compila: .\gradlew :desktopApp:compileKotlin
No lo ejecutes.
