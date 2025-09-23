package com.zhi.venus.app

import com.zhi.venus.kernel.getPlatform

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        val message = "Hello, ${platform.name}!"
        return message
    }
}
