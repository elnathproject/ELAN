plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Fixed signing key from the repository secrets (ELAN_KEYSTORE_BASE64, decoded by the workflow into
// the file named by ELAN_KEYSTORE, and ELAN_KEYSTORE_PASSWORD). With the same key every new version
// installs over the previous one and keeps the settings. Without it (F-Droid) the build is unsigned.
val releaseKeystore: String? = System.getenv("ELAN_KEYSTORE")

android {
    namespace = "com.ciccarelli.countdown"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.alessandrociccarelli.elan"
        minSdk = 26
        targetSdk = 34
        versionCode = 8
        versionName = "1.0.7"
    }

    signingConfigs {
        if (releaseKeystore != null) {
            create("release") {
                storeFile = file(releaseKeystore)
                storePassword = System.getenv("ELAN_KEYSTORE_PASSWORD")
                keyAlias = "elan"
                keyPassword = System.getenv("ELAN_KEYSTORE_PASSWORD")
                storeType = "pkcs12"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (releaseKeystore != null) signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
