package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.feature_notes.NotesFragment
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.dev.NoteListStrictMode
import com.example.noteslist.navigation.Screen
import com.example.noteslist.util.activityViewBinding
import com.github.terrakok.cicerone.Command
import com.github.terrakok.cicerone.Navigator
import com.github.terrakok.cicerone.Replace
import com.github.terrakok.cicerone.androidx.AppNavigator

class MainActivity : AppCompatActivity() {

    private val binding by activityViewBinding(ActivityMainBinding::inflate)

    private val navigator: Navigator = AppNavigator(this, R.id.fragment_container)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NoteListStrictMode.setup()

        installSplashScreen()
        enableEdgeToEdge()
        // TODO("set theme with setTheme(R.style.AppTheme)")

        setContentView(binding.root)

        if (savedInstanceState == null) {
            App.INSTANCE.router.navigateTo(Screen.Notes)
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
