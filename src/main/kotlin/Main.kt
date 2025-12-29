package org.example

fun main() {
    val time = SnapTime(12, 12, TimePrecision.SmartHybrid)
    println("Current: ${time.hour}:${time.snappedMinute}")

    val nextTime = time.next()
    println("Next step: ${nextTime.hour}:${nextTime.snappedMinute}")
}