package com.mohaberabi.konsent.data.delegate

import com.mohaberabi.konsent.domain.SinglePermissionDelegate
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.utils.suspendOnMain
import platform.EventKit.EKAuthorizationStatusAuthorized
import platform.EventKit.EKAuthorizationStatusNotDetermined
import platform.EventKit.EKEntityType
import platform.EventKit.EKEventStore

/**
 * launches and or requests the permission for Reading Reminders or Calender
 */

class ReminderPermissionDelegate() : SinglePermissionDelegate {
    override suspend fun launch(): Boolean {
        return suspendOnMain { resume ->
            val store = EKEventStore()
            store.requestAccessToEntityType(
                entityType = EKEntityType.EKEntityTypeReminder,
            ) { granted, error ->
                resume(granted)
            }
        }
    }

    override suspend fun checkDecision(): AppPermissionStatus {
        val status = EKEventStore.Companion
            .authorizationStatusForEntityType(entityType = EKEntityType.EKEntityTypeReminder)
        return when (status) {
            EKAuthorizationStatusAuthorized -> AppPermissionStatus.Granted
            EKAuthorizationStatusNotDetermined -> AppPermissionStatus.Requestable
            else -> AppPermissionStatus.DeniedForever
        }
    }


}