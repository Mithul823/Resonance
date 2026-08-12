plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.resonance.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.resonance.app"
        minSdk = 26
        targetSdk = 34

        versionCode = 1
        versionName = "0.1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    implementation(project(":packages:domain"))
    implementation(project(":packages:playback"))
    implementation(project(":packages:library"))
    implementation(project(":packages:providers"))
    implementation(project(":packages:source-resolver"))
    implementation(project(":packages:recommendations"))
    implementation(project(":packages:shared"))

    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.6")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.0")
}
