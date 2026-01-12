package com.mohaberabi.konsent.data

import com.mohaberabi.konsent.domain.MultiplePermissionManager
import com.mohaberabi.konsent.domain.PermissionManager
import com.mohaberabi.konsent.domain.model.AppPermission


/**
 * an extension for the [PermissionManager] that will use same impl but adds new functionality allowing
 * callers to request multiple permissions at once
 */
class AndroidMultiplePermissionManager(
    private val singlePermissionManager: PermissionManager,
    private val onLaunch: suspend (List<AppPermission>) -> Unit,
) : MultiplePermissionManager, PermissionManager by singlePermissionManager {
    override suspend fun requestMultiple(permissions: List<AppPermission>) {
        onLaunch(permissions)
    }
}