package dev.omalauncher.upgrade

import android.content.Context
import android.os.Build

private var cached: String? = null

/**
 * Identifies the installed APK: its version code plus when it was installed,
 * so a reinstall during development (same version code) counts as new too.
 */
fun appStamp(context: Context): String =
    cached ?: context.packageManager.getPackageInfo(context.packageName, 0).let {
        val version = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) it.longVersionCode else it.versionCode.toLong()
        "$version-${it.lastUpdateTime}"
    }.also { cached = it }
