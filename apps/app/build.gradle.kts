import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.venus.kmp)
    alias(libs.plugins.venus.kmp.android.library)
}

kotlin {
    androidLibrary {
        namespace = "com.zhi.venus.app"
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()
    macosArm64()
    macosX64()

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
        commonMain.dependencies {
            implementation(projects.libs.logger)
            implementation(projects.kernels.kernel)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
