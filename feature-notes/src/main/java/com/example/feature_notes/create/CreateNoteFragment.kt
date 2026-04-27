package com.example.feature_notes.create

import android.os.Bundle
import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.fragment.app.Fragment
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.feature_notes.models.NoteUio
import com.example.shared_compose.theme.NotesListTheme
import com.example.shared_ui.BindingDelegate
import ru.k.shared_di.provideAppComponent

class CreateNoteFragment(
    private val noteId: Int? = null,
) : Fragment(R.layout.fragment_create_note) {

    private val binding by BindingDelegate(FragmentCreateNoteBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.composeView.setContent {
            NotesListTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("ID: $noteId")
                    Button(
                        onClick = {
                            requireContext().provideAppComponent().appModule.createNoteModule.navigation.onNavigateBack()
                        }
                    ) {
                        Text("Back")
                    }
                }
            }
        }
    }

    companion object {
        const val TAG = "CREATE_NOTE_FRAGMENT"
        fun newInstance(noteId: Int?) = CreateNoteFragment(noteId)
    }
}
