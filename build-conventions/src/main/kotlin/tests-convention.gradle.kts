import org.gradle.accessors.dm.LibrariesForLibs

plugins {
    id("jvm-convention")
}

val libs = the<LibrariesForLibs>()

dependencies {
    implementation(libs.kotlinx.coroutines.test)
    implementation(libs.kotlin.test)
    implementation(libs.mockk)
}

tasks.withType<Test> {
    useJUnitPlatform()
}
