plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.edgecameraapp"   // <--- required: set your app namespace here
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.edgecameraapp"
        minSdk = 21
        targetSdk = 36

        // pin a known-good NDK for stable native builds
        ndkVersion = "25.1.8937393"

        ndk {
            // include emulator ABIs so .so is available when running on x86/x86_64 AVDs
            abiFilters += listOf("armeabi-v7a", "arm64-v8a", "x86", "x86_64")
        }

        externalNativeBuild {
            cmake {
                // C++ flags (optional)
                cppFlags += "-std=c++17 -O2 -fexceptions"
            }
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

// In app/build.gradle.kts
dependencies {
    // ... your other dependencies

    // Add CameraX dependencies
    val cameraxVersion = "1.3.4" // A recent stable version
    implementation("androidx.camera:camera-core:$cameraxVersion")
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    implementation("androidx.camera:camera-view:1.4.0") // For PreviewView
    implementation("com.google.android.material:material:1.13.0")


    // Also, let's correct the other dependencies to stable versions
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.activity:activity-ktx:1.8.2") // Use KTX version
}
