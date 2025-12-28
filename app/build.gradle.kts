plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.nhrdf_project_1"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.nhrdf_project_1"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    // Retrofit core
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Gson Converter (for JSON serialization/deserialization)
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // Optional: OkHttp logging interceptor for debugging network requests
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    //viewmodel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    // ViewModel utilities for Compose
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
    // LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")
    //
    implementation("com.github.bumptech.glide:glide:5.0.5")

    // ViewModel core
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")

// LiveData (if you use it)
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")

}