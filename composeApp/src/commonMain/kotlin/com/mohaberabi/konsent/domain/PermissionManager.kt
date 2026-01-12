package com.mohaberabi.konsent.domain

import androidx.compose.runtime.Composable
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus

/**
 * controls app wide permission
 */
interface PermissionManager {
    /**
     * checks permission and request if needed and result are reacted upon them
     * inside the [rememberPermissionManager]
     * [onResponse] Callback
     */
    suspend fun checkAndRequestIfNeed(permission: AppPermission)

    /**
     * opens devices settings to control permission
     */
    suspend fun openDeviceSettings()

    /**
     * checks if permission is granted or not
     */
    suspend fun isGranted(permission: AppPermission): Boolean

    /**
     * checks if the required system service is guarded by permission or not
     */
    suspend fun isPermissionRequire(permission: AppPermission): Boolean

    /**
     * checks if we still can request permission again ,
     * it happens on android if rationale or never requested for example
     */
    suspend fun canBeRequestedAgain(permission: AppPermission): Boolean
}

@Composable

expect fun rememberPermissionManager(
    onResponse: (AppPermissionStatus) -> Unit,
): PermissionManager