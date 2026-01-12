package com.mohaberabi.konsent.domain.model

sealed interface AppPermissionStatus {
    data object Granted : AppPermissionStatus
    data object DeniedForever : AppPermissionStatus
    data object Requestable : AppPermissionStatus
}

