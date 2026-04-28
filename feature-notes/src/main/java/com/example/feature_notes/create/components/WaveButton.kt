package com.example.feature_notes.create.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.shared_compose.theme.NotesListTheme

@Composable
fun WaveButton(
    onClick: () -> Unit,
    waveColor: Color = MaterialTheme.colorScheme.primary,
    borderColor: Color = MaterialTheme.colorScheme.onBackground,
    content: @Composable () -> Unit,
) {

    var size by remember { mutableStateOf(IntSize.Zero) }
    val height = size.height.toFloat()
    val width = size.width.toFloat()

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = CircleShape,
        color = Color.Transparent,
        border = BorderStroke(2.dp, borderColor),
        onClick = onClick,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(waveColor.copy(0.3f))
                .onSizeChanged { size = it }
                .drawBehind {
                    drawCubicCurve(
                        bottomLeft = Offset(0f, height),
                        topRight = Offset(width, 0f),
                        color = waveColor,
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}

fun DrawScope.drawCubicCurve(
    bottomLeft: Offset,
    topRight: Offset,
    color: Color = Color.White,
) {
    val x1Modifier = 0.41f
    val x2Modifier = 0.22f
    val x3Modifier = 0.5f
    val y1Modifier = 0f
    val y2Modifier = 1f
    val y3Modifier = 1f

    val delta = topRight.minus(bottomLeft)
    val width = delta.x
    val height = delta.y

    val path = Path().apply {
        moveTo(bottomLeft.x, bottomLeft.y)
        cubicTo(
            x1 = bottomLeft.x.plus(width.times(x1Modifier)),
            y1 = bottomLeft.y.plus(height.times(y1Modifier)),
            x2 = bottomLeft.x.plus(width.times(x2Modifier)),
            y2 = topRight.y.times(y2Modifier),
            x3 = bottomLeft.x.plus(width.times(x3Modifier)),
            y3 = topRight.y.times(y3Modifier),
        )
        cubicTo(
            x1 = topRight.x.minus(width.times(x2Modifier)),
            y1 = topRight.y.times(y2Modifier),
            x2 = topRight.x.minus(width.times(x1Modifier)),
            y2 = bottomLeft.y.plus(height.times(y1Modifier)),
            x3 = topRight.x,
            y3 = bottomLeft.y,
        )
    }
    drawPath(
        path = path,
        alpha = 0.5f,
        brush = Brush.verticalGradient(
            colors = listOf(
                color.copy(alpha = 0.0f),
                color.copy(alpha = 0.7f),
                color,
            ),
            startY = bottomLeft.y, endY = topRight.y,
        ),
    )
    drawPath(
        color = color,
        path = path,
    )
}

@Preview
@Composable
private fun WaveButtonPreview() {
    NotesListTheme {
        WaveButton({}) { }
    }
}
