package com.example.shared_compose.utils

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Light Mode - Pixel 4",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true,
    device = Devices.PIXEL_4,
)
@Preview(
    name = "Light Mode - Pixel",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true,
    device = Devices.PIXEL,
)
@Preview(
    name = "Dark Mode - Pixel 4",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    device = Devices.PIXEL_4,
)
@Preview(
    name = "Dark Mode - Pixel",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    device = Devices.PIXEL,
)
@Target(AnnotationTarget.FUNCTION)
annotation class NotesPreview
