package com.zhi.venus.kernel

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
