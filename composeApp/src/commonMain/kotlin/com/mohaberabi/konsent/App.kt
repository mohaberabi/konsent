package com.mohaberabi.konsent

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mohaberabi.konsent.domain.model.AppPermission
import com.mohaberabi.konsent.domain.model.AppPermissionStatus
import com.mohaberabi.konsent.domain.rememberMultiplePermissionsManager
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import konsent.composeapp.generated.resources.Res
import konsent.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var permissions by remember {
            mutableStateOf(mapOf<AppPermission, AppPermissionStatus>())
        }
        val areAllGranted = rememberPermissionWithLifeCycle(
            AppPermission.Notifications,
            AppPermission.ReadFromCalender,
            AppPermission.WriteToCalender,
            onRequested = {
                permissions = it
            }
        )

        Scaffold { padding ->
            Column(

                modifier = Modifier.fillMaxSize()
                    .padding(padding)
                    .padding(20.dp)
            ) {

                permissions.forEach {
                    val name = when (it.key) {
                        AppPermission.Notifications -> "Notifications"
                        AppPermission.PickImage -> "Pick Image"
                        AppPermission.ReadFromCalender -> "Read Calender"
                        AppPermission.WriteToCalender -> "Write Calender"
                    }
                    val value = when (it.value) {
                        AppPermissionStatus.DeniedForever -> "Denied Forever "
                        AppPermissionStatus.Granted -> "Granted"
                        AppPermissionStatus.Requestable -> "Requestable"
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Text(name)
                        Text(value)
                    }
                }
            }
        }
    }
}