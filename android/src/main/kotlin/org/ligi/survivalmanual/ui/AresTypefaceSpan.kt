package org.ligi.survivalmanual.ui

import android.graphics.Typeface
import android.text.TextPaint
import android.text.style.MetricAffectingSpan

class AresTypefaceSpan(private val typeface: Typeface) : MetricAffectingSpan() {
    override fun updateDrawState(paint: TextPaint) { paint.typeface = typeface }
    override fun updateMeasureState(paint: TextPaint) { paint.typeface = typeface }
}
