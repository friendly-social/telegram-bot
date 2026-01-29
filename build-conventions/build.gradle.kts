plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    google()
    gradlePluginPortal()
}

kotlin {
    jvmToolchain(25)
}

dependencies {
    api(libs.pluginClasspath.kotlin)
    api(libs.pluginClasspath.kover)
    api(libs.pluginClasspath.ksp)
    api(libs.pluginClasspath.detekt)
    api(files((libs).javaClass.superclass.protectionDomain.codeSource.location))
}
