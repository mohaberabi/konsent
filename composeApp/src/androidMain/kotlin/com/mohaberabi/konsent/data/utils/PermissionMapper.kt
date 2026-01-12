package com.mohaberabi.konsent.data.utils

import android.Manifest
import android.annotation.SuppressLint
import com.mohaberabi.konsent.domain.model.AppPermission


/**
 * mappers from and into [Manifest] permissions
 */
@SuppressLint("InlinedApi")
fun AppPermission.toAndroid() = when (this) {
    AppPermission.Notifications -> Manifest.permission.POST_NOTIFICATIONS
    AppPermission.PickImage -> Manifest.permission.INTERNET
    AppPermission.WriteToCalender -> Manifest.permission.WRITE_CALENDAR
    AppPermission.ReadFromCalender -> Manifest.permission.READ_CALENDAR
}

@SuppressLint("InlinedApi")
fun String.toAppPermission() = when (this) {
    Manifest.permission.POST_NOTIFICATIONS -> AppPermission.Notifications
    Manifest.permission.WRITE_CALENDAR -> AppPermission.WriteToCalender
    Manifest.permission.READ_CALENDAR -> AppPermission.ReadFromCalender
    Manifest.permission.INTERNET -> AppPermission.PickImage
    else -> error("permissions is not needed or not yet implemented")
}