package com.zhi.venus.aido

import androidx.compose.ui.window.ComposeUIViewController
import com.zhi.venus.log.logger

fun MainViewController() = ComposeUIViewController {
    App()
}.also {
    logger.info { "HELLO ios main" }
}
