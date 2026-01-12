package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.domain.MultiplePermissionManager
import com.mohaberabi.konsent.domain.PermissionManager
import com.mohaberabi.konsent.domain.model.AppPermission

class IosMultiplePermissionManager(
    private val onLaunch: suspend (permissions: List<AppPermission>) -> Unit,
    private val permissionManager: PermissionManager
) : MultiplePermissionManager, PermissionManager by permissionManager {
    override suspend fun requestMultiple(permissions: List<AppPermission>) {
        onLaunch(permissions)
    }
}