package com.mohaberabi.konsent.domain

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.mohaberabi.konsent.data.DefaultPermissionManager
import com.mohaberabi.konsent.data.delegates.AndroidPermissionManagerDelegate
import com.mohaberabi.konsent.data.utils.showPermissionRationale
import com.mohaberabi.konsent.data.utils.toAndroid
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

@Composable
actual fun rememberPermissionManager(
    onResponse: (AppPermissionStatus) -> Unit,
): PermissionManager {
    val activity = requireNotNull(LocalActivity.current) {
        "Activity is not yet attached"
    }
    val androidLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            onResponse(AppPermissionStatus.Granted)
        } else {
            onResponse(AppPermissionStatus.DeniedForever)
        }
    }

    val delegate = remember {
        AndroidPermissionManagerDelegate(activity = activity)
    }
    return remember(
        onResponse,
        androidLauncher,
        activity,
    ) {
        DefaultPermissionManager(
            delegate = delegate,
            onLaunch = {
                if (activity.showPermissionRationale(it.toAndroid())) {
                    onResponse(AppPermissionStatus.Requestable)
                } else {
                    androidLauncher.launch(input = it.toAndroid())
                }
            },
        )
    }
}