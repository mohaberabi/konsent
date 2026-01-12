package com.mohaberabi.konsent.domain.utils.remember

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.mohaberabi.konsent.data.IosPermissionManagerDelegate
import com.mohaberabi.konsent.data.delegate.NotificationsPermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReadImagePermissionDelegate
import com.mohaberabi.konsent.data.delegate.ReminderPermissionDelegate


/**
 * acts a dependency container for reusability for all type of permissions inside ios
 * any new permission needed to be supported should be also added here
 */
internal data class SinglePermissionDelegates(
    val reminder: ReminderPermissionDelegate = ReminderPermissionDelegate(),
    val image: ReadImagePermissionDelegate = ReadImagePermissionDelegate(),
    val notifications: NotificationsPermissionDelegate = NotificationsPermissionDelegate(),
)

internal object SinglePermissionDelegateDefaults {
    val delegates by lazy {
        SinglePermissionDelegates()
    }
}

@Composable
internal fun rememberPermissionDelegate(
    delegates: SinglePermissionDelegates = SinglePermissionDelegateDefaults.delegates
) = remember(
    delegates
) {
    IosPermissionManagerDelegate(
        reminderLauncher = delegates.reminder,
        imageDelegate = delegates.image,
        notificationsPermissionDelegate = delegates.notifications
    )
}
