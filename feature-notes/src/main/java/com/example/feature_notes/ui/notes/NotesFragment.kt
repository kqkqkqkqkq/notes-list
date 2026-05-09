package com.example.feature_notes.ui.notes

import android.R.id.mask
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.util.Log.v
import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.R
import com.example.feature_notes.ui.create.CreateNoteFragment
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapter
import com.example.feature_notes.databinding.FragmentNotesBinding
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapterListener
import com.example.shared_note_stack_view.NoteStackView
import com.example.shared_ui.doOnApplyWindowInset
import kotlinx.coroutines.launch
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class NotesFragment : Fragment(R.layout.fragment_notes) {


//    private val binding by BindingDelegate(FragmentNotesBinding::bind)
    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!
    private val viewModel by viewModels<NotesViewModel> {
        viewModelFactory {
            NotesViewModel(requireContext().provideAppComponent().appModule.notesModule)
        }
    }

    private lateinit var notesAdapter: NotesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.onAction(NotesAction.GetNotesSplitByDate(NoteStackView.MAX_NOTES_SIZE))
        setupPadding()
        setupAdapter()
        setupRecyclerView()
        setupFab()
        observeUi()
    }

    override fun onResume() {
        super.onResume()
        if (!isPortrait()) {
            showCreateScreen(null)
        }
    }

    private fun setupPadding() {
        val systemBars = WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        val imeMask = WindowInsetsCompat.Type.ime()
        binding.searchTil.doOnApplyWindowInset { view, insets, initialPadding ->
            val bars = insets.getInsets(systemBars)
            view.updatePadding(top = bars.top + initialPadding.top)
            insets
        }
        binding.fab.doOnApplyWindowInset { view, insets, initialPadding ->
            val bars = insets.getInsets(systemBars)
            val ime = insets.getInsets(imeMask)
            val isKeyboardVisible = insets.isVisible(imeMask)
            if (isKeyboardVisible) {
                view.translationY = -(ime.bottom - bars.bottom).toFloat()
            } else {
                view.translationY = 0f
            }
            view.updatePadding(bottom = bars.bottom + initialPadding.bottom)
            insets
        }
    }

    private fun setupAdapter() {
        notesAdapter = NotesAdapter(object : NotesAdapterListener {
            override fun onNoteClick(note: NoteUio) {
                viewModel.onAction(NotesAction.UpdateNote(note))
            }

            override fun onPinClick(note: NoteUio) {
                viewModel.onAction(NotesAction.UpdateNote(note))
            }

            override fun onLongPress(note: NoteUio) {
                if (isPortrait()) {
                    viewModel.onAction(NotesAction.NavigateToCreate(note))
                } else {
                    showCreateScreen(note)
                }
            }
        })
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setupRecyclerView() {
        with(binding.notesRecycler) {
            layoutManager = LinearLayoutManager(context)
            val decoration = DividerItemDecoration(context, RecyclerView.VERTICAL)
            decoration.setDrawable(requireNotNull(context.getDrawable(R.drawable.notes_divider)))
            addItemDecoration(decoration)
            setHasFixedSize(true)
            adapter = notesAdapter
        }
    }

    private fun setupFab() {
        with(binding.fab) {
            setOnClickListener {
                if (isPortrait()) {
                    viewModel.onAction(NotesAction.NavigateToCreate())
                } else {
                    showCreateScreen(null)
                }
            }
        }
    }

    private fun observeUi() {
         viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.notesState.collect { state ->
                    Log.d(TAG, "State received: $state")
                    when (state) {
                        is NotesState.Content -> onContent(state.content)
                        is NotesState.Error -> Log.d(TAG, "Error")
                        NotesState.Initial -> onLoading()
                        NotesState.Loading -> onLoading()
                    }
                }
            }
        }
    }

    private fun onLoading() {
        with(binding) {
            shimmerContainer.apply {
                showShimmer(true)
                visibility = VISIBLE
            }
            notesRecycler.visibility = GONE
            coordinatorLayout!!.visibility = VISIBLE
        }
    }

    private fun onContent(content: NotesContent) {
        setupSearchBar()
        with(binding) {
            shimmerContainer.apply {
                hideShimmer()
                visibility = GONE
            }
            if (content.notesToShow.isEmpty()) {
                notesRecycler.visibility = GONE
                emptyNotesText.visibility = VISIBLE
            } else {
                notesRecycler.visibility = VISIBLE
                emptyNotesText.visibility = GONE
                notesAdapter.submitList(content.notesToShow)
            }
        }
    }

    private fun setupSearchBar() {
        with(binding.searchEt) {
            doOnTextChanged { text, _, _, _ ->
                viewModel.onAction(NotesAction.SearchNotes(text.toString()))
            }
        }
    }

    private fun isPortrait() = binding.noteFragmentContainer == null

    private fun showCreateScreen(note: NoteUio?) {
        childFragmentManager.beginTransaction()
            .replace(binding.noteFragmentContainer!!.id, CreateNoteFragment.newInstance(note?.id))
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "NOTES_FRAGMENT"
        fun newInstance() = NotesFragment()
    }
}
