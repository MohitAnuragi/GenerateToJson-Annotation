plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    kotlin("jvm") version "2.0.21" apply false

    id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply false


}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}