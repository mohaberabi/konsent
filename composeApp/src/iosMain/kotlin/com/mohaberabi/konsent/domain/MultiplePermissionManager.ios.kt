package com.mohaberabi.konsent.domain

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.mohaberabi.konsent.data.IosMultiplePermissionLauncher
import com.mohaberabi.konsent.data.IosMultiplePermissionManager
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.utils.remember.SinglePermissionDelegateDefaults

@Composable
actual fun rememberMultiplePermissionsManager(
    onResponse: (AppPermissionStatus) -> Unit,
    onMultipleResponse: (Map<AppPermission, AppPermissionStatus>) -> Unit,
): MultiplePermissionManager {


    val multipleLauncher = remember {
        IosMultiplePermissionLauncher(
            reminderPermissionDelegate = SinglePermissionDelegateDefaults.delegates.reminder,
            readImagePermissionDelegate = SinglePermissionDelegateDefaults.delegates.image,
            notificationsPermissionDelegate = SinglePermissionDelegateDefaults.delegates.notifications,
        )
    }

    val manager = rememberPermissionManager(
        onResponse = onResponse
    )
    return remember {
        IosMultiplePermissionManager(
            onLaunch = {
                val result = multipleLauncher.launchMultiple(permissions = it)
                onMultipleResponse(result)
            },
            permissionManager = manager
        )
    }

}