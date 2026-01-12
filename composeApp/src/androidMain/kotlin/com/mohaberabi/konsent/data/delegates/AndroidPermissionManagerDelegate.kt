package com.mohaberabi.konsent.data.delegates

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import com.mohaberabi.konsent.data.utils.permissionGranted
import com.mohaberabi.konsent.data.utils.toAndroid
import com.mohaberabi.konsent.domain.PermissionManagerDelegate
import com.mohaberabi.konsent.data.utils.requireNotificationPermission
import com.mohaberabi.konsent.data.utils.showPermissionRationale
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

internal class AndroidPermissionManagerDelegate(
    private val activity: Activity,
) : PermissionManagerDelegate {
    /**
     * checks what should happen for the requested system service permissions
     * it returns [AppPermissionStatus.Granted] in case no need to request for permission
     * or the permission is already granted
     * returns [AppPermissionStatus.Requestable] if [Activity.shouldShowRequestPermissionRationale] returns true
     * else it returns [AppPermissionStatus.DeniedForever]
     */
    override suspend fun checkDecision(permission: AppPermission): AppPermissionStatus {
        if (requiresPermission(permission).not()) return AppPermissionStatus.Granted
        if (activity.permissionGranted(permission.toAndroid())) return AppPermissionStatus.Granted
        val rationale = activity.showPermissionRationale(permission.toAndroid())
        if (rationale) return AppPermissionStatus.Requestable
        return AppPermissionStatus.DeniedForever
    }

    /**
     *checks if the requested system service needs permission or not
     */

    override suspend fun requiresPermission(
        permission: AppPermission,
    ): Boolean = when (permission) {
        AppPermission.Notifications -> requireNotificationPermission()
        AppPermission.PickImage -> false
        AppPermission.WriteToCalender, AppPermission.ReadFromCalender -> true
    }

    /**
     * launching an intent for the [Settings.ACTION_APPLICATION_DETAILS_SETTINGS] for the caller app
     */
    override suspend fun openAppDeviceSettings() {
        val uri = Uri.fromParts("package", activity.packageName, null)
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, uri)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        activity.startActivity(intent)
    }
}

