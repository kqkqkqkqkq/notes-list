package com.example.noteslist.shared.ui.components.note

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Region
import android.text.TextPaint
import android.text.TextUtils
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.View
import com.example.noteslist.R
import androidx.core.graphics.toColorInt

class NoteView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    // TODO("separate this view to setup and draw classes")
    private var note = NoteViewData()
    private var attributes = NoteViewAttributes()
    private var paints = NoteViewPaints()

    private var notePath: Path? = null
    private var pinPath: Path? = null

    private val pinIcon = R.drawable.ic_pin
    private val pinFillIcon = R.drawable.ic_pin_fill

    private var currentPinIcon = pinIcon

    init {
        initAttributes(attrs, defStyleAttr, defStyleAttr)
        initPaints()
    }

    fun setNote(newNote: NoteViewData) {
        note = newNote

        requestLayout()
        invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val desiredWidth = calculateDesiredWidth()
        val desiredHeight = calculateDesiredHeight()

        val width = resolveSize(desiredWidth.toInt(), widthMeasureSpec)
        val height = resolveSize(desiredHeight.toInt(), heightMeasureSpec)

        setMeasuredDimension(width, height)
    }

    private fun calculateDesiredWidth(): Float {
        val titleWidth = paints.titlePaint.measureText(note.title)
        val descriptionWidth = paints.descriptionPaint.measureText(note.description)
        val dateWidth = paints.datePaint.measureText(note.date.toString())

        val maxContentWidth = maxOf(titleWidth, descriptionWidth, dateWidth)
        val horizontalPadding = BACKGROUND_MARGIN * 2

        return maxContentWidth + horizontalPadding
    }

    private fun calculateDesiredHeight(): Float {
        val titleHeight = getTextHeight(note.title, paints.titlePaint)
        val descriptionHeight = getTextHeight(note.description, paints.descriptionPaint)
        val dateHeight = getTextHeight(note.date.toString(), paints.datePaint)

        val verticalSpacing = 16f
        val topPadding = BACKGROUND_MARGIN
        val bottomPadding = BACKGROUND_MARGIN

        return topPadding +
                titleHeight + verticalSpacing +
                descriptionHeight + verticalSpacing +
                dateHeight +
                bottomPadding
    }

    private fun getTextHeight(text: String, paint: TextPaint): Float {
        val bounds = Rect()
        paint.getTextBounds(text, 0, text.length, bounds)
        return bounds.height().toFloat()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.GREEN) // for showing size of note
        drawBackground(canvas)
        drawHeader(canvas)
