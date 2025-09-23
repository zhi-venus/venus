import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`  // 启用 Kotlin DSL 支持，允许使用 Kotlin 编写构建脚本
    `version-catalog`  // 启用版本目录访问
}

group = "com.zhi.venus.build.logic"

// 配置 build-logic 插件使用 JDK 17
// 这与项目构建时使用的 JDK 版本匹配，与运行时设备无关
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

// 配置 Kotlin 编译器选项
kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

//// 确保使用与主项目兼容的 Kotlin 版本
//// 这解决了版本兼容性问题
//tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
//    kotlinOptions {
//        // 使用与主项目相同的 Kotlin 版本
//        apiVersion = "2.2"
//        languageVersion = "2.2"
//    }
//}

// 项目依赖配置
dependencies {
    // 编译时依赖，这些依赖只在编译时可用，不会被打包到最终产品中
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.kotlin.stdlib)
}

// 任务配置
tasks {
    // 验证插件配置，确保插件的正确性
    validatePlugins {
        enableStricterValidation = true  // 启用更严格的验证
        failOnWarning = true            // 警告时失败，确保代码质量
    }

//    // 配置编译任务
//    compileKotlin {
//        kotlinOptions {
//            jvmTarget = "17"
//            freeCompilerArgs += listOf(
//                "-Xjvm-default=all",           // 使用 JVM 默认方法
//                "-Xexpect-actual-classes"      // 要求 expect/actual 类配对
//            )
//        }
//    }

    // 配置测试任务
    test {
        useJUnitPlatform()
        testLogging {
            events("passed", "skipped", "failed")
        }
    }
}

// Gradle 插件注册配置
// 这里定义了这个构建逻辑模块提供的所有自定义插件
gradlePlugin {
    plugins {
        // KMP 插件：配置 Kotlin Multiplatform 项目
        register("kmp") {
            id = "venus.kmp"
            implementationClass = "com.zhi.venus.build.plugin.KMPPlugin"
        }

        // KMP Native 插件： 配置 KMP native 项目
        register("kmpNative") {
            id = "venus.kmp.native"
            implementationClass = "com.zhi.venus.build.plugin.KMPNativePlugin"
        }

        // KMP Native C-Interop 插件：配置原生代码互操作
        register("kmpNativeCinterop") {
            id = "venus.kmp.native.cinterop"
            implementationClass = "com.zhi.venus.build.plugin.KMPNativeCinteropPlugin"
        }

        // KMP Android Library 插件：配置 Android 库（aar）
        register("kmpAndroidLibrary") {
            id = "venus.kmp.android.library"
            implementationClass = "com.zhi.venus.build.plugin.KMPAndroidLibraryPlugin"
        }

        // KMP Android App 插件：配置 Android 应用（apk）
        register("kmpAndroidApplication") {
            id = "venus.kmp.android.application"
            implementationClass = "com.zhi.venus.build.plugin.KMPAndroidApplicationPlugin"
        }

        // Android App 插件：配置 Android 应用
        register("androidLibrary") {
            id = "venus.android.library"
            implementationClass = "com.zhi.venus.build.plugin.AndroidLibraryPlugin"
        }

        // Android App 插件：配置 Android 应用
        register("androidApplication") {
            id = "venus.android.application"
            implementationClass = "com.zhi.venus.build.plugin.AndroidApplicationPlugin"
        }

        // KMP iOS App 插件：配置 KMP iOS 应用
        register("kmpIosApplication") {
            id = "venus.kmp.ios.application"
            implementationClass = "com.zhi.venus.build.plugin.KMPIOSApplicationPlugin"
        }
    }
}

// 发布配置（可选）
// 如果需要将插件发布到 Maven 仓库，可以取消注释以下配置
/*
publishing {
    publications {
        create<MavenPublication>("pluginMaven") {
            from(components["java"])
        }
    }
}
*/
