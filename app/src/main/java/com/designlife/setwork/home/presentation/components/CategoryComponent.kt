package com.designlife.setwork.home.presentation.components

import android.annotation.SuppressLint
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.designlife.setwork.R
import com.designlife.setwork.common.domain.entities.Category
import com.designlife.setwork.common.presentation.components.FolderItem
import com.designlife.setwork.common.presentation.components.rippleClickable
import com.designlife.setwork.common.utils.enums.ViewType
import com.designlife.setwork.ui.theme.PrimaryBackgroundCategoryColor
import com.designlife.setwork.ui.theme.PrimaryColorHome2
import com.designlife.setwork.ui.theme.TypographyColor
import com.designlife.setwork.ui.theme.UIComponentBackground
import com.designlife.setwork.ui.theme.contentStyle_One
import com.designlife.setwork.ui.theme.contentStyle_OneSize
import com.designlife.setwork.ui.theme.fontFamily
import com.designlife.setwork.ui.theme.headerStyle
import android.graphics.PathMeasure
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.unit.TextUnit
import com.designlife.setwork.ui.theme.ColorPaletteItem3
import android.graphics.ColorMatrixColorFilter
import android.graphics.RenderEffect as AndroidRenderEffect
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import com.designlife.setwork.ui.theme.CategoryItemColor
import com.designlife.setwork.ui.theme.ColorPaletteItem11
import com.designlife.setwork.ui.theme.ColorPaletteItem15
import com.designlife.setwork.ui.theme.ColorPaletteItem4

@Composable
fun CategoryComponent(
    viewType: ViewType,
    selectedCategoryIndex: Int,
    categoryList: List<Category>,
    onEventClick: (categoryIndex: Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
    ) {
        Row {
            Spacer(modifier = Modifier.height(2.dp))
            Icon(modifier = Modifier.size(14.dp), painter = painterResource(R.drawable.ic_categories), contentDescription = "Calendar Icon", tint = TypographyColor.value)
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = TypographyColor.value,
                        fontSize = 10.sp,
                        fontFamily = fontFamily,
                        fontWeight = FontWeight.Light
                    )
                ) {
                    append(if (viewType == ViewType.TASK) "CATEGORIES " else "FOLDERS ")
                }
            })
        }
        Spacer(modifier = Modifier.height(20.dp))
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(
                count = categoryList.size,
                key = {
                    categoryList[it].hashCode()
                }
            ) { index ->
                val item = categoryList[index]
                if (viewType == ViewType.TASK) {
                    CategoryItem(
                        totalTasks = item.totalTodo,
                        categoryName = item.name,
                        totalCompleted = item.totalCompleted,
                        categoryTheme = item.color,
                        emoji = item.emoji,
                        isSelected = index == selectedCategoryIndex
                    ) {
                        onEventClick(index)
                    }
                } else {
                    FolderItem(
                        folderName = item.name,
                        colorTheme = item.color,
                        emoji = item.emoji,
                        isSelected = index == selectedCategoryIndex
                    ) {
                        onEventClick(index)
                    }
                }
            }
//            item {
//                DummyCategoryItem{
//                    newCategoryEvent()
//                }
//            }
        }
    }
}

@Composable
fun CategoryItem(
    totalTasks: Int,
    emoji: String,
    categoryName: String,
    totalCompleted: Int,
    categoryTheme: Color,
    isSelected: Boolean,
    onCategoryEvent: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .width(200.dp)
            .height(92.dp)
            .alpha(if (isSelected) .8F else 1F)
            .clip(RoundedCornerShape(20))
            .rippleClickable { onCategoryEvent() }
            .background(
                color = if (isSelected) categoryTheme else CategoryItemColor.value,
                shape = RoundedCornerShape(20)
            )
            .padding(horizontal = 8.dp),
    ) {

        Box(modifier = Modifier
            .fillMaxSize()
        ) {
            Image(
                modifier = Modifier.padding(bottom = 6.dp).fillMaxSize().alpha(0.2F),
                painter = painterResource(R.drawable.bc_one_op),
                contentDescription = "Dot Background",
                contentScale = ContentScale.FillBounds,
                colorFilter = ColorFilter.tint(color = categoryTheme)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        modifier = Modifier.size(26.dp).alpha(0.9F),
                        shape = RoundedCornerShape(26),
                        backgroundColor = categoryTheme
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            SilverEmoji(
                                emoji = emoji,
                                fontSize = 12.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${totalTasks} Task",
                        style = contentStyle_One.value.copy(
                            color = if (isSelected) Color.White else TypographyColor.value,
                            fontSize = contentStyle_OneSize.value
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = (if (categoryName.length >= 10) "${
                            categoryName.substring(
                                0,
                                8
                            )
                        }..." else categoryName).uppercase(),
                        style = headerStyle.value.copy(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isSelected) Color.White else TypographyColor.value
                        )
                    )
                }
                Column() {
                    Spacer(modifier = Modifier.height(10.dp))
                    AnimatedCategoryGraph(
                        totalTasks = totalTasks.toFloat(),
                        totalCompleted = totalCompleted.toFloat(),
                        color = if (isSelected) Color.White else categoryTheme
                    )
                }
            }
        }

    }
}

