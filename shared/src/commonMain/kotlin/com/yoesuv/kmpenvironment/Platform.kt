package com.yoesuv.kmpenvironment

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform