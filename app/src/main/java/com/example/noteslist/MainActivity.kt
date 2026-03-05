package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.noteslist.databinding.ActivityMainBinding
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

        val noteView = binding.noteView
        val note = NoteViewData(
            title = "Моя заметка",
            description = "Это длинное описание заметки, которое будет обрезано после двух строк с эффектом затухания...",
            date = LocalDate(2024, 1, 15),
            isRead = false,
            isPinned = true
        )
        noteView.setNote(note)
    }
}
