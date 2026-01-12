package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.data.delegate.NotificationsPermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReadImagePermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReminderPermissionDelegate
import com.mohaberabi.konsent.domain.PermissionManagerDelegate
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationOpenSettingsURLString
import kotlin.coroutines.resume

class IosPermissionManagerDelegate(
    private val reminderLauncher: ReminderPermissionDelegate,
    private val imageDelegate: ReadImagePermissionDelegate,
    private val notificationsPermissionDelegate: NotificationsPermissionDelegate
) : PermissionManagerDelegate {
    /**
     * checks what should happen for the requested system service permissions
     * and returns the [AppPermissionStatus] from each permission Delegate for the requested [AppPermission]
     */
    override suspend fun checkDecision(permission: AppPermission): AppPermissionStatus {
        return when (permission) {
            AppPermission.Notifications -> notificationsPermissionDelegate.checkDecision()
            AppPermission.PickImage -> imageDelegate.checkDecision()
            AppPermission.ReadFromCalender,
            AppPermission.WriteToCalender -> reminderLauncher.checkDecision()
        }
    }

    /**
     *checks if the requested system service needs permission or not
     */
    override suspend fun requiresPermission(permission: AppPermission): Boolean = true

    /**
     * launching an [NSURL] for the [UIApplicationOpenSettingsURLString]
     */
    override suspend fun openAppDeviceSettings() = suspendCancellableCoroutine { continuation ->
        val url = NSURL(string = UIApplicationOpenSettingsURLString)
        UIApplication.sharedApplication.openURL(
            url = url,
            options = mapOf<Any?, Any?>(),
            completionHandler = {},
        )
        continuation.resume(Unit)
    }

}