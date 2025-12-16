plugins {
    id("com.android.application")
    id("kotlin-android")

    // ✅ إضافة Firebase
    id("com.google.gms.google-services")

    // Flutter plugin (لازم يكون آخر واحد)
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.hospital_app"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        applicationId = "com.example.hospital_app"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

dependencies {
    // ✅ Firebase BOM
    implementation(platform("com.google.firebase:firebase-bom:33.4.0"))

    // Firebase Core (ضروري)
    implementation("com.google.firebase:firebase-analytics")
}

flutter {
    source = "../.."
}