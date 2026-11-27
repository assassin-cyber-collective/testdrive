plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.vxnqr.promax"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.vxnqr.promax"
        minSdk = 30
        targetSdk = 35
        versionCode = 3
        versionName = "3.0"
        buildConfigField("String", "FIREBASE_API_KEY", "\"${providers.gradleProperty("firebaseApiKey").orElse("AIzaSyBsBx5xcfT5YKcgMf7HOSikgCu970zLDYA").get()}\"")
        buildConfigField("String", "DATABASE_URL", "\"https://rat-test-85f55-default-rtdb.asia-southeast1.firebasedatabase.app/\"")
        buildConfigField("String", "PROJECT_ID", "\"rat-test-85f55\"")
    }
    buildFeatures { buildConfig = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}

dependencies { implementation("androidx.core:core-ktx:1.15.0") }
