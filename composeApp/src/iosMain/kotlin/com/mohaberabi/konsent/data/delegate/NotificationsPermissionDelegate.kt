package com.mohaberabi.konsent.data.delegate

import com.mohaberabi.konsent.domain.SinglePermissionDelegate
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.utils.suspendOnMain
import kotlinx.coroutines.CompletableDeferred
import platform.UIKit.UIApplication
import platform.UIKit.registerForRemoteNotifications
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNAuthorizationStatusAuthorized
import platform.UserNotifications.UNAuthorizationStatusDenied
import platform.UserNotifications.UNAuthorizationStatusEphemeral
import platform.UserNotifications.UNAuthorizationStatusNotDetermined
import platform.UserNotifications.UNAuthorizationStatusProvisional
import platform.UserNotifications.UNUserNotificationCenter
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue

/**
 * launches and or requests the permission for Notification
 */
class NotificationsPermissionDelegate : SinglePermissionDelegate {

    override suspend fun launch(): Boolean {
        return suspendOnMain { resume ->
            val center = UNUserNotificationCenter.currentNotificationCenter()
            center.requestAuthorizationWithOptions(
                options = UNAuthorizationOptionAlert or
                        UNAuthorizationOptionSound or
                        UNAuthorizationOptionBadge
            ) { granted, _ ->
                if (granted) {
                    registerForRemoteNotifications()
                }
                resume(granted)
            }
        }
    }

    /**
     * UNAuthorizationStatusProvisional
     * The app has been granted provisional authorization for notifications.
     * 	•	Introduced in iOS 12.
     * 	•	The app can deliver notifications quietly (no sound, no badge, no lock screen).
     * 	•	They appear only in the Notification Center.
     * 	•	When used:
     * 	•	Apple allows you to request this when you don’t want to bother the user with the standard “Allow Notifications” prompt.
     * 	•	It’s useful for onboarding: the app can start showing notifications silently, and later you can upsell the user to full authorization.
     *
     *  UNAuthorizationStatusEphemeral
     * 	•	What it means:
     * The app has temporary authorization for notifications.
     * 	•	Introduced in iOS 14.
     * 	•	Granted to App Clips only (lightweight versions of apps).
     * 	•	The user doesn’t need to explicitly approve; the system gives temporary permission while the App Clip session is active.
     * 	•	When used:
     * 	•	For App Clips, which are short-lived experiences.
     * 	•	Notifications vanish once the App Clip expires (after some time or when removed).
     * 	•	Full apps don’t use this status.
     */

    override suspend fun checkDecision(): AppPermissionStatus {
        val deferred = CompletableDeferred<AppPermissionStatus>()
        UNUserNotificationCenter.currentNotificationCenter()
            .getNotificationSettingsWithCompletionHandler { settings ->
                val unSettings = settings
                val result = unSettings?.let {
                    when (it.authorizationStatus) {
                        UNAuthorizationStatusAuthorized,
                        UNAuthorizationStatusProvisional,
                        UNAuthorizationStatusEphemeral -> {
                            registerForRemoteNotifications()
                            AppPermissionStatus.Granted
                        }

                        UNAuthorizationStatusNotDetermined -> AppPermissionStatus.Requestable
                        UNAuthorizationStatusDenied -> AppPermissionStatus.DeniedForever
                        else -> AppPermissionStatus.DeniedForever
                    }
                } ?: AppPermissionStatus.DeniedForever
                deferred.complete(result)

            }

        return deferred.await()
    }

    private fun registerForRemoteNotifications() {
        dispatch_async(queue = dispatch_get_main_queue()) {
            UIApplication.sharedApplication.registerForRemoteNotifications()
        }
    }

}