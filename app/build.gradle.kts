android {
    namespace = "com.example.neuralhealth"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.neuralhealth"
        minSdk = 28
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // --- ADDED THESE TWO BLOCKS ---
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = "17"
    }
    // ------------------------------

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11"
    }
}
