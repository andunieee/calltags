package com.calltags.app.extensions

import android.telephony.PhoneNumberUtils
import java.util.Locale

private const val MIN_FORMATTABLE_NUMBER_LENGTH = 4

fun String.formatPhoneNumber(): String {
    return if (length >= MIN_FORMATTABLE_NUMBER_LENGTH) {
        PhoneNumberUtils.formatNumber(this, Locale.getDefault().country) ?: this
    } else {
        this
    }
}

fun String.levenshtein(other: String): Int {
    var previous = IntArray(other.length + 1) { it }
    for (i in indices) {
        val current = IntArray(other.length + 1)
        current[0] = i + 1
        for (j in other.indices) {
            val substitution = previous[j] + if (this[i] == other[j]) 0 else 1
            current[j + 1] = minOf(substitution, previous[j + 1] + 1, current[j] + 1)
        }
        previous = current
    }
    return previous[other.length]
}
