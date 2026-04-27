package com.example.feature_notes.create

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.feature_notes.R
import com.example.feature_notes.create.state.CreateNoteScreenContent
import com.example.feature_notes.create.state.CreateNoteScreenError
import com.example.feature_notes.create.state.CreateNoteScreenInitial
import com.example.feature_notes.create.state.CreateNoteScreenLoading
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.shared_compose.theme.NotesListTheme
import com.example.shared_ui.BindingDelegate
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class CreateNoteFragment : Fragment(R.layout.fragment_create_note) {

    private val binding by BindingDelegate(FragmentCreateNoteBinding::bind)
    private val viewModel by viewModels<CreateNoteViewModel> {
        viewModelFactory {
            CreateNoteViewModel(requireContext().provideAppComponent().appModule.createNoteModule)
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.composeView.setContent {
            NotesListTheme {
                val state = viewModel.state.collectAsStateWithLifecycle()
                when (val currentState = state.value) {
                    CreateNoteState.Initial -> CreateNoteScreenInitial()
                    CreateNoteState.Loading -> CreateNoteScreenLoading()
                    is CreateNoteState.Content -> CreateNoteScreenContent()
                    is CreateNoteState.Error -> CreateNoteScreenError(currentState.message)
                }
            }
        }
    }


    companion object {
        const val TAG = "CREATE_NOTE_FRAGMENT"
        fun newInstance() = CreateNoteFragment()
    }
}
