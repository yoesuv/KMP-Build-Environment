package com.yoesuv.kmpenvironment

import platform.Foundation.NSBundle
import platform.UIKit.UIDevice

class IOSPlatform : Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
    override val packageName: String =
        NSBundle.mainBundle.bundleIdentifier ?: "com.yoesuv.kmpenvironment"
    override val versionName: String =
        NSBundle.mainBundle.infoDictionary?.get("CFBundleShortVersionString") as? String ?: "Unknown"
}

actual fun getPlatform(): Platform = IOSPlatform()