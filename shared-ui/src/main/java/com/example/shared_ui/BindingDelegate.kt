package com.example.shared_ui

import android.view.View
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

class BindingDelegate<T : ViewBinding>(
    private val binder: (View) -> T,
) : ReadOnlyProperty<Fragment, T> {
    private var binding: T? = null

    override fun getValue(thisRef: Fragment, property: KProperty<*>) =
        binding ?: binder(thisRef.requireView()).also { binding = it }
}