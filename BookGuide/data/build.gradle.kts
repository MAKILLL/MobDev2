plugins {
    id("com.android.library")
}

android {
    namespace = "ru.mirea.lotov.bookguide.data"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(project(":domain"))

    // Room (локальная БД)
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    // Firebase Auth (авторизация)
    implementation("com.google.firebase:firebase-auth:23.1.0")
}
