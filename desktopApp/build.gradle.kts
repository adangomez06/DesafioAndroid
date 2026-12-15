import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

// Tarea 4 -> Configurar JVM y empaquetado de Desktop

kotlin {
    jvmToolchain(libs.versions.jvmTarget.get().toInt()) // la misma version de java que en el shared
}
//----------

dependencies {
    implementation(project(":shared"))

    implementation(libs.gitlive.firebase.firestore)
    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutinesSwing)

    implementation(libs.compose.uiToolingPreview)
}

compose.desktop {
    application {
        mainClass = "com.cifpvg.desafio2.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "DesafioOlimpo"
            packageVersion = libs.versions.appDesktop.get()
        }

    }
}
