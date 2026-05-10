package com.example.feature_notes.ui.create

import android.os.Bundle
import android.view.View
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.feature_notes.ui.create.state.NoteCreateUiState
import com.example.feature_notes.ui.create.state.NoteCreateUiStateMapper
import com.example.shared_ui.doOnApplyWindowInset
import com.example.shared_ui.fragmentViewBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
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

    private fun collect(state: NoteCreateUiState) {

    }

    private fun handle(news: NoteCreateNews) {
        when (news) {
            is NoteCreateNews.CreateNote -> TODO()
            NoteCreateNews.NavigateBack -> TODO()
        }
    }

    companion object {
        fun newInstance() = NoteCreateFragment()
    }
}
