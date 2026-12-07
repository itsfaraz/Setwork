package com.designlife.setwork.home.presentation.components


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.designlife.setwork.home.presentation.enums.NavTab
import com.designlife.setwork.ui.theme.NavigationActiveBlue
import com.designlife.setwork.ui.theme.NavigationBarGradientEnd
import com.designlife.setwork.ui.theme.NavigationBarGradientStart
import com.designlife.setwork.ui.theme.NavigationInactiveGray
import com.designlife.setwork.ui.theme.NavigationPlusHaloColor
import com.designlife.setwork.ui.theme.NavigationTopHighlightColor


/**
 * Custom shape that creates a gentle upward/curved arch around the center
 * so the bar visually wraps around the raised '+' button.
 */
fun curvedBarShape(
    archHeight: Float,
    archWidthRatio: Float = 0.55f
): Shape = GenericShape { size, _ ->
    val w = size.width
    val h = size.height
    val centerX = w / 2f
    val halfArchSpan = (w * archWidthRatio) / 2f

    reset()
    // Start at top-left of the bar
    moveTo(0f, archHeight)

    // Gentle curve rising toward the center arch
    cubicTo(
        centerX - halfArchSpan, archHeight,
        centerX - halfArchSpan * 0.45f, 0f,
        centerX, 0f
    )

    // Symmetric curve descending back to the right side
    cubicTo(
        centerX + halfArchSpan * 0.45f, 0f,
        centerX + halfArchSpan, archHeight,
        w, archHeight
    )

    // Bottom edges
    lineTo(w, h)
    lineTo(0f, h)
    close()
}

@Composable
fun CurvedFloatingNavBar(
    selectedTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
    barHeight: Dp = 76.dp,
    archHeight: Dp = 18.dp,
    plusButtonSize: Dp = 56.dp
) {
    val density = LocalDensity.current
    val archHeightPx = with(density) { archHeight.toPx() }
    val barShape = remember(archHeightPx) {
        curvedBarShape(archHeight = archHeightPx, archWidthRatio = 0.62f)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight + (plusButtonSize / 2)),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Main curved translucent bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(barHeight)
                .clip(barShape)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            NavigationBarGradientStart.copy(alpha = 0.92f),
                            NavigationBarGradientEnd.copy(alpha = 0.94f)
                        )
                    )
                )
                .border(
                    width = 1.dp,
                    color = NavigationTopHighlightColor,
                    shape = barShape
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 36.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                NavDestinationItem(
                    icon = Icons.Rounded.Home,
                    contentDescription = "Home",
                    selected = selectedTab == NavTab.HOME,
                    onClick = { onTabSelected(NavTab.HOME) }
                )

                // Spacer to keep clear of the center '+' button
                Spacer(modifier = Modifier.width(plusButtonSize + 16.dp))

                NavDestinationItem(
                    icon = Icons.Outlined.Settings,
                    contentDescription = "Settings",
                    selected = selectedTab == NavTab.SETTINGS,
                    onClick = { onTabSelected(NavTab.SETTINGS) }
                )
            }
        }

        // Outer soft glowing halo behind the '+' button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 6.dp)
                .size(plusButtonSize + 16.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            NavigationPlusHaloColor,
                            Color.Transparent
                        )
                    )
                )
        )

        // Center '+' button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 14.dp)
                .size(plusButtonSize)
                .shadow(
                    elevation = 10.dp,
                    shape = CircleShape,
                    ambientColor = NavigationActiveBlue.copy(alpha = 0.35f),
                    spotColor = NavigationActiveBlue.copy(alpha = 0.45f)
                )
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF476EF5),
                            NavigationActiveBlue
                        )
                    )
                )
                .border(
                    width = 1.5.dp,
                    color = Color.White.copy(alpha = 0.45f),
                    shape = CircleShape
                )
                .clickable(onClick = onAddClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = "Create",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun NavDestinationItem(
    icon: ImageVector,
    contentDescription: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val tint = if (selected) NavigationActiveBlue else NavigationInactiveGray
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = Modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(vertical = 8.dp, horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(26.dp)
        )

        Spacer(modifier = Modifier.height(5.dp))

        // Active indicator dot underneath the selected icon
        Box(
            modifier = Modifier
                .size(5.dp)
                .clip(CircleShape)
                .background(if (selected) NavigationActiveBlue else Color.Transparent)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF4F6FB)
@Composable
private fun CurvedFloatingNavBarPreview() {
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF4F6FB)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            CurvedFloatingNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onAddClick = { /* Handle '+' action */ },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

@Preview(
    name = "Nav Bar Only - Home Selected",
    showBackground = true,
    backgroundColor = 0xFFEFF2FF,
    widthDp = 412,
    heightDp = 120
)
@Composable
private fun NavBarHomeSelectedPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2FF)),
        contentAlignment = Alignment.BottomCenter
    ) {
        CurvedFloatingNavBar(
            selectedTab = NavTab.HOME,
            onTabSelected = {},
            onAddClick = {}
        )
    }
}

@Preview(
    name = "Nav Bar Only - Settings Selected",
    showBackground = true,
    backgroundColor = 0xFFEFF2FF,
    widthDp = 412,
    heightDp = 120
)
@Composable
private fun NavBarSettingsSelectedPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2FF)),
        contentAlignment = Alignment.BottomCenter
    ) {
        CurvedFloatingNavBar(
            selectedTab = NavTab.SETTINGS,
            onTabSelected = {},
            onAddClick = {}
        )
    }
}

@Preview(
    name = "Full Screen Interactive Preview",
    showSystemUi = true,
    device = "id:pixel_8"
)
@Composable
private fun FullScreenNavBarPreview() {
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }

    androidx.compose.material3.Scaffold(
        containerColor = Color(0xFFF3F5FC),
        bottomBar = {
            CurvedFloatingNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onAddClick = { /* Handle '+' click */ }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Text(
                text = "Current Screen: ${selectedTab.name}",
                color = Color(0xFF2B52E3)
            )
        }
    }
}
