package com.example.feature_notes.ui.details.state

import android.graphics.Paint
import android.graphics.Path
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.feature_notes.R
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.details.NoteDetailsContent
import com.example.shared_compose.theme.NotesListTheme
import kotlinx.datetime.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailsContent(
    content: NoteDetailsContent,
) {

    val note = content.note
    val startColor = MaterialTheme.colorScheme.primary
    val endColor = MaterialTheme.colorScheme.background

    val largeRadialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf(startColor, endColor),
                center = Offset(size.width / 2f, 0f),
                radius = biggerDimension / 2f,
                colorStops = listOf(0f, 0.95f),
            )
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(largeRadialGradient),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            NoteTitleText(note?.title.orEmpty())
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(padding)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Description")
                OutlinedTextField(
                    value = note?.description.orEmpty(),
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun NoteTitleText(
    text: String,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.4f),
        contentAlignment = Alignment.TopCenter,
    ) {
        Box(
            modifier = Modifier
                .padding(bottom = 24.dp)
                .fillMaxSize()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(0.dp, 0.dp, 32.dp, 32.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            val textColor = MaterialTheme.colorScheme.primary.toArgb()
            MaterialTheme.typography.titleMedium
            Canvas(
                modifier = Modifier
                    .padding(top = 24.dp)
                    .fillMaxSize(0.8f)
            ) {
                drawIntoCanvas {
                    val textPadding = 150.dp.toPx()
                    val arcHeight = 300.dp.toPx()
                    val arcWidth = 300.dp.toPx()
                    val path = Path().apply {
                        addArc(
                            0f,
                            textPadding,
                            arcWidth,
                            arcHeight,
                            180f,
                            180f,
                        )
                    }
                    it.nativeCanvas.drawTextOnPath(
                        text,
                        path,
                        0f,
                        0f,
                        Paint().apply {
                            textSize = 32.sp.toPx()
                            textAlign = Paint.Align.CENTER
                            color = textColor
                        },
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            IconButton(
                onClick = {
                    // TODO("open calendar view")
                },
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_calendar),
                    contentDescription = "Calendar icon",
                )
            }
        }
    }
}

//@NotesPreview
@Preview(showBackground = true)
@Composable
private fun NoteDetailsContentPreview(
    @PreviewParameter(CreateNoteContentProvider::class) content: NoteDetailsContent,
) {
    NotesListTheme(darkTheme = true) {
        NoteDetailsContent(content)
    }
}

private class CreateNoteContentProvider : PreviewParameterProvider<NoteDetailsContent> {
    override val values = sequenceOf(
        NoteDetailsContent(
            note = NoteUio(
                id = 1,
                title = "Sample Note",
                description = "This is a sample description for preview.",
                date = LocalDateTime(2023, 10, 5, 14, 30),
                isRead = false,
                isPinned = true,
            ),
        ),
        NoteDetailsContent(null),
    )
}
