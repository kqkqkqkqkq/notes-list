plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.detekt)
}

kotlin {
    jvmToolchain(libs.versions.jvm.get().toInt())
}

android {
    namespace = "ru.k.shared_di"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

detekt {
    autoCorrect = true
    config.setFrom("../config/detekt/detekt.yml")
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    // Modules
    implementation(projects.domainNotes)
    implementation(projects.dataNotes)
    implementation(projects.databaseNotes)
    implementation(projects.domainSettings)
    implementation(projects.dataSettings)
    implementation(projects.datastoreSettings)
    // Navigation
    implementation(libs.navigation.cicerone)
    // Koroutines
    implementation(libs.koroutines)
    // Detekt
    detektPlugins(libs.detekt.rules.ktlint.wrapper)
}