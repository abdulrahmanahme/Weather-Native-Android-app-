plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}
android {
    namespace = "com.example.weatherapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.weatherapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

    dependencies {
        // Compose
        implementation("androidx.compose.material3:material3:1.4.0")
        implementation("androidx.compose.material:material-icons-extended:1.7.8")

        // Retrofit
        implementation("com.squareup.retrofit2:retrofit:3.0.0")
        implementation("com.squareup.retrofit2:converter-gson:3.0.0")

        // Hilt
        implementation("com.google.dagger:hilt-android:2.59.2")
        ksp("androidx.hilt:hilt-compiler:1.4.0")
        ksp("com.google.dagger:hilt-compiler:2.59.2")
        implementation("androidx.hilt:hilt-common:1.4.0")
        implementation("androidx.hilt:hilt-work:1.4.0")
        implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

        // Navigation
        implementation("androidx.navigation:navigation-compose:2.9.6")

        // ViewModel
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
        implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")

        // Coroutines
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

        // Location
        implementation("com.google.android.gms:play-services-location:21.3.0")

        // Glance Widget
        implementation("androidx.glance:glance-appwidget:1.2.0")
        implementation("androidx.glance:glance-material3:1.2.0")

        // WorkManager
        implementation("androidx.work:work-runtime-ktx:2.10.0")
    }


