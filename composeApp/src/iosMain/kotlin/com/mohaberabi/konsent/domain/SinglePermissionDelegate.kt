package com.mohaberabi.konsent.domain

import com.mohaberabi.konsent.domain.model.AppPermissionStatus

/**
 * as ios works differently than android regarding permissions it does not has this
 * centralized place for handling permissions instead each domain has it's own permission handling system
 * so as inspired from android this delegate will be used for any type of permissions needed and also
 * will be extended even for the multiple permissions
 */
interface SinglePermissionDelegate {
    suspend fun launch(): Boolean
    suspend fun checkDecision(): AppPermissionStatus
}

/**
 * checks the [SinglePermissionDelegate.checkDecision] and suspends until result
 * upon returned result we react upon , if we need to request , granted or denied
 */
internal suspend fun SinglePermissionDelegate.checkPermissionOrLaunch(): AppPermissionStatus {
    val status = checkDecision()
    return if (status == AppPermissionStatus.Requestable) {
        val granted = launch()
        if (granted) AppPermissionStatus.Granted
        else AppPermissionStatus.DeniedForever
    } else {
        status
    }
}