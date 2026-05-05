package com.nishaantech.mathwiz.util

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

object TamperDetectionManager {

    data class SecurityCheckResult(
        val isRooted: Boolean = false,
        val isEmulator: Boolean = false,
        val isDebuggerAttached: Boolean = false,
        val isAppTampered: Boolean = false
    ) {
        val isSafe: Boolean
            get() = !isRooted && !isAppTampered
    }

    fun performSecurityCheck(context: Context): SecurityCheckResult {
        return SecurityCheckResult(
            isRooted = checkRooted(),
            isEmulator = checkEmulator(),
            isDebuggerAttached = checkDebugger(),
            isAppTampered = checkAppTampered(context)
        )
    }

    private fun checkRooted(): Boolean {
        val paths = arrayOf(
            "/system/app/Superuser.apk",
            "/sbin/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/data/local/xbin/su",
            "/data/local/bin/su",
            "/system/sd/xbin/su",
            "/system/bin/failsafe/su",
            "/data/local/su"
        )
        return paths.any { java.io.File(it).exists() }
    }

    private fun checkEmulator(): Boolean {
        return (Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion")
                || Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")
                || "google_sdk" == Build.PRODUCT)
    }

    private fun checkDebugger(): Boolean {
        return android.os.Debug.isDebuggerConnected()
    }

    private fun checkAppTampered(context: Context): Boolean {
        return try {
            val packageInfo = context.packageManager.getPackageInfo(
                context.packageName,
                PackageManager.GET_SIGNATURES
            )
            // In production, compare with your release signature
            false
        } catch (e: Exception) {
            true
        }
    }

    fun logSecurityCheckResults(result: SecurityCheckResult) {
        if (!result.isSafe) {
            Logger.warning("Security", "Security threats detected: $result")
        }
    }
}
