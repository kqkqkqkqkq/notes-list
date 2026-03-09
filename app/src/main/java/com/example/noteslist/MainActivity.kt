package com.example.noteslist

import android.os.Bundle
import android.os.StrictMode
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.feature.main.NoteUio
import com.example.noteslist.mock.notes.NotesMock
import com.example.noteslist.shared.ui.components.note.NoteView
import com.example.noteslist.shared.ui.components.note.NoteViewData
import com.example.noteslist.shared.ui.components.stack.NoteStackAdapter
import com.example.noteslist.shared.ui.components.stack.NoteStackClick

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupStrictMode()
        installSplashScreen()
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val notes = NotesMock.notes.toMutableList()

        val noteStackView = binding.noteStack

        noteStackView.click = object : NoteStackClick {
            override fun onNoteClickListener(position: Int, isRead: Boolean) {
                val currentNote = notes[position]
                notes[position] = currentNote.copy(isRead = isRead)
                noteStackView.updateNote(position, notes[position].toNoteViewData())
            }

            override fun onPinClickListener(position: Int, isPinned: Boolean) {
                val currentNote = notes[position]
                notes[position] = currentNote.copy(isPinned = isPinned)
                noteStackView.updateNote(position, notes[position].toNoteViewData())
            }
        }

        noteStackView.setNotes(
            object : NoteStackAdapter {
                override fun getItemCount() = notes.size

                override fun onCreateView(parent: ViewGroup, position: Int): NoteView {
                    val noteView = LayoutInflater
                        .from(parent.context)
                        .inflate(R.layout.note_item, parent, false) as NoteView

                    noteView.setNote(notes[position].toNoteViewData())
                    return noteView
                }
            },
        )
    }

    private fun setupStrictMode() {
        StrictMode.setThreadPolicy(
            StrictMode.ThreadPolicy.Builder()
                .detectAll()
                .penaltyDialog()
                .build(),
        )
        StrictMode.setVmPolicy(
            StrictMode.VmPolicy.Builder()
                .detectAll()
                .penaltyLog()
                .build(),
        )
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
