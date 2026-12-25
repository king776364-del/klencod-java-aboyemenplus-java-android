plugins { id("com.android.application") }

android {
    namespace = "com.aboyemen.plus"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.aboyemen.plus"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    packaging { resources.excludes += "/META-INF/{AL2.0,LGPL2.1}" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity:1.10.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    // النسخة القديمة org.webrtc:google-webrtc:1.0.32006 لم تعد منشورة على Maven Central.
    // هذا البديل يحافظ على حزم org.webrtc نفسها ومتاح من Maven Central.
    implementation("com.infobip:google-webrtc:1.0.45036")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}
