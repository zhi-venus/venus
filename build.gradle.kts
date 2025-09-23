plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.composeHotReload) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false

    alias(libs.plugins.kotlinJvm) apply false

    alias(libs.plugins.venus.kmp) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false

    // Android - common
    alias(libs.plugins.androidLint) apply false

    // Android library Plugins
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.androidKotlinMultiplatformLibrary) apply false
    alias(libs.plugins.venus.android.library) apply false
    alias(libs.plugins.venus.kmp.android.library) apply false

    // Android application Plugins
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.venus.android.application) apply false
    alias(libs.plugins.venus.kmp.android.application) apply false

    // iOS Plugins
    alias(libs.plugins.kotlinCocoapods) apply false
    alias(libs.plugins.venus.kmp.ios.application) apply false
}
