package com.vxnqr.promax

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

object PermissionManager {
 fun notificationGranted(activity:Activity)=android.os.Build.VERSION.SDK_INT<33 || ContextCompat.checkSelfPermission(activity,Manifest.permission.POST_NOTIFICATIONS)==PackageManager.PERMISSION_GRANTED
 fun openAppSettings(activity:Activity){activity.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${activity.packageName}")))}
}
