package com.example.feature_notes.ui.create

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.feature_notes.R

class NoteCreateFragment : Fragment(R.layout.fragment_create_note) {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_note_details, container, false)
    }

    companion object {
        fun newInstance() = NoteCreateFragment()
    }
}
