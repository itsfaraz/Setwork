package com.designlife.setwork.settings.presentation.components

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.annotation.DrawableRes
import com.designlife.setwork.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.designlife.setwork.BuildConfig
import com.designlife.setwork.common.presentation.components.rippleClickable
import com.designlife.setwork.ui.theme.ComponentTransparent
import com.designlife.setwork.ui.theme.DateComponentHighlight
import com.designlife.setwork.ui.theme.PrimaryColorHome2

@Composable
fun AboutScreenComponent(
    onBackEvent : () -> Unit
){
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.ic_about_background),
            contentDescription = "Icon About Screen ",
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize().background(color = DateComponentHighlight).alpha(.3F)
        )
        AboutScreenInteraction { onBackEvent() }
    }
}

@Composable
private fun AboutScreenInteraction(
    onClickEvent : () -> Unit
){
    val versionName by remember {
        mutableStateOf(BuildConfig.VERSION_NAME)
    }
    val context = LocalContext.current
    var url = "https://github.com/Orange-Bytes-Lab/Setwork"
    Column (
        modifier = Modifier
            .fillMaxSize()
           ,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.Center

        ) {
            Spacer(modifier = Modifier.width(22.dp))
            Box(modifier = Modifier
                .size(32.dp)
                .background(color = ComponentTransparent, shape = RoundedCornerShape(100)),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    modifier = Modifier.size(18.dp),
                    onClick = {  onClickEvent() }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_bottom_arrow_left),
                        contentDescription = "Icon Arrow Back",
                        tint = PrimaryColorHome2.value)
                }
            }
            Spacer(modifier = Modifier.width(42.dp))
            Text(modifier = Modifier.padding(top = 8.dp).fillMaxWidth(), text = "About Setwork", color = PrimaryColorHome2.value, fontSize = 16.sp,)
        }
        Spacer(modifier = Modifier.height(28.dp))
        Image(
            painter = painterResource(R.drawable.ic_launcher),
            contentDescription = "Icon Setwork",
            modifier = Modifier
                .size(140.dp)
                .background(color = Color.Transparent)
                .clip(CircleShape)
                .graphicsLayer {
                    this.rotationX = rotationX
                    this.rotationY = rotationY
                    this.cameraDistance = 12f * density
                }
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(modifier = Modifier.fillMaxWidth(), text = "Setwork", color = PrimaryColorHome2.value, letterSpacing = 12.sp, fontSize = 40.sp, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(6.dp))
        Text(modifier = Modifier.fillMaxWidth(), text = "Set your work, get it done!", color = PrimaryColorHome2.value, letterSpacing = 2.sp, fontSize = 14.sp,textAlign = TextAlign.Center)
        Column(
            modifier = Modifier.fillMaxSize().graphicsLayer {
                this.rotationX = rotationX
                this.rotationY = rotationY
                this.cameraDistance = 12f * density
            },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(modifier = Modifier.fillMaxWidth(), text = "Version ${versionName}", color = PrimaryColorHome2.value, letterSpacing = 2.sp, fontSize = 18.sp, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(28.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth(.88F)
                    .height(100.dp)
                    .rippleClickable({
                        try {
                            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                                url = "http://$url"
                            }
                            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                            context.startActivity(browserIntent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Failed to load", Toast.LENGTH_SHORT).show()
                        }
                    }),
                backgroundColor = ComponentTransparent,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AboutMacroText(
                        icon = R.drawable.ic_leaf,
                        title = "Open Source",
                        subtitle = "An Orange Labs Product",
                        componentWidth = .5F,
                        iconColor = Color.Green
                    )
                    VerticalDivider(modifier = Modifier.height(42.dp), color = PrimaryColorHome2.value)
                    Spacer(modifier = Modifier.width(6.dp))
                    AboutMacroText(
                        icon = R.drawable.ic_github,
                        title = "View On Github",
                        subtitle = "",
                        componentWidth = 1F,
                        iconColor = PrimaryColorHome2.value
                    )
                }

            }
            Spacer(modifier = Modifier.height(108.dp))
        }
    }
}

@Composable
fun AboutMacroText(
    @DrawableRes icon : Int,
    title : String,
    subtitle  : String,
    iconColor : Color,
    componentWidth : Float,
){
    Row(
        modifier = Modifier
            .fillMaxWidth(componentWidth)
            .wrapContentHeight()
            ,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(modifier = Modifier.size(22.dp), painter = painterResource(icon), tint = iconColor, contentDescription = "Icon Leaf")
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .wrapContentWidth(),
            verticalArrangement = Arrangement.Center
        ) {
            Text(modifier = Modifier.fillMaxWidth(), text = title, color = PrimaryColorHome2.value, letterSpacing = 2.sp, fontSize = 16.sp, textAlign = TextAlign.Center)
            if (subtitle.isNotBlank()){
                Spacer(modifier = Modifier.height(4.dp))
                Text(modifier = Modifier.fillMaxWidth(), text = subtitle, color = PrimaryColorHome2.value, letterSpacing = 2.sp, fontSize = 8.sp, textAlign = TextAlign.Center)
            }
        }
    }
}

@Preview
@Composable
fun AboutScreenComponentPreview(){
    AboutScreenComponent(){}
}



