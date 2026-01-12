package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.data.delegate.NotificationsPermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReadImagePermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReminderPermissionDelegate
import com.mohaberabi.konsent.domain.SinglePermissionDelegate
import com.mohaberabi.konsent.domain.model.AppPermission


/**
 * A Facade  that wraps each [SinglePermissionDelegate] for each [AppPermission] and launches the request dialogue
 * then invokes the result inside [onResponse]
 */
class IosPermissionLauncher(
    private val onResponse: (granted: Boolean) -> Unit,
    private val reminderPermissionDelegate: ReminderPermissionDelegate,
    private val imagePermissionDelegate: ReadImagePermissionDelegate,
    private val notificationsPermissionDelegate: NotificationsPermissionDelegate
) {


    suspend fun launch(permission: AppPermission) {
        val granted = when (permission) {
            AppPermission.Notifications -> notificationsPermissionDelegate.launch()
            AppPermission.PickImage -> imagePermissionDelegate.launch()
            AppPermission.ReadFromCalender -> reminderPermissionDelegate.launch()
            AppPermission.WriteToCalender -> reminderPermissionDelegate.launch()

        }
        onResponse(granted)
    }
}