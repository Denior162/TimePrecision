package org.example

import kotlin.math.abs

data class SnapTime(
    val hour: Int, val minute: Int, val precision: TimePrecision
) {
    val snappedMinute: Int by lazy {
        val options = precision.getAllowedMinutes()
        options.minByOrNull { abs(it - (minute % 60)) } ?: 0
    }

    fun next(): SnapTime {
        val options = precision.getAllowedMinutes()
        val currentIndex = options.indexOf(snappedMinute)
        val nextIndex = (currentIndex + 1) % options.size
        val nextMinute = options[nextIndex]

        return if (nextMinute == 0 && snappedMinute != 0) {
            copy(hour = (hour + 1) % 24, minute = 0)
        } else {
            copy(minute = nextMinute)
        }
    }

    fun prev(): SnapTime {
        val options = precision.getAllowedMinutes()
        val currentIndex = options.indexOf(snappedMinute)
        val prevIndex = if (currentIndex <= 0) options.size - 1 else currentIndex - 1
        val prevMinute = options[prevIndex]

        return if (prevMinute > snappedMinute || (snappedMinute == 0 && prevMinute != 0)) {
            copy(
                hour = (hour + 23) % 24,
                minute = prevMinute
            )
        } else {
            copy(minute = prevMinute)
        }
    }
}