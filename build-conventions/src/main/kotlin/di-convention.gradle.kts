import org.gradle.accessors.dm.LibrariesForLibs
import org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask

plugins {
    id("detekt-convention")
    id("jvm-convention")
    id("com.google.devtools.ksp")
}

val libs = the<LibrariesForLibs>()

dependencies {
    implementation(libs.koin.core)
    implementation(libs.koin.annotations)
    //"kspCommonMainMetadata"(libs.koin.ksp.compiler)
}

ksp {
    allWarningsAsErrors = true
}
//
//kotlin.sourceSets.all {
//    kotlin.srcDir("build/generated/ksp/metadata/commonMain/kotlin")
//}
//
//tasks.withType(KotlinCompilationTask::class.java).configureEach {
//    if(name != "kspCommonMainKotlinMetadata") {
//        dependsOn("kspCommonMainKotlinMetadata")
//    }
//}
