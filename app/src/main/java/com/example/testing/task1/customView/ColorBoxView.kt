package com.example.testing.task1.customView

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View


class ColorBoxView(context: Context, attrs: AttributeSet) : View(context, attrs) {

    private val paintOutlinedCircle = Paint().apply {
        color = Color.RED
        strokeWidth = 1f
        style = Paint.Style.STROKE
    }
    private val paintInlinedCircle = Paint().apply {
        color = Color.RED
        strokeWidth = 1f
        style = Paint.Style.STROKE
    }

    private val paintPartCircle = Paint().apply {
        color = Color.BLUE
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeWidth = 10f
    }

    private val paintText = Paint().apply {
        textSize = 40f
        textAlign = Paint.Align.CENTER

    }
    private var widthOut = 202
    private var heightOut = 202


    private var widthIn = 172
    private var heightIn = 170

    var progress = 30f

    private var sizeIn = 180

    @SuppressLint("DrawAllocation")
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        drawIndicator(canvas, 0.7f, emptyColor = Color.GRAY, progressColor = Color.CYAN)
    }


    fun drawIndicator(
        canvas: Canvas,
        progress: Float,
        segmentCount: Int = 40,
        gap: Float = 10f,
        emptyColor: Int = Color.GRAY,
        progressColor: Int = Color.GREEN,
        textSize: Float = 40f,
        textColor: Int = Color.BLACK,
    ) {

        val cx = (widthOut) / 2.toFloat()
        val cy = (heightOut) / 2.toFloat()
        val radiusOut = (widthOut - 10) / 2.toFloat()

        val radiusIn = (widthIn - 10) / 2.toFloat()

//        canvas.drawCircle(cx, cy, radiusOut, paintOutlinedCircle)
//        canvas.drawCircle(cx, cy, radiusIn, paintInlinedCircle)

        val field = RectF(
            cx - (radiusOut + radiusIn) / 2,
            cy - (radiusOut + radiusIn) / 2,
            cx + (radiusOut + radiusIn) / 2,
            cy + (radiusOut + radiusIn) / 2
        )

        val perPartSize = 360f / segmentCount

        val filledCircle = progress * segmentCount

        val textPainter = paintText
        textPainter.textSize = textSize
        textPainter.color = textColor

        canvas.drawText("${((filledCircle/segmentCount)*100).toInt()}%", cx, cy + (textPainter.textSize/3), textPainter)

        for (i in 0 until segmentCount) {
            val start = i * perPartSize
            val sweep = perPartSize - gap
            val p = paintPartCircle

            if (i < filledCircle) {
                p.color = progressColor

            } else {
                p.color = emptyColor
            }
            canvas.drawArc(field, start, sweep, false, p)
        }

    }


    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)

//        val newWidth = widthMeasureSpec*2
//        val newHeight = widthMeasureSpec*2


//        setMeasuredDimension(widthApp, heightApp)
    }


//    @SuppressLint("ClickableViewAccessibility")
//    override fun onTouchEvent(event: MotionEvent?): Boolean {
//
//        when(event?.action){
//            MotionEvent.ACTION_DOWN -> {
//                performClick()
//                return true
//            }
//            MotionEvent.ACTION_UP ->{
//                changeSize(widthOut*2, heightOut*2)
//                return true
//            }
//        }
//
//        return super.onTouchEvent(event)
//    }

    override fun performClick(): Boolean {
        return super.performClick()

    }


}