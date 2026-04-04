package com.example.feature_notes

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.components.list.MainAdapter
import com.example.feature_notes.databinding.FragmentNotesBinding
import com.example.feature_notes.di.NotesComponent
import com.example.shared_note_stack_view.NoteStackView
import com.example.util_ui.BindingDelegate
import com.github.terrakok.cicerone.Cicerone
import com.github.terrakok.cicerone.Router
import kotlinx.coroutines.launch

class NotesFragment(
    private val notesComponent: NotesComponent,
) : Fragment(R.layout.fragment_notes) {

    private val binding by BindingDelegate(FragmentNotesBinding::bind)
    private val viewModel by viewModels<NotesViewModel> { NotesViewModel.provideFactory(notesComponent) }

    private lateinit var mainAdapter: MainAdapter

    override fun onAttach(context: Context) {
        super.onAttach(context)
        viewModel.onAction(MainAction.GetNotesSplitByDate(NoteStackView.MAX_NOTES_SIZE))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPadding()
        setupAdapter()
        setupRecyclerView()
        setupFab()
        observeUi() // TODO("create method for updating one note except redrawing")
    }

    private fun setupAdapter() {
        mainAdapter = MainAdapter(
            onNoteClick = { note ->
                viewModel.onAction(MainAction.UpdateNote(note))
            },
            onPinClick = { note ->
                viewModel.onAction(MainAction.UpdateNote(note))
            },
        )
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            binding.notesRecycler.updatePadding(top = bars.top)
            binding.notesRecycler.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupFab() {
        binding.fab.setOnClickListener {
            viewModel.onAction(MainAction.NavigateToCreate())
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setupRecyclerView() {
        with(binding.notesRecycler) {
            val decoration = DividerItemDecoration(context, RecyclerView.VERTICAL)
            decoration.setDrawable(context.getDrawable(R.drawable.notes_divider)!!)
            addItemDecoration(decoration)
            layoutManager = LinearLayoutManager(context)
            adapter = mainAdapter
        }
    }

    private fun observeUi() {
        lifecycleScope.launch {
            viewModel.mainState.collect { state ->
                when (state) {
                    is MainState.Content -> onContent(state.content)
                    is MainState.Error -> Log.d(TAG, "Error")
                    MainState.Initial -> Log.d(TAG, "Initial")
                    MainState.Loading -> Log.d(TAG, "Loading")
                }
            }
        }
    }

    private fun onContent(content: MainContent) {
        mainAdapter.submitList(content.notes)
    }

    companion object {
        const val TAG = "NOTES_FRAGMENT"
        fun newInstance(notesComponent: NotesComponent) = NotesFragment(notesComponent)
    }
}
