package com.example.feature_notes.create.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shared_compose.utils.NotesPreview

// TODO("create layout")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateNoteScreenContent() {
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Create new note")
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Title")
            OutlinedTextField(
                value = "title",
                onValueChange = {}
            )
            Text("Description")
            OutlinedTextField(
                value = "description",
                onValueChange = {}
            )
        }
    }
}

@NotesPreview
@Composable
private fun CreateNoteScreenContentPreview() {
    CreateNoteScreenContent()
}
