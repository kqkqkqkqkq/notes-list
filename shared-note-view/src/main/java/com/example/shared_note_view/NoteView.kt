package com.example.shared_note_view

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Path
import android.graphics.Rect
import android.text.StaticLayout
import android.text.TextUtils
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import androidx.annotation.DrawableRes
import androidx.core.content.withStyledAttributes
import androidx.core.graphics.withTranslation
import com.example.shared_note_view.ext.contains
import kotlin.math.abs

class NoteView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    var click: NoteViewClick? = null

    private var title: String = ""
    private var description: String = ""
    private var date: String? = null
    private var isRead: Boolean = false
    private var isPinned: Boolean = false

    private var attributes = NoteViewAttributes()
    private var paints = NoteViewPaints()

    private var notePath = Path()
    private var pinPath = Path()
    private var headerPath = Path()

    private var alphaValue = 1f
    @DrawableRes
    private var currentPinIcon = if (isPinned) attributes.icons.pin else attributes.icons.unpin
    private var currentStyle: Int = R.style.NoteView

    private var lastDownX = 0f
    private var lastDownY = 0f
    private var isClickDetected = false
    private val touchSlop = ViewConfiguration.get(context).scaledTouchSlop

    init {
        setupAttributes(attrs)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val elevationPadding = attributes.effects.elevation * 2

        val width = resolveSize(MeasureSpec.getSize(widthMeasureSpec), widthMeasureSpec)

        val desiredHeight = calculateDesiredHeight(width) + elevationPadding
        val height = resolveSize(desiredHeight.toInt(), heightMeasureSpec)

        setMeasuredDimension(width, height)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // TODO("bg color for debugging note view shape and size")
//        setBackgroundColor(Color.GREEN)

        drawNoteBackground(canvas)
        drawPinBackground(canvas)
        drawHeader(canvas)
        drawDescription(canvas)
        drawDate(canvas)
        setupShadow(canvas)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        val x = event.x
        val y = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                lastDownX = x
                lastDownY = y
                isClickDetected = true
                return if (pinPath.contains(x, y)) {
                    true
                } else if (notePath.contains(x, y)) {
                    true
                } else {
                    false
                }
            }

            MotionEvent.ACTION_MOVE -> {
                if (isClickDetected &&
                    (abs(x - lastDownX) > touchSlop || abs(y - lastDownY) > touchSlop)
                ) {
                    isClickDetected = false
                }
            }

            MotionEvent.ACTION_UP -> {
                if (isClickDetected) {
                    return if (pinPath.contains(x, y)) {
                        onPinClicked()
                        true
                    } else if (notePath.contains(x, y)) {
                        onNoteClicked()
                        true
                    } else {
                        false
                    }
                }
            }

            MotionEvent.ACTION_CANCEL -> {
                isClickDetected = false
            }
        }
        return super.onTouchEvent(event)
    }

    fun updateNote(
        title: String = this.title,
        description: String = this.description,
        date: String? = this.date,
        isRead: Boolean = this.isRead,
        isPinned: Boolean = this.isPinned,
    ) {
        this.title = title
        this.description = description
        this.date = date
        this.isRead = isRead
        this.isPinned = isPinned

        alphaValue = if (isRead) attributes.effects.alpha else 1f
        currentPinIcon = if (isPinned) attributes.icons.pin else attributes.icons.unpin
        updateStyleBasedOnReadState()
        requestLayout()
    }

    private fun onNoteClicked() {
        alphaValue = if (isRead) attributes.effects.alpha else 1f
        click?.onNoteRead(!isRead)
        updateStyleBasedOnReadState()
        invalidate()
        Log.i("Note","CurrentNoteState: Title: $title; isRead: $isRead, isPinned:$isPinned")
    }

    private fun onPinClicked() {
        currentPinIcon = if (isPinned) attributes.icons.pin else attributes.icons.unpin
        click?.onPin(!isPinned)
        invalidate()
    }

    private fun calculateDesiredHeight(availableWidth: Int): Float {
        val backgroundMargin = attributes.effects.elevation
        val titleHeight = paints.titlePaint.textSize
        val descriptionLayout = createDescriptionLayout(availableWidth)
//        val descriptionHeight = 300 //descriptionLayout.height.toFloat()
        // TODO("calculate height of the description")
        // ! 'k' is a random coefficient for normal text height visibility, you can change it and see how it works
        val k = 4
        val descriptionHeight = (paints.descriptionPaint.fontMetrics.descent - paints.descriptionPaint.fontMetrics.ascent) * k
        val dateHeight = paints.datePaint.textSize

        return backgroundMargin +
                titleHeight + TEXT_VERTICAL_SPACING +
                descriptionHeight + TEXT_VERTICAL_SPACING +
                dateHeight +
                backgroundMargin
    }

    private fun drawNoteBackground(canvas: Canvas) {
        // TODO("move margin to bottom and end from top and start")
        val backgroundMargin = attributes.effects.elevation
        val pinSize = attributes.sizes.pin
        val cornerRadius = attributes.effects.cornerRadius
        val mainRectRight = width - backgroundMargin
        val mainRectBottom = height - backgroundMargin

        notePath.apply {
            moveTo(backgroundMargin + cornerRadius, backgroundMargin)
            lineTo(mainRectRight - cornerRadius, backgroundMargin)
            quadTo(
                mainRectRight,
                backgroundMargin,
                mainRectRight,
                backgroundMargin + cornerRadius,
            )
            lineTo(mainRectRight, mainRectBottom - pinSize - cornerRadius)
            quadTo(
                mainRectRight,
                mainRectBottom - pinSize,
                mainRectRight - cornerRadius,
                mainRectBottom - pinSize,
            )
            lineTo(mainRectRight - pinSize + cornerRadius, mainRectBottom - pinSize)
            quadTo(
                mainRectRight - pinSize,
                mainRectBottom - pinSize,
                mainRectRight - pinSize,
                mainRectBottom - pinSize + cornerRadius,
            )
            lineTo(mainRectRight - pinSize, mainRectBottom - cornerRadius)
            quadTo(
                mainRectRight - pinSize,
                mainRectBottom,
                mainRectRight - pinSize - cornerRadius,
                mainRectBottom,
            )
            lineTo(backgroundMargin + cornerRadius, mainRectBottom)
            quadTo(
                backgroundMargin,
                mainRectBottom,
                backgroundMargin,
                mainRectBottom - cornerRadius,
            )
            lineTo(backgroundMargin, backgroundMargin + cornerRadius)
            quadTo(
                backgroundMargin, backgroundMargin,
                backgroundMargin + cornerRadius, backgroundMargin,
            )
            close()
        }

        canvas.drawPath(notePath, paints.backgroundPaint)
    }

    private fun drawPinBackground(canvas: Canvas) {
        val backgroundMargin = attributes.effects.elevation
        val cornerRadius = attributes.effects.cornerRadius
        val mainRectRight = width - backgroundMargin
        val mainRectBottom = height - backgroundMargin

        val smallRectSize = attributes.sizes.pin - attributes.effects.pinPadding
        val smallRectLeft = width - backgroundMargin - smallRectSize
        val smallRectTop = height - backgroundMargin - smallRectSize

        pinPath.apply {
            addRoundRect(
                smallRectLeft, smallRectTop,
                mainRectRight, mainRectBottom,
                cornerRadius, cornerRadius,
                Path.Direction.CW,
            )
        }

        canvas.drawPath(pinPath, paints.pinPaint)

        drawPinIcon(canvas, smallRectLeft, smallRectTop, smallRectSize)
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun drawPinIcon(canvas: Canvas, left: Float, top: Float, containerSize: Float) {
        val icon = resources.getDrawable(currentPinIcon, context.theme)
        val iconPadding = attributes.effects.pinPadding
        val iconSize = attributes.sizes.icon
        val iconColor = attributes.colors.icon

        icon.setTint(iconColor)

        val centerX = left + containerSize / 2f
        val centerY = top + containerSize / 2f

        val iconLeft = centerX - iconSize / 2f
        val iconTop = centerY - iconSize / 2f
        val iconRight = iconLeft + iconSize
        val iconBottom = iconTop + iconSize

        val adjustedLeft = (iconLeft + iconPadding).coerceAtLeast(left + iconPadding)
        val adjustedTop = (iconTop + iconPadding).coerceAtLeast(top + iconPadding)
        val adjustedRight =
            (iconRight - iconPadding).coerceAtMost(left + containerSize - iconPadding)
        val adjustedBottom =
            (iconBottom - iconPadding).coerceAtMost(top + containerSize - iconPadding)

        icon.setBounds(
            adjustedLeft.toInt(),
            adjustedTop.toInt(),
            adjustedRight.toInt(),
            adjustedBottom.toInt(),
        )
        icon.draw(canvas)
    }

    private fun drawHeader(canvas: Canvas) {
        val headerHeight = attributes.header.headerHeight
        val topCornerRadius = attributes.effects.cornerRadius
        val bottomCornerRadius = attributes.header.headerCornerRadius
        val backgroundMargin = attributes.effects.elevation

        val headerRight = width - backgroundMargin
        val headerBottom = backgroundMargin + headerHeight

        val radius = floatArrayOf(
            topCornerRadius, topCornerRadius,
            topCornerRadius, topCornerRadius,
            bottomCornerRadius, bottomCornerRadius,
            bottomCornerRadius, bottomCornerRadius,
        )

        headerPath.apply {
            addRoundRect(
                backgroundMargin, backgroundMargin, headerRight, headerBottom,
                radius,
                Path.Direction.CW,
            )
        }

        canvas.drawPath(headerPath, paints.headerBackgroundPaint)

        drawIndicator(canvas, attributes.header.headerHeight)
        drawTitle(canvas, headerHeight)
    }

    private fun drawTitle(canvas: Canvas, headerHeight: Float) {
        val backgroundMargin = attributes.effects.elevation
        val indicatorSize = attributes.sizes.indicatorText
        val titleX = backgroundMargin + TEXT_HORIZONTAL_PADDING
        val titleY =
            backgroundMargin + headerHeight / 2 - (paints.titlePaint.descent() + paints.titlePaint.ascent()) / 2

        val availableWidth = width - backgroundMargin * 2 -
                TEXT_HORIZONTAL_PADDING * 2 * 2 - PADDING_BETWEEN_TITLE_AND_INDICATOR - indicatorSize

        val titleText = if (paints.titlePaint.measureText(title) > availableWidth) {
            TextUtils.ellipsize(
                title,
                paints.titlePaint,
                availableWidth,
                TextUtils.TruncateAt.END,
            ).toString()
        } else {
            title
        }

        canvas.drawText(titleText, titleX, titleY, paints.titlePaint)
    }

    private fun drawIndicator(canvas: Canvas, headerHeight: Float) {
        val backgroundMargin = attributes.effects.elevation
        val indicatorRes = if (isRead)
            attributes.indicators.readIndicatorText else attributes.indicators.unreadIndicatorText

        paints.indicatorBackgroundPaint.color = if (isRead)
            attributes.indicators.readIndicatorColor else attributes.indicators.unreadIndicatorColor

        paints.indicatorTextPaint.color = if (isRead)
            attributes.indicators.readIndicatorTextColor else attributes.indicators.unreadIndicatorTextColor

        val indicatorText = context.getString(indicatorRes)
        val textBounds = Rect()
        paints.indicatorTextPaint.getTextBounds(
            indicatorText,
            0,
            indicatorText.length,
            textBounds,
        )

        val rectWidth = textBounds.width() + attributes.indicators.indicatorInnerPadding * 2
        val rectHeight = textBounds.height() + attributes.indicators.indicatorInnerPadding * 2
        val cornerRadius = attributes.indicators.indicatorCornerRadius

        val rectX = width - backgroundMargin - rectWidth - TEXT_HORIZONTAL_PADDING
        val rectY = backgroundMargin + headerHeight / 2 - rectHeight / 2

        val indicatorPath = Path().apply {
            addRoundRect(
                rectX, rectY, rectX + rectWidth, rectY + rectHeight,
                cornerRadius, cornerRadius, Path.Direction.CW,
            )
        }
        canvas.drawPath(indicatorPath, paints.indicatorBackgroundPaint)

        canvas.drawText(
            indicatorText,
            rectX + rectWidth / 2 - textBounds.exactCenterX(),
            rectY + rectHeight / 2 - textBounds.exactCenterY(),
            paints.indicatorTextPaint,
        )
    }

    private fun drawDescription(canvas: Canvas) {
        val backgroundMargin = attributes.effects.elevation
        val headerHeight = attributes.header.headerHeight
        val dateTop = height - backgroundMargin - BOTTOM_PADDING - paints.datePaint.textSize

        val descTop = backgroundMargin + headerHeight + DESCRIPTION_TOP_PADDING
        val availableHeight = dateTop - descTop - DESCRIPTION_TOP_PADDING

        val lineHeight = -paints.descriptionPaint.fontMetrics.ascent +
                paints.descriptionPaint.fontMetrics.descent +
                paints.descriptionPaint.fontMetrics.leading

        // TODO("need to fix max lines by calculating size of description")
        val maxLines = (availableHeight / lineHeight).toInt().coerceAtLeast(1)
            .coerceAtMost(DESCRIPTION_MAX_LINES)

        val descX = backgroundMargin + TEXT_HORIZONTAL_PADDING
        val pinRightEdge = width - backgroundMargin - attributes.sizes.pin
        val maxWidth = (pinRightEdge - backgroundMargin - TEXT_HORIZONTAL_PADDING * 2).toInt()
            .coerceAtLeast(1)

        val staticLayout = createDescriptionLayout(maxWidth)

        canvas.withTranslation(descX, descTop) {
            staticLayout.draw(this)
        }
    }

    private fun drawDate(canvas: Canvas) {
        date?.let { date ->
            val backgroundMargin = attributes.effects.elevation
            val dateX = backgroundMargin + TEXT_HORIZONTAL_PADDING
            val dateY = height - backgroundMargin - BOTTOM_PADDING

            canvas.drawText(date, dateX, dateY, paints.datePaint)
        }
    }

    private fun updateStyleBasedOnReadState() {
        currentStyle = if (isRead) R.style.NoteView_Read else R.style.NoteView_Unread
        context.withStyledAttributes(currentStyle, R.styleable.NoteView) {
            attributes = NoteViewAttributes.init(attributes, this)
            paints = NoteViewPaints.init(attributes)
        }
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs?.let {
            context.withStyledAttributes(it, R.styleable.NoteView) {
                attributes = NoteViewAttributes.init(attributes, this)
                paints = NoteViewPaints.init(attributes)
            }
        }
    }

    private fun setupShadow(canvas: Canvas) {
        val layer = canvas.saveLayerAlpha(
            0f, 0f, width.toFloat(), height.toFloat(),
            (ALPHA_MAX_VALUE * alphaValue).toInt(),
        )
        canvas.restoreToCount(layer)
    }

    private fun createDescriptionLayout(
        maxWidth: Int,
        maxLines: Int = DESCRIPTION_MAX_LINES,
    ): StaticLayout {
        return StaticLayout.Builder.obtain(
            description, 0, description.length,
            paints.descriptionPaint, maxWidth,
        )
            .setMaxLines(maxLines)
            .setEllipsize(TextUtils.TruncateAt.END)
            .setLineSpacing(DESCRIPTION_LINE_SPACING, 1f)
            .build()
    }

    companion object {
        const val TEXT_HORIZONTAL_PADDING = 40f
        const val DESCRIPTION_TOP_PADDING = 40f
        const val BOTTOM_PADDING = 40f
        const val PADDING_BETWEEN_TITLE_AND_INDICATOR = 50f
        const val DESCRIPTION_MAX_LINES = 2
        const val TEXT_VERTICAL_SPACING = 16f
        const val ALPHA_MAX_VALUE = 255
        const val DESCRIPTION_LINE_SPACING = 4f
    }
}
