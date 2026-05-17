plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
    alias(libs.plugins.detekt)
}
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
    }
}
detekt {
    autoCorrect = true
    config.setFrom("../config/detekt/detekt.yml")
}
dependencies {
    // Koroutines
    implementation(libs.koroutines)
    implementation(libs.kotlinx.coroutines.core)
    // Detekt
    detektPlugins(libs.detekt.rules.ktlint.wrapper)
}