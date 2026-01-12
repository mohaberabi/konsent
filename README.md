# Konsent - KMP Permission Handling

A simple, study-oriented example of **permission handling in Kotlin Multiplatform (KMP)**  
designed to work correctly with **Android and iOS differences**.

---

```kotlin
sealed interface AppPermission {
    object Notifications
    object PickImage
    object ReadFromCalender
    object WriteToCalender
}

@Composable
expect fun rememberPermissionManager(
    onResponse: (AppPermissionStatus) -> Unit
): PermissionManager

@Composable
expect fun rememberMultiplePermissionsManager(
    onResponse: (AppPermissionStatus) -> Unit = {},
    onMultipleResponse: (Map<AppPermission, AppPermissionStatus>) -> Unit
): MultiplePermissionManager
```