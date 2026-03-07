package com.example.noteslist

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.shared.ui.components.note.NoteViewClick
import com.example.noteslist.shared.ui.components.note.NoteViewData
import kotlinx.datetime.LocalDate

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        @Suppress("MagicNumber")
        val year = 2024
        @Suppress("MagicNumber")
        val month = 1
        @Suppress("MagicNumber")
        val day = 15

        val noteView = binding.noteView
        var note = NoteViewData(
            title = "Моя заметка с очень очень очень очень длинным названием",
            description = "Это очень длинное описание заметки, которое будет обрезано...",
            date = LocalDate(year, month, day),
            isRead = false,
            isPinned = false
        )

        noteView.setNote(note)
        noteView.click = object : NoteViewClick {
            override fun onNoteRead(isRead: Boolean) {
                note = note.copy(isRead = isRead)
                noteView.setNote(note)
                Log.e("MAIN READ", note.toString())
            }

            override fun onPin(isPinned: Boolean) {
                note = note.copy(isPinned = isPinned)
                noteView.setNote(note)
                Log.e("MAIN PIN", note.toString())
            }
        }
    }
}
