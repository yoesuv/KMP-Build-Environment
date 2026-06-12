package com.yoesuv.kmpenvironment

import android.app.Application
import android.content.Context
import android.os.Build

class AndroidPlatform(private val appContext: Context) : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
    override val packageName: String = appContext.packageName
    override val versionName: String = appContext.packageManager.getPackageInfo(appContext.packageName, 0).versionName ?: "Unknown"
}

class PlatformContext {
    companion object {
        private lateinit var application: Application

        fun init(app: Application) {
            application = app
        }

        internal fun getApp(): Application = application
    }
}

actual fun getPlatform(): Platform = AndroidPlatform(PlatformContext.getApp())