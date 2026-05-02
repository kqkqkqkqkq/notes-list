package com.example.feature_notes.ui.create

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.feature_notes.R
import com.example.feature_notes.ui.create.state.CreateNoteScreenDetails
import com.example.feature_notes.ui.create.state.CreateNoteScreenError
import com.example.feature_notes.ui.create.state.CreateNoteScreenCreate
import com.example.feature_notes.ui.create.state.CreateNoteScreenLoading
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.shared_compose.theme.NotesListTheme
import com.example.shared_ui.BindingDelegate
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class CreateNoteFragment(
    private val id: Long? = null,
) : Fragment(R.layout.fragment_create_note) {

    private val binding by BindingDelegate(FragmentCreateNoteBinding::bind)
    private val viewModel by viewModels<CreateNoteViewModel> {
        viewModelFactory {
            CreateNoteViewModel(requireContext().provideAppComponent().appModule.createNoteModule)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (id != null) {
            viewModel.onAction(CreateNoteAction.LoadNoteById(id))
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.composeView.setContent {
            NotesListTheme {
                val state = viewModel.state.collectAsStateWithLifecycle()
                when (val currentState = state.value) {
                    CreateNoteState.Create -> CreateNoteScreenCreate { note ->
                        viewModel.onAction(CreateNoteAction.CreateNote(note))
                    }
                    CreateNoteState.Loading -> CreateNoteScreenLoading()
                    is CreateNoteState.Details -> CreateNoteScreenDetails(currentState.content)
                    is CreateNoteState.Error -> CreateNoteScreenError(currentState.message)
                }
            }
        }
    }


    companion object {
        const val TAG = "CREATE_NOTE_FRAGMENT"
        fun newInstance(id: Long?) = CreateNoteFragment(id)
    }
}
