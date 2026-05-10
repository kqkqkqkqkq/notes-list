package com.example.feature_notes.ui.details

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentNoteDetailsBinding
import com.example.feature_notes.ui.details.state.NoteDetailsContent
import com.example.feature_notes.ui.details.state.NoteDetailsError
import com.example.feature_notes.ui.details.state.NoteDetailsInitial
import com.example.feature_notes.ui.details.state.NoteDetailsLoading
import com.example.shared_compose.theme.NotesListTheme
import com.example.shared_ui.fragmentViewBinding
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class NoteDetailsFragment(
    private val id: Long? = null,
) : Fragment(R.layout.fragment_note_details) {

    private val binding by fragmentViewBinding(FragmentNoteDetailsBinding::bind)
    private val viewModel by viewModels<NoteDetailsViewModel> {
        viewModelFactory {
            NoteDetailsViewModel(requireContext().provideAppComponent().appModule.noteDetailsModule)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (id != null) {
            viewModel.onAction(NoteDetailsAction.LoadNoteDetailsById(id))
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.composeView.setContent {
            NotesListTheme {
                val state = viewModel.state.collectAsStateWithLifecycle()
                when (val currentState = state.value) {
                    NoteDetailsState.Initial -> NoteDetailsInitial()
                    NoteDetailsState.Loading -> NoteDetailsLoading()
                    is NoteDetailsState.Content -> NoteDetailsContent(currentState.content)
                    is NoteDetailsState.Error -> NoteDetailsError(currentState.message)
                }
            }
        }
    }


    companion object {
        const val TAG = "NOTE_DETAILS_FRAGMENT"
        fun newInstance(id: Long?) = NoteDetailsFragment(id)
    }
}
