package com.example.feature_notes.ui.settings

import android.os.Bundle
import android.view.View
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentSettingsBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SettingsBottomSheet : BottomSheetDialogFragment(R.layout.fragment_settings_bottom_sheet) {

    private var _binding: FragmentSettingsBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSettingsBottomSheetBinding.bind(view)
        setupButtons()
    }

    private fun setupButtons() {
        with(binding){
            closeButton.setOnClickListener {
                dismiss()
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
