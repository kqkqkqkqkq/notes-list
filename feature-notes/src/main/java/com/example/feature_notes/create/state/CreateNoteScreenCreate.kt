package com.example.feature_notes.create.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.feature_notes.create.components.WaveButton
import com.example.feature_notes.models.NoteUio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateNoteScreenCreate(
    onCreateNote: (NoteUio) -> Unit,
) {

    var note by remember { mutableStateOf(NoteUio()) }

    val colorPrimary = MaterialTheme.colorScheme.primary.copy(0.3f)
    val colorBackground = MaterialTheme.colorScheme.background

//    val largeRadialGradient = object : ShaderBrush() {
//        override fun createShader(size: Size): Shader {
//            val biggerDimension = maxOf(size.height, size.width)
//            return RadialGradientShader(
//                colors = listOf(
//                    colorPrimary,
//                    colorBackground,
//                ),
//                center = Offset(
//                    size.width / 2,
//                    size.height,
//                ),
//                radius = biggerDimension / 2f,
//                colorStops = listOf(0f, 0.9f),
//            )
//        }
//    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
//                .background(largeRadialGradient)
                .background(MaterialTheme.colorScheme.background),
        ) {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "Title",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                OutlinedTextField(
                    value = note.title,
                    onValueChange = {
                        note = note.copy(title = it)
                    },
                )
                Text(
                    text = "Description",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                OutlinedTextField(
                    value = note.description.orEmpty(),
                    onValueChange = {
                        note = note.copy(description = it)
                    },
                )
                Spacer(modifier = Modifier.weight(1f))
                WaveButton(
                    onClick = {
                        onCreateNote(note)
                    },
                ) {
                    Text(
                        text = "Create new note",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.background,
                        modifier = Modifier.padding(16.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}
