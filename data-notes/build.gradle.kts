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
    implementation(project(":domain-notes"))
    implementation(project(":shared-coroutines"))
    implementation(libs.kotlinx.datetime)
    // Detekt
    detektPlugins(libs.detekt.rules.ktlint.wrapper)
}
