package com.example.noteslist

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.dev.NoteListStrictMode
import com.example.noteslist.feature.main.MainAction
import com.example.noteslist.feature.main.MainAdapter
import com.example.noteslist.feature.main.MainContent
import com.example.noteslist.feature.main.MainState
import com.example.noteslist.feature.main.MainViewModel
import com.example.noteslist.feature.main.models.NoteUio
import com.example.noteslist.shared.ui.components.note.NoteView
import com.example.noteslist.shared.ui.components.note.NoteViewData
import com.example.noteslist.shared.ui.components.stack.NoteStackAdapter
import com.example.noteslist.shared.ui.components.stack.NoteStackClick
import com.example.noteslist.shared.ui.components.stack.NoteStackView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NoteListStrictMode.setup()

        installSplashScreen()
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        observeUi() // TODO("create method for updating one note except redrawing")
        viewModel.onAction(MainAction.GetNotesSplitByDate(NoteStackView.MAX_NOTES_SIZE))
    }

    private fun observeUi() {
        lifecycleScope.launch {
            viewModel.mainState.collect { state ->
                when (state) {
                    is MainState.Content -> onContent(state.content)
                    is MainState.Error -> Log.d(APP_LOG_TAG, "Error")
                    MainState.Initial -> Log.d(APP_LOG_TAG, "Initial")
                    MainState.Loading -> Log.d(APP_LOG_TAG, "Loading")
                }
            }
        }
    }

    private fun setupAdapter(notes: List<NoteViewData>): MainAdapter {
        val adapter = MainAdapter()
//        adapter.setItems(notes)
        return adapter
    }

    private fun onContent(content: MainContent) {
        Log.d(APP_LOG_TAG, "${content.notes}")
//        with(binding.notesRecycler) {
//            adapter = setupAdapter(content.notes.map { it.toNoteViewData() })
//            layoutManager = LinearLayoutManager(this@MainActivity)
//        }


//        val notes = content.notes
//
//        val noteStackView = binding.noteStack
//
//        noteStackView.click = object : NoteStackClick {
//            override fun onNoteClickListener(position: Int, isRead: Boolean) {
//                val currentNote = notes[position]
//                val updatedNote = currentNote.copy(isRead = isRead)
//                viewModel.onAction(MainAction.UpdateNote(updatedNote))
//            }
//
//            override fun onPinClickListener(position: Int, isPinned: Boolean) {
//                val currentNote = notes[position]
//                val updatedNote = currentNote.copy(isPinned = isPinned)
//                viewModel.onAction(MainAction.UpdateNote(updatedNote))
//            }
//        }
//
//        noteStackView.setNotes(
//            object : NoteStackAdapter {
//                override fun getItemCount() = notes.size
//
//                override fun onCreateView(parent: ViewGroup, position: Int): NoteView {
//                    val noteView = LayoutInflater
//                        .from(parent.context)
//                        .inflate(R.layout.note_item, parent, false) as NoteView
//
//                    noteView.setNote(notes[position].toNoteViewData())
//                    return noteView
//                }
//            },
//        )
    }

    companion object {
        const val APP_LOG_TAG = "APP"
    }
}

fun NoteUio.toNoteViewData() = NoteViewData(
    title = title.orEmpty(),
    description = description.orEmpty(),
    date = date?.date,
    isRead = isRead,
    isPinned = isPinned,
)
