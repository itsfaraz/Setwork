package com.designlife.setwork.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.designlife.setwork.BuildConfig
import com.designlife.setwork.common.presentation.components.appBackground
import com.designlife.setwork.common.utils.entity.SettingItem
import com.designlife.setwork.ui.theme.ButtonHighLightPrimary
import com.designlife.setwork.ui.theme.SettingHeaderStyle
import com.designlife.setwork.ui.theme.SettingPageHeaderStyle
import com.designlife.setwork.ui.theme.TypographyColor
import com.designlife.setwork.ui.theme.UIComponentBackground
import com.designlife.setwork.ui.theme.settingHeaderStyleSize

@Composable
fun Settings(
    iconList: List<SettingItem>,
    pickerState: Boolean,
    loaderState: Boolean,
    onSwipeLeftEvent: () -> Unit,
    onSwipeRightEvent: () -> Unit,
    onDefaultScreenEvent: () -> Unit,
    onAppThemeEvent: () -> Unit,
    onFontSizeEvent: () -> Unit,
    onListHeightEvent: () -> Unit,
    onImportEvent: () -> Unit,
    onExportEvent: () -> Unit,
    onHelpEvent: () -> Unit,
    onFeedbackEvent: () -> Unit,
    onSoftwareUpdateEvent: () -> Unit,
    onGeneralSettingItemClick: () -> Unit,
    onBackupSettingItemClick: () -> Unit,
    onAboutSettingItemClick: () -> Unit
) {
    val versionName by remember {
        mutableStateOf(BuildConfig.VERSION_NAME)
    }
    Box(
        modifier = Modifier
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    if (dragAmount > 0) {
                        onSwipeLeftEvent()
                    } else {
                        onSwipeRightEvent()
                    }
                }
            }
            .fillMaxSize()
            .background(UIComponentBackground.value)
            .alpha(if (pickerState || loaderState) 0.7F else 1F)
            .blur(radius = if (pickerState || loaderState) 7.dp else 0.dp)
            .appBackground(enable = true)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                modifier = Modifier.padding(start = 6.dp, top = 6.dp),
                text = "Settings",
                style = SettingPageHeaderStyle.value.copy(TypographyColor.value),
                fontSize = 26.sp
            )
            LazyColumn(
                modifier = Modifier
                    .padding(start = 6.dp, end = 6.dp)
                    .fillMaxSize()
            ) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    DividerLiner()
                    Spacer(modifier = Modifier.height(15.dp))
                    SettingHeader(headerTitle = "General")
                    Spacer(modifier = Modifier.height(15.dp))
                }

                iconList.getOrNull(0)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onDefaultScreenEvent()
                            onGeneralSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(1)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onAppThemeEvent()
                            onGeneralSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(2)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onFontSizeEvent()
                            onGeneralSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(3)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onListHeightEvent()
                            onGeneralSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    DividerLiner()
                    Spacer(modifier = Modifier.height(15.dp))
                    SettingHeader(headerTitle = "Backup")
                    Spacer(modifier = Modifier.height(15.dp))
                }

                iconList.getOrNull(4)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onImportEvent()
                            onBackupSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(5)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onExportEvent()
                            onBackupSettingItemClick()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    DividerLiner()
                    Spacer(modifier = Modifier.height(15.dp))
                    SettingHeader(headerTitle = "More")
                    Spacer(modifier = Modifier.height(15.dp))
                }

                iconList.getOrNull(6)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onHelpEvent()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(7)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onFeedbackEvent()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }
                iconList.getOrNull(8)?.let { item ->
                    item {
                        SettingItemComponent(drawableIcon = item.icon, title = item.title) {
                            onSoftwareUpdateEvent()
                        }
                        Spacer(modifier = Modifier.height(15.dp))
                    }
                }

                item {
                    Row(modifier = Modifier.wrapContentSize().onMultiTap(requiredTaps = 3){
                        onAboutSettingItemClick()
                    }) {
                        Spacer(modifier = Modifier.height(20.dp))
                        SettingHeader(headerTitle = "VERSION $versionName")
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}


fun Modifier.onMultiTap(
    requiredTaps: Int = 4,
    timeoutMillis: Long = 500L,
    onTriggered: () -> Unit
): Modifier = composed {
    var tapCount by remember { mutableIntStateOf(0) }
    var lastTapTime by remember { mutableLongStateOf(0L) }

    this.pointerInput(requiredTaps, timeoutMillis) {
        detectTapGestures (
            onTap = {
                val now = System.currentTimeMillis()
                tapCount = if (now - lastTapTime <= timeoutMillis) tapCount + 1 else 1
                lastTapTime = now

                if (tapCount >= requiredTaps) {
                    tapCount = 0
                    onTriggered()
                }
            }
        )
    }
}

@Composable
fun SettingHeader(
    headerTitle: String
) {
    Text(
        text = headerTitle.uppercase(),
        style = SettingHeaderStyle.value,
        fontSize = settingHeaderStyleSize.value
    )
}

@Composable
fun DividerLiner() {
    Spacer(
        modifier = Modifier
            .height(0.2.dp)
            .fillMaxWidth()
            .background(color = ButtonHighLightPrimary.value)
    )
}