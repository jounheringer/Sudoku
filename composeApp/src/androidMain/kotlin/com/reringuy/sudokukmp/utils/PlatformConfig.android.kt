package com.reringuy.sudokukmp.utils

import com.reringuy.sudokukmp.BuildConfig

actual object PlatformConfig {
    actual val isDebug: Boolean
        get() = BuildConfig.DEBUG
}