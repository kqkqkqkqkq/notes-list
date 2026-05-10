package com.example.feature_notes.ui.create

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.feature_notes.R
import com.example.feature_notes.databinding.FragmentCreateNoteBinding
import com.example.shared_ui.fragmentViewBinding

class NoteCreateFragment : Fragment(R.layout.fragment_create_note) {

    private val binding by fragmentViewBinding(FragmentCreateNoteBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding
    }

    companion object {
        fun newInstance() = NoteCreateFragment()
    }
}
