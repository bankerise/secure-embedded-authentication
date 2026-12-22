plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("com.facebook.react")
}

// The typed DSL: AGP 9.2 (React Native 0.89) refuses the deprecated `android {}` accessor, older AGPs accept both
extensions.configure<com.android.build.api.dsl.LibraryExtension> {
    namespace = "com.bankerise.seareactnative"
    // The app's compileSdk when it is newer: the libraries of recent React Native versions refuse 35
    compileSdk = maxOf(35, rootProject.findProperty("compileSdkVersion")?.toString()?.toIntOrNull() ?: 35)

    defaultConfig {
        minSdk = 24
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
        debug {
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// Per-task compilerOptions (Kotlin 1.8+): `kotlinOptions` is an error with AGP 9.2
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
}

// sea-core-android is resolved from Maven Central (com.bankerise), which
// every React Native app already declares — no extra repository or
// credentials needed on the consumer side. Published by
// .github/workflows/sea-core-android.yml.
val seaCoreAndroidVersion = "0.0.2"

dependencies {
    implementation("com.bankerise:sea-core-android:$seaCoreAndroidVersion")
    implementation("com.facebook.react:react-android:+")
}
