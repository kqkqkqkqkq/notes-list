package com.example.noteslist.shared.ui.components.stack

import android.animation.LayoutTransition
import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.core.view.isGone
import com.example.noteslist.R
import com.example.noteslist.shared.ui.components.note.NoteView
import com.example.noteslist.shared.ui.components.note.NoteViewClick

class NoteStackView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ViewGroup(context, attrs, defStyleAttr) {

    var click: NoteStackClick? = null
    private var attributes = NoteStackViewAttributes()
    private val noteViews = mutableListOf<NoteView>()
    private var notesAdapter: NoteStackAdapter? = null
    private var isExpanded = false

    init {
        attrs?.let {
            val arr = context.obtainStyledAttributes(
                it, R.styleable.NoteStackView, defStyleAttr, defStyleAttr,
            )
            try {
                attributes = NoteStackViewAttributes.init(attributes, arr)
            } finally {
                arr.recycle()
            }
        }

        layoutTransition = LayoutTransition().apply {
            enableTransitionType(LayoutTransition.CHANGING)
            setDuration(LayoutTransition.CHANGING, ANIMATION_LENGTH)
            setInterpolator(LayoutTransition.CHANGING, AccelerateDecelerateInterpolator())
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        var maxWidth = 0
        var totalHeight = paddingTop

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone) continue
            measureChild(child, widthMeasureSpec, heightMeasureSpec)
            maxWidth = maxOf(maxWidth, child.measuredWidth)

            totalHeight += if (i == 0 || isExpanded) {
                child.measuredHeight
            } else {
                attributes.topOffset.toInt()
            }
        }

        val desiredWidth = maxWidth + paddingLeft + paddingRight
        val desiredHeight = totalHeight

        setMeasuredDimension(
            resolveSize(desiredWidth, widthMeasureSpec),
            resolveSize(desiredHeight, heightMeasureSpec),
        )
    }


    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        setBackgroundColor(Color.GREEN) // for debug

        var childTop = paddingTop
        val viewWidth = right - left

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone) continue

            if (isExpanded) {
                val childLeft = paddingLeft + (i * attributes.leftOffset.toInt())

                child.layout(
                    childLeft,
                    childTop,
                    width - paddingRight,
                    childTop + child.measuredHeight,
                )

                childTop += child.measuredHeight
            } else {
                val childLeft = paddingLeft + (i * attributes.leftOffset.toInt())

                val maxRight = viewWidth - paddingRight
                val childRight = minOf(
                    childLeft + child.measuredWidth,
                    maxRight,
                )

                val adjustedLeft = maxOf(childLeft, paddingLeft)

                child.layout(
                    adjustedLeft,
                    childTop,
                    childRight,
                    childTop + child.measuredHeight,
                )

                childTop += attributes.topOffset.toInt()
            }
        }
    }


    fun setNotes(adapter: NoteStackAdapter) {
        notesAdapter = adapter
        updateNotes()
    }

    override fun onInterceptTouchEvent(event: MotionEvent): Boolean {
        return when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> !isExpanded
            else -> isExpanded
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                click?.onStackClickListener()
                isExpanded = !isExpanded
                requestLayout()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    private fun updateNotes() {
        removeAllViews()
        noteViews.clear()
        notesAdapter?.let { adapter ->
            for (i in 0 until adapter.getItemCount()) {
                val noteView = adapter.onCreateView(this, i)
                noteView.click = object : NoteViewClick {
                    override fun onNoteRead(isRead: Boolean) {
                        // TODO("update notes")
                        Log.d("NoteStack", "Note $i read state changed to $isRead")
                        click?.onNoteClickListener(i, isRead)
                    }

                    override fun onPin(isPinned: Boolean) {
                        // TODO("update notes")
                        Log.d("NoteStack", "Note $i pin state changed to $isPinned")
                        click?.onPinClickListener(i, isPinned)
                    }
                }
                addView(noteView)
                noteViews.add(noteView)
            }
        }
//        requestLayout()
    }

    override fun generateLayoutParams(attrs: AttributeSet?): LayoutParams {
        return MarginLayoutParams(context, attrs)
    }

    override fun generateDefaultLayoutParams(): LayoutParams {
        return MarginLayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT)
    }

    override fun checkLayoutParams(lp: LayoutParams?): Boolean {
        return lp is MarginLayoutParams
    }

    companion object {
        const val ANIMATION_LENGTH = 600L
    }
}
