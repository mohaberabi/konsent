package com.mohaberabi.konsent.data.utils

import android.annotation.SuppressLint
import android.os.Build


@SuppressLint("AnnotateVersionCheck")
fun requireNotificationPermission() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

