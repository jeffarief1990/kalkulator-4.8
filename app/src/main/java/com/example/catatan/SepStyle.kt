package com.example.catatan

import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan

/** Mewarnai tanda ' (ribuan) dan titik desimal pada teks hasil. Hanya tampilan. */
object SepStyle {
    fun colorize(s: String, sepColor: Int, dotColor: Int): CharSequence {
        if (s.indexOf('\'') < 0 && s.indexOf('.') < 0) return s
        val sp = SpannableString(s)
        for (i in s.indices) {
            when (s[i]) {
                '\'' -> sp.setSpan(ForegroundColorSpan(sepColor), i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                '.' -> sp.setSpan(ForegroundColorSpan(dotColor), i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
        }
        return sp
    }
}
