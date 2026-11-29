plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.humtone.studio"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.humtone.studio"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "1.1"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
