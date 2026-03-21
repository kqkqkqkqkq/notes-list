package com.example.noteslist.shared.ui.components.stack

import android.animation.LayoutTransition
import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.TextView
import androidx.core.content.withStyledAttributes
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
    private val collapseTextView = TextView(context)

    init {
        setupAttributes(attrs)
        setupTextView()
        addView(collapseTextView)
        setupTransition()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val space = attributes.space
        val topOffest = attributes.topOffset

        val maxWidth = MeasureSpec.getSize(widthMeasureSpec)
        var totalHeight = paddingTop

        var firstMeasured = false
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone || child == collapseTextView) continue

            measureChild(child, widthMeasureSpec, heightMeasureSpec)

            totalHeight += if (!firstMeasured || isExpanded) {
                firstMeasured = true
                child.measuredHeight
            } else {
                topOffest
            }
            totalHeight += space
        }

        val textWidthSpec = MeasureSpec.makeMeasureSpec(
            maxWidth - paddingLeft - paddingRight,
            MeasureSpec.EXACTLY
        )
        val textHeightSpec = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)

        measureChild(collapseTextView, textWidthSpec, textHeightSpec)

        if (isExpanded) {
            totalHeight += collapseTextView.measuredHeight
        }

        totalHeight += paddingBottom

        val totalWidth = maxWidth + paddingLeft + paddingRight

        setMeasuredDimension(
            resolveSize(totalWidth, widthMeasureSpec),
            resolveSize(totalHeight, heightMeasureSpec),
        )
    }


    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {

        setBackgroundColor(Color.RED)

        val space = attributes.space
        val leftOffset = attributes.leftOffset
        val topOffest = attributes.topOffset

        var childTop = paddingTop
        val childRight = right + paddingRight
        val viewWidth = right - left
        val availableWidth = viewWidth - paddingLeft - paddingRight

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone || child == collapseTextView) continue

            val childLeft = if (isExpanded)
                paddingLeft + (i * leftOffset) else maxOf(paddingLeft + (i * leftOffset), paddingLeft)

            child.layout(
                childLeft,
                childTop,
                childRight,
                childTop + child.measuredHeight,
            )

            childTop += if (isExpanded) child.measuredHeight + space else topOffest + space
        }
        layoutCollapseButton(availableWidth, childTop)
    }

    private fun layoutCollapseButton(viewWidth: Int, notesBottom: Int) {
        val buttonPadding = attributes.space
        val buttonHeight = collapseTextView.measuredHeight
        val buttonLeft = paddingLeft
        val buttonTop = notesBottom + buttonPadding
        val buttonRight = viewWidth - paddingRight
        val buttonBottom = buttonTop + buttonHeight

        collapseTextView.layout(buttonLeft, buttonTop, buttonRight, buttonBottom)
        collapseTextView.visibility = if (isExpanded) VISIBLE else INVISIBLE
    }

    // TODO("rework adapter api it need to be like recycler view adapter")
    fun setNotes(adapter: NoteStackAdapter) {
        removeAllViews()
        noteViews.clear()

        setupTextView()
        addView(collapseTextView)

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

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs?.let {
            context.withStyledAttributes(it, R.styleable.NoteStackView) {
                attributes = NoteStackViewAttributes.init(attributes, this)
            }
        }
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
            setBackgroundColor(Color.BLUE)
        }
    }

    companion object {
        const val ANIMATION_LENGTH = 600L
        const val MAX_NOTES_SIZE = 4
    }
}
