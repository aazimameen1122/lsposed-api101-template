plugins { id("com.android.application") }

android {
    namespace = "com.aazim.lsposedtemplate"
    compileSdk = 35
    buildToolsVersion = "35.0.0"
    defaultConfig {
        applicationId = "com.aazim.lsposedtemplate"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    lint { abortOnError = false }
}

dependencies {
    // Provided by the LSPosed framework at runtime. Never package it.
    compileOnly("io.github.libxposed:api:101.0.1")
}
