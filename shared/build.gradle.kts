import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser {
            commonWebpackConfig {
                devServer = (devServer ?: KotlinWebpackConfig.DevServer()).apply {
                    static = (static ?: mutableListOf()).apply {
                        // Serve sources to debug inside browser
                        add(project.projectDir.path)
                    }
                }
            }
        }
    }
    js(IR) {
        browser {
            commonWebpackConfig {
                devServer = (devServer ?: KotlinWebpackConfig.DevServer()).apply {
                    static = (static ?: mutableListOf()).apply {
                        // Serve sources to debug inside browser
                        add(project.projectDir.path)
                    }
                }
            }
        }
    }
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_21)
        }
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    jvm()

    sourceSets {
        commonMain.dependencies {
            // IMPLEMENTATION PROJECT START
            implementation(project.dependencies.platform(libs.koin.bom))
            // IMPLEMENTATION PROJECT END
            // IMPLEMENTATION START
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.content.negotiation)
            // IMPLEMENTATION END
        }
        androidMain.dependencies {
            // IMPLEMENTATION START
            implementation(libs.ktor.client.android)
            // IMPLEMENTATION END
        }
        appleMain.dependencies {
            // IMPLEMENTATION START
            implementation(libs.ktor.client.darwin)
            // IMPLEMENTATION END
        }
        jvmMain.dependencies {
            // IMPLEMENTATION START
            implementation(libs.ktor.client.java)
            // IMPLEMENTATION END
        }

        commonTest.dependencies {
            // IMPLEMENTATION START
            implementation(libs.koin.test)
            // IMPLEMENTATION END
        }
    }
}

android {
    namespace = "org.swapi.shared"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(libs.versions.java.get().toInt())
        targetCompatibility = JavaVersion.toVersion(libs.versions.java.get().toInt())
    }
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }
}
