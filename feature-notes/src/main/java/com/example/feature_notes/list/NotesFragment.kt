package com.example.feature_notes.list

import android.annotation.SuppressLint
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
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.R
import com.example.feature_notes.create.CreateNoteFragment
import com.example.feature_notes.list.components.recycler.MainAdapter
import com.example.feature_notes.databinding.FragmentNotesBinding
import com.example.shared_note_stack_view.NoteStackView
import com.example.shared_ui.BindingDelegate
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

    private lateinit var mainAdapter: MainAdapter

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
        viewModel.onAction(MainAction.GetNotesSplitByDate(NoteStackView.MAX_NOTES_SIZE))
        setupPadding()
        setupAdapter()
        setupRecyclerView()
        setupFab()
        observeUi()
    }

    override fun onResume() {
        super.onResume()
        if (!isPortrait()) {
            showCreateScreen()
        }
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            v.updatePadding(bars.left, bars.top, bars.right, bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupAdapter() {
        mainAdapter = MainAdapter(
            onNoteClick = { note ->
                viewModel.onAction(MainAction.UpdateNote(note))
            },
            onPinClick = { note ->
                viewModel.onAction(MainAction.UpdateNote(note))
            },
            onLongPress = { note ->
                viewModel.onAction(MainAction.NavigateToCreate(note))
            },
        )
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setupRecyclerView() {
        with(binding.notesRecycler) {
            layoutManager = LinearLayoutManager(context)
            val decoration = DividerItemDecoration(context, RecyclerView.VERTICAL)
            decoration.setDrawable(requireNotNull(context.getDrawable(R.drawable.notes_divider)))
            addItemDecoration(decoration)
            setHasFixedSize(true)
            adapter = mainAdapter
        }
    }

    private fun setupFab() {
        binding.fab.setOnClickListener {
            if (isPortrait()) {
                viewModel.onAction(MainAction.NavigateToCreate())
            } else {
                showCreateScreen()
            }
        }
    }

    private fun observeUi() {
         viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.mainState.collect { state ->
                    Log.d(TAG, "State received: $state")
                    when (state) {
                        is MainState.Content -> onContent(state.content)
                        is MainState.Error -> Log.d(TAG, "Error")
                        MainState.Initial -> Log.d(TAG, "Initial")
                        MainState.Loading -> Log.d(TAG, "Loading")
                    }
                }
            }
        }
    }

    private fun onContent(content: MainContent) {
        mainAdapter.submitList(content.notes)
    }

    private fun isPortrait(): Boolean {
        return binding.noteFragmentContainer == null
    }

    private fun showCreateScreen() {
        childFragmentManager.beginTransaction()
            .replace(binding.noteFragmentContainer!!.id, CreateNoteFragment.newInstance(null))
            .addToBackStack(CreateNoteFragment.TAG)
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
