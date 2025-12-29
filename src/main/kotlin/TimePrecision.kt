package org.example

interface TimePrecision {
    val steps: Int
    fun getAllowedMinutes(): List<Int>

    object OneMinute : TimePrecision {
        override val steps = 60
        override fun getAllowedMinutes() = (0..59).toList()
    }

    object FiveMinutes : TimePrecision {
        override val steps = 12
        override fun getAllowedMinutes() = (0..59 step 5).toList()
    }

    object SmartHybrid : TimePrecision {
        override val steps = 8
        override fun getAllowedMinutes() = (0..59).filter { it % 10 == 0 || it % 15 == 0 }
    }

    object TenMinutes : TimePrecision {
        override val steps = 6
        override fun getAllowedMinutes() = (0..59 step 10).toList()
    }

    object FifteenMinutes : TimePrecision {
        override val steps = 4
        override fun getAllowedMinutes() = (0..59 step 15).toList()
    }

    object TwentyMinutes : TimePrecision {
        override val steps = 3
        override fun getAllowedMinutes() = (0..59 step 20).toList()
    }

    object ThirtyMinutes : TimePrecision {
        override val steps = 2
        override fun getAllowedMinutes() = listOf(0, 30)
    }
}