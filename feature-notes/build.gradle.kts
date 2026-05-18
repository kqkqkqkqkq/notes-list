plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.detekt)
}

kotlin {
    jvmToolchain(libs.versions.jvm.get().toInt())
}

android {
    namespace = "com.example.feature_notes"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        viewBinding = true
        compose = true
    }
}

detekt {
    autoCorrect = true
    config.setFrom("../config/detekt/detekt.yml")
}

dependencies {
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.legacy.support.v4)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.material)

    // DateTime
    implementation(libs.kotlinx.datetime)

    // Shimmer Effect
    implementation(libs.shimmer)

    // Fragments
    implementation(libs.androidx.fragment.ktx)

    // Modules
    implementation(projects.domainNotes)
    implementation(projects.domainSettings)
    implementation(projects.sharedCompose)
    implementation(projects.sharedNoteView)
    implementation(projects.sharedNoteStackView)
    implementation(projects.sharedDi)

    // KoTEA
    implementation(libs.bundles.kotea)

    // Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.bundles.firebase)

    // Navigation
    implementation(libs.navigation.cicerone)

    // Koroutines
    implementation(libs.koroutines)

    // Detekt
    detektPlugins(libs.detekt.rules.ktlint.wrapper)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.kaspresso)
}
