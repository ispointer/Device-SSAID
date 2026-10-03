plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.aantik.far"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.aantik.far"
        minSdk = 24
        targetSdk = 34
        versionCode = (1..999999).random()
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
//            isMinifyEnabled = true
//            isShrinkResources = true
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    compileOnly(libs.xposed.api)
    implementation(libs.reandroid.arsclib)
    implementation(libs.hiddenapibypass)
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}