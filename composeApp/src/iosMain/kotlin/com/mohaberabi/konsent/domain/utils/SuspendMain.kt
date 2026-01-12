package com.mohaberabi.konsent.domain.utils

import kotlinx.coroutines.suspendCancellableCoroutine
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import kotlin.coroutines.resume


/**
 * ios needs all of permission dialogue to be used inside the Main Thread , as a
 * way of being more defensive added this function to make use of coroutine
 * that will suspend with a lambda to be used to request permissions for any area in the IOS System
 */
internal suspend inline fun <T> suspendOnMain(
    crossinline block: (resume: (T) -> Unit) -> Unit
) = suspendCancellableCoroutine { continuation ->
    dispatch_async(queue = dispatch_get_main_queue()) {
        block { value ->
            if (continuation.isActive) {
                continuation.resume(value)
            }
        }
    }

}