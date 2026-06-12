package com.yoesuv.kmpenvironment

interface Platform {
    val name: String
    val packageName: String
    val versionName: String
}

expect fun getPlatform(): Platform