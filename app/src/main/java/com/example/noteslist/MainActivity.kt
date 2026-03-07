package com.example.noteslist

import android.os.Bundle
import android.util.Log
import android.util.Log.i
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
        installSplashScreen()
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val notes = NotesMock.notes

        val noteStackView = binding.noteStack

        noteStackView.click = object : NoteStackClick {
            override fun onStackClickListener() {
                Log.e("STACK", "Click Stack")
            }

            override fun onNoteClickListener(position: Int, isRead: Boolean) {
                // TODO("update notes")
                Log.e("NOTE CLICK", "Note changed on position $position")
            }

            override fun onPinClickListener(position: Int, isPinned: Boolean) {
                // TODO("update notes")
                Log.e("PIN CLICK", "PIN changed on position $position")
            }

        }

        noteStackView.setNotes(
            object : NoteStackAdapter {
                override fun getItemCount() = 3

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
}

fun NoteUio.toNoteViewData() = NoteViewData(
    title = title.orEmpty(),
    description = description.orEmpty(),
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)
