package com.mohaberabi.konsent.domain

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.mohaberabi.konsent.data.DefaultPermissionManager
import com.mohaberabi.konsent.data.IosPermissionLauncher
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.utils.remember.SinglePermissionDelegateDefaults
import com.mohaberabi.konsent.domain.utils.remember.rememberPermissionDelegate

@Composable
actual fun rememberPermissionManager(
    onResponse: (AppPermissionStatus) -> Unit,
): PermissionManager {

    val delegate = rememberPermissionDelegate()

    val launcher = remember {
        IosPermissionLauncher(
            reminderPermissionDelegate = SinglePermissionDelegateDefaults.delegates.reminder,
            imagePermissionDelegate = SinglePermissionDelegateDefaults.delegates.image,
            notificationsPermissionDelegate = SinglePermissionDelegateDefaults.delegates.notifications,
            onResponse = { granted ->
                if (granted) {
                    onResponse(AppPermissionStatus.Granted)
                } else {
                    onResponse(AppPermissionStatus.DeniedForever)
                }
            },
        )
    }
    return remember() {
        DefaultPermissionManager(
            delegate = delegate,
            onLaunch = {
                launcher.launch(it)
            },
        )
    }
}
