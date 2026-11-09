import java.util.Properties

plugins {
    kotlin("jvm") version "2.1.21"
    kotlin("plugin.compose") version "2.1.21"
    id("org.jetbrains.compose") version "1.8.0"
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.materialIconsExtended)
    implementation("org.json:json:20240303")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    implementation("net.java.dev.jna:jna:5.14.0")
    implementation("net.java.dev.jna:jna-platform:5.14.0")
    testImplementation(kotlin("test"))
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    testImplementation("io.mockk:mockk:1.14.2")
}

tasks.test {
    // ReleaseBaselineTest reads source bytes in addition to compiled classes.
    inputs.dir("src/main/kotlin")
    inputs.file("../../android/app/src/main/java/ru/larp/warp/data/WarpDns.kt")
    testLogging {
        events("passed", "skipped", "failed")
    }
}

val releaseVersion = Properties().apply {
    rootProject.file("../version.properties").inputStream().use { load(it) }
}
version = releaseVersion.getProperty("versionName")

compose.desktop {
    application {
        mainClass = "ru.larp.desktop.MainKt"
        jvmArgs("-Dlarp.version=${project.version}")

        nativeDistributions {
            // Build beside a running portable client without deleting its files.
            providers.gradleProperty("larp.packageDir").orNull?.let { outputBaseDir.set(file(it)) }
            packageName = "LARP"
            packageVersion = releaseVersion.getProperty("windowsPackageVersion")
            windows {
                menu = true
                dirChooser = false
            }
        }
    }
}
