package com.example.noteslist.utils.provider

import kotlinx.coroutines.Dispatchers

class NotesDispatcherProvider : DispatcherProvider {
    override val io = Dispatchers.IO
    override val default = Dispatchers.Default
    override val main = Dispatchers.Main
    override val unconfined = Dispatchers.Unconfined
}
