package com.zhi.venus.log

val logger by lazy { logger() }

fun logger(vararg tags: String): Logger =
    logger(listOf("Venus", *tags).joinToString(":"))

expect fun logger(func: () -> Unit): Logger

expect fun logger(name: String): Logger
