package com.example.shared_coroutines.provider

import kotlinx.coroutines.Dispatchers

class NoteDispatcherProvider : DispatcherProvider {
    override val io = Dispatchers.IO
    override val default = Dispatchers.Default
    override val main = Dispatchers.Main
    override val unconfined = Dispatchers.Unconfined
}
