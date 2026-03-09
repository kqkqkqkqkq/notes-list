package com.example.noteslist.shared.ui.components.stack

import android.animation.LayoutTransition
import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.TextView
import androidx.core.view.isGone
import com.example.noteslist.R
import com.example.noteslist.shared.ui.components.note.NoteView
import com.example.noteslist.shared.ui.components.note.NoteViewClick
import com.example.noteslist.shared.ui.components.note.NoteViewData
import androidx.core.graphics.toColorInt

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
    private val collapseTextView = TextView(context)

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
        setupTextView()
        addView(collapseTextView)
        setupTransition()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val gap = attributes.space.toInt()
        val topOffest = attributes.topOffset.toInt()
        var maxWidth = 0
        var totalHeight = paddingTop

        var noteIndex = 0
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone || child == collapseTextView) continue
            measureChild(child, widthMeasureSpec, heightMeasureSpec)
            maxWidth = maxOf(maxWidth, child.measuredWidth)

            totalHeight += if (noteIndex == 0 || isExpanded) {
                child.measuredHeight
            } else {
                topOffest
            }
            totalHeight += gap
            noteIndex++
        }

        val textWidthSpec = MeasureSpec.makeMeasureSpec(resolveSize(0, widthMeasureSpec), MeasureSpec.AT_MOST)
        val textHeightSpec = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
        measureChild(collapseTextView, textWidthSpec, textHeightSpec)

        if (isExpanded) {
            totalHeight += collapseTextView.measuredHeight + paddingBottom
        }

        val desiredWidth = maxWidth + paddingLeft + paddingRight
        val desiredHeight = totalHeight

        setMeasuredDimension(
            resolveSize(desiredWidth, widthMeasureSpec),
            resolveSize(desiredHeight, heightMeasureSpec),
        )
    }


    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        val gap = attributes.space.toInt()
        val leftOffset = attributes.leftOffset.toInt()
        val topOffest = attributes.topOffset.toInt()
        var childTop = paddingTop
        val viewWidth = right - left

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone || child == collapseTextView) continue

            if (isExpanded) {
                val childLeft = paddingLeft + (i * leftOffset)

                child.layout(
                    childLeft,
                    childTop,
                    width - paddingRight,
                    childTop + child.measuredHeight,
                )

                childTop += child.measuredHeight + gap
            } else {
                val childLeft = paddingLeft + (i * leftOffset)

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

                childTop += topOffest + gap
            }
        }
        layoutCollapseButton(viewWidth, childTop)
    }

    private fun layoutCollapseButton(viewWidth: Int, notesBottom: Int) {
        val buttonHeight = collapseTextView.measuredHeight
        val buttonPadding = 0
        val buttonLeft = paddingLeft
        val buttonTop = notesBottom + buttonPadding
        val buttonRight = viewWidth - paddingRight
        val buttonBottom = buttonTop + buttonHeight

        collapseTextView.layout(buttonLeft, buttonTop, buttonRight, buttonBottom)
        if (isExpanded) {
            collapseTextView.visibility = VISIBLE
        } else {
            collapseTextView.visibility = INVISIBLE
        }
    }

    fun setNotes(adapter: NoteStackAdapter) {
        val currentNotesSize = minOf(MAX_NOTES_SIZE, adapter.getItemCount())
        notesAdapter = adapter
        notesAdapter?.let { adapter ->
            for (i in 0 until currentNotesSize) {
                val noteView = adapter.onCreateView(this, i)
                noteView.click = object : NoteViewClick {
                    override fun onNoteRead(isRead: Boolean) {
                        click?.onNoteClickListener(i, isRead)
                    }

                    override fun onPin(isPinned: Boolean) {
                        click?.onPinClickListener(i, isPinned)
                    }
                }
                addView(noteView)
                noteViews.add(noteView)
            }
        }
        requestLayout()
    }

    fun updateNote(position: Int, data: NoteViewData) {
        noteViews.getOrNull(position)?.setNote(data)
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
                isExpanded = !isExpanded
                requestLayout()
                return true
            }
        }
        return super.onTouchEvent(event)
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

    private fun setupTransition() {
        layoutTransition = LayoutTransition().apply {
            enableTransitionType(LayoutTransition.CHANGING)
            setDuration(LayoutTransition.CHANGING, ANIMATION_LENGTH)
            setInterpolator(LayoutTransition.CHANGING, AccelerateDecelerateInterpolator())
        }
    }

    private fun setupTextView() {
        collapseTextView.apply {
            layoutParams = MarginLayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
            text = context.getString(attributes.text)
            setTextColor(attributes.textColor)
            textSize = attributes.textSize
            visibility = INVISIBLE
        }
    }

    companion object {
        const val ANIMATION_LENGTH = 600L
        const val MAX_NOTES_SIZE = 4
    }
}
