package com.yoesuv.kmpenvironment

interface Platform {
    val name: String
    val packageName: String
}

expect fun getPlatform(): Platform