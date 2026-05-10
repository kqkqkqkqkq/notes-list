package com.example.feature_notes.ui.notes.components.recycler

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.R
import com.example.shared_ui.components.ItemSwipe
import com.example.shared_ui.components.UnderlayButton
import com.example.shared_ui.components.UnderlayButtonClickHandler

interface NoteItemSwipeClickHandler {
    fun onDelete(position: Int)
    fun onRead(position: Int)
}

class NoteItemSwipe(
    private val context: Context,
    private val recyclerView: RecyclerView,
    private val clickHandler: NoteItemSwipeClickHandler,
) : ItemSwipe(recyclerView) {
    override fun instantiateButton(position: Int): List<UnderlayButton> {
        return listOf(
            UnderlayButton(
                context = recyclerView.context,
                title = context.getString(R.string.delete),
                colorRes = com.example.util_ui.R.color.darkBackground,
                iconRes = R.drawable.ic_delete,
                contentColorRes = com.example.util_ui.R.color.darkError,
                clickListener = object : UnderlayButtonClickHandler {
                    override fun onClick() {
                        clickHandler.onDelete(position)
                    }
                }
            ),
            UnderlayButton(
                context = recyclerView.context,
                title = context.getString(R.string.read),
                colorRes = com.example.util_ui.R.color.darkBackground,
                iconRes = R.drawable.ic_read,
                contentColorRes = com.example.util_ui.R.color.darkPrimary,
                clickListener = object : UnderlayButtonClickHandler {
                    override fun onClick() {
                        clickHandler.onRead(position)
                    }
                }
            ),
        )
    }
}
