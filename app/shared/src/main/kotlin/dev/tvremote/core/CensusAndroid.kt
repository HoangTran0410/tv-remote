package dev.tvremote.core

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import dev.tvremote.guard.Guard
import org.json.JSONObject

/** The Android part of Census's crash reports (the computer app compiles Census without it): the phone's facts, and the error guard's hook. */
object CensusAndroid {
    /** Phone app and TV Setup call it where they start Census. Errors the guard catches go to [Census.crash]: same switch, same server. */
    fun use(c: Context) {
        Report.certSource = { signingCert(c) }
        Census.device = {
            JSONObject().put("brand", Build.BRAND).put("model", Build.MODEL).put("device", Build.DEVICE).put("board", Build.BOARD)
                .put("hw", Build.HARDWARE).put("android", Build.VERSION.RELEASE).put("sdk", Build.VERSION.SDK_INT)
        }
        Guard.crash = { kind, msg, stack, done -> Census.crash("kotlin", kind, msg, stack, done) }
    }

    /** SHA-256 of this APK's signing certificate, "" when Android will not say. Same code in OwnReport (its source set has no :shared). */
    @Suppress("DEPRECATION")
    fun signingCert(c: Context): String {
        val pm = c.packageManager
        val sig = if (Build.VERSION.SDK_INT >= 28) pm.getPackageInfo(c.packageName, PackageManager.GET_SIGNING_CERTIFICATES).signingInfo?.apkContentsSigners?.firstOrNull()
                  else pm.getPackageInfo(c.packageName, PackageManager.GET_SIGNATURES).signatures?.firstOrNull()
        return Report.certHex(sig?.toByteArray())
    }
}
