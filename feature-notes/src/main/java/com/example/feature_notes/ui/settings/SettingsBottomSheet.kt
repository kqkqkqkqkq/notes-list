package com.example.feature_notes.ui.settings

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentSettingsBottomSheetBinding
import com.example.shared_ui.fragmentViewBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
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
    }

    private fun setupButtons() {
        with(binding) {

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