@Composable
fun SilverEmoji(
    emoji: String,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 16.sp
) {
    Text(
        text = emoji,
        fontSize = fontSize,
        modifier = modifier.graphicsLayer {
            if (android.os.Build.VERSION.SDK_INT >= 31) {
                val silverMatrix = floatArrayOf(
                    0.30f, 0.59f, 0.11f, 0f, 85f,  // R
                    0.30f, 0.59f, 0.11f, 0f, 105f, // G
                    0.30f, 0.59f, 0.11f, 0f, 155f, // B
                    0f,    0f,    0f,    1f, 0f
                )

                renderEffect =
                    AndroidRenderEffect.createColorFilterEffect(
                        ColorMatrixColorFilter(silverMatrix)
                    ).asComposeRenderEffect()
            }
        }
    )
}

@SuppressLint("UnnecessaryComposable")
@Composable
fun DummyCategoryItem(
    newCategoryEvent: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .width(200.dp)
            .height(100.dp)
            .background(color = PrimaryColorHome2.value, shape = RoundedCornerShape(20))
            .rippleClickable { newCategoryEvent() }
            .border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(20))
            .padding(horizontal = 8.dp),
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Add Category",
            style = headerStyle.value.copy(
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PrimaryBackgroundCategoryColor.value
            )
        )
        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier.size(220.dp),
                imageVector = Icons.Default.Add,
                contentDescription = "Add Icon",
                tint = PrimaryBackgroundCategoryColor.value,
            )
        }
    }
}

@Composable
fun AnimatedCategoryGraph(
    totalTasks: Float,
    totalCompleted: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    val progress = if (totalTasks > 0f) {
        (totalCompleted / totalTasks).coerceIn(0f, 1f)
    } else {
        0f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(
            durationMillis = 1200,
            easing = FastOutSlowInEasing,
            delayMillis = 100
        ),
        label = "graphProgress"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
    ) {
        val w = size.width
        val h = size.height

        // Organic multi-curve graph
        val graph = android.graphics.Path().apply {

            moveTo(0f, h * 0.82f)

            // Initial rise
            cubicTo(
                w * 0.12f, h * 0.82f,
                w * 0.15f, h * 0.38f,
                w * 0.32f, h * 0.43f
            )

            // Gentle dip
            cubicTo(
                w * 0.47f, h * 0.47f,
                w * 0.53f, h * 0.70f,
                w * 0.67f, h * 0.47f
            )

            // Final upward curve
            cubicTo(
                w * 0.80f, h * 0.25f,
                w * 0.86f, h * 0.08f,
                w, h * 0.15f
            )
        }

        val graphPath = graph.asComposePath()

        // Background graph
        drawPath(
            path = graphPath,
            color = color.copy(alpha = 0.16f),
            style = Stroke(
                width = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
        )

        // Measure the curve
        val pathMeasure = PathMeasure(graph, false)
        val pathLength = pathMeasure.length

        val currentLength = pathLength * animatedProgress

        val animatedPath = android.graphics.Path()

        pathMeasure.getSegment(
            0f,
            currentLength,
            animatedPath,
            true
        )

        val currentGraph = animatedPath.asComposePath()

        if (animatedProgress > 0f) {

            val position = FloatArray(2)

            pathMeasure.getPosTan(
                currentLength,
                position,
                null
            )

            // Gradient underneath the graph
            val areaPath = Path().apply {
                addPath(currentGraph)

                lineTo(position[0], h)
                lineTo(0f, h)

                close()
            }

            drawPath(
                path = areaPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        color.copy(alpha = 0.20f),
                        color.copy(alpha = 0.01f)
                    ),
                    startY = 0f,
                    endY = h
                )
            )

            // Animated curved line
            drawPath(
                path = currentGraph,
                color = color,
                style = Stroke(
                    width = 2.3.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            // Small endpoint
            drawCircle(
                color = color.copy(alpha = 0.15f),
                radius = 5.dp.toPx(),
                center = Offset(position[0], position[1])
            )

            drawCircle(
                color = color,
                radius = 2.dp.toPx(),
                center = Offset(position[0], position[1])
            )
        }
    }
}

@Preview
@Composable
fun CategoryComponentPreview(){
    val categoryList = listOf<Category>(
        Category(id= 1L,name="Business", totalTodo = 12, totalCompleted = 6, emoji = "😍", color = ColorPaletteItem3),
        Category(id= 2L,name="Home", totalTodo = 10, totalCompleted =9, emoji = "😍", color = ColorPaletteItem4),
        Category(id= 3L,name="Learning", totalTodo = 13, totalCompleted = 2, emoji = "😍", color = ColorPaletteItem11),
        Category(id= 4L,name="Personal", totalTodo = 8, totalCompleted = 8, emoji = "😍", color = ColorPaletteItem15),
    )


    CategoryComponent(
        viewType = ViewType.TASK,
        selectedCategoryIndex = -1,
        categoryList = categoryList,
    ) {

    }
}

//@Preview
//@Composable
//fun CategoryItemPreview(){
//    CategoryItem(totalTasks = 12, emoji = "😍", categoryName = "Business", totalCompleted = 8, categoryTheme = ColorPaletteItem3, isSelected = false) { }
//}