package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.data.delegate.NotificationsPermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReadImagePermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReminderPermissionDelegate
import com.mohaberabi.konsent.domain.SinglePermissionDelegate
import com.mohaberabi.konsent.domain.checkPermissionOrLaunch
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

class IosMultiplePermissionLauncher(
    private val reminderPermissionDelegate: ReminderPermissionDelegate,
    private val readImagePermissionDelegate: ReadImagePermissionDelegate,
    private val notificationsPermissionDelegate: NotificationsPermissionDelegate
) {
    /**
     * requests each [AppPermission] synchronously and inserts the result returned from each [SinglePermissionDelegate]
     * inside the resultant [Map]
     */
    suspend fun launchMultiple(
        permissions: List<AppPermission>,
    ): Map<AppPermission, AppPermissionStatus> {
        val map = mutableMapOf<AppPermission, AppPermissionStatus>()
        for (permission in permissions.distinct()) {
            val status = when (permission) {
                AppPermission.Notifications -> notificationsPermissionDelegate.checkPermissionOrLaunch()
                AppPermission.PickImage -> readImagePermissionDelegate.checkPermissionOrLaunch()
                AppPermission.ReadFromCalender,
                AppPermission.WriteToCalender -> reminderPermissionDelegate.checkPermissionOrLaunch()
            }
            map[permission] = status
        }
        return map
    }


}