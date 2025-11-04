import java.io.ByteArrayOutputStream

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.mydesugardemo"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.mydesugardemo"
        minSdk = 21
        targetSdk = 30
        versionCode = 1
        versionName = "1.0"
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
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    coreLibraryDesugaring(libs.android.tools.desugar)
}

afterEvaluate {
    tasks.register("installApk").configure {
        dependsOn(tasks.named("assembleDebug"))
        doLast {
            val adb = ByteArrayOutputStream().let {
                exec {
                    args = listOf(
                        "adb",
                    )
                    standardOutput = it
                    executable = "which"
                }
                it.toString(Charsets.UTF_8).trim()
            }
            exec {
                args = listOf(
                    "uninstall",
                    android.namespace
                )
                executable = adb
            }
            exec {
                args = listOf(
                    "install",
                    projectDir.resolve("build/outputs/apk/debug/app-debug.apk").absolutePath
                )
                executable = adb
            }
            exec {
                args = listOf(
                    "shell",
                    "am",
                    "start",
                    "${android.namespace}/.MainActivity"
                )
                executable = adb
            }
        }
    }
}