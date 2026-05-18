package com.example.feature_notes.ui.notes

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.Log
import android.view.ContextThemeWrapper
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import androidx.appcompat.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentNotesBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.details.NoteDetailsFragment
import com.example.feature_notes.ui.notes.components.recycler.NoteItemSwipe
import com.example.feature_notes.ui.notes.components.recycler.NoteItemSwipeClickHandler
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapter
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapterListener
import com.example.feature_notes.ui.settings.SettingsBottomSheet
import com.example.shared_ui.doOnApplyWindowInset
import com.example.shared_ui.fragmentViewBinding
import kotlinx.coroutines.launch
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class NotesFragment : Fragment(R.layout.fragment_notes) {

    private val binding by fragmentViewBinding(FragmentNotesBinding::bind)
    private val viewModel by viewModels<NotesViewModel> {
        viewModelFactory {
            val appModule = requireContext().provideAppComponent().appModule
            NotesViewModel(
                appModule.notesModule,
                appModule.settingsModule,
            )
        }
    }

    private lateinit var notesAdapter: NotesAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.onAction(NotesAction.GetNotesSplitByDate)
        setupPadding()
        setupAdapter()
        setupRecyclerView()
        setupFab()
        setupSearchBar()
        setupButtons()
        observeUi()
        if (!isPortrait()) {
            showDetailsScreen(null)
        }
    }

    private fun setupPadding() {
        val systemBars =
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        val imeMask = WindowInsetsCompat.Type.ime()
        binding.root.doOnApplyWindowInset { view, insets, initialPadding ->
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
                if (isPortrait()) {
                    viewModel.onAction(NotesAction.NavigateToDetails(note))
                } else {
                    showDetailsScreen(note)
                }
            }

            override fun onPinClick(note: NoteUio) {
                viewModel.onAction(NotesAction.UpdateNotePin(note))
            }

            override fun onLongPress(note: NoteUio, view: View) {
                showPopupMenu(view, note)
            }
        })
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setupRecyclerView() {
        with(binding.notesRecycler) {
            val noteItemSwipe =
                NoteItemSwipe(requireContext(), this, object : NoteItemSwipeClickHandler {
                    override fun onDelete(position: Int) {
                        val note = notesAdapter.currentList[position]
                        if (note is NoteListViewTypeUio.SingleNote) {
                            viewModel.onAction(NotesAction.DeleteNote(note.note))
                        }
                    }

                    override fun onRead(position: Int) {
                        val note = notesAdapter.currentList[position]
                        if (note is NoteListViewTypeUio.SingleNote) {
                            viewModel.onAction(NotesAction.UpdateNoteRead(note.note))
                        }
                    }
                })
            layoutManager = LinearLayoutManager(context)
            val decoration = DividerItemDecoration(context, RecyclerView.VERTICAL)
            decoration.setDrawable(requireNotNull(context.getDrawable(R.drawable.notes_divider)))
            addItemDecoration(decoration)
            setHasFixedSize(true)
            val itemTouchHelper = ItemTouchHelper(noteItemSwipe)
            itemTouchHelper.attachToRecyclerView(this)
            adapter = notesAdapter
        }
    }

    private fun setupFab() {
        with(binding.fab) {
            setOnClickListener {
                viewModel.onAction(NotesAction.NavigateToCreate)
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
            coordinatorLayout.visibility = VISIBLE
        }
    }

    private fun onContent(content: NotesContent) {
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

    private fun setupButtons() {
        with(binding) {
            settingsButton.setOnClickListener {
                val bottomSheet = SettingsBottomSheet()
                bottomSheet.show(parentFragmentManager, SettingsBottomSheet.TAG)
            }
        }
    }

    private fun isPortrait() = binding.noteFragmentContainer == null

    private fun showDetailsScreen(note: NoteUio?) {
        childFragmentManager.beginTransaction()
            .replace(binding.noteFragmentContainer!!.id, NoteDetailsFragment.newInstance(note?.id))
            .commit()
    }

    private fun showPopupMenu(view: View, note: NoteUio) {
        val wrapper = ContextThemeWrapper(view.context, R.style.NotesMenu)
        val menu = PopupMenu(wrapper, view)
        try {
            menu.javaClass
                .getDeclaredMethod("setForceShowIcon", Boolean::class.java)
                .invoke(menu, true)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        menu.menuInflater.inflate(R.menu.note_menu, menu.menu)
        menu.menu.apply {
            findItem(R.id.remove)?.let { item ->
                item.icon?.setTint(
                    ContextCompat.getColor(
                        view.context,
                        com.example.util_ui.R.color.darkError
                    )
                )
                item.icon?.setTint(
                    ContextCompat.getColor(
                        view.context,
                        com.example.util_ui.R.color.darkError
                    )
                )
                val spannable = SpannableString(item.title)
                spannable.setSpan(
                    ForegroundColorSpan(
                        ContextCompat.getColor(
                            view.context,
                            com.example.util_ui.R.color.darkError
                        )
                    ),
                    0,
                    spannable.length,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
                item.title = spannable
            }
            findItem(R.id.read)?.let { item ->
                item.icon?.setTint(
                    ContextCompat.getColor(
                        view.context,
                        com.example.util_ui.R.color.darkPrimary
                    )
                )
            }
        }
        menu.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.read -> {
                    viewModel.onAction(NotesAction.UpdateNoteRead(note))
                    true
                }

                R.id.remove -> {
                    viewModel.onAction(NotesAction.DeleteNote(note))
                    true
                }

                else -> false
            }
        }
        menu.show()
    }

    companion object {
        const val TAG = "NOTES_FRAGMENT"
        fun newInstance() = NotesFragment()
    }
}
