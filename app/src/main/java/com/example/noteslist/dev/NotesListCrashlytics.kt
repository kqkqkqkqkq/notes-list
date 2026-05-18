package com.example.noteslist.dev

import android.content.Context
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.initialize

object NotesListCrashlytics {
    fun setup(applicationContext: Context) {
        Firebase.initialize(applicationContext)
        FirebaseCrashlytics.getInstance().apply {
            isCrashlyticsCollectionEnabled = true
            sendUnsentReports()
        }
    }
}
