package com.designlife.setwork.task.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.designlife.setwork.ui.theme.ComponentBackground
import com.designlife.setwork.ui.theme.TypographyColor
import com.designlife.setwork.R
import com.designlife.setwork.ui.theme.IconColor
import com.designlife.setwork.ui.theme.TypographyHeader
import com.designlife.setwork.ui.theme.UIComponent
import com.designlife.setwork.ui.theme.updateSystemColor

@Composable
fun MarkDoneComponent(
    onClickEvent : () -> Unit
) {
    Button(
        modifier = Modifier
            .padding(horizontal = 22.dp)
            .fillMaxWidth()
            .height(68.dp),
        onClick = {onClickEvent() },
        colors = ButtonDefaults.buttonColors(backgroundColor = ComponentBackground.value),
        shape = RoundedCornerShape(40)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp).fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Mark Done", color = TypographyHeader.value)
            Icon(painter = painterResource(R.drawable.ic_check_fill), contentDescription = "Icon Check", tint = IconColor.value)
        }
    }
}

@Preview
@Composable
fun MarkDoneComponentPreview(){
    updateSystemColor(isSystemInDarkMode = true)
    MarkDoneComponent(){}
}