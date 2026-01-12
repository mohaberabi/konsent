package com.mohaberabi.konsent.data.utils

import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat


fun Context.permissionGranted(permission: String) = ContextCompat.checkSelfPermission(
    this,
    permission
) == PackageManager.PERMISSION_GRANTED


fun Activity.showPermissionRationale(
    permission: String
) = shouldShowRequestPermissionRationale(permission)

