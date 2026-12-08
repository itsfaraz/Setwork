package com.designlife.setwork.common.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.designlife.setwork.common.utils.camelCase
import com.designlife.setwork.home.presentation.components.SilverEmoji
import com.designlife.setwork.ui.theme.ButtonPrimary
import com.designlife.setwork.ui.theme.CategoryItemColor
import com.designlife.setwork.ui.theme.ColorPaletteItem10
import com.designlife.setwork.ui.theme.ColorPaletteItem12
import com.designlife.setwork.ui.theme.TaskItemLabelColor
import com.designlife.setwork.ui.theme.UIComponentBackground
import com.designlife.setwork.ui.theme.folderTextStyle
import com.designlife.setwork.ui.theme.folderTextStyleSize

@Composable
fun FolderItem(
    folderName: String,
    emoji: String,
    colorTheme: Color,
    isSelected: Boolean,
    onFolderEvent: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .wrapContentWidth()
            .height(36.dp)
            .clip(RoundedCornerShape(20))
            .rippleClickable { onFolderEvent() }
            .background(
                color = if (isSelected) ButtonPrimary.value else CategoryItemColor.value,
                shape = RoundedCornerShape(20)
            )
            .padding(horizontal = 6.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(RoundedCornerShape(100)),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .size(18.dp),
                shape = RoundedCornerShape(100),
                backgroundColor = colorTheme,
                elevation = 10.dp
            ) {}
            SilverEmoji(
                emoji = emoji,
                fontSize = 12.sp
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = (if (folderName.length > 14) "${
                folderName.substring(
                    0,
                    12
                )
            } ..." else folderName).camelCase(),
            style = folderTextStyle.value.copy(
                color = if (isSelected) Color.White else TaskItemLabelColor.value,
                fontSize = folderTextStyleSize.value
            )
        )
    }
}

@Preview
@Composable
fun FolderItemPreview(){
    FolderItem(
        folderName = "Business",
        emoji = "😍",
        colorTheme = ColorPaletteItem10,
        isSelected = false,
    ) { }
}