plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.cognimirror"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.cognimirror"
        minSdk = 34
        targetSdk = 35
    }
    buildFeatures { compose = true }
}

dependencies {
    implementation(project(":shared"))
    implementation(libs.androidx.compose.bom)
}