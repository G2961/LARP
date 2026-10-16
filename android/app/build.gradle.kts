plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "ru.larp.warp"
    compileSdk = 36

    // Общий ключ подписи (keystore/larp.jks коммитится намеренно: приватный репо,
    // нужна одинаковая подпись на всех машинах, чтобы APK обновлялись поверх).
    signingConfigs {
        create("larp") {
            storeFile = rootProject.file("keystore/larp.jks")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    defaultConfig {
        applicationId = "ru.larp.warp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        // AmneziaWG:exterternalNativeBuild собирает .so под эти ABI.
        // AAR уже содержит все 4, но укажем явно для совместимости.
        ndk {
            abiFilters += listOf("arm64-v8a", "armeabi-v7a", "x86_64", "x86")
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("larp")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("larp")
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
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
        // AmneziaWG .so уже упакованы внутри AAR; jniLibs дубликатов нет.
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.datastore.preferences)

    // AmneziaWG VPN-движок: Go-ядро (.so под все ABI) + Java-обвязка (GoBackend/Config/Tunnel).
    // Собран отдельно из amnezia-vpn/amneziawg-android (см. ../awg-upstream).
    implementation(files("libs/tunnel-release.aar"))
    implementation(files("libs/larp-masque.aar"))
    // Транзитивные зависимости tunnel-модуля:
    implementation("androidx.annotation:annotation:1.7.1")
    implementation("androidx.collection:collection:1.4.0")
    compileOnly("com.google.code.findbugs:jsr305:3.0.2")

    debugImplementation(libs.androidx.ui.tooling)
    testImplementation("junit:junit:4.13.2")
}
