import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.venus.kmp)
    alias(libs.plugins.venus.kmp.android.library)
}

kotlin {
    androidLibrary {
        namespace = "com.zhi.venus.log"
    }
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64(),
        macosArm64(),
        macosX64(),
    ).forEach { target ->
        target.binaries.framework {
            baseName = "loggerKit"
        }
    }
    jvm()

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser {
            testTask {
                useKarma {
                    useChromeHeadless()
                }
            }
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.kotlin.logging.android)
        }
        iosX64Main.dependencies {
            implementation(libs.kotlin.logging.iosx64)
        }
        iosArm64Main.dependencies {
            implementation(libs.kotlin.logging.iosarm64)
        }
        iosSimulatorArm64Main.dependencies {
            implementation(libs.kotlin.logging.iossimulatorarm64)
        }
        macosX64Main.dependencies {
            implementation(libs.kotlin.logging.macosx64)
        }
        macosArm64Main.dependencies {
            implementation(libs.kotlin.logging.macosarm64)
        }
        jvmMain.dependencies {
            implementation(libs.kotlin.logging.jvm)
            implementation(libs.slf4j.api) // 提供统一的日志API
            implementation(libs.log4j.slf4j2.impl) // 将SLF4J的调用桥接到Log4j 2。
            implementation(libs.log4j.api)
            implementation(libs.log4j.core) // Log4j 2的实现。
        }
        wasmJsMain.dependencies {
            implementation(libs.kotlin.logging.wasm.js)
        }
    }
}
