Falta la librería de iconos en el módulo shared. Hay que añadirla
guardando la versión en gradle/libs.versions.toml, como las demás.

1. En [versions] añade materialIcons = "1.7.3".

2. En [libraries] añade material-icons-core, con módulo
   org.jetbrains.compose.material:material-icons-core y version.ref = "materialIcons".

3. En shared/build.gradle.kts, dentro de commonMain.dependencies,
   añade implementation(libs.material.icons.core) junto a las otras.

No cambies nada más ni toques versiones que ya existen. Si algún alias
ya existe con otro nombre, dímelo en lugar de duplicarlo.

Comprueba que compila con .\gradlew :androidApp:assembleDebug
