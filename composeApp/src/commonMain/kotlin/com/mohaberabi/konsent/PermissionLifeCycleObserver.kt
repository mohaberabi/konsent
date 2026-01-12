package com.mohaberabi.konsent

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.rememberMultiplePermissionsManager


/**
 * Simple [Composable] that observers the app lifecycle and mutates the Permission Status each time
 * the user changes app lifecycle to always have the latest permission status from the device settings
 */
@Composable
fun rememberPermissionWithLifeCycle(
    vararg permission: AppPermission,
    onRequested: (Map<AppPermission, AppPermissionStatus>) -> Unit = {},
): Boolean {
    var isGranted by rememberSaveable {
        mutableStateOf(false)
    }
    var shouldRequestAgain by rememberSaveable {
        mutableStateOf(false)
    }
    val permissionManager = rememberMultiplePermissionsManager { resultMap ->
        val allGranted = resultMap.values.all { it == AppPermissionStatus.Granted }
        onRequested(resultMap)
        isGranted = allGranted
    }
    LaunchedEffect(
        Unit,
    ) {
        permissionManager.requestMultiple(permission.toList())
    }

    LaunchedEffect(
        shouldRequestAgain,
    ) {
        if (shouldRequestAgain) {
            permissionManager.requestMultiple(permission.toList())
            shouldRequestAgain = false
        }
    }
    ComposeLifeCycleObserver { event ->
        when (event) {
            Lifecycle.Event.ON_RESUME -> shouldRequestAgain = true
            else -> Unit
        }
    }
    return isGranted
}

@Composable
fun ComposeLifeCycleObserver(
    onLifeCycleEvent: (Lifecycle.Event) -> Unit,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            onLifeCycleEvent(event)
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

}