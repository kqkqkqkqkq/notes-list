package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.feature_notes.NotesFragment
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.dev.NoteListStrictMode
import com.example.noteslist.util.activityViewBinding

class MainActivity : AppCompatActivity() {

    private val binding by activityViewBinding(ActivityMainBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NoteListStrictMode.setup()

        installSplashScreen()
        enableEdgeToEdge()

        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container, NotesFragment.newInstance())
                .commit()
        }
    }
}
