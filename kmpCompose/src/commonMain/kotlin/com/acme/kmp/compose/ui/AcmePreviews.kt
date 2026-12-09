/*
 *    Copyright 2026 migueltt and/or Contributors
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */

package com.acme.kmp.compose.ui

import androidx.compose.ui.tooling.preview.AndroidUiModes
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Phone | Portrait | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.PHONE + ",orientation=portrait",
    backgroundColor = 0xFFFFFFFF,
    group = "Phone",
)
@Preview(
    name = "Phone | Portrait | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.PHONE + ",orientation=portrait",
    backgroundColor = 0xFF000000,
    group = "Phone",
)
@Preview(
    name = "Phone | Landscape | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.PHONE + ",orientation=landscape",
    backgroundColor = 0xFFFFFFFF,
    group = "Phone",
)
@Preview(
    name = "Phone | Landscape | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.PHONE + ",orientation=landscape",
    backgroundColor = 0xFF000000,
    group = "Phone",
)
annotation class AcmePreviewPhone

@Preview(
    name = "Tablet | Portrait | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.TABLET + ",orientation=portrait",
    backgroundColor = 0xFFFFFFFF,
    group = "Tablet",
)
@Preview(
    name = "Tablet | Portrait | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.TABLET + ",orientation=portrait",
    backgroundColor = 0xFF000000,
    group = "Tablet",
)
@Preview(
    name = "Tablet | Landscape | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.TABLET + ",orientation=landscape",
    backgroundColor = 0xFFFFFFFF,
    group = "Tablet",
)
@Preview(
    name = "Tablet | Landscape | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.TABLET + ",orientation=landscape",
    backgroundColor = 0xFF000000,
    group = "Tablet",
)
annotation class AcmePreviewTablet

@Preview(
    name = "Desktop | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.DESKTOP,
    backgroundColor = 0xFFFFFFFF,
    group = "Desktop",
)
@Preview(
    name = "Desktop | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.DESKTOP,
    backgroundColor = 0xFF000000,
    group = "Desktop",
)
annotation class AcmePreviewDesktop

/** Previews for foldables.
 * Depending on the aspect ratio:
 * - If its width is larger than its height, it unfolds into landscape mode.
 * - Otherwise, it unfolds into "Portrait" mode.
 */
@Preview(
    name = "Foldable | Fold | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = "spec:width=411dp,height=740dp,dpi=480,orientation=portrait",
    backgroundColor = 0xFFFFFFFF,
    group = "Foldable",
)
@Preview(
    name = "Foldable | Fold | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = "spec:width=411dp,height=740dp,dpi=480,orientation=portrait",
    backgroundColor = 0xFF000000,
    group = "Foldable",
)
@Preview(
    name = "Foldable | Unfold | Landscape | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = "spec:width=841dp,height=740dp,dpi=480,orientation=landscape",
    backgroundColor = 0xFFFFFFFF,
    group = "Foldable",
)
@Preview(
    name = "Foldable | Unfold | Landscape | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = "spec:width=841dp,height=740dp,dpi=480,orientation=landscape",
    backgroundColor = 0xFF000000,
    group = "Foldable",
)
@Preview(
    name = "Foldable | Unfold | Portrait | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = "spec:width=841dp,height=740dp,dpi=480,orientation=portrait",
    backgroundColor = 0xFFFFFFFF,
    group = "Foldable",
)
@Preview(
    name = "Foldable | Unfold | Portrait | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = "spec:width=841dp,height=740dp,dpi=480,orientation=portrait",
    backgroundColor = 0xFF000000,
    group = "Foldable",
)
annotation class AcmePreviewFoldable

@Preview(
    name = "Auto | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.AUTOMOTIVE_1024p,
    backgroundColor = 0xFFFFFFFF,
    group = "Automotive",
)
@Preview(
    name = "Auto | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.AUTOMOTIVE_1024p,
    backgroundColor = 0xFF000000,
    group = "Automotive",
)
annotation class AcmePreviewAutomative

@Preview(
    name = "Wearable | Square | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.WEAR_OS_SQUARE,
    backgroundColor = 0xFFFFFFFF,
    group = "Wearable",
)
@Preview(
    name = "Wearable | Square | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.WEAR_OS_SQUARE,
    backgroundColor = 0xFF000000,
    group = "Wearable",
)
@Preview(
    name = "Wearable | Round | Small | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.WEAR_OS_SMALL_ROUND,
    backgroundColor = 0xFFFFFFFF,
    group = "Wearable",
)
@Preview(
    name = "Wearable | Round | Small | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.WEAR_OS_SMALL_ROUND,
    backgroundColor = 0xFF000000,
    group = "Wearable",
)
@Preview(
    name = "Wearable | Round | Large | Light",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = true,
    device = Devices.WEAR_OS_LARGE_ROUND,
    backgroundColor = 0xFFFFFFFF,
    group = "Wearable",
)
@Preview(
    name = "Wearable | Round | Large | Dark",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = true,
    device = Devices.WEAR_OS_LARGE_ROUND,
    backgroundColor = 0xFF000000,
    group = "Wearable",
)
annotation class AcmePreviewWearable

@AcmePreviewPhone
@AcmePreviewTablet
@AcmePreviewFoldable
annotation class AcmePreviewCommon

@AcmePreviewDesktop
@AcmePreviewAutomative
@AcmePreviewWearable
annotation class AcmePreviewOthers

@AcmePreviewCommon
@AcmePreviewOthers
annotation class AcmePreviewAll

@Preview(
    name = "Light",
    showBackground = false,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
    showSystemUi = false,
)
@Preview(
    name = "Dark",
    showBackground = false,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
    showSystemUi = false,
)
annotation class AcmePreviewWidget
