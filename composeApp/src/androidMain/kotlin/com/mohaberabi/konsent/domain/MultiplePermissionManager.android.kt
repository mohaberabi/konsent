package com.mohaberabi.konsent.domain

import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.mohaberabi.konsent.data.AndroidMultiplePermissionManager
import com.mohaberabi.konsent.data.utils.showPermissionRationale
import com.mohaberabi.konsent.data.utils.toAndroid
import com.mohaberabi.konsent.data.utils.toAppPermission
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

@Composable
actual fun rememberMultiplePermissionsManager(
    onResponse: (AppPermissionStatus) -> Unit,
    onMultipleResponse: (Map<AppPermission, AppPermissionStatus>) -> Unit,
): MultiplePermissionManager {
    val activity = requireNotNull(
        LocalActivity.current
    ) {
        "multiplePermissionsManager activity not yet attached or detached"
    }
    val singleLauncher = rememberPermissionManager(onResponse = onResponse)
    val multipleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { result ->
        val perms = result.map { (permission, granted) ->
            val status = if (activity.showPermissionRationale(permission)) {
                AppPermissionStatus.Requestable
            } else {
                if (granted) AppPermissionStatus.Granted else AppPermissionStatus.DeniedForever
            }
            permission.toAppPermission() to status
        }.toMap()
        onMultipleResponse(perms)
    }

    return remember(
        activity,
    ) {
        AndroidMultiplePermissionManager(
            onLaunch = {
                val android = it.map { perm -> perm.toAndroid() }.toTypedArray()
                multipleLauncher.launch(android)
            },
            singlePermissionManager = singleLauncher,
        )
    }

}