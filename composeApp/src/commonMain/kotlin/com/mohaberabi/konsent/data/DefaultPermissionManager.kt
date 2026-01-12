package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.domain.PermissionManager
import com.mohaberabi.konsent.domain.PermissionManagerDelegate
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus


/**
 * implementation for [PermissionManager] it uses the platform implementation code and acts as a facade
 */
internal class DefaultPermissionManager(
    private val delegate: PermissionManagerDelegate,
    private val onLaunch: suspend (AppPermission) -> Unit,
) : PermissionManager {

    override suspend fun checkAndRequestIfNeed(
        permission: AppPermission,
    ) = onLaunch(permission)

    override suspend fun openDeviceSettings() = delegate.openAppDeviceSettings()

    override suspend fun isGranted(permission: AppPermission): Boolean =
        delegate.checkDecision(permission) == AppPermissionStatus.Granted

    override suspend fun isPermissionRequire(permission: AppPermission): Boolean =
        delegate.requiresPermission(permission = permission)


    override suspend fun canBeRequestedAgain(permission: AppPermission): Boolean =
        delegate.checkDecision(permission) == AppPermissionStatus.Requestable

}