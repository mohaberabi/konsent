package com.mohaberabi.konsent.data.delegate

import com.mohaberabi.konsent.domain.SinglePermissionDelegate
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.utils.suspendOnMain
import platform.Photos.PHAccessLevelReadWrite
import platform.Photos.PHAuthorizationStatusAuthorized
import platform.Photos.PHAuthorizationStatusDenied
import platform.Photos.PHAuthorizationStatusLimited
import platform.Photos.PHAuthorizationStatusNotDetermined
import platform.Photos.PHAuthorizationStatusRestricted
import platform.Photos.PHPhotoLibrary


/**
 * launches and or requests the permission for Reading Gallery Images
 */
class ReadImagePermissionDelegate : SinglePermissionDelegate {
    private val accessReadWrite = PHAccessLevelReadWrite

    override suspend fun launch(): Boolean {
        return suspendOnMain { resume ->
            PHPhotoLibrary.requestAuthorizationForAccessLevel(accessLevel = accessReadWrite) { status ->
                val granted = when (status) {
                    PHAuthorizationStatusAuthorized,
                    PHAuthorizationStatusLimited -> true

                    else -> false
                }
                resume(granted)
            }

        }
    }

    override suspend fun checkDecision(): AppPermissionStatus {

        val status = PHPhotoLibrary.authorizationStatusForAccessLevel(accessReadWrite)
        return when (status) {
            PHAuthorizationStatusAuthorized,
            PHAuthorizationStatusLimited -> AppPermissionStatus.Granted

            PHAuthorizationStatusNotDetermined -> AppPermissionStatus.Requestable
            PHAuthorizationStatusDenied,
            PHAuthorizationStatusRestricted -> AppPermissionStatus.DeniedForever

            else -> AppPermissionStatus.DeniedForever
        }
    }


}