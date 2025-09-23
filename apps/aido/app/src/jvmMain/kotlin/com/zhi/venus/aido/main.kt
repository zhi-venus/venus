package com.zhi.venus.aido

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "爱读",
    ) {
        App()
    }
}
