plugins {
    // Sejak Android Gradle Plugin 9, dukungan Kotlin sudah termasuk di plugin ini
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.parcelize") // untuk anotasi @Parcelize
}

android {
    namespace = "com.jhon.tatasurya"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.jhon.tatasurya"
        minSdk = 30 // reviewer Dicoding memakai emulator SDK 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true // pengganti findViewById
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.cardview:cardview:1.0.0")
}
