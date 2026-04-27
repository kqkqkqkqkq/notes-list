package com.example.noteslist

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.feature_notes.list.NotesFragment
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.dev.NoteListStrictMode
import com.example.noteslist.navigation.Screen
import com.example.shared_ui.activityViewBinding
import com.github.terrakok.cicerone.Command
import com.github.terrakok.cicerone.Forward
import com.github.terrakok.cicerone.Navigator
import com.github.terrakok.cicerone.Replace
import com.github.terrakok.cicerone.androidx.AppNavigator

class MainActivity : AppCompatActivity() {

    private val binding by activityViewBinding(ActivityMainBinding::inflate)

    private val navigator: Navigator = object : AppNavigator(this, R.id.fragment_container) {

        override fun applyCommands(commands: Array<out Command>) {
            super.applyCommands(commands)
            supportFragmentManager.executePendingTransactions()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NoteListStrictMode.setup()

        installSplashScreen()
        enableEdgeToEdge()

        setTheme(R.style.Theme_NotesList)

        setContentView(binding.root)

        if (savedInstanceState == null) {
            navigator.applyCommands(arrayOf<Command>(Replace(Screen.notesScreen())))
        }
    }

    override fun onResume() {
        super.onResume()
        App.INSTANCE.navigatorHolder.setNavigator(navigator)
    }

    override fun onPause() {
        super.onPause()
        App.INSTANCE.navigatorHolder.removeNavigator()
    }
}
