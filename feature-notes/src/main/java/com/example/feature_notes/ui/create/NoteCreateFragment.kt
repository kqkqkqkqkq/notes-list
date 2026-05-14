package com.example.feature_notes.ui.create

import android.os.Bundle
import android.view.View
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.feature_notes.ui.create.state.NoteCreateUiState
import com.example.feature_notes.ui.create.state.NoteCreateUiStateMapper
import com.example.feature_notes.ui.notes.NotesAction
import com.example.shared_ui.doOnApplyWindowInset
import com.example.shared_ui.fragmentViewBinding
import kotlinx.coroutines.Dispatchers
import ru.k.shared_di.provideAppComponent
import ru.tinkoff.kotea.android.lifecycle.collectOnCreate
import ru.tinkoff.kotea.android.storeViaViewModel

class NoteCreateFragment : Fragment(R.layout.fragment_create_note) {

    private val binding by fragmentViewBinding(FragmentCreateNoteBinding::bind)
    private val store by storeViaViewModel(Dispatchers.Default) {
        NoteCreateStore(requireContext().provideAppComponent().appModule.noteCreateModule)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store.collectOnCreate(
            fragment = this,
            uiStateMapper = NoteCreateUiStateMapper(),
            stateCollector = ::collect,
            newsCollector = ::handle,
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        setupEditText()
        setupChips()
        setupButtons()
    }

    private fun setupPadding() {
        binding.constraint.doOnApplyWindowInset { view, insets, initialPadding ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.updatePadding(top = bars.top + initialPadding.top)
            insets
        }
    }

    private fun setupEditText() {
        with(binding) {
            titleEditText.doOnTextChanged { text, _, _, _ ->
                store.dispatch(NoteCreateEvent.Ui.UpdateTitle(text.toString()))
            }
            descriptionEditText.doOnTextChanged { text, _, _, _ ->
                store.dispatch(NoteCreateEvent.Ui.UpdateDescription(text.toString()))
            }
        }
    }

    private fun setupChips() {
        with(binding) {
            readChip.setOnCheckedChangeListener { _, bool ->
                store.dispatch(NoteCreateEvent.Ui.UpdateRead(bool))
            }
            pinnedChip.setOnCheckedChangeListener { _, bool ->
                store.dispatch(NoteCreateEvent.Ui.UpdatePin(bool))
            }
        }
    }

    private fun setupButtons() {
        with(binding) {
            saveButton.setOnClickListener {
                store.dispatch(NoteCreateEvent.Ui.PressCreateButton)
            }
            backButton.setOnClickListener {
                store.dispatch(NoteCreateEvent.Ui.PressBackButton)
            }
        }
    }

    private fun collect(state: NoteCreateUiState) {
        with(binding) {
            readChip.isChecked = state.note.isRead
            pinnedChip.isChecked = state.note.isPinned
        }
    }

    private fun handle(news: NoteCreateNews) {
        when (news) {
            is NoteCreateNews.ShowErrorSnackbar -> TODO()
        }
    }

    companion object {
        fun newInstance() = NoteCreateFragment()
    }
}
