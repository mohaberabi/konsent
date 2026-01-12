package com.mohaberabi.konsent.domain

import androidx.compose.runtime.Composable
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

/**
 * an extra wrapper that uses exact methods inside [PermissionManager]
 * but extends it's functionality allowing for requesting multiple permissions at once
 * response is reacted upon inside [rememberMultiplePermissionsManager]
 *
 */
interface MultiplePermissionManager : PermissionManager {
    suspend fun requestMultiple(permissions: List<AppPermission>)
}


@Composable
expect fun rememberMultiplePermissionsManager(
    onResponse: (AppPermissionStatus) -> Unit = {},
    onMultipleResponse: (Map<AppPermission, AppPermissionStatus>) -> Unit,
): MultiplePermissionManager