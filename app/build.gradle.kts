
import java.util.Properties
import java.io.FileInputStream

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")

if (localPropertiesFile.exists()) {
    FileInputStream(localPropertiesFile).use {
        localProperties.load(it)
    }
}

android {
    namespace = "com.cinetheta.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.vaylo.stream"
        minSdk = 24
        targetSdk = 34
        versionCode = 13
        versionName = "1.0.8"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"

        val tmdbKey = localProperties.getProperty("TMDB_API_KEY") ?: ""
        val admobEnabled = localProperties.getProperty("ADMOB_ENABLED", "false").toBoolean()
        val admobAppId = localProperties.getProperty(
            "ADMOB_APP_ID",
            "ca-app-pub-3940256099942544~3347511713"
        )
        val admobBannerId = localProperties.getProperty(
            "ADMOB_BANNER_ID",
            "ca-app-pub-3940256099942544/6300978111"
        )
        val admobInterstitialId = localProperties.getProperty(
            "ADMOB_INTERSTITIAL_ID",
            "ca-app-pub-3940256099942544/1033173712"
        )
        val admobRewardedId = localProperties.getProperty(
            "ADMOB_REWARDED_ID",
            "ca-app-pub-3940256099942544/5224354917"
        )
        val admobNativeId = localProperties.getProperty(
            "ADMOB_NATIVE_ID",
            "ca-app-pub-3940256099942544/2247696110"
        )
        val githubOwner = localProperties.getProperty("GITHUB_OWNER", "Talal-Qadir")
        val githubRepo = localProperties.getProperty("GITHUB_REPO", "VAYLO-android")
        val backendUrl = localProperties.getProperty("VAYLO_BACKEND_URL", "")

        buildConfigField(
            "String",
            "TMDB_API_KEY",
            "\"$tmdbKey\""
        )
        buildConfigField("boolean", "ADMOB_ENABLED", admobEnabled.toString())
        buildConfigField("String", "ADMOB_APP_ID", "\"$admobAppId\"")
        buildConfigField("String", "ADMOB_BANNER_ID", "\"$admobBannerId\"")
        buildConfigField("String", "ADMOB_INTERSTITIAL_ID", "\"$admobInterstitialId\"")
        buildConfigField("String", "ADMOB_REWARDED_ID", "\"$admobRewardedId\"")
        buildConfigField("String", "ADMOB_NATIVE_ID", "\"$admobNativeId\"")
        buildConfigField("String", "GITHUB_OWNER", "\"$githubOwner\"")
        buildConfigField("String", "GITHUB_REPO", "\"$githubRepo\"")
        buildConfigField("String", "VAYLO_BACKEND_URL", "\"$backendUrl\"")

        manifestPlaceholders["ADMOB_APP_ID"] = admobAppId

        ndk {
            abiFilters.addAll(
                listOf("arm64-v8a", "armeabi-v7a")
            )
        }
    }

    splits {
        abi {
            isEnable = true
            reset()
            include("armeabi-v7a", "arm64-v8a")
            isUniversalApk = true
        }
    }

    signingConfigs {
        create("release") {
            val storePath = localProperties.getProperty("VAYLO_RELEASE_STORE_FILE")
            if (!storePath.isNullOrBlank()) storeFile = file(storePath)
            storePassword = localProperties.getProperty("VAYLO_RELEASE_STORE_PASSWORD")
            keyAlias = localProperties.getProperty("VAYLO_RELEASE_KEY_ALIAS")
            keyPassword = localProperties.getProperty("VAYLO_RELEASE_KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )

            signingConfig =
                signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        buildConfig = true
        compose = true
        viewBinding = true
    }

    // Kotlin 2.x Compose plugin manages compiler configuration.
    // Do not specify kotlinCompilerExtensionVersion here.

    testOptions {
        unitTests.isReturnDefaultValues = true
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
        checkDependencies = false
        ignoreWarnings = true
    }

    packaging {
        resources {
            pickFirsts += "**/libc++_shared.so"
        }

        jniLibs {
            pickFirsts += "**/libc++_shared.so"
        }
    }
}

dependencies {
    // Google AdMob - disabled until ADMOB_ENABLED=true and production IDs are supplied
    implementation("com.google.android.gms:play-services-ads:24.9.0")

    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.activity:activity-ktx:1.8.2")
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")

    // Networking
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("com.squareup.okhttp3:okhttp-dnsoverhttps:4.12.0")
    implementation("com.squareup.okhttp3:okhttp-urlconnection:4.12.0")
    implementation("com.google.code.gson:gson:2.10.1")

    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // HTML Parsing
    implementation("org.jsoup:jsoup:1.17.2")

    // NewPipe Extractor
    implementation("com.github.TeamNewPipe:NewPipeExtractor:v0.26.3")

    // Media3 ExoPlayer
    implementation("androidx.media3:media3-exoplayer:1.10.1")
    implementation("androidx.media3:media3-session:1.10.1")
    implementation("androidx.media3:media3-ui:1.10.1")
    implementation("androidx.media3:media3-exoplayer-hls:1.10.1")
    implementation("androidx.media3:media3-exoplayer-dash:1.10.1")
    implementation("androidx.media3:media3-common:1.10.1")
    implementation("androidx.media3:media3-datasource-okhttp:1.10.1")

    // Nextlib FFmpeg
    implementation("io.github.anilbeesetti:nextlib-media3ext:1.10.1-0.13.0")

    // LibVLC
    implementation("org.videolan.android:libvlc-all:3.6.2")

    // Jetpack Compose
    implementation(platform("androidx.compose:compose-bom:2025.10.00"))
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Coil
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Kotlin Serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.1")


    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    // Debugging
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
