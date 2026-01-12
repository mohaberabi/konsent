package com.mohaberabi.konsent.domain

import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus


/**
 *a simple helper for permission manager to be implemented on each platform
 */
interface PermissionManagerDelegate {
    /**
     *  checks the decision needed to be made by the app which in return requests the permission
     *  or grant execution or show blocked ui
     */
    suspend fun checkDecision(permission: AppPermission): AppPermissionStatus

    /**
     * checks if the required system service is guarded by permission or not
     */
    suspend fun requiresPermission(permission: AppPermission): Boolean

    /**
     * opens devices settings to control permission
     */
    suspend fun openAppDeviceSettings()

}

