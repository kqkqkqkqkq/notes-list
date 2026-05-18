package com.example.feature_notes.ui.settings

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentSettingsBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch
import ru.k.shared_di.provideAppComponent
import ru.k.shared_di.viewModelFactory

class SettingsBottomSheet : BottomSheetDialogFragment(R.layout.fragment_settings_bottom_sheet) {

    private var _binding: FragmentSettingsBottomSheetBinding? = null
    private val binding get() = _binding!!

    private val viewModel by viewModels<SettingsViewModel> {
        viewModelFactory {
            SettingsViewModel(requireContext().provideAppComponent().appModule.settingsModule)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSettingsBottomSheetBinding.bind(view)
        setupButtons()
        setupEditText()
        observeUi()
    }

    private fun observeUi() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.settingsUio.collect { settings ->
                        with(binding) {
                            updateEditText(stackMaxItemsEt, settings?.stackMaxSize?.toString() ?: "")
                            updateEditText(stackSpacingEt, settings?.stackSpacing?.toString() ?: "")
                            saveButton.isEnabled = settings != null && viewModel.originalSettings != settings
                        }
                    }
                }
                launch {
                    viewModel.error.collect { error ->
                        with(binding.errorText) {
                            isVisible = error != null
                            text = error.orEmpty()
                        }
                    }
                }
            }
        }
    }

    private fun setupEditText() {
        binding.stackMaxItemsEt.doOnTextChanged { text, _, _, _ ->
            viewModel.updateStackMaxSize(text.toString().toIntOrNull())
        }
        binding.stackSpacingEt.doOnTextChanged { text, _, _, _ ->
            viewModel.updateStackSpacing(text.toString().toIntOrNull())
        }
    }

    private fun updateEditText(editText: EditText, newText: String) {
        if (editText.text.toString() != newText) {
            editText.setText(newText)
            editText.setSelection(newText.length)
        }
    }

    private fun setupButtons() {
        with(binding) {
            saveButton.setOnClickListener {
                viewModel.updateSettings {
                    dismiss()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "SETTINGS_BOTTOM_SHEET"
    }
}
