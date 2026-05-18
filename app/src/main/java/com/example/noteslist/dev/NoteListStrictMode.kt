package com.example.noteslist.dev

import android.os.Build
import android.os.StrictMode
import androidx.annotation.RequiresApi
import com.example.noteslist.BuildConfig

object NoteListStrictMode {
    fun setup() {
        if (BuildConfig.DEBUG) {
            StrictMode.setThreadPolicy(
                StrictMode.ThreadPolicy.Builder()
                    .detectCustomSlowCalls()
                    .detectUnbufferedIo()
                    .detectNetwork()
                    .detectDiskReads()
                    .detectDiskWrites()
                    .detectResourceMismatches()
                    .penaltyLog()
//                    .penaltyDialog()
                    .build()
            )

            StrictMode.setVmPolicy(
                StrictMode.VmPolicy.Builder()
                    .detectActivityLeaks()
                    .detectLeakedRegistrationObjects()
                    .detectLeakedSqlLiteObjects()
                    .penaltyLog()
                    .build()
            )
        }
    }
}
