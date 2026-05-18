package com.example.noteslist.util

import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding

/**
 * [Source](https://gist.github.com/gmk57/aefa53e9736d4d4fb2284596fb62710d)
 */
inline fun <T : ViewBinding> AppCompatActivity.activityViewBinding(crossinline factory: (LayoutInflater) -> T) =
    lazy(LazyThreadSafetyMode.NONE) {
        factory(layoutInflater)
    }
