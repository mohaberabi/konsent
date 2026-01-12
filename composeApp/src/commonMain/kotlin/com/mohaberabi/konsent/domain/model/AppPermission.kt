package com.mohaberabi.konsent.domain.model

sealed interface AppPermission {
    data object Notifications : AppPermission
    data object PickImage : AppPermission
    data object WriteToCalender : AppPermission
    data object ReadFromCalender : AppPermission
}