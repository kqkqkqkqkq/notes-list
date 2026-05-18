package com.example.noteslist.dev

import android.util.Log

object MainNotesListLogger : NotesListLogger {
    override fun e(tag: String, message: String) {
        Log.e(tag, message)
    }

    override fun d(tag: String, message: String) {
        Log.d(tag, message)
    }

    override fun i(tag: String, message: String) {
        Log.i(tag, message)
    }
}
