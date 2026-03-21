package com.example.noteslist

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.dev.NoteListStrictMode
import com.example.noteslist.di.AppComponent
import com.example.noteslist.feature.main.MainAction
import com.example.noteslist.feature.main.MainContent
import com.example.noteslist.feature.main.MainState
import com.example.noteslist.feature.main.MainViewModel
import com.example.noteslist.feature.main.components.notes.list.MainAdapter
import com.example.noteslist.shared.ui.components.stack.NoteStackView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var mainAdapter: MainAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NoteListStrictMode.setup()

        installSplashScreen()
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPadding()

        mainAdapter = MainAdapter()
        setupRecyclerView()
        viewModel.onAction(MainAction.GetNotesSplitByDate(NoteStackView.MAX_NOTES_SIZE))
        observeUi() // TODO("create method for updating one note except redrawing")
    }

    private fun setupPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val mask =
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            val bars = insets.getInsets(mask)
            binding.notesRecycler.updatePadding(top = bars.top)
            binding.notesRecycler.updatePadding(bottom = bars.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun setupRecyclerView() {
        with(binding.notesRecycler) {
            adapter = mainAdapter
            addItemDecoration(DividerItemDecoration(this@MainActivity, RecyclerView.VERTICAL))
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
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

    private fun onContent(content: MainContent) {
        Log.d("CONTENT", "${content.notes}")
        mainAdapter.setItems(content.notes)
    }

    companion object {
        const val APP_LOG_TAG = "APP"
        val app = AppComponent()
    }
}