//        drawDescription(canvas)
//        drawDate()
    }

    private fun drawHeader(canvas: Canvas) {
        val headerHeight = 140f // TODO("create attribute for header height")
        val cornerRadius = 80f // attributes.cornerRadius

        val headerLeft = BACKGROUND_MARGIN
        val headerTop = BACKGROUND_MARGIN
        val headerRight = width - BACKGROUND_MARGIN
        val headerBottom = BACKGROUND_MARGIN + headerHeight

        val headerPath = Path().apply {
            moveTo(headerLeft + cornerRadius, headerTop)
            lineTo(headerRight - cornerRadius, headerTop)
            quadTo(headerRight, headerTop, headerRight, headerTop + cornerRadius)
            lineTo(headerRight, headerBottom - cornerRadius)
            quadTo(headerRight, headerBottom, headerRight - cornerRadius, headerBottom)
            lineTo(headerLeft + cornerRadius, headerBottom)
            quadTo(headerLeft, headerBottom, headerLeft, headerBottom - cornerRadius)
            lineTo(headerLeft, headerTop + cornerRadius)
            quadTo(headerLeft, headerTop, headerLeft + cornerRadius, headerTop)
            close()
        }
        canvas.drawPath(headerPath, paints.headerBackgroundPaint)

        drawTitle(canvas, headerHeight)
    }

    private fun drawTitle(canvas: Canvas, headerHeight: Float) {
        val indicatorSize = 24f
        val indicatorMargin = 16f
        val titleMarginStart = 16f

        val titleX = BACKGROUND_MARGIN + indicatorSize + indicatorMargin * 2 + titleMarginStart
        val titleY = BACKGROUND_MARGIN + headerHeight / 2 - (paints.titlePaint.descent() + paints.titlePaint.ascent()) / 2

        val maxWidth = width - BACKGROUND_MARGIN * 2 - (titleX - BACKGROUND_MARGIN)

        val titleText = if (paints.titlePaint.measureText(note.title) > maxWidth) {
            TextUtils.ellipsize(
                note.title,
                paints.titlePaint,
                maxWidth,
                TextUtils.TruncateAt.END
            ).toString()
        } else {
            note.title
        }

        canvas.drawText(titleText, titleX, titleY, paints.titlePaint)
    }

    private fun drawBackground(canvas: Canvas) {
        drawNoteBackground(canvas)
        drawPinBackground(canvas)
    }

    private fun drawNoteBackground(canvas: Canvas) {
        val cornerRadius = 80f // attributes.cornerRadius
        val mainRectLeft = BACKGROUND_MARGIN
        val mainRectRight = width - BACKGROUND_MARGIN
        val mainRectBottom = height - BACKGROUND_MARGIN

        notePath = Path().apply {
            moveTo(mainRectLeft + cornerRadius, BACKGROUND_MARGIN)
            lineTo(mainRectRight - cornerRadius, BACKGROUND_MARGIN)
            quadTo(mainRectRight, BACKGROUND_MARGIN, mainRectRight, BACKGROUND_MARGIN + cornerRadius)
            lineTo(mainRectRight, mainRectBottom - PIN_SIZE - cornerRadius)
            quadTo(mainRectRight, mainRectBottom - PIN_SIZE, mainRectRight - cornerRadius, mainRectBottom - PIN_SIZE)
            lineTo(mainRectRight - PIN_SIZE + cornerRadius, mainRectBottom - PIN_SIZE)
            quadTo(mainRectRight - PIN_SIZE, mainRectBottom - PIN_SIZE, mainRectRight - PIN_SIZE, mainRectBottom - PIN_SIZE + cornerRadius)
            lineTo(mainRectRight - PIN_SIZE, mainRectBottom - cornerRadius)
            quadTo(mainRectRight - PIN_SIZE, mainRectBottom, mainRectRight - PIN_SIZE - cornerRadius, mainRectBottom)
            lineTo(mainRectLeft + cornerRadius, mainRectBottom)
            quadTo(mainRectLeft, mainRectBottom, mainRectLeft, mainRectBottom - cornerRadius)
            lineTo(mainRectLeft, BACKGROUND_MARGIN + cornerRadius)
            quadTo(mainRectLeft, BACKGROUND_MARGIN, mainRectLeft + cornerRadius, BACKGROUND_MARGIN)
            close()
        }

        canvas.drawPath(notePath!!, paints.backgroundPaint)
    }

    private fun drawPinBackground(canvas: Canvas) {
        val cornerRadius = 80f // attributes.cornerRadius
        val mainRectRight = width - BACKGROUND_MARGIN
        val mainRectBottom = height - BACKGROUND_MARGIN

        val smallRectSize = PIN_SIZE - PIN_PADDING
        val smallRectLeft = width - BACKGROUND_MARGIN - smallRectSize
        val smallRectTop = height - BACKGROUND_MARGIN - smallRectSize

        pinPath = Path().apply {
            moveTo(smallRectLeft + cornerRadius, smallRectTop)
            lineTo(mainRectRight - cornerRadius, smallRectTop)
            quadTo(mainRectRight, smallRectTop, mainRectRight, smallRectTop + cornerRadius)
            lineTo(mainRectRight, mainRectBottom - cornerRadius)
            quadTo(mainRectRight, mainRectBottom, mainRectRight - cornerRadius, mainRectBottom)
            lineTo(smallRectLeft + cornerRadius, mainRectBottom)
            quadTo(smallRectLeft, mainRectBottom, smallRectLeft, mainRectBottom - cornerRadius)
            lineTo(smallRectLeft, smallRectTop + cornerRadius)
            quadTo(smallRectLeft, smallRectTop, smallRectLeft + cornerRadius, smallRectTop)
            close()
        }

        canvas.drawPath(pinPath!!, paints.pinPaint)

        drawPinIcon(canvas, smallRectLeft, smallRectTop, smallRectSize)
    }

    private fun drawPinIcon(canvas: Canvas, left: Float, top: Float, size: Float) {
        val icon = resources.getDrawable(currentPinIcon, context.theme)
        val iconPadding = 30f
        icon.setTint("#FF5722".toColorInt())
        icon.setBounds(
            (left + iconPadding).toInt(),
            (top + iconPadding).toInt(),
            (left + size - iconPadding).toInt(),
            (top + size - iconPadding).toInt(),
        )
        icon.draw(canvas)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                val x = event.x
                val y = event.y

                notePath?.let { path ->
                    if (isPointInPath(x, y, path)) {
                        onNoteClicked()
                        return true
                    }
                }

                pinPath?.let { path ->
                    if (isPointInPath(x, y, path)) {
                        onPinClicked()
                        return true
                    }
                }

                return true
            }
        }
        return super.onTouchEvent(event)
    }

    private fun isPointInPath(x: Float, y: Float, path: Path): Boolean {
        val bounds = RectF()
        path.computeBounds(bounds, true)

        val region = Region()
        val regionBounds = Region(
            bounds.left.toInt(),
            bounds.top.toInt(),
            bounds.right.toInt(),
            bounds.bottom.toInt(),
        )

        region.setPath(path, regionBounds)
        return region.contains(x.toInt(), y.toInt())
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun onNoteClicked() {
        Log.d("NOTE", "Note Clicked")
        // TODO("change note isRead")
    }

    private fun onPinClicked() {
        Log.d("PIN", "Pin Clicked")
        // TODO("change note isPinned")
        currentPinIcon = if (currentPinIcon == pinIcon) {
            pinFillIcon
        } else {
            pinIcon
        }
        invalidate()
    }

    private fun initPaints() {
        val newPaints = NoteViewPaints(
            titlePaint = TextPaint().apply {
                isAntiAlias = true
                textSize = 60f // attributes.titleTextSize
                color = Color.WHITE // attributes.titleActiveColor // TODO(fix this)
                isFakeBoldText = true
            },
            descriptionPaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.descriptionTextSize
                color = attributes.descriptionActiveColor
            },
            datePaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.dateTextSize
                color = attributes.dateActiveColor
            },
            headerBackgroundPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = Color.BLUE // TODO("create attribute for header background")
            },
            backgroundPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.backgroundActiveColor
            },
            shadowPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.backgroundActiveColor
            },
            readIndicatorPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.readIndicatorActiveColor
            },
            pinPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.pinColor
            },
        )
        paints = newPaints
    }

    private fun initAttributes(attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) {
        attrs?.let {
            val arr =
                context.obtainStyledAttributes(it, R.styleable.NoteView, defStyleAttr, defStyleRes)
            try {
                val newAttributes = NoteViewAttributes(
                    headerBackgroundActiveColor = arr.getColor(
                        R.styleable.NoteView_noteHeaderBackgroundActiveColor,
                        attributes.headerBackgroundActiveColor,
                    ),
                    backgroundActiveColor = arr.getColor(
                        R.styleable.NoteView_noteBackgroundActiveColor,
                        attributes.backgroundActiveColor,
                    ),
                    titleActiveColor = arr.getColor(
                        R.styleable.NoteView_noteTitleActiveColor,
                        attributes.titleActiveColor,
                    ),
                    descriptionActiveColor = arr.getColor(
                        R.styleable.NoteView_noteDescriptionActiveColor,
                        attributes.descriptionActiveColor,
                    ),
                    dateActiveColor = arr.getColor(
                        R.styleable.NoteView_noteDateActiveColor,
                        attributes.dateActiveColor,
                    ),
                    readIndicatorActiveColor = arr.getColor(
                        R.styleable.NoteView_noteReadIndicatorColor,
                        attributes.readIndicatorActiveColor,
                    ),
                    pinColor = arr.getColor(
                        R.styleable.NoteView_notePinColor,
                        attributes.pinColor,
                    ),
                    titleTextSize = arr.getDimension(
                        R.styleable.NoteView_noteTitleTextSize,
                        attributes.titleTextSize,
                    ),
                    descriptionTextSize = arr.getDimension(
                        R.styleable.NoteView_noteDescriptionTextSize,
                        attributes.descriptionTextSize,
                    ),
                    dateTextSize = arr.getDimension(
                        R.styleable.NoteView_noteDateTextSize,
                        attributes.dateTextSize,
                    ),
                    cornerRadius = arr.getDimension(
                        R.styleable.NoteView_noteCornerRadius,
                        attributes.cornerRadius,
                    ),
                    elevation = arr.getDimension(
                        R.styleable.NoteView_noteElevation,
                        attributes.elevation,
                    ),
                )
                attributes = newAttributes
            } finally {
                arr.recycle()
            }
        }
    }

    companion object {
        const val BACKGROUND_MARGIN = 50f
        const val PIN_SIZE = 200f
        const val PIN_PADDING = 30f
    }
}